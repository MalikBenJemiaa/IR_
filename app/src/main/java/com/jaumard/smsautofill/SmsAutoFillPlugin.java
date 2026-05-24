package com.jaumard.smsautofill;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.activity.result.IntentSenderRequest;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.lang.ref.WeakReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class SmsAutoFillPlugin implements FlutterPlugin, ActivityAware, MethodChannel.MethodCallHandler {
    private static final int PHONE_HINT_REQUEST = 11012;
    private static final String channelName = "sms_autofill";
    private Activity activity;
    private final PluginRegistry.ActivityResultListener activityResultListener = new PluginRegistry.ActivityResultListener() { // from class: com.jaumard.smsautofill.SmsAutoFillPlugin.1
        @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
        public boolean onActivityResult(int i, int i2, Intent intent) {
            if (i != SmsAutoFillPlugin.PHONE_HINT_REQUEST) {
                return false;
            }
            try {
                if (SmsAutoFillPlugin.this.pendingHintResult == null) {
                    return false;
                }
                if (i2 != -1 || intent == null) {
                    SmsAutoFillPlugin.this.pendingHintResult.success(null);
                    return true;
                }
                SmsAutoFillPlugin.this.pendingHintResult.success(Identity.getSignInClient(SmsAutoFillPlugin.this.activity).getPhoneNumberFromIntent(intent));
                return true;
            } catch (Exception e) {
                Log.e("Exception", e.toString());
                return false;
            }
        }
    };
    private SmsBroadcastReceiver broadcastReceiver;
    private MethodChannel channel;
    private MethodChannel.Result pendingHintResult;

    public void setCode(String str) {
        this.channel.invokeMethod("smscode", str);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, final MethodChannel.Result result) {
        String str = methodCall.method;
        str.hashCode();
        switch (str) {
            case "listenForCode":
                final String str2 = (String) methodCall.argument("smsCodeRegexPattern");
                Task<Void> taskStartSmsRetriever = SmsRetriever.getClient(this.activity).startSmsRetriever();
                taskStartSmsRetriever.addOnSuccessListener(new OnSuccessListener<Void>() { // from class: com.jaumard.smsautofill.SmsAutoFillPlugin.2
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public void onSuccess(Void r5) {
                        SmsAutoFillPlugin.this.unregisterReceiver();
                        SmsAutoFillPlugin.this.broadcastReceiver = new SmsBroadcastReceiver(new WeakReference(SmsAutoFillPlugin.this), str2);
                        if (Build.VERSION.SDK_INT >= 33) {
                            SmsAutoFillPlugin.this.activity.registerReceiver(SmsAutoFillPlugin.this.broadcastReceiver, new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION), 2);
                        } else {
                            SmsAutoFillPlugin.this.activity.registerReceiver(SmsAutoFillPlugin.this.broadcastReceiver, new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION));
                        }
                        result.success(null);
                    }
                });
                taskStartSmsRetriever.addOnFailureListener(new OnFailureListener() { // from class: com.jaumard.smsautofill.SmsAutoFillPlugin.3
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public void onFailure(Exception exc) {
                        result.error("ERROR_START_SMS_RETRIEVER", "Can't start sms retriever", exc);
                    }
                });
                break;
            case "unregisterListener":
                unregisterReceiver();
                result.success("successfully unregister receiver");
                break;
            case "getAppSignature":
                result.success(new AppSignatureHelper(this.activity.getApplicationContext()).getAppSignature());
                break;
            case "requestPhoneHint":
                this.pendingHintResult = result;
                requestHint();
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    private void requestHint() {
        if (!isSimSupport()) {
            MethodChannel.Result result = this.pendingHintResult;
            if (result != null) {
                result.success(null);
                return;
            }
            return;
        }
        Identity.getSignInClient(this.activity).getPhoneNumberHintIntent(GetPhoneNumberHintIntentRequest.builder().build()).addOnSuccessListener(new OnSuccessListener<PendingIntent>() { // from class: com.jaumard.smsautofill.SmsAutoFillPlugin.5
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public void onSuccess(PendingIntent pendingIntent) {
                try {
                    SmsAutoFillPlugin.this.activity.startIntentSenderForResult(new IntentSenderRequest.Builder(pendingIntent).build().getIntentSender(), SmsAutoFillPlugin.PHONE_HINT_REQUEST, null, 0, 0, 0);
                } catch (Exception e) {
                    e.printStackTrace();
                    SmsAutoFillPlugin.this.pendingHintResult.error("ERROR", e.getMessage(), e);
                }
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.jaumard.smsautofill.SmsAutoFillPlugin.4
            @Override // com.google.android.gms.tasks.OnFailureListener
            public void onFailure(Exception exc) {
                exc.printStackTrace();
                SmsAutoFillPlugin.this.pendingHintResult.error("ERROR", exc.getMessage(), exc);
            }
        });
    }

    public boolean isSimSupport() {
        return ((TelephonyManager) this.activity.getSystemService("phone")).getSimState() != 1;
    }

    private void setupChannel(BinaryMessenger binaryMessenger) {
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, channelName);
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterReceiver() {
        SmsBroadcastReceiver smsBroadcastReceiver = this.broadcastReceiver;
        if (smsBroadcastReceiver != null) {
            try {
                this.activity.unregisterReceiver(smsBroadcastReceiver);
            } catch (Exception unused) {
            }
            this.broadcastReceiver = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        setupChannel(flutterPluginBinding.getBinaryMessenger());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        unregisterReceiver();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.activity = activityPluginBinding.getActivity();
        activityPluginBinding.addActivityResultListener(this.activityResultListener);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        unregisterReceiver();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.activity = activityPluginBinding.getActivity();
        activityPluginBinding.addActivityResultListener(this.activityResultListener);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        unregisterReceiver();
    }

    private static class SmsBroadcastReceiver extends BroadcastReceiver {
        final WeakReference<SmsAutoFillPlugin> plugin;
        final String smsCodeRegexPattern;

        private SmsBroadcastReceiver(WeakReference<SmsAutoFillPlugin> weakReference, String str) {
            this.plugin = weakReference;
            this.smsCodeRegexPattern = str;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Status status;
            if (!SmsRetriever.SMS_RETRIEVED_ACTION.equals(intent.getAction()) || this.plugin.get() == null) {
                return;
            }
            this.plugin.get().activity.unregisterReceiver(this);
            Bundle extras = intent.getExtras();
            if (extras == null || (status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")) == null || status.getStatusCode() != 0) {
                return;
            }
            String str = (String) extras.get(SmsRetriever.EXTRA_SMS_MESSAGE);
            Pattern patternCompile = Pattern.compile(this.smsCodeRegexPattern);
            if (str != null) {
                Matcher matcher = patternCompile.matcher(str);
                if (matcher.find()) {
                    this.plugin.get().setCode(matcher.group(0));
                } else {
                    this.plugin.get().setCode(str);
                }
            }
        }
    }
}

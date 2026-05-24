package com.onesignal.flutter;

import com.onesignal.OneSignal;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.user.subscriptions.IPushSubscriptionObserver;
import com.onesignal.user.subscriptions.PushSubscriptionChangedState;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class OneSignalPushSubscription extends FlutterMessengerResponder implements MethodChannel.MethodCallHandler, IPushSubscriptionObserver {
    static void registerWith(BinaryMessenger binaryMessenger) {
        OneSignalPushSubscription oneSignalPushSubscription = new OneSignalPushSubscription();
        oneSignalPushSubscription.messenger = binaryMessenger;
        oneSignalPushSubscription.channel = new MethodChannel(binaryMessenger, "OneSignal#pushsubscription");
        oneSignalPushSubscription.channel.setMethodCallHandler(oneSignalPushSubscription);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall.method.contentEquals("OneSignal#optIn")) {
            optIn(methodCall, result);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#optOut")) {
            optOut(methodCall, result);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#pushSubscriptionId")) {
            replySuccess(result, OneSignal.getUser().getPushSubscription().getId());
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#pushSubscriptionToken")) {
            replySuccess(result, OneSignal.getUser().getPushSubscription().getToken());
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#pushSubscriptionOptedIn")) {
            replySuccess(result, Boolean.valueOf(OneSignal.getUser().getPushSubscription().getOptedIn()));
        } else if (methodCall.method.contentEquals("OneSignal#lifecycleInit")) {
            lifecycleInit();
        } else {
            replyNotImplemented(result);
        }
    }

    private void optIn(MethodCall methodCall, MethodChannel.Result result) {
        OneSignal.getUser().getPushSubscription().optIn();
        replySuccess(result, null);
    }

    private void optOut(MethodCall methodCall, MethodChannel.Result result) {
        OneSignal.getUser().getPushSubscription().optOut();
        replySuccess(result, null);
    }

    private void lifecycleInit() {
        OneSignal.getUser().getPushSubscription().addObserver(this);
    }

    @Override // com.onesignal.user.subscriptions.IPushSubscriptionObserver
    public void onPushSubscriptionChange(PushSubscriptionChangedState pushSubscriptionChangedState) {
        try {
            invokeMethodOnUiThread("OneSignal#onPushSubscriptionChange", OneSignalSerializer.convertOnPushSubscriptionChange(pushSubscriptionChangedState));
        } catch (JSONException e) {
            e.getStackTrace();
            Logging.error("Encountered an error attempting to convert PushSubscriptionChangedState object to hash map:" + e.toString(), null);
        }
    }
}

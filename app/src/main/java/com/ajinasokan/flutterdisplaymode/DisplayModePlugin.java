package com.ajinasokan.flutterdisplaymode;

import android.app.Activity;
import android.os.Build;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import androidx.camera.video.AudioStats;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class DisplayModePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {
    private static final String METHOD_GET_ACTIVE_MODE = "getActiveMode";
    private static final String METHOD_GET_PREFERRED_MODE = "getPreferredMode";
    private static final String METHOD_GET_SUPPORTED_MODES = "getSupportedModes";
    private static final String METHOD_SET_PREFERRED_MODE = "setPreferredMode";
    private Activity activity;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_display_mode").setMethodCallHandler(this);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (this.activity == null) {
            result.error("noActivity", "Activity not attached to plugin. App is probably in background.", null);
        }
        String str = methodCall.method;
        str.hashCode();
        switch (str) {
            case "getPreferredMode":
                getPreferredMode(result);
                break;
            case "setPreferredMode":
                setPreferredMode(methodCall, result);
                break;
            case "getActiveMode":
                getActiveMode(result);
                break;
            case "getSupportedModes":
                getSupportedModes(result);
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    Display getDisplay() {
        if (Build.VERSION.SDK_INT >= 30) {
            return this.activity.getDisplay();
        }
        return ((WindowManager) this.activity.getSystemService("window")).getDefaultDisplay();
    }

    private void getActiveMode(MethodChannel.Result result) {
        Display.Mode mode = getDisplay().getMode();
        HashMap map = new HashMap();
        map.put("id", Integer.valueOf(mode.getModeId()));
        map.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, Integer.valueOf(mode.getPhysicalWidth()));
        map.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, Integer.valueOf(mode.getPhysicalHeight()));
        map.put("refreshRate", Float.valueOf(mode.getRefreshRate()));
        result.success(map);
    }

    private ArrayList<HashMap<String, Object>> getSupportedModes() {
        ArrayList<HashMap<String, Object>> arrayList = new ArrayList<>();
        for (Display.Mode mode : getDisplay().getSupportedModes()) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("id", Integer.valueOf(mode.getModeId()));
            map.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, Integer.valueOf(mode.getPhysicalWidth()));
            map.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, Integer.valueOf(mode.getPhysicalHeight()));
            map.put("refreshRate", Float.valueOf(mode.getRefreshRate()));
            arrayList.add(map);
        }
        return arrayList;
    }

    private void getSupportedModes(MethodChannel.Result result) {
        result.success(getSupportedModes());
    }

    private void getPreferredMode(MethodChannel.Result result) {
        WindowManager.LayoutParams attributes = this.activity.getWindow().getAttributes();
        for (Display.Mode mode : getDisplay().getSupportedModes()) {
            if (attributes.preferredDisplayModeId == mode.getModeId()) {
                HashMap map = new HashMap();
                map.put("id", Integer.valueOf(mode.getModeId()));
                map.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, Integer.valueOf(mode.getPhysicalWidth()));
                map.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, Integer.valueOf(mode.getPhysicalHeight()));
                map.put("refreshRate", Float.valueOf(mode.getRefreshRate()));
                result.success(map);
                return;
            }
        }
        HashMap map2 = new HashMap();
        map2.put("id", 0);
        map2.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, 0);
        map2.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, 0);
        map2.put("refreshRate", Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE));
        result.success(map2);
    }

    private void setPreferredMode(MethodCall methodCall, MethodChannel.Result result) {
        int iIntValue = ((Integer) methodCall.argument("mode")).intValue();
        Window window = this.activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.preferredDisplayModeId = iIntValue;
        window.setAttributes(attributes);
        result.success(null);
    }

    private void setActivity(Activity activity) {
        this.activity = activity;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.activity = activityPluginBinding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.activity = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}

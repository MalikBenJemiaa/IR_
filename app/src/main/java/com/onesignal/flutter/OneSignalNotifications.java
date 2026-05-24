package com.onesignal.flutter;

import com.onesignal.OneSignal;
import com.onesignal.core.internal.preferences.PreferenceStores;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.notifications.INotificationClickEvent;
import com.onesignal.notifications.INotificationClickListener;
import com.onesignal.notifications.INotificationLifecycleListener;
import com.onesignal.notifications.INotificationWillDisplayEvent;
import com.onesignal.notifications.IPermissionObserver;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class OneSignalNotifications extends FlutterMessengerResponder implements MethodChannel.MethodCallHandler, INotificationClickListener, INotificationLifecycleListener, IPermissionObserver {
    private final HashMap<String, INotificationWillDisplayEvent> notificationOnWillDisplayEventCache = new HashMap<>();
    private final HashMap<String, INotificationWillDisplayEvent> preventedDefaultCache = new HashMap<>();

    private class RequestPermissionContinuation implements Continuation<Boolean> {
        private final MethodChannel.Result result;

        public RequestPermissionContinuation(MethodChannel.Result result) {
            this.result = result;
        }

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return Dispatchers.getMain();
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            if (obj instanceof Result.Failure) {
                Throwable th = ((Result.Failure) obj).exception;
                OneSignalNotifications.this.replyError(this.result, PreferenceStores.ONESIGNAL, "requestPermission failed with error: " + th.getMessage() + "\n" + th.getStackTrace(), null);
            } else {
                OneSignalNotifications.this.replySuccess(this.result, obj);
            }
        }
    }

    static void registerWith(BinaryMessenger binaryMessenger) {
        OneSignalNotifications oneSignalNotifications = new OneSignalNotifications();
        oneSignalNotifications.messenger = binaryMessenger;
        oneSignalNotifications.channel = new MethodChannel(binaryMessenger, "OneSignal#notifications");
        oneSignalNotifications.channel.setMethodCallHandler(oneSignalNotifications);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall.method.contentEquals("OneSignal#permission")) {
            replySuccess(result, Boolean.valueOf(OneSignal.getNotifications().mo896getPermission()));
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#canRequest")) {
            replySuccess(result, Boolean.valueOf(OneSignal.getNotifications().mo895getCanRequestPermission()));
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#requestPermission")) {
            requestPermission(methodCall, result);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#removeNotification")) {
            removeNotification(methodCall, result);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#removeGroupedNotifications")) {
            removeGroupedNotifications(methodCall, result);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#clearAll")) {
            clearAll(methodCall, result);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#displayNotification")) {
            displayNotification(methodCall, result);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#preventDefault")) {
            preventDefault(methodCall, result);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#lifecycleInit")) {
            lifecycleInit();
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#proceedWithWillDisplay")) {
            proceedWithWillDisplay(methodCall, result);
        } else if (methodCall.method.contentEquals("OneSignal#addNativeClickListener")) {
            registerClickListener();
        } else {
            replyNotImplemented(result);
        }
    }

    private void requestPermission(MethodCall methodCall, MethodChannel.Result result) {
        boolean zBooleanValue = ((Boolean) methodCall.argument("fallbackToSettings")).booleanValue();
        if (OneSignal.getNotifications().mo896getPermission()) {
            replySuccess(result, true);
        } else {
            OneSignal.getNotifications().requestPermission(zBooleanValue, new RequestPermissionContinuation(result));
        }
    }

    private void removeNotification(MethodCall methodCall, MethodChannel.Result result) {
        OneSignal.getNotifications().mo900removeNotification(((Integer) methodCall.argument("notificationId")).intValue());
        replySuccess(result, null);
    }

    private void removeGroupedNotifications(MethodCall methodCall, MethodChannel.Result result) {
        OneSignal.getNotifications().mo899removeGroupedNotifications((String) methodCall.argument("notificationGroup"));
        replySuccess(result, null);
    }

    private void clearAll(MethodCall methodCall, MethodChannel.Result result) {
        OneSignal.getNotifications().mo894clearAllNotifications();
        replySuccess(result, null);
    }

    private void proceedWithWillDisplay(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument("notificationId");
        INotificationWillDisplayEvent iNotificationWillDisplayEvent = this.notificationOnWillDisplayEventCache.get(str);
        if (iNotificationWillDisplayEvent == null) {
            Logging.error("Could not find onWillDisplayNotification event for notification with id: " + str, null);
        } else if (this.preventedDefaultCache.containsKey(str)) {
            replySuccess(result, null);
        } else {
            iNotificationWillDisplayEvent.getNotification().display();
            replySuccess(result, null);
        }
    }

    private void displayNotification(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument("notificationId");
        INotificationWillDisplayEvent iNotificationWillDisplayEvent = this.notificationOnWillDisplayEventCache.get(str);
        if (iNotificationWillDisplayEvent == null) {
            Logging.error("Could not find onWillDisplayNotification event for notification with id: " + str, null);
        } else {
            iNotificationWillDisplayEvent.getNotification().display();
            replySuccess(result, null);
        }
    }

    private void preventDefault(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument("notificationId");
        INotificationWillDisplayEvent iNotificationWillDisplayEvent = this.notificationOnWillDisplayEventCache.get(str);
        if (iNotificationWillDisplayEvent == null) {
            Logging.error("Could not find onWillDisplayNotification event for notification with id: " + str, null);
            return;
        }
        iNotificationWillDisplayEvent.preventDefault();
        this.preventedDefaultCache.put(str, iNotificationWillDisplayEvent);
        replySuccess(result, null);
    }

    @Override // com.onesignal.notifications.INotificationClickListener
    public void onClick(INotificationClickEvent iNotificationClickEvent) {
        try {
            invokeMethodOnUiThread("OneSignal#onClickNotification", OneSignalSerializer.convertNotificationClickEventToMap(iNotificationClickEvent));
        } catch (JSONException e) {
            e.getStackTrace();
            Logging.error("Encountered an error attempting to convert INotificationClickEvent object to hash map:" + e.toString(), null);
        }
    }

    private JSONObject getJsonFromMap(Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            Object jsonFromMap = map.get(str);
            if (jsonFromMap instanceof Map) {
                jsonFromMap = getJsonFromMap((Map) jsonFromMap);
            }
            jSONObject.put(str, jsonFromMap);
        }
        return jSONObject;
    }

    @Override // com.onesignal.notifications.INotificationLifecycleListener
    public void onWillDisplay(INotificationWillDisplayEvent iNotificationWillDisplayEvent) {
        this.notificationOnWillDisplayEventCache.put(iNotificationWillDisplayEvent.getNotification().getNotificationId(), iNotificationWillDisplayEvent);
        iNotificationWillDisplayEvent.preventDefault();
        try {
            invokeMethodOnUiThread("OneSignal#onWillDisplayNotification", OneSignalSerializer.convertNotificationWillDisplayEventToMap(iNotificationWillDisplayEvent));
        } catch (JSONException e) {
            e.getStackTrace();
            Logging.error("Encountered an error attempting to convert INotificationWillDisplayEvent object to hash map:" + e.toString(), null);
        }
    }

    @Override // com.onesignal.notifications.IPermissionObserver
    public void onNotificationPermissionChange(boolean z) {
        HashMap map = new HashMap();
        map.put("permission", Boolean.valueOf(z));
        invokeMethodOnUiThread("OneSignal#onNotificationPermissionDidChange", map);
    }

    private void lifecycleInit() {
        OneSignal.getNotifications().mo892addForegroundLifecycleListener(this);
        OneSignal.getNotifications().mo893addPermissionObserver(this);
    }

    private void registerClickListener() {
        OneSignal.getNotifications().mo891addClickListener(this);
    }
}

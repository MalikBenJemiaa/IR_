package com.onesignal.flutter;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.onesignal.core.internal.database.impl.OneSignalDbContract;
import com.onesignal.inAppMessages.IInAppMessage;
import com.onesignal.inAppMessages.IInAppMessageClickEvent;
import com.onesignal.inAppMessages.IInAppMessageClickResult;
import com.onesignal.inAppMessages.IInAppMessageDidDismissEvent;
import com.onesignal.inAppMessages.IInAppMessageDidDisplayEvent;
import com.onesignal.inAppMessages.IInAppMessageWillDismissEvent;
import com.onesignal.inAppMessages.IInAppMessageWillDisplayEvent;
import com.onesignal.notifications.IActionButton;
import com.onesignal.notifications.INotification;
import com.onesignal.notifications.INotificationClickEvent;
import com.onesignal.notifications.INotificationClickResult;
import com.onesignal.notifications.INotificationWillDisplayEvent;
import com.onesignal.notifications.internal.common.NotificationConstants;
import com.onesignal.user.state.UserChangedState;
import com.onesignal.user.state.UserState;
import com.onesignal.user.subscriptions.PushSubscriptionChangedState;
import com.onesignal.user.subscriptions.PushSubscriptionState;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class OneSignalSerializer {
    OneSignalSerializer() {
    }

    static HashMap<String, Object> convertNotificationToMap(INotification iNotification) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put(NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, Integer.valueOf(iNotification.getAndroidNotificationId()));
        if (iNotification.getGroupedNotifications() != null) {
            map.put("groupKey", iNotification.getGroupKey());
            map.put("groupMessage", iNotification.getGroupMessage());
            map.put("groupedNotifications", iNotification.getGroupedNotifications());
        }
        map.put("notificationId", iNotification.getNotificationId());
        map.put("title", iNotification.getTitle());
        if (iNotification.getBody() != null) {
            map.put(TtmlNode.TAG_BODY, iNotification.getBody());
        }
        if (iNotification.getSmallIcon() != null) {
            map.put("smallIcon", iNotification.getSmallIcon());
        }
        if (iNotification.getLargeIcon() != null) {
            map.put("largeIcon", iNotification.getLargeIcon());
        }
        if (iNotification.getBigPicture() != null) {
            map.put("bigPicture", iNotification.getBigPicture());
        }
        if (iNotification.getSmallIconAccentColor() != null) {
            map.put("smallIconAccentColor", iNotification.getSmallIconAccentColor());
        }
        if (iNotification.getLaunchURL() != null) {
            map.put("launchUrl", iNotification.getLaunchURL());
        }
        if (iNotification.getSound() != null) {
            map.put("sound", iNotification.getSound());
        }
        if (iNotification.getLedColor() != null) {
            map.put("ledColor", iNotification.getLedColor());
        }
        map.put("lockScreenVisibility", Integer.valueOf(iNotification.getLockScreenVisibility()));
        if (iNotification.getGroupKey() != null) {
            map.put("groupKey", iNotification.getGroupKey());
        }
        if (iNotification.getGroupMessage() != null) {
            map.put("groupMessage", iNotification.getGroupMessage());
        }
        if (iNotification.getFromProjectNumber() != null) {
            map.put("fromProjectNumber", iNotification.getFromProjectNumber());
        }
        if (iNotification.getCollapseId() != null) {
            map.put("collapseId", iNotification.getCollapseId());
        }
        map.put("priority", Integer.valueOf(iNotification.getPriority()));
        if (iNotification.getAdditionalData() != null && iNotification.getAdditionalData().length() > 0) {
            map.put("additionalData", convertJSONObjectToHashMap(iNotification.getAdditionalData()));
        }
        if (iNotification.getActionButtons() != null) {
            map.put("buttons", convertActionButtonsToMap(iNotification.getActionButtons()));
        }
        map.put("rawPayload", iNotification.getRawPayload());
        return map;
    }

    static List<HashMap<String, Object>> convertActionButtonsToMap(List<IActionButton> list) {
        ArrayList arrayList = new ArrayList();
        for (IActionButton iActionButton : list) {
            HashMap map = new HashMap();
            map.put("id", iActionButton.getId());
            map.put("text", iActionButton.getText());
            map.put("icon", iActionButton.getIcon());
            arrayList.add(map);
        }
        return arrayList;
    }

    static HashMap<String, Object> convertNotificationWillDisplayEventToMap(INotificationWillDisplayEvent iNotificationWillDisplayEvent) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put(OneSignalDbContract.NotificationTable.TABLE_NAME, convertNotificationToMap(iNotificationWillDisplayEvent.getNotification()));
        return map;
    }

    private static HashMap<String, Object> convertNotificationClickResultToMap(INotificationClickResult iNotificationClickResult) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put("action_id", iNotificationClickResult.getActionId());
        map.put("url", iNotificationClickResult.getUrl());
        return map;
    }

    static HashMap<String, Object> convertNotificationClickEventToMap(INotificationClickEvent iNotificationClickEvent) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put(OneSignalDbContract.NotificationTable.TABLE_NAME, convertNotificationToMap(iNotificationClickEvent.getNotification()));
        map.put("result", convertNotificationClickResultToMap(iNotificationClickEvent.getResult()));
        return map;
    }

    static HashMap<String, Object> convertInAppMessageClickEventToMap(IInAppMessageClickEvent iInAppMessageClickEvent) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message", convertInAppMessageToMap(iInAppMessageClickEvent.getMessage()));
        map.put("result", convertInAppMessageClickResultToMap(iInAppMessageClickEvent.getResult()));
        return map;
    }

    static HashMap<String, Object> convertInAppMessageClickResultToMap(IInAppMessageClickResult iInAppMessageClickResult) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put("action_id", iInAppMessageClickResult.getActionId());
        map.put("url", iInAppMessageClickResult.getUrl());
        map.put("closing_message", Boolean.valueOf(iInAppMessageClickResult.getClosingMessage()));
        return map;
    }

    static HashMap<String, Object> convertInAppMessageWillDisplayEventToMap(IInAppMessageWillDisplayEvent iInAppMessageWillDisplayEvent) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message", convertInAppMessageToMap(iInAppMessageWillDisplayEvent.getMessage()));
        return map;
    }

    static HashMap<String, Object> convertInAppMessageDidDisplayEventToMap(IInAppMessageDidDisplayEvent iInAppMessageDidDisplayEvent) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message", convertInAppMessageToMap(iInAppMessageDidDisplayEvent.getMessage()));
        return map;
    }

    static HashMap<String, Object> convertInAppMessageWillDismissEventToMap(IInAppMessageWillDismissEvent iInAppMessageWillDismissEvent) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message", convertInAppMessageToMap(iInAppMessageWillDismissEvent.getMessage()));
        return map;
    }

    static HashMap<String, Object> convertInAppMessageDidDismissEventToMap(IInAppMessageDidDismissEvent iInAppMessageDidDismissEvent) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message", convertInAppMessageToMap(iInAppMessageDidDismissEvent.getMessage()));
        return map;
    }

    static HashMap<String, Object> convertInAppMessageToMap(IInAppMessage iInAppMessage) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message_id", iInAppMessage.getMessageId());
        return map;
    }

    static HashMap<String, Object> convertPushSubscriptionState(PushSubscriptionState pushSubscriptionState) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put("token", pushSubscriptionState.getToken());
        map.put("id", pushSubscriptionState.getId());
        map.put("optedIn", Boolean.valueOf(pushSubscriptionState.getOptedIn()));
        return map;
    }

    static HashMap<String, Object> convertUserState(UserState userState) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        String nullIfEmpty = setNullIfEmpty(userState.getOnesignalId());
        String nullIfEmpty2 = setNullIfEmpty(userState.getExternalId());
        map.put("onesignalId", nullIfEmpty);
        map.put("externalId", nullIfEmpty2);
        return map;
    }

    static HashMap<String, Object> convertOnPushSubscriptionChange(PushSubscriptionChangedState pushSubscriptionChangedState) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put("current", convertPushSubscriptionState(pushSubscriptionChangedState.getCurrent()));
        map.put("previous", convertPushSubscriptionState(pushSubscriptionChangedState.getPrevious()));
        return map;
    }

    static HashMap<String, Object> convertOnUserStateChange(UserChangedState userChangedState) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put("current", convertUserState(userChangedState.getCurrent()));
        return map;
    }

    static HashMap<String, Object> convertJSONObjectToHashMap(JSONObject jSONObject) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        if (jSONObject != null && jSONObject != JSONObject.NULL) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.isNull(next)) {
                    Object objConvertJSONObjectToHashMap = jSONObject.get(next);
                    if (objConvertJSONObjectToHashMap instanceof JSONArray) {
                        objConvertJSONObjectToHashMap = convertJSONArrayToList((JSONArray) objConvertJSONObjectToHashMap);
                    } else if (objConvertJSONObjectToHashMap instanceof JSONObject) {
                        objConvertJSONObjectToHashMap = convertJSONObjectToHashMap((JSONObject) objConvertJSONObjectToHashMap);
                    }
                    map.put(next, objConvertJSONObjectToHashMap);
                }
            }
        }
        return map;
    }

    private static List<Object> convertJSONArrayToList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objConvertJSONObjectToHashMap = jSONArray.get(i);
            if (objConvertJSONObjectToHashMap instanceof JSONArray) {
                objConvertJSONObjectToHashMap = convertJSONArrayToList((JSONArray) objConvertJSONObjectToHashMap);
            } else if (objConvertJSONObjectToHashMap instanceof JSONObject) {
                objConvertJSONObjectToHashMap = convertJSONObjectToHashMap((JSONObject) objConvertJSONObjectToHashMap);
            }
            arrayList.add(objConvertJSONObjectToHashMap);
        }
        return arrayList;
    }

    static String setNullIfEmpty(String str) {
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }
}

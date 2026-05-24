package com.google.android.gms.measurement.internal;

import com.facebook.AccessToken;
import com.google.firebase.messaging.Constants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzis {
    public static final String[] zza = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", AccessToken.USER_ID_KEY, "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "deep_link_gclid", "market_referrer_gclid", "gbraid", "deep_link_gbraid", "market_referrer_gbraid", "session_number", "session_id"};
    public static final String[] zzb = {Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION, "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_dl_gclid", "_mr_gclid", "_gbraid", "_dl_gbraid", "_mr_gbraid", "_sno", "_sid"};

    public static String zza(String str) {
        return zzkq.zza(str, zza, zzb);
    }
}

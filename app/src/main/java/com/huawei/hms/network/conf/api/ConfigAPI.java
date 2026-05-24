package com.huawei.hms.network.conf.api;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.network.embedded.o1;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigAPI {
    public static Object getValue(String str) {
        Object objA = o1.d().a(str);
        if (objA == null) {
            return null;
        }
        return String.valueOf(objA);
    }

    public static void init(Context context) {
        o1.d().a(context);
    }

    public static Bundle providerCall(Context context, String str, String str2, Bundle bundle) {
        return o1.d().a(context, str, str2, bundle);
    }
}

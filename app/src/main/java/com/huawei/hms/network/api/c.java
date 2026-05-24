package com.huawei.hms.network.api;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import com.huawei.hms.framework.common.PackageManagerCompat;
import com.huawei.hms.framework.common.ReflectionUtils;
import com.huawei.hms.framework.common.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final String a = "DynamicLoadPermit";
    private static final String b = "networkkit_";
    private static final String c = "dynamic_load";
    private static final String d = "networkkit_dynamic_load";
    private static final String e = "share_pre_config";
    private static final String f = "disable";

    public static boolean a(Context context) {
        try {
            boolean zCheckCompatible = ReflectionUtils.checkCompatible("com.huawei.hms.network.AdvanceNetworkKitProvider");
            boolean zB = b(context);
            if (zCheckCompatible && !zB) {
                Logger.i(a, "is dynamic load: false, advance: true");
                return false;
            }
            boolean zC = c(context);
            Logger.i(a, "is dynamic load: " + zC + ", advance: " + zCheckCompatible);
            return zC;
        } catch (Exception e2) {
            Logger.e(a, "get meta-data or sp error " + StringUtils.anonymizeMessage(e2.getMessage()));
            return true;
        }
    }

    private static boolean b(Context context) {
        String metaDataFromApp = PackageManagerCompat.getMetaDataFromApp(context, d, "");
        Logger.d(a, "meta-data networkkit_dynamic_load:" + metaDataFromApp);
        return !f.equalsIgnoreCase(metaDataFromApp);
    }

    private static boolean c(Context context) {
        Logger.d(a, "dynamic load sp:" + new PLSharedPreferences(context, "share_pre_config").getString("dynamic_load"));
        return !f.equalsIgnoreCase(r2);
    }
}

package com.huawei.hms.network.embedded;

import android.content.Context;
import android.os.Build;
import com.huawei.hms.framework.common.PackageUtils;
import com.huawei.hms.framework.common.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class o3 {
    public static final String a = "6.0.7.300";
    public static final String b = "2022-10-14";
    public static final int c = w1.h.intValue();
    public static String d = null;

    public static class a {
        public static final int CATTLE = 3;
        public static final int DRAGON = 6;
        public static final int RABBIT = 5;
        public static final int RAT = 2;
        public static final int SNAKE = 7;
        public static final int TIGER = 4;
    }

    public static String getAgent(Context context) {
        return context == null ? StringUtils.format("RestClient/%s", getVersion()) : StringUtils.format("%s/%s (Linux; Android %s; %s) RestClient/%s", context.getPackageName(), PackageUtils.getVersionName(context), Build.VERSION.RELEASE, Build.MODEL, getVersion());
    }

    public static int getApiLevel() {
        return c;
    }

    public static String getBuildTime() {
        return "2022-10-14";
    }

    public static String getUserAgent(Context context) {
        if (d == null) {
            d = getAgent(context);
        }
        return d;
    }

    public static String getVersion() {
        return "6.0.7.300";
    }
}

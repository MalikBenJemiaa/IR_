package com.huawei.hms.network.api;

import android.content.Context;
import android.os.Build;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.Utils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static final String a = "ClassLoaderPathManager";
    private static final String b = "lib";
    private static final String c = "!";
    private static final String d = "arm64-v8a";
    private static final String e = "armeabi-v7a";

    public static String a(Context context, String str) {
        Iterator<String> it2 = a(context).iterator();
        while (it2.hasNext()) {
            String str2 = str.substring(0, str.lastIndexOf(File.separator)) + File.separator + it2.next();
            if (new File(str2).exists()) {
                return str2;
            }
        }
        return b(context, str);
    }

    public static String a(Context context, String[] strArr) {
        if (context == null || strArr == null) {
            Logger.w(a, "clientContext or dynamicApkPath is null.");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArr.length; i++) {
            if (i == strArr.length - 1) {
                sb.append(strArr[i]);
            } else {
                sb.append(strArr[i]).append(File.pathSeparator);
            }
        }
        return sb.toString();
    }

    public static ArrayList<String> a(Context context) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (Utils.is64Bit(context)) {
            Collections.addAll(arrayList, Build.SUPPORTED_64_BIT_ABIS);
            return arrayList;
        }
        Collections.addAll(arrayList, Build.SUPPORTED_32_BIT_ABIS);
        return arrayList;
    }

    public static String b(Context context, String str) {
        StringBuilder sbAppend;
        String str2;
        if (Utils.is64Bit(context)) {
            sbAppend = new StringBuilder().append(str).append(c).append(File.separator).append(b).append(File.separator);
            str2 = d;
        } else {
            sbAppend = new StringBuilder().append(str).append(c).append(File.separator).append(b).append(File.separator);
            str2 = e;
        }
        return sbAppend.append(str2).toString();
    }

    public static String b(Context context, String[] strArr) {
        if (context == null || strArr == null) {
            Logger.w(a, "clientContext or dynamicApkPath  is null.");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArr.length; i++) {
            if (i == strArr.length - 1) {
                sb.append(a(context, strArr[i]));
            } else {
                sb.append(a(context, strArr[i])).append(File.pathSeparator);
            }
        }
        return sb.toString();
    }
}

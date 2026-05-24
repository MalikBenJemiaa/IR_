package com.huawei.secure.android.common.activity.protect;

import android.content.Context;
import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private static final String a = "Reflection";
    private static Object b = null;
    private static Method c = null;
    private static final int d = -21;

    static {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
                Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
                Method method = (Method) declaredMethod2.invoke(cls, "getRuntime", null);
                c = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
                b = method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                com.huawei.secure.android.common.activity.a.a(a, "reflect failed : " + th.getMessage());
            }
        }
    }

    public static int a(Context context) {
        if (Build.VERSION.SDK_INT >= 28 && !a()) {
            return d;
        }
        return 0;
    }

    public static boolean a(String str) {
        return a(str);
    }

    public static boolean a(String... strArr) {
        Method method;
        Object obj = b;
        if (obj != null && (method = c) != null) {
            try {
                method.invoke(obj, strArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean a() {
        return a("L");
    }
}

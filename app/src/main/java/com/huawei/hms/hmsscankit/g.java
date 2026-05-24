package com.huawei.hms.hmsscankit;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.util.Log;
import com.huawei.hms.common.Preconditions;
import com.huawei.hms.feature.dynamic.DynamicModule;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.scankit.p.j3;
import com.huawei.hms.scankit.p.l3;
import com.huawei.hms.scankit.p.y3;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: RemoteViewInitializer.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {
    public static boolean a = false;
    public static boolean b = false;
    public static boolean c = false;
    static int d = Integer.MIN_VALUE;
    static int e = Integer.MIN_VALUE;
    private static volatile Context f;

    public static int a(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getInt("huawei_module_scankit_local", Integer.MAX_VALUE);
        } catch (PackageManager.NameNotFoundException unused) {
            y3.b(Constants.EXCEPTION, "NameNotFoundException");
            return Integer.MAX_VALUE;
        }
    }

    public static void b(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        context.getClassLoader().loadClass("com.huawei.hms.feature.DynamicModuleInitializer").getDeclaredMethod("initializeModule", Context.class).invoke(null, context);
    }

    static IRemoteCreator c(Context context) {
        Preconditions.checkNotNull(context);
        try {
            Context contextE = e(context);
            if (contextE == null) {
                return null;
            }
            Object objNewInstance = contextE.getClassLoader().loadClass("com.huawei.hms.scankit.Creator").newInstance();
            if (objNewInstance instanceof IBinder) {
                return IRemoteCreator.Stub.asInterface((IBinder) objNewInstance);
            }
        } catch (ClassNotFoundException unused) {
            y3.b(Constants.EXCEPTION, "ClassNotFoundException");
        } catch (IllegalAccessException unused2) {
            y3.b(Constants.EXCEPTION, "IllegalAccessException");
        } catch (InstantiationException unused3) {
            y3.b(Constants.EXCEPTION, "InstantiationException");
        } catch (NoSuchMethodException unused4) {
            y3.b(Constants.EXCEPTION, "NoSuchMethodException");
        } catch (InvocationTargetException unused5) {
            y3.b(Constants.EXCEPTION, "InvocationTargetException");
        }
        return null;
    }

    static IRemoteCreator d(Context context) {
        Preconditions.checkNotNull(context);
        try {
            Object objNewInstance = context.getClassLoader().loadClass("com.huawei.hms.scankit.Creator").newInstance();
            if (objNewInstance instanceof IBinder) {
                return IRemoteCreator.Stub.asInterface((IBinder) objNewInstance);
            }
            return null;
        } catch (ClassNotFoundException unused) {
            y3.b(Constants.EXCEPTION, "ClassNotFoundException");
            return null;
        } catch (IllegalAccessException unused2) {
            y3.b(Constants.EXCEPTION, "IllegalAccessException");
            return null;
        } catch (InstantiationException unused3) {
            y3.b(Constants.EXCEPTION, "InvocationTargetException");
            return null;
        }
    }

    public static Context e(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Log.i("ScankitSDK", "ScankitSDK Version: SCANLITE2.12.0.301");
        b(context);
        if (f != null && !a()) {
            Log.i("ScankitSDK", "context has been inited");
            return f;
        }
        try {
            l3.a = false;
            if (d == Integer.MIN_VALUE) {
                d = a(context);
            }
            Context moduleContext = DynamicModule.load(context.getApplicationContext(), DynamicModule.PREFER_REMOTE, "huawei_module_scankit").getModuleContext();
            if (e == Integer.MIN_VALUE) {
                e = DynamicModule.getRemoteVersion(context.getApplicationContext(), "huawei_module_scankit");
            }
            if (d >= 21200300) {
                c = true;
            } else {
                c = false;
            }
            String strB = j3.b(context);
            y3.d("ScankitSDK", "local Version: " + d + " remote Version: " + e);
            if (!a() && d < e && !strB.equals("com.huawei.scanner")) {
                a = true;
                l3.a = true;
                l3.b = String.valueOf(e);
                Log.i("ScankitSDK", "use remote scankit " + e);
                f = moduleContext;
                return f;
            }
            y3.d("ScankitSDK", "use local Version: " + d);
            b(context);
            a = false;
            f = null;
            return context;
        } catch (DynamicModule.LoadingException e2) {
            y3.b("ScankitSDK", "ClassNotFoundException exception " + e2.getMessage());
            b(context);
            return context;
        } catch (ClassNotFoundException unused) {
            y3.b("ScankitSDK", "ClassNotFoundException exception");
            b(context);
            return context;
        } catch (IllegalAccessException unused2) {
            y3.b("ScankitSDK", "IllegalAccessException exception");
            b(context);
            return context;
        } catch (NoSuchMethodException unused3) {
            y3.b("ScankitSDK", "NoSuchMethodException exception");
            b(context);
            return context;
        } catch (RuntimeException unused4) {
            y3.b("ScankitSDK", "other RuntimeException exception");
            b(context);
            return context;
        } catch (InvocationTargetException unused5) {
            y3.b("ScankitSDK", "InvocationTargetException exception");
            b(context);
            return context;
        } catch (Exception unused6) {
            y3.b("ScankitSDK", "Exception exception");
            b(context);
            return context;
        } catch (Throwable unused7) {
            y3.b("ScankitSDK", "Throwable exception");
            b(context);
            return context;
        }
    }

    public static boolean a() {
        return c && a && b;
    }
}

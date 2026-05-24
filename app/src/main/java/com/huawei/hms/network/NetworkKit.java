package com.huawei.hms.network;

import android.content.Context;
import com.huawei.hms.framework.common.ActivityUtil;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.api.c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NetworkKit {
    private static final int b = 1000;
    private static String c;
    private static volatile NetworkKit d;
    private static RemoteInitializer e;
    private static Context f;
    private static volatile Future g;
    private static Lock h = new ReentrantLock();
    private static final String a = "NetworkKit";
    private static ExecutorService i = ExecutorsUtils.newSingleThreadExecutor(a);

    public static abstract class Callback {
        public abstract void onResult(boolean z);
    }

    class a implements Runnable {
        final /* synthetic */ Callback a;

        a(Callback callback) {
            this.a = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NetworkKit.getInstance();
            Logger.i(NetworkKit.a, "init success");
            Callback callback = this.a;
            if (callback != null) {
                callback.onResult(NetworkKit.d != null);
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ Callback a;

        b(Callback callback) {
            this.a = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = NetworkKit.d != null;
            if (z) {
                Logger.i(NetworkKit.a, "only call once, init success");
            }
            Callback callback = this.a;
            if (callback != null) {
                callback.onResult(z);
            }
        }
    }

    private static Future a(Callback callback, String str) {
        try {
            if (g == null) {
                c = str;
                g = i.submit(new a(callback));
            } else {
                i.execute(new b(callback));
            }
        } catch (RejectedExecutionException unused) {
            Logger.e(a, "init networkkit error, please try later");
        }
        return g;
    }

    private static boolean a() {
        return c.a(f);
    }

    static Context getContext() {
        Context context = f;
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("you must call init(final Context context, final Callback callback) or init(final Context context, final Callback callback, final String options) before all Method");
    }

    public static synchronized NetworkKit getInstance() {
        if (d != null) {
            return d;
        }
        if (!a()) {
            Logger.i(a, "not dynamic load");
            d = NetworkKitProvider.loadLocalProvider().createNetworkKit();
            d.initKit(f, c);
            return d;
        }
        Logger.i(a, "dynamic load");
        if (e == null) {
            e = new RemoteInitializer();
        }
        Future futureInit = e.init(getContext());
        if (futureInit != null) {
            try {
                futureInit.get(1000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                Logger.e(a, "create exception = " + e2.getClass().getSimpleName());
            }
        }
        d = NetworkKitProvider.getEnableProvider(true).createNetworkKit();
        d.initKit(f, c);
        return d;
    }

    static RemoteInitializer getRemoteInitializer() {
        return e;
    }

    public static Future init(Context context, Callback callback) {
        return init(context, callback, "");
    }

    public static Future init(Context context, Callback callback, String str) {
        Logger.i(a, "init  Version:" + Version.getVersion() + "  BuildTime:" + Version.getBuildTime());
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        h.lock();
        try {
            Context applicationContext = context.getApplicationContext();
            f = applicationContext;
            ContextHolder.setAppContext(applicationContext);
            ActivityUtil.getInstance().register();
            return a(callback, str);
        } finally {
            h.unlock();
        }
    }

    public abstract void addQuicHint(boolean z, String... strArr);

    public abstract void evictAllConnections();

    public abstract String getOption(String str);

    public abstract void initConnectionPool(int i2, long j, TimeUnit timeUnit);

    protected abstract void initKit(Context context, String str);

    public abstract void setOptions(String str);
}

package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class w2 {
    public static final String f = "TaskManager";
    public static final String g = "TaskManager_lookupThreadPool";
    public static final String h = "TaskManager_lazyUpdateThreadPool";
    public static volatile w2 i = null;
    public static final int j = 10;
    public ExecutorService a;
    public ExecutorService b;
    public final Object c = new Object();
    public ConcurrentHashMap<String, Future> d = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, Future> e = new ConcurrentHashMap<>();

    public static class a implements Callable {
        public final String a;
        public final m2 b;

        public a(String str, m2 m2Var) {
            this.a = str;
            this.b = m2Var;
        }

        @Override // java.util.concurrent.Callable
        public List<InetAddress> call() {
            return d2.a(this.b.lookup(this.a).d());
        }
    }

    public w2() {
        Logger.i(f, "DNS ThreadPool init!");
        this.a = ExecutorsUtils.newFixedThreadPool(10, h);
        this.b = ExecutorsUtils.newCachedThreadPool(g);
    }

    public static w2 a() {
        if (i == null) {
            synchronized (w2.class) {
                if (i == null) {
                    i = new w2();
                }
            }
        }
        return i;
    }

    public r2 a(String str) throws UnknownHostException {
        r2 r2VarB = b(str);
        if (!d2.b(r2VarB)) {
            return r2VarB;
        }
        Logger.w(f, "dns failed from DnsCallable, domain is :" + str);
        throw new UnknownHostException("Broken system behaviour for dns lookup of " + str);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0031 A[PHI: r3
  0x0031: PHI (r3v3 java.util.concurrent.Future) = (r3v2 java.util.concurrent.Future), (r3v7 java.util.concurrent.Future) binds: [B:5:0x0012, B:7:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<java.net.InetAddress> a(java.lang.String r6, com.huawei.hms.network.embedded.m2 r7) throws java.net.UnknownHostException {
        /*
            r5 = this;
            java.lang.String r0 = "localDnslookup future = "
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.Object r2 = r5.c
            monitor-enter(r2)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.Future> r3 = r5.e     // Catch: java.lang.Throwable -> L93
            java.lang.Object r3 = r3.get(r6)     // Catch: java.lang.Throwable -> L93
            java.util.concurrent.Future r3 = (java.util.concurrent.Future) r3     // Catch: java.lang.Throwable -> L93
            if (r3 != 0) goto L31
            java.lang.String r3 = "TaskManager"
            java.lang.String r4 = "future == null"
            com.huawei.hms.framework.common.Logger.i(r3, r4)     // Catch: java.lang.Throwable -> L93
            java.util.concurrent.ExecutorService r3 = r5.b     // Catch: java.lang.Throwable -> L93
            com.huawei.hms.network.embedded.w2$a r4 = new com.huawei.hms.network.embedded.w2$a     // Catch: java.lang.Throwable -> L93
            r4.<init>(r6, r7)     // Catch: java.lang.Throwable -> L93
            java.util.concurrent.Future r3 = r3.submit(r4)     // Catch: java.lang.Throwable -> L93
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.Future> r7 = r5.e     // Catch: java.lang.Throwable -> L93
            java.lang.Object r7 = r7.putIfAbsent(r6, r3)     // Catch: java.lang.Throwable -> L93
            java.util.concurrent.Future r7 = (java.util.concurrent.Future) r7     // Catch: java.lang.Throwable -> L93
            if (r7 == 0) goto L31
            goto L32
        L31:
            r7 = r3
        L32:
            java.lang.String r3 = "TaskManager"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L93
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L93
            java.lang.StringBuilder r0 = r4.append(r7)     // Catch: java.lang.Throwable -> L93
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L93
            com.huawei.hms.framework.common.Logger.v(r3, r0)     // Catch: java.lang.Throwable -> L93
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L93
            int r0 = com.huawei.hms.network.embedded.d2.a()     // Catch: java.lang.Exception -> L54
            long r2 = (long) r0     // Catch: java.lang.Exception -> L54
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L54
            java.lang.Object r7 = r7.get(r2, r0)     // Catch: java.lang.Exception -> L54
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Exception -> L54
            r1 = r7
            goto L5c
        L54:
            r7 = move-exception
            java.lang.String r0 = "TaskManager"
            java.lang.String r2 = "query failed CANCEL_TIMEOUT"
            com.huawei.hms.framework.common.Logger.w(r0, r2, r7)
        L5c:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.Future> r7 = r5.e
            r7.remove(r6)
            if (r1 == 0) goto L6a
            boolean r7 = r1.isEmpty()
            if (r7 != 0) goto L6a
            return r1
        L6a:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "dns failed from local, domain is :"
            r7.<init>(r0)
            java.lang.StringBuilder r7 = r7.append(r6)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "TaskManager"
            com.huawei.hms.framework.common.Logger.w(r0, r7)
            java.net.UnknownHostException r7 = new java.net.UnknownHostException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "dns failed from local, domain is :"
            r0.<init>(r1)
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L93:
            r6 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L93
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.w2.a(java.lang.String, com.huawei.hms.network.embedded.m2):java.util.List");
    }

    public void a(Runnable runnable) {
        String str;
        try {
            this.a.execute(runnable);
        } catch (RejectedExecutionException unused) {
            str = "the runnable task cannot be accepted for execution";
            Logger.v(f, str);
        } catch (Throwable unused2) {
            str = "the runnable task cannot be accepted for throwable";
            Logger.v(f, str);
        }
    }

    public r2 b(String str) {
        Future futurePutIfAbsent;
        r2 r2Var;
        synchronized (this.c) {
            Future futureSubmit = this.d.get(str);
            if (futureSubmit != null || (futurePutIfAbsent = this.d.putIfAbsent(str, (futureSubmit = this.b.submit(new n2(str, this.b))))) == null) {
                futurePutIfAbsent = futureSubmit;
            }
        }
        try {
            r2Var = (r2) futurePutIfAbsent.get(d2.a(), TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            Logger.w(f, "query failed DNS_TIMEOUT", e);
            r2Var = null;
        }
        this.d.remove(str);
        return r2Var;
    }
}

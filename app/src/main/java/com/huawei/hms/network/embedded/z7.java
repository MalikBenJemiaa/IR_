package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.network.embedded.h8;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class z7 extends a8 {
    public static final String h = "HttpDetectQuery";
    public static final String i = "DETECT_APP_ID";
    public String f;
    public String e = "";
    public Callable<h7> g = new a();

    public class a implements Callable<h7> {
        public a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public h7 call() {
            return i8.a(ContextHolder.getAppContext(), z7.this.f + h8.e.a, z7.this.e);
        }
    }

    public z7(ExecutorService executorService) {
        this.b = executorService;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b9 A[PHI: r4
  0x00b9: PHI (r4v7 java.util.concurrent.Future) = (r4v4 java.util.concurrent.Future), (r4v5 java.util.concurrent.Future), (r4v8 java.util.concurrent.Future) binds: [B:21:0x00ac, B:23:0x00b7, B:15:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.huawei.hms.network.embedded.a8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.huawei.hms.network.embedded.b8 b(com.huawei.hms.network.embedded.n7 r9) {
        /*
            r8 = this;
            java.lang.String r0 = "the http detect is coming!"
            java.lang.String r1 = "HttpDetectQuery"
            com.huawei.hms.framework.common.Logger.v(r1, r0)
            r0 = 1
            r9.b(r0)
            android.content.Context r2 = com.huawei.hms.framework.common.ContextHolder.getAppContext()
            java.lang.String r3 = "DETECT_APP_ID"
            java.lang.String r4 = ""
            java.lang.String r2 = com.huawei.hms.framework.common.PackageManagerCompat.getMetaDataFromApp(r2, r3, r4)
            r8.e = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "the obtain appId is:"
            r2.<init>(r3)
            java.lang.String r3 = r8.e
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.huawei.hms.framework.common.Logger.v(r1, r2)
            java.lang.String r2 = r8.e
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            r3 = 0
            if (r2 == 0) goto L44
            r0 = 10030001(0x990bb1, float:1.4055025E-38)
            r9.a(r0)
            com.huawei.hms.network.embedded.b8 r9 = r8.a
            r9.a(r3)
        L41:
            com.huawei.hms.network.embedded.b8 r9 = r8.a
            return r9
        L44:
            android.content.Context r2 = com.huawei.hms.framework.common.ContextHolder.getResourceContext()
            java.lang.String r2 = com.huawei.hms.network.embedded.i8.a(r2)
            r8.f = r2
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L5b
            r0 = 10030002(0x990bb2, float:1.4055026E-38)
            r9.a(r0)
            goto L41
        L5b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "the detectDomainName is :"
            r2.<init>(r4)
            java.lang.String r4 = r8.f
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            com.huawei.hms.framework.common.Logger.v(r1, r2)
            r2 = 10030000(0x990bb0, float:1.4055024E-38)
            r4 = 0
            java.util.concurrent.ExecutorService r5 = r8.b     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
            java.util.concurrent.Callable<com.huawei.hms.network.embedded.h7> r6 = r8.g     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
            java.util.concurrent.Future r4 = r5.submit(r6)     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
            r6 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r5 = r4.get(r6, r5)     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
            com.huawei.hms.network.embedded.h7 r5 = (com.huawei.hms.network.embedded.h7) r5     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
            int r6 = r5.a()     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
            r7 = 404(0x194, float:5.66E-43)
            if (r6 != r7) goto L92
            com.huawei.hms.network.embedded.b8 r6 = r8.a     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
            r6.a(r3)     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
        L92:
            int r3 = r5.a()     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
            java.lang.String r5 = r8.f     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
            r9.a(r3, r5)     // Catch: java.lang.Throwable -> L9e java.util.concurrent.RejectedExecutionException -> La0 java.lang.Throwable -> Lad
            if (r4 == 0) goto Lbc
            goto Lb9
        L9e:
            r9 = move-exception
            goto Lbf
        La0:
            java.lang.String r3 = "executorService submit is RejectedExecutionException"
            com.huawei.hms.framework.common.Logger.w(r1, r3)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = r8.f     // Catch: java.lang.Throwable -> L9e
            r9.a(r2, r1)     // Catch: java.lang.Throwable -> L9e
            if (r4 == 0) goto Lbc
            goto Lb9
        Lad:
            java.lang.String r3 = "the connect is overTime"
            com.huawei.hms.framework.common.Logger.w(r1, r3)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = r8.f     // Catch: java.lang.Throwable -> L9e
            r9.a(r2, r1)     // Catch: java.lang.Throwable -> L9e
            if (r4 == 0) goto Lbc
        Lb9:
            r4.cancel(r0)
        Lbc:
            com.huawei.hms.network.embedded.b8 r9 = r8.a
            return r9
        Lbf:
            if (r4 == 0) goto Lc4
            r4.cancel(r0)
        Lc4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.z7.b(com.huawei.hms.network.embedded.n7):com.huawei.hms.network.embedded.b8");
    }
}

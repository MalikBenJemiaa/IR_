package com.huawei.hms.network.embedded;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class y5 extends z5 {
    public static final long g;
    public static final long h;

    @Nullable
    public static y5 i;
    public boolean d;

    @Nullable
    public y5 e;
    public long f;

    public static final class a extends Thread {
        public static final String a = "Watchdog";

        public a() {
            super(a);
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        
            r1.timedOut();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<com.huawei.hms.network.embedded.y5> r0 = com.huawei.hms.network.embedded.y5.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L1c
                com.huawei.hms.network.embedded.y5 r1 = com.huawei.hms.network.embedded.y5.a()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                com.huawei.hms.network.embedded.y5 r2 = com.huawei.hms.network.embedded.y5.i     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                com.huawei.hms.network.embedded.y5.i = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.timedOut()     // Catch: java.lang.InterruptedException -> L1c
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L1c
            L1c:
                r0 = move-exception
                java.lang.String r0 = r0.getMessage()
                java.lang.String r1 = "Watchdog"
                com.huawei.hms.framework.common.Logger.i(r1, r0)
                goto L0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.y5.a.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        g = millis;
        h = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    private long a(long j) {
        return this.f - j;
    }

    @Nullable
    public static y5 a() throws InterruptedException {
        y5 y5Var = i.e;
        long jNanoTime = System.nanoTime();
        if (y5Var == null) {
            y5.class.wait(g);
            if (i.e != null || System.nanoTime() - jNanoTime < h) {
                return null;
            }
            return i;
        }
        long jA = y5Var.a(jNanoTime);
        if (jA > 0) {
            long j = jA / 1000000;
            y5.class.wait(j, (int) (jA - (1000000 * j)));
            return null;
        }
        i.e = y5Var.e;
        y5Var.e = null;
        return y5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005a A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0016, B:10:0x0022, B:11:0x002b, B:16:0x003a, B:17:0x0040, B:19:0x0044, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:15:0x0034, B:28:0x0061, B:29:0x0066), top: B:33:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void a(com.huawei.hms.network.embedded.y5 r5, long r6, boolean r8) {
        /*
            java.lang.Class<com.huawei.hms.network.embedded.y5> r0 = com.huawei.hms.network.embedded.y5.class
            monitor-enter(r0)
            com.huawei.hms.network.embedded.y5 r1 = com.huawei.hms.network.embedded.y5.i     // Catch: java.lang.Throwable -> L67
            if (r1 != 0) goto L16
            com.huawei.hms.network.embedded.y5 r1 = new com.huawei.hms.network.embedded.y5     // Catch: java.lang.Throwable -> L67
            r1.<init>()     // Catch: java.lang.Throwable -> L67
            com.huawei.hms.network.embedded.y5.i = r1     // Catch: java.lang.Throwable -> L67
            com.huawei.hms.network.embedded.y5$a r1 = new com.huawei.hms.network.embedded.y5$a     // Catch: java.lang.Throwable -> L67
            r1.<init>()     // Catch: java.lang.Throwable -> L67
            r1.start()     // Catch: java.lang.Throwable -> L67
        L16:
            long r1 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L67
            r3 = 0
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L2f
            if (r8 == 0) goto L2f
            long r3 = r5.deadlineNanoTime()     // Catch: java.lang.Throwable -> L67
            long r3 = r3 - r1
            long r6 = java.lang.Math.min(r6, r3)     // Catch: java.lang.Throwable -> L67
        L2b:
            long r6 = r6 + r1
            r5.f = r6     // Catch: java.lang.Throwable -> L67
            goto L3a
        L2f:
            if (r3 == 0) goto L32
            goto L2b
        L32:
            if (r8 == 0) goto L61
            long r6 = r5.deadlineNanoTime()     // Catch: java.lang.Throwable -> L67
            r5.f = r6     // Catch: java.lang.Throwable -> L67
        L3a:
            long r6 = r5.a(r1)     // Catch: java.lang.Throwable -> L67
            com.huawei.hms.network.embedded.y5 r8 = com.huawei.hms.network.embedded.y5.i     // Catch: java.lang.Throwable -> L67
        L40:
            com.huawei.hms.network.embedded.y5 r3 = r8.e     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L50
            long r3 = r3.a(r1)     // Catch: java.lang.Throwable -> L67
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 >= 0) goto L4d
            goto L50
        L4d:
            com.huawei.hms.network.embedded.y5 r8 = r8.e     // Catch: java.lang.Throwable -> L67
            goto L40
        L50:
            com.huawei.hms.network.embedded.y5 r6 = r8.e     // Catch: java.lang.Throwable -> L67
            r5.e = r6     // Catch: java.lang.Throwable -> L67
            r8.e = r5     // Catch: java.lang.Throwable -> L67
            com.huawei.hms.network.embedded.y5 r5 = com.huawei.hms.network.embedded.y5.i     // Catch: java.lang.Throwable -> L67
            if (r8 != r5) goto L5f
            java.lang.Class<com.huawei.hms.network.embedded.y5> r5 = com.huawei.hms.network.embedded.y5.class
            r5.notifyAll()     // Catch: java.lang.Throwable -> L67
        L5f:
            monitor-exit(r0)
            return
        L61:
            java.lang.AssertionError r5 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L67
            r5.<init>()     // Catch: java.lang.Throwable -> L67
            throw r5     // Catch: java.lang.Throwable -> L67
        L67:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L67
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.y5.a(com.huawei.hms.network.embedded.y5, long, boolean):void");
    }

    public static synchronized boolean a(y5 y5Var) {
        y5 y5Var2 = i;
        while (y5Var2 != null) {
            y5 y5Var3 = y5Var2.e;
            if (y5Var3 == y5Var) {
                y5Var2.e = y5Var.e;
                y5Var.e = null;
                return false;
            }
            y5Var2 = y5Var3;
        }
        return true;
    }

    public final void enter() {
        if (this.d) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            this.d = true;
            a(this, jTimeoutNanos, zHasDeadline);
        }
    }

    public final boolean exit() {
        if (!this.d) {
            return false;
        }
        this.d = false;
        return a(this);
    }

    public void timedOut() {
    }
}

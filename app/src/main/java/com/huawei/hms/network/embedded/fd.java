package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class fd extends ge {
    public static final int h = 65536;
    public static final long i;
    public static final long j;

    @Nullable
    public static fd k;
    public boolean e;

    @Nullable
    public fd f;
    public long g;

    public class a implements ee {
        public final /* synthetic */ ee a;

        public a(ee eeVar) {
            this.a = eeVar;
        }

        @Override // com.huawei.hms.network.embedded.ee
        public void b(hd hdVar, long j) throws IOException {
            ie.a(hdVar.b, 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                be beVar = hdVar.a;
                while (true) {
                    if (j2 >= 65536) {
                        break;
                    }
                    j2 += (long) (beVar.c - beVar.b);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    }
                    beVar = beVar.f;
                }
                fd.this.g();
                try {
                    try {
                        this.a.b(hdVar, j2);
                        j -= j2;
                        fd.this.a(true);
                    } catch (IOException e) {
                        throw fd.this.a(e);
                    }
                } catch (Throwable th) {
                    fd.this.a(false);
                    throw th;
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            fd.this.g();
            try {
                try {
                    this.a.close();
                    fd.this.a(true);
                } catch (IOException e) {
                    throw fd.this.a(e);
                }
            } catch (Throwable th) {
                fd.this.a(false);
                throw th;
            }
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Flushable
        public void flush() throws IOException {
            fd.this.g();
            try {
                try {
                    this.a.flush();
                    fd.this.a(true);
                } catch (IOException e) {
                    throw fd.this.a(e);
                }
            } catch (Throwable th) {
                fd.this.a(false);
                throw th;
            }
        }

        @Override // com.huawei.hms.network.embedded.ee
        public ge timeout() {
            return fd.this;
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.a + ")";
        }
    }

    public class b implements fe {
        public final /* synthetic */ fe a;

        public b(fe feVar) {
            this.a = feVar;
        }

        @Override // com.huawei.hms.network.embedded.fe
        public long c(hd hdVar, long j) throws IOException {
            fd.this.g();
            try {
                try {
                    long jC = this.a.c(hdVar, j);
                    fd.this.a(true);
                    return jC;
                } catch (IOException e) {
                    throw fd.this.a(e);
                }
            } catch (Throwable th) {
                fd.this.a(false);
                throw th;
            }
        }

        @Override // com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            fd.this.g();
            try {
                try {
                    this.a.close();
                    fd.this.a(true);
                } catch (IOException e) {
                    throw fd.this.a(e);
                }
            } catch (Throwable th) {
                fd.this.a(false);
                throw th;
            }
        }

        @Override // com.huawei.hms.network.embedded.fe
        public ge timeout() {
            return fd.this;
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.a + ")";
        }
    }

    public static final class c extends Thread {
        public c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        
            r1.i();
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
                java.lang.Class<com.huawei.hms.network.embedded.fd> r0 = com.huawei.hms.network.embedded.fd.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                com.huawei.hms.network.embedded.fd r1 = com.huawei.hms.network.embedded.fd.j()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                com.huawei.hms.network.embedded.fd r2 = com.huawei.hms.network.embedded.fd.k     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                com.huawei.hms.network.embedded.fd.k = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.i()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.fd.c.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        i = millis;
        j = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005a A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0016, B:10:0x0022, B:11:0x002b, B:16:0x003a, B:17:0x0040, B:19:0x0044, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:15:0x0034, B:28:0x0061, B:29:0x0066), top: B:33:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void a(com.huawei.hms.network.embedded.fd r5, long r6, boolean r8) {
        /*
            java.lang.Class<com.huawei.hms.network.embedded.fd> r0 = com.huawei.hms.network.embedded.fd.class
            monitor-enter(r0)
            com.huawei.hms.network.embedded.fd r1 = com.huawei.hms.network.embedded.fd.k     // Catch: java.lang.Throwable -> L67
            if (r1 != 0) goto L16
            com.huawei.hms.network.embedded.fd r1 = new com.huawei.hms.network.embedded.fd     // Catch: java.lang.Throwable -> L67
            r1.<init>()     // Catch: java.lang.Throwable -> L67
            com.huawei.hms.network.embedded.fd.k = r1     // Catch: java.lang.Throwable -> L67
            com.huawei.hms.network.embedded.fd$c r1 = new com.huawei.hms.network.embedded.fd$c     // Catch: java.lang.Throwable -> L67
            r1.<init>()     // Catch: java.lang.Throwable -> L67
            r1.start()     // Catch: java.lang.Throwable -> L67
        L16:
            long r1 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L67
            r3 = 0
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L2f
            if (r8 == 0) goto L2f
            long r3 = r5.c()     // Catch: java.lang.Throwable -> L67
            long r3 = r3 - r1
            long r6 = java.lang.Math.min(r6, r3)     // Catch: java.lang.Throwable -> L67
        L2b:
            long r6 = r6 + r1
            r5.g = r6     // Catch: java.lang.Throwable -> L67
            goto L3a
        L2f:
            if (r3 == 0) goto L32
            goto L2b
        L32:
            if (r8 == 0) goto L61
            long r6 = r5.c()     // Catch: java.lang.Throwable -> L67
            r5.g = r6     // Catch: java.lang.Throwable -> L67
        L3a:
            long r6 = r5.b(r1)     // Catch: java.lang.Throwable -> L67
            com.huawei.hms.network.embedded.fd r8 = com.huawei.hms.network.embedded.fd.k     // Catch: java.lang.Throwable -> L67
        L40:
            com.huawei.hms.network.embedded.fd r3 = r8.f     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L50
            long r3 = r3.b(r1)     // Catch: java.lang.Throwable -> L67
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 >= 0) goto L4d
            goto L50
        L4d:
            com.huawei.hms.network.embedded.fd r8 = r8.f     // Catch: java.lang.Throwable -> L67
            goto L40
        L50:
            com.huawei.hms.network.embedded.fd r6 = r8.f     // Catch: java.lang.Throwable -> L67
            r5.f = r6     // Catch: java.lang.Throwable -> L67
            r8.f = r5     // Catch: java.lang.Throwable -> L67
            com.huawei.hms.network.embedded.fd r5 = com.huawei.hms.network.embedded.fd.k     // Catch: java.lang.Throwable -> L67
            if (r8 != r5) goto L5f
            java.lang.Class<com.huawei.hms.network.embedded.fd> r5 = com.huawei.hms.network.embedded.fd.class
            r5.notify()     // Catch: java.lang.Throwable -> L67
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
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.fd.a(com.huawei.hms.network.embedded.fd, long, boolean):void");
    }

    public static synchronized boolean a(fd fdVar) {
        fd fdVar2 = k;
        while (fdVar2 != null) {
            fd fdVar3 = fdVar2.f;
            if (fdVar3 == fdVar) {
                fdVar2.f = fdVar.f;
                fdVar.f = null;
                return false;
            }
            fdVar2 = fdVar3;
        }
        return true;
    }

    private long b(long j2) {
        return this.g - j2;
    }

    @Nullable
    public static fd j() throws InterruptedException {
        fd fdVar = k.f;
        long jNanoTime = System.nanoTime();
        if (fdVar == null) {
            fd.class.wait(i);
            if (k.f != null || System.nanoTime() - jNanoTime < j) {
                return null;
            }
            return k;
        }
        long jB = fdVar.b(jNanoTime);
        if (jB > 0) {
            long j2 = jB / 1000000;
            fd.class.wait(j2, (int) (jB - (1000000 * j2)));
            return null;
        }
        k.f = fdVar.f;
        fdVar.f = null;
        return fdVar;
    }

    public final ee a(ee eeVar) {
        return new a(eeVar);
    }

    public final fe a(fe feVar) {
        return new b(feVar);
    }

    public final IOException a(IOException iOException) throws IOException {
        return !h() ? iOException : b(iOException);
    }

    public final void a(boolean z) throws IOException {
        if (h() && z) {
            throw b((IOException) null);
        }
    }

    public IOException b(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final void g() {
        if (this.e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jF = f();
        boolean zD = d();
        if (jF != 0 || zD) {
            this.e = true;
            a(this, jF, zD);
        }
    }

    public final boolean h() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        return a(this);
    }

    public void i() {
    }
}

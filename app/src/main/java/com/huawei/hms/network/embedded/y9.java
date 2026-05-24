package com.huawei.hms.network.embedded;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class y9 implements z8 {
    public final w9 a;
    public jb b;
    public final z9 c;
    public final boolean d;
    public boolean e;

    public final class a extends ja {
        public static final /* synthetic */ boolean f = true;
        public final a9 b;
        public boolean c;
        public volatile AtomicInteger d;

        public a(a9 a9Var) {
            super("OkHttp %s", y9.this.c());
            this.c = false;
            this.d = new AtomicInteger(0);
            this.b = a9Var;
        }

        public void a(a aVar) {
            this.d = aVar.d;
        }

        public void a(ExecutorService executorService) {
            if (!f && Thread.holdsLock(y9.this.a.j())) {
                throw new AssertionError();
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    y9.this.b.noMoreExchanges(interruptedIOException);
                    this.b.onFailure(y9.this, interruptedIOException);
                    y9.this.a.j().b(this);
                }
            } catch (Throwable th) {
                y9.this.a.j().b(this);
                throw th;
            }
        }

        @Override // com.huawei.hms.network.embedded.ja
        public void b() {
            y9.this.b.timeoutEnter();
            boolean z = false;
            try {
                try {
                } catch (IOException e) {
                    e = e;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    this.b.onResponse(y9.this, this.c ? y9.this.a() : y9.this.b());
                    y9.this.a.j().b(this);
                } catch (IOException e2) {
                    e = e2;
                    z = true;
                    if (z) {
                        sc.f().a(4, "Callback failure for " + y9.this.d(), e);
                    } else {
                        this.b.onFailure(y9.this, e);
                    }
                    y9.this.a.j().b(this);
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                    y9.this.cancel();
                    if (!z) {
                        IOException iOException = new IOException("canceled due to " + th);
                        iOException.addSuppressed(th);
                        this.b.onFailure(y9.this, iOException);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                y9.this.a.j().b(this);
                throw th3;
            }
        }

        public AtomicInteger c() {
            return this.d;
        }

        public w9 d() {
            return y9.this.a;
        }

        public boolean e() {
            return this.c;
        }

        public y9 f() {
            return y9.this;
        }

        public String g() {
            return y9.this.c.k().h();
        }

        public z9 h() {
            return y9.this.c;
        }

        public void i() {
            this.c = true;
        }
    }

    public y9(w9 w9Var, z9 z9Var, boolean z) {
        this.a = w9Var;
        this.c = z9Var;
        this.d = z;
    }

    public static y9 a(w9 w9Var, z9 z9Var, boolean z) {
        y9 y9Var = new y9(w9Var, z9Var, z);
        y9Var.b = new jb(w9Var, y9Var);
        return y9Var;
    }

    public ba a() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new tb(this.a));
        arrayList.add(new db(this.a));
        return new qb(arrayList, this.b, null, 0, this.c, this, this.a.e(), this.a.z(), this.a.D()).a(this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.huawei.hms.network.embedded.ba b() throws java.lang.Throwable {
        /*
            r10 = this;
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.huawei.hms.network.embedded.w9 r0 = r10.a
            java.util.List r0 = r0.q()
            r1.addAll(r0)
            com.huawei.hms.network.embedded.tb r0 = new com.huawei.hms.network.embedded.tb
            com.huawei.hms.network.embedded.w9 r2 = r10.a
            r0.<init>(r2)
            r1.add(r0)
            com.huawei.hms.network.embedded.kb r0 = new com.huawei.hms.network.embedded.kb
            com.huawei.hms.network.embedded.w9 r2 = r10.a
            com.huawei.hms.network.embedded.i9 r2 = r2.i()
            r0.<init>(r2)
            r1.add(r0)
            com.huawei.hms.network.embedded.oa r0 = new com.huawei.hms.network.embedded.oa
            com.huawei.hms.network.embedded.w9 r2 = r10.a
            com.huawei.hms.network.embedded.ta r2 = r2.r()
            r0.<init>(r2)
            r1.add(r0)
            com.huawei.hms.network.embedded.za r0 = new com.huawei.hms.network.embedded.za
            com.huawei.hms.network.embedded.w9 r2 = r10.a
            r0.<init>(r2)
            r1.add(r0)
            boolean r0 = r10.d
            if (r0 != 0) goto L4b
            com.huawei.hms.network.embedded.w9 r0 = r10.a
            java.util.List r0 = r0.s()
            r1.addAll(r0)
        L4b:
            com.huawei.hms.network.embedded.lb r0 = new com.huawei.hms.network.embedded.lb
            boolean r2 = r10.d
            r0.<init>(r2)
            r1.add(r0)
            com.huawei.hms.network.embedded.qb r0 = new com.huawei.hms.network.embedded.qb
            com.huawei.hms.network.embedded.jb r2 = r10.b
            com.huawei.hms.network.embedded.z9 r5 = r10.c
            com.huawei.hms.network.embedded.w9 r3 = r10.a
            int r7 = r3.e()
            com.huawei.hms.network.embedded.w9 r3 = r10.a
            int r8 = r3.z()
            com.huawei.hms.network.embedded.w9 r3 = r10.a
            int r9 = r3.D()
            r3 = 0
            r4 = 0
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r1 = 0
            com.huawei.hms.network.embedded.z9 r2 = r6.c     // Catch: java.lang.Throwable -> L93 java.io.IOException -> L96
            com.huawei.hms.network.embedded.ba r0 = r0.a(r2)     // Catch: java.lang.Throwable -> L93 java.io.IOException -> L96
            com.huawei.hms.network.embedded.jb r2 = r6.b     // Catch: java.lang.Throwable -> L93 java.io.IOException -> L96
            boolean r2 = r2.isCanceled()     // Catch: java.lang.Throwable -> L93 java.io.IOException -> L96
            if (r2 != 0) goto L88
            com.huawei.hms.network.embedded.jb r2 = r6.b
            r2.noMoreExchanges(r1)
            return r0
        L88:
            com.huawei.hms.network.embedded.la.a(r0)     // Catch: java.lang.Throwable -> L93 java.io.IOException -> L96
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L93 java.io.IOException -> L96
            java.lang.String r2 = "Canceled"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L93 java.io.IOException -> L96
            throw r0     // Catch: java.lang.Throwable -> L93 java.io.IOException -> L96
        L93:
            r0 = move-exception
            r2 = 0
            goto La0
        L96:
            r0 = move-exception
            com.huawei.hms.network.embedded.jb r2 = r6.b     // Catch: java.lang.Throwable -> L9e
            java.io.IOException r0 = r2.noMoreExchanges(r0)     // Catch: java.lang.Throwable -> L9e
            throw r0     // Catch: java.lang.Throwable -> L9e
        L9e:
            r0 = move-exception
            r2 = 1
        La0:
            if (r2 != 0) goto La7
            com.huawei.hms.network.embedded.jb r2 = r6.b
            r2.noMoreExchanges(r1)
        La7:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.y9.b():com.huawei.hms.network.embedded.ba");
    }

    public String c() {
        return this.c.k().r();
    }

    @Override // com.huawei.hms.network.embedded.z8
    public void cancel() {
        this.b.cancel();
    }

    @Override // com.huawei.hms.network.embedded.z8
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public y9 m862clone() {
        return a(this.a, this.c, this.d);
    }

    public String d() {
        return (isCanceled() ? "canceled " : "") + (this.d ? "web socket" : NotificationCompat.CATEGORY_CALL) + " to " + c();
    }

    @Override // com.huawei.hms.network.embedded.z8
    public void enqueue(a9 a9Var) {
        synchronized (this) {
            if (this.e) {
                throw new IllegalStateException("Already Executed");
            }
            this.e = true;
        }
        this.b.callStart();
        this.a.j().a(new a(a9Var));
    }

    @Override // com.huawei.hms.network.embedded.z8
    public ba execute() throws IOException {
        synchronized (this) {
            if (this.e) {
                throw new IllegalStateException("Already Executed");
            }
            this.e = true;
        }
        this.b.timeoutEnter();
        this.b.callStart();
        try {
            this.a.j().a(this);
            return b();
        } finally {
            this.a.j().b(this);
        }
    }

    @Override // com.huawei.hms.network.embedded.z8
    public boolean isCanceled() {
        return this.b.isCanceled();
    }

    @Override // com.huawei.hms.network.embedded.z8
    public synchronized boolean isExecuted() {
        return this.e;
    }

    @Override // com.huawei.hms.network.embedded.z8
    public z9 request() {
        return this.c;
    }

    @Override // com.huawei.hms.network.embedded.z8
    public ge timeout() {
        return this.b.timeout();
    }
}

package com.huawei.hms.network.embedded;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ec {
    public static final /* synthetic */ boolean m = true;
    public long a = 0;
    public long b;
    public final int c;
    public final bc d;
    public final Deque<p9> e;
    public boolean f;
    public final b g;
    public final a h;
    public final c i;
    public final c j;

    @Nullable
    public xb k;

    @Nullable
    public IOException l;

    public final class a implements ee {
        public static final long f = 16384;
        public static final /* synthetic */ boolean g = true;
        public final hd a = new hd();
        public p9 b;
        public boolean c;
        public boolean d;

        public a() {
        }

        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void a(boolean r13) throws java.io.IOException {
            /*
                r12 = this;
                com.huawei.hms.network.embedded.ec r1 = com.huawei.hms.network.embedded.ec.this
                monitor-enter(r1)
                com.huawei.hms.network.embedded.ec r0 = com.huawei.hms.network.embedded.ec.this     // Catch: java.lang.Throwable -> L8b
                com.huawei.hms.network.embedded.ec$c r0 = r0.j     // Catch: java.lang.Throwable -> L8b
                r0.g()     // Catch: java.lang.Throwable -> L8b
            La:
                com.huawei.hms.network.embedded.ec r0 = com.huawei.hms.network.embedded.ec.this     // Catch: java.lang.Throwable -> L81
                long r2 = r0.b     // Catch: java.lang.Throwable -> L81
                r4 = 0
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 > 0) goto L28
                boolean r0 = r12.d     // Catch: java.lang.Throwable -> L81
                if (r0 != 0) goto L28
                boolean r0 = r12.c     // Catch: java.lang.Throwable -> L81
                if (r0 != 0) goto L28
                com.huawei.hms.network.embedded.ec r0 = com.huawei.hms.network.embedded.ec.this     // Catch: java.lang.Throwable -> L81
                com.huawei.hms.network.embedded.xb r0 = r0.k     // Catch: java.lang.Throwable -> L81
                if (r0 != 0) goto L28
                com.huawei.hms.network.embedded.ec r0 = com.huawei.hms.network.embedded.ec.this     // Catch: java.lang.Throwable -> L81
                r0.m()     // Catch: java.lang.Throwable -> L81
                goto La
            L28:
                com.huawei.hms.network.embedded.ec r0 = com.huawei.hms.network.embedded.ec.this     // Catch: java.lang.Throwable -> L8b
                com.huawei.hms.network.embedded.ec$c r0 = r0.j     // Catch: java.lang.Throwable -> L8b
                r0.k()     // Catch: java.lang.Throwable -> L8b
                com.huawei.hms.network.embedded.ec r0 = com.huawei.hms.network.embedded.ec.this     // Catch: java.lang.Throwable -> L8b
                r0.b()     // Catch: java.lang.Throwable -> L8b
                com.huawei.hms.network.embedded.ec r0 = com.huawei.hms.network.embedded.ec.this     // Catch: java.lang.Throwable -> L8b
                long r2 = r0.b     // Catch: java.lang.Throwable -> L8b
                com.huawei.hms.network.embedded.hd r0 = r12.a     // Catch: java.lang.Throwable -> L8b
                long r4 = r0.B()     // Catch: java.lang.Throwable -> L8b
                long r10 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L8b
                com.huawei.hms.network.embedded.ec r0 = com.huawei.hms.network.embedded.ec.this     // Catch: java.lang.Throwable -> L8b
                long r2 = r0.b     // Catch: java.lang.Throwable -> L8b
                long r2 = r2 - r10
                r0.b = r2     // Catch: java.lang.Throwable -> L8b
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L8b
                com.huawei.hms.network.embedded.ec r0 = com.huawei.hms.network.embedded.ec.this
                com.huawei.hms.network.embedded.ec$c r0 = r0.j
                r0.g()
                if (r13 == 0) goto L62
                com.huawei.hms.network.embedded.hd r13 = r12.a     // Catch: java.lang.Throwable -> L5f
                long r0 = r13.B()     // Catch: java.lang.Throwable -> L5f
                int r13 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r13 != 0) goto L62
                r13 = 1
                goto L63
            L5f:
                r0 = move-exception
                r13 = r0
                goto L79
            L62:
                r13 = 0
            L63:
                r8 = r13
                com.huawei.hms.network.embedded.ec r13 = com.huawei.hms.network.embedded.ec.this     // Catch: java.lang.Throwable -> L5f
                com.huawei.hms.network.embedded.bc r6 = r13.d     // Catch: java.lang.Throwable -> L5f
                com.huawei.hms.network.embedded.ec r13 = com.huawei.hms.network.embedded.ec.this     // Catch: java.lang.Throwable -> L5f
                int r7 = r13.c     // Catch: java.lang.Throwable -> L5f
                com.huawei.hms.network.embedded.hd r9 = r12.a     // Catch: java.lang.Throwable -> L5f
                r6.a(r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5f
                com.huawei.hms.network.embedded.ec r13 = com.huawei.hms.network.embedded.ec.this
                com.huawei.hms.network.embedded.ec$c r13 = r13.j
                r13.k()
                return
            L79:
                com.huawei.hms.network.embedded.ec r0 = com.huawei.hms.network.embedded.ec.this
                com.huawei.hms.network.embedded.ec$c r0 = r0.j
                r0.k()
                throw r13
            L81:
                r0 = move-exception
                r13 = r0
                com.huawei.hms.network.embedded.ec r0 = com.huawei.hms.network.embedded.ec.this     // Catch: java.lang.Throwable -> L8b
                com.huawei.hms.network.embedded.ec$c r0 = r0.j     // Catch: java.lang.Throwable -> L8b
                r0.k()     // Catch: java.lang.Throwable -> L8b
                throw r13     // Catch: java.lang.Throwable -> L8b
            L8b:
                r0 = move-exception
                r13 = r0
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L8b
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.ec.a.a(boolean):void");
        }

        @Override // com.huawei.hms.network.embedded.ee
        public void b(hd hdVar, long j) throws IOException {
            if (!g && Thread.holdsLock(ec.this)) {
                throw new AssertionError();
            }
            this.a.b(hdVar, j);
            while (this.a.B() >= 16384) {
                a(false);
            }
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!g && Thread.holdsLock(ec.this)) {
                throw new AssertionError();
            }
            synchronized (ec.this) {
                if (this.c) {
                    return;
                }
                if (!ec.this.h.d) {
                    boolean z = this.a.B() > 0;
                    if (this.b != null) {
                        while (this.a.B() > 0) {
                            a(false);
                        }
                        ec ecVar = ec.this;
                        ecVar.d.a(ecVar.c, true, la.a(this.b));
                    } else if (z) {
                        while (this.a.B() > 0) {
                            a(true);
                        }
                    } else {
                        ec ecVar2 = ec.this;
                        ecVar2.d.a(ecVar2.c, true, (hd) null, 0L);
                    }
                }
                synchronized (ec.this) {
                    this.c = true;
                }
                ec.this.d.flush();
                ec.this.a();
            }
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Flushable
        public void flush() throws IOException {
            if (!g && Thread.holdsLock(ec.this)) {
                throw new AssertionError();
            }
            synchronized (ec.this) {
                ec.this.b();
            }
            while (this.a.B() > 0) {
                a(false);
                ec.this.d.flush();
            }
        }

        @Override // com.huawei.hms.network.embedded.ee
        public ge timeout() {
            return ec.this.j;
        }
    }

    public final class b implements fe {
        public static final /* synthetic */ boolean h = true;
        public final hd a = new hd();
        public final hd b = new hd();
        public final long c;
        public p9 d;
        public boolean e;
        public boolean f;

        public b(long j) {
            this.c = j;
        }

        private void b(long j) {
            if (!h && Thread.holdsLock(ec.this)) {
                throw new AssertionError();
            }
            ec.this.d.k(j);
        }

        public void a(jd jdVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            long jB;
            if (!h && Thread.holdsLock(ec.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (ec.this) {
                    z = this.f;
                    z2 = true;
                    z3 = this.b.B() + j > this.c;
                }
                if (z3) {
                    jdVar.skip(j);
                    ec.this.a(xb.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    jdVar.skip(j);
                    return;
                }
                long jC = jdVar.c(this.a, j);
                if (jC == -1) {
                    throw new EOFException();
                }
                j -= jC;
                synchronized (ec.this) {
                    if (this.e) {
                        jB = this.a.B();
                        this.a.s();
                    } else {
                        if (this.b.B() != 0) {
                            z2 = false;
                        }
                        this.b.a((fe) this.a);
                        if (z2) {
                            ec.this.notifyAll();
                        }
                        jB = 0;
                    }
                }
                if (jB > 0) {
                    b(jB);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
        @Override // com.huawei.hms.network.embedded.fe
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long c(com.huawei.hms.network.embedded.hd r12, long r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.ec.b.c(com.huawei.hms.network.embedded.hd, long):long");
        }

        @Override // com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            long jB;
            synchronized (ec.this) {
                this.e = true;
                jB = this.b.B();
                this.b.s();
                ec.this.notifyAll();
            }
            if (jB > 0) {
                b(jB);
            }
            ec.this.a();
        }

        @Override // com.huawei.hms.network.embedded.fe
        public ge timeout() {
            return ec.this.i;
        }
    }

    public class c extends fd {
        public c() {
        }

        @Override // com.huawei.hms.network.embedded.fd
        public IOException b(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // com.huawei.hms.network.embedded.fd
        public void i() {
            ec.this.a(xb.CANCEL);
            ec.this.d.v();
        }

        public void k() throws IOException {
            if (h()) {
                throw b((IOException) null);
            }
        }
    }

    public ec(int i, bc bcVar, boolean z, boolean z2, @Nullable p9 p9Var) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.e = arrayDeque;
        this.i = new c();
        this.j = new c();
        if (bcVar == null) {
            throw new NullPointerException("connection == null");
        }
        this.c = i;
        this.d = bcVar;
        this.b = bcVar.u.c();
        b bVar = new b(bcVar.t.c());
        this.g = bVar;
        a aVar = new a();
        this.h = aVar;
        bVar.f = z2;
        aVar.d = z;
        if (p9Var != null) {
            arrayDeque.add(p9Var);
        }
        if (h() && p9Var != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!h() && p9Var == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    private boolean b(xb xbVar, @Nullable IOException iOException) {
        if (!m && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.k == null && (!this.g.f || !this.h.d)) {
                this.k = xbVar;
                this.l = iOException;
                notifyAll();
                this.d.f(this.c);
                return true;
            }
            return false;
        }
    }

    public void a() throws IOException {
        boolean z;
        boolean zI;
        if (!m && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = !this.g.f && this.g.e && (this.h.d || this.h.c);
            zI = i();
        }
        if (z) {
            a(xb.CANCEL, (IOException) null);
        } else {
            if (zI) {
                return;
            }
            this.d.f(this.c);
        }
    }

    public void a(long j) {
        this.b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public void a(jd jdVar, int i) throws IOException {
        if (!m && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.g.a(jdVar, i);
    }

    public void a(p9 p9Var) {
        synchronized (this) {
            if (this.h.d) {
                throw new IllegalStateException("already finished");
            }
            if (p9Var.d() == 0) {
                throw new IllegalArgumentException("trailers.size() == 0");
            }
            this.h.b = p9Var;
        }
    }

    public void a(p9 p9Var, boolean z) {
        boolean zI;
        if (!m && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.f && z) {
                this.g.d = p9Var;
            } else {
                this.f = true;
                this.e.add(p9Var);
            }
            if (z) {
                this.g.f = true;
            }
            zI = i();
            notifyAll();
        }
        if (zI) {
            return;
        }
        this.d.f(this.c);
    }

    public void a(xb xbVar) {
        if (b(xbVar, null)) {
            this.d.c(this.c, xbVar);
        }
    }

    public void a(xb xbVar, @Nullable IOException iOException) throws IOException {
        if (b(xbVar, iOException)) {
            this.d.b(this.c, xbVar);
        }
    }

    public void a(List<yb> list, boolean z, boolean z2) throws IOException {
        if (!m && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (list == null) {
            throw new NullPointerException("headers == null");
        }
        synchronized (this) {
            this.f = true;
            if (z) {
                this.h.d = true;
            }
        }
        if (!z2) {
            synchronized (this.d) {
                z2 = this.d.s == 0;
            }
        }
        this.d.a(this.c, z, list);
        if (z2) {
            this.d.flush();
        }
    }

    public void b() throws IOException {
        a aVar = this.h;
        if (aVar.c) {
            throw new IOException("stream closed");
        }
        if (aVar.d) {
            throw new IOException("stream finished");
        }
        xb xbVar = this.k;
        if (xbVar != null) {
            IOException iOException = this.l;
            if (iOException == null) {
                throw new jc(xbVar);
            }
        }
    }

    public synchronized void b(xb xbVar) {
        if (this.k == null) {
            this.k = xbVar;
            notifyAll();
        }
    }

    public bc c() {
        return this.d;
    }

    public synchronized xb d() {
        return this.k;
    }

    public int e() {
        return this.c;
    }

    public ee f() {
        synchronized (this) {
            if (!this.f && !h()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.h;
    }

    public fe g() {
        return this.g;
    }

    public boolean h() {
        return this.d.a == ((this.c & 1) == 1);
    }

    public synchronized boolean i() {
        if (this.k != null) {
            return false;
        }
        b bVar = this.g;
        if (bVar.f || bVar.e) {
            a aVar = this.h;
            if (aVar.d || aVar.c) {
                if (this.f) {
                    return false;
                }
            }
        }
        return true;
    }

    public ge j() {
        return this.i;
    }

    public synchronized p9 k() throws IOException {
        this.i.g();
        while (this.e.isEmpty() && this.k == null) {
            try {
                m();
            } catch (Throwable th) {
                this.i.k();
                throw th;
            }
        }
        this.i.k();
        if (this.e.isEmpty()) {
            IOException iOException = this.l;
            if (iOException != null) {
                throw iOException;
            }
            throw new jc(this.k);
        }
        return this.e.removeFirst();
    }

    public synchronized p9 l() throws IOException {
        xb xbVar = this.k;
        if (xbVar != null) {
            IOException iOException = this.l;
            if (iOException != null) {
                throw iOException;
            }
            throw new jc(xbVar);
        }
        b bVar = this.g;
        if (!bVar.f || !bVar.a.f() || !this.g.b.f()) {
            throw new IllegalStateException("too early; can't read the trailers yet");
        }
        return this.g.d != null ? this.g.d : la.c;
    }

    public void m() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public ge n() {
        return this.j;
    }
}

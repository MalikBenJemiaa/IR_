package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.ib;
import com.huawei.hms.network.embedded.t9;
import java.io.IOException;
import java.net.Socket;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cb {
    public static final /* synthetic */ boolean m = true;
    public final jb a;
    public final v8 b;
    public final fb c;
    public final z8 d;
    public final m9 e;
    public ib.a f;
    public ib.a g;
    public final ib h;
    public eb i;
    public boolean j;
    public da k;
    public int l;

    public cb(jb jbVar, fb fbVar, v8 v8Var, z8 z8Var, m9 m9Var) {
        this.a = jbVar;
        this.c = fbVar;
        this.b = v8Var;
        this.d = z8Var;
        this.e = m9Var;
        this.h = new ib(v8Var, fbVar.routeDatabase, z8Var, m9Var).a(jbVar.getRequest());
        this.l = 0;
    }

    public cb(jb jbVar, fb fbVar, v8 v8Var, z8 z8Var, m9 m9Var, int i) {
        this(jbVar, fbVar, v8Var, z8Var, m9Var);
        this.l = i;
    }

    private eb a(int i, int i2, int i3, int i4, int i5, boolean z) throws Throwable {
        Socket socketC;
        Socket socketReleaseConnectionNoEvents;
        eb ebVar;
        eb ebVar2;
        boolean z2;
        da daVarG;
        boolean z3;
        List<da> listD;
        int i6;
        eb ebVar3;
        ib.a aVar;
        ib.a aVarF;
        synchronized (this.c) {
            if (this.a.isCanceled()) {
                throw new IOException("Canceled");
            }
            this.j = false;
            eb ebVar4 = this.a.i;
            socketC = null;
            socketReleaseConnectionNoEvents = (this.a.i == null || !this.a.i.k) ? null : this.a.releaseConnectionNoEvents();
            if (this.a.i != null) {
                ebVar2 = this.a.i;
                ebVar = null;
            } else {
                ebVar = ebVar4;
                ebVar2 = null;
            }
            if (ebVar2 != null) {
                z2 = false;
                daVarG = null;
            } else if (this.c.a(this.b, this.a, null, false)) {
                ebVar2 = this.a.i;
                daVarG = null;
                z2 = true;
            } else {
                daVarG = this.k;
                if (daVarG != null) {
                    this.k = null;
                    ib.a aVar2 = this.g;
                    if (aVar2 != null) {
                        this.f = aVar2;
                    }
                } else {
                    if (f()) {
                        daVarG = this.a.i.b();
                    }
                    z2 = false;
                    daVarG = null;
                }
                z2 = false;
            }
        }
        la.a(socketReleaseConnectionNoEvents);
        if (ebVar != null) {
            this.e.connectionReleased(this.d, ebVar);
        }
        if (z2) {
            this.e.connectionAcquired(this.d, ebVar2);
        }
        if (ebVar2 != null && (aVarF = this.a.i.f()) != null) {
            this.g = aVarF;
            return ebVar2;
        }
        if (daVarG != null || ((aVar = this.f) != null && aVar.f())) {
            z3 = false;
        } else {
            this.f = this.h.b();
            z3 = true;
        }
        synchronized (this.c) {
            if (this.a.isCanceled()) {
                throw new IOException("Canceled");
            }
            if (z3) {
                listD = this.f.d();
                if (this.c.a(this.b, this.a, listD, false)) {
                    ebVar2 = this.a.i;
                    z2 = true;
                }
            } else {
                listD = null;
            }
            if (z2) {
                i6 = i5;
            } else {
                if (daVarG == null) {
                    daVarG = this.f.g();
                }
                ebVar2 = new eb(this.c, daVarG);
                ebVar2.a(this.f);
                if (this.f.a()) {
                    i6 = i5;
                    ebVar2.a(this.f.b(), this.l, i6);
                } else {
                    i6 = i5;
                }
                this.i = ebVar2;
            }
            ebVar3 = ebVar2;
        }
        if (!z2) {
            ebVar3.a(i, i2, i3, i4, i6, z, this.d, this.e);
            this.f.a(ebVar3.b());
            synchronized (this.c) {
                this.i = null;
                if (this.c.a(this.b, this.a, listD, true)) {
                    ebVar3.k = true;
                    socketC = ebVar3.c();
                    ebVar3 = this.a.i;
                    this.k = daVarG;
                } else {
                    this.c.c(ebVar3);
                    this.a.acquireConnectionNoEvents(ebVar3);
                }
            }
            la.a(socketC);
        }
        this.e.connectionAcquired(this.d, ebVar3);
        return ebVar3;
    }

    private eb a(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) throws Throwable {
        while (true) {
            eb ebVarA = a(i, i2, i3, i4, i5, z);
            boolean z3 = z;
            int i6 = i5;
            int i7 = i4;
            int i8 = i3;
            int i9 = i2;
            int i10 = i;
            synchronized (this.c) {
                if (ebVarA.m == 0 && !ebVarA.g()) {
                    return ebVarA;
                }
                if (ebVarA.a(z2)) {
                    return ebVarA;
                }
                ebVarA.h();
                i = i10;
                i2 = i9;
                i3 = i8;
                i4 = i7;
                i5 = i6;
                z = z3;
            }
        }
    }

    private boolean f() {
        eb ebVar = this.a.i;
        return ebVar != null && ebVar.l == 0 && la.a(ebVar.b().a().l(), this.b.l());
    }

    public eb a() {
        if (m || Thread.holdsLock(this.c)) {
            return this.i;
        }
        throw new AssertionError();
    }

    public mb a(w9 w9Var, t9.a aVar, boolean z) {
        try {
            eb ebVarA = a(aVar.d(), aVar.c(), aVar.b(), w9Var.u(), w9Var.o(), w9Var.A(), z);
            if (ebVarA.g() && ebVarA.m == 0) {
                s9 s9VarK = this.a.getRequest().k();
                w9Var.a(s9VarK.h(), s9VarK.n(), s9VarK.s());
            }
            return ebVarA.a(w9Var, aVar);
        } catch (hb e) {
            e();
            throw e;
        } catch (IOException e2) {
            e();
            throw new hb(e2);
        }
    }

    public void a(w9 w9Var, z9 z9Var) throws IOException {
        eb ebVar;
        ib.a aVar;
        int iE = w9Var.e();
        int iZ = w9Var.z();
        int iD = w9Var.D();
        int iU = w9Var.u();
        int iO = w9Var.o();
        boolean zA = w9Var.A();
        if (!z9Var.f()) {
            throw new IllegalArgumentException("a normal Request without http2ConnectionIndex");
        }
        if (Integer.parseInt(z9Var.a("Http2ConnectionIndex")) > this.c.a(this.b)) {
            if (this.k == null && ((aVar = this.f) == null || !aVar.f())) {
                this.f = this.h.b();
            }
            synchronized (this.c) {
                da daVarG = this.f.g();
                this.k = daVarG;
                ebVar = new eb(this.c, daVarG);
                if (this.f.a()) {
                    ebVar.a(this.f.b(), this.l, iO);
                    ebVar.a(this.f);
                }
            }
            ebVar.a(iE, iZ, iD, iU, iO, zA, this.d, this.e);
            this.f.a(ebVar.b());
            ebVar.x = System.nanoTime();
            synchronized (this.c) {
                this.c.c(ebVar);
            }
        }
    }

    public ib.a b() {
        return this.f;
    }

    public boolean c() {
        boolean z;
        synchronized (this.c) {
            z = true;
            if (this.k == null) {
                if (f()) {
                    this.k = this.a.i.b();
                } else {
                    ib.a aVar = this.f;
                    if ((aVar == null || !aVar.f()) && !this.h.a()) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    public boolean d() {
        boolean z;
        synchronized (this.c) {
            z = this.j;
        }
        return z;
    }

    public void e() {
        if (!m && Thread.holdsLock(this.c)) {
            throw new AssertionError();
        }
        synchronized (this.c) {
            this.j = true;
        }
    }
}

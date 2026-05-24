package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.t9;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class qb implements t9.a {
    public final List<t9> a;
    public final jb b;

    @Nullable
    public final bb c;
    public final int d;
    public final z9 e;
    public final z8 f;
    public final int g;
    public final int h;
    public final int i;
    public int j;

    public qb(List<t9> list, jb jbVar, @Nullable bb bbVar, int i, z9 z9Var, z8 z8Var, int i2, int i3, int i4) {
        this.a = list;
        this.b = jbVar;
        this.c = bbVar;
        this.d = i;
        this.e = z9Var;
        this.f = z8Var;
        this.g = i2;
        this.h = i3;
        this.i = i4;
    }

    @Override // com.huawei.hms.network.embedded.t9.a
    public ba a(z9 z9Var) throws IOException {
        return a(z9Var, this.b, this.c);
    }

    public ba a(z9 z9Var, jb jbVar, @Nullable bb bbVar) throws IOException {
        if (this.d >= this.a.size()) {
            throw new AssertionError();
        }
        this.j++;
        bb bbVar2 = this.c;
        if (bbVar2 != null && !bbVar2.b().a(z9Var.k())) {
            throw new IllegalStateException("network interceptor " + this.a.get(this.d - 1) + " must retain the same host and port");
        }
        if (this.c != null && this.j > 1) {
            throw new IllegalStateException("network interceptor " + this.a.get(this.d - 1) + " must call proceed() exactly once");
        }
        qb qbVar = new qb(this.a, jbVar, bbVar, this.d + 1, z9Var, this.f, this.g, this.h, this.i);
        t9 t9Var = this.a.get(this.d);
        ba baVarIntercept = t9Var.intercept(qbVar);
        if (bbVar != null && this.d + 1 < this.a.size() && qbVar.j != 1) {
            throw new IllegalStateException("network interceptor " + t9Var + " must call proceed() exactly once");
        }
        if (baVarIntercept == null) {
            throw new NullPointerException("interceptor " + t9Var + " returned null");
        }
        if (baVarIntercept.s() != null || z9Var.f()) {
            return baVarIntercept;
        }
        throw new IllegalStateException("interceptor " + t9Var + " returned a response with no body");
    }

    @Override // com.huawei.hms.network.embedded.t9.a
    @Nullable
    public e9 a() {
        bb bbVar = this.c;
        if (bbVar != null) {
            return bbVar.b();
        }
        return null;
    }

    @Override // com.huawei.hms.network.embedded.t9.a
    public t9.a a(int i, TimeUnit timeUnit) {
        return new qb(this.a, this.b, this.c, this.d, this.e, this.f, this.g, la.a("timeout", i, timeUnit), this.i);
    }

    @Override // com.huawei.hms.network.embedded.t9.a
    public int b() {
        return this.i;
    }

    @Override // com.huawei.hms.network.embedded.t9.a
    public t9.a b(int i, TimeUnit timeUnit) {
        return new qb(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, la.a("timeout", i, timeUnit));
    }

    @Override // com.huawei.hms.network.embedded.t9.a
    public int c() {
        return this.h;
    }

    @Override // com.huawei.hms.network.embedded.t9.a
    public t9.a c(int i, TimeUnit timeUnit) {
        return new qb(this.a, this.b, this.c, this.d, this.e, this.f, la.a("timeout", i, timeUnit), this.h, this.i);
    }

    @Override // com.huawei.hms.network.embedded.t9.a
    public z8 call() {
        return this.f;
    }

    @Override // com.huawei.hms.network.embedded.t9.a
    public int d() {
        return this.g;
    }

    public bb e() {
        bb bbVar = this.c;
        if (bbVar != null) {
            return bbVar;
        }
        throw new IllegalStateException();
    }

    public jb f() {
        return this.b;
    }

    @Override // com.huawei.hms.network.embedded.t9.a
    public z9 request() {
        return this.e;
    }
}

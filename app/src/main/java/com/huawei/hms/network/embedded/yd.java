package com.huawei.hms.network.embedded;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class yd extends ge {
    public ge e;
    public boolean f;
    public long g;
    public long h;

    public void a(ge geVar) {
        long jC;
        this.e = geVar;
        boolean zD = geVar.d();
        this.f = zD;
        this.g = zD ? geVar.c() : -1L;
        long jF = geVar.f();
        this.h = jF;
        geVar.b(ge.a(jF, f()), TimeUnit.NANOSECONDS);
        if (this.f && d()) {
            jC = Math.min(c(), this.g);
        } else if (!d()) {
            return;
        } else {
            jC = c();
        }
        geVar.a(jC);
    }

    public void g() {
        this.e.b(this.h, TimeUnit.NANOSECONDS);
        if (this.f) {
            this.e.a(this.g);
        } else {
            this.e.a();
        }
    }
}

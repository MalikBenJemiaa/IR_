package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: ParticleScale.java */
/* JADX INFO: loaded from: classes4.dex */
public class i5 implements q3 {
    private final float a;
    private final float b;

    public i5(float f, float f2) {
        this.b = f;
        this.a = f2;
    }

    @Override // com.huawei.hms.scankit.p.q3
    public void a(e5 e5Var) {
        float fA = this.a;
        float f = this.b;
        if (fA != f) {
            fA = u5.a(fA - f) + this.b;
        }
        e5Var.b(fA);
        e5Var.a(fA);
    }
}

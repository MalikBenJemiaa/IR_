package com.huawei.hms.scankit.p;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: OpacityAnimator.java */
/* JADX INFO: loaded from: classes4.dex */
public class r4 implements p3 {
    private final int a;
    private final int b;
    private final long c;
    private final long d;
    private final float e;
    private final Interpolator f;

    public r4(int i, int i2, long j, long j2, Interpolator interpolator) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = j2 - j;
        this.f = interpolator;
    }

    private int a(e5 e5Var) {
        int i = this.b;
        return i == -1 ? e5Var.e() : i;
    }

    private int b(e5 e5Var) {
        int i = this.a;
        return i == -1 ? e5Var.a() : i;
    }

    private int c(e5 e5Var) {
        return a(e5Var) - b(e5Var);
    }

    @Override // com.huawei.hms.scankit.p.p3
    public void a(e5 e5Var, long j) {
        if (j < this.c || j > this.d || Float.compare(this.e, 0.0f) == 0) {
            return;
        }
        e5Var.a((int) (b(e5Var) + (c(e5Var) * this.f.getInterpolation((j - this.c) / this.e))));
    }
}

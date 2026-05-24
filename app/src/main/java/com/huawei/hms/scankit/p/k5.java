package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: Patch.java */
/* JADX INFO: loaded from: classes4.dex */
public class k5 implements Comparable<k5> {
    public z1 a;
    public int b;

    public k5(z1 z1Var, int i) {
        this.a = z1Var;
        this.b = i;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(k5 k5Var) {
        return Float.compare((-k5Var.a.g()) + k5Var.a.h(), (-this.a.g()) + this.a.h());
    }
}

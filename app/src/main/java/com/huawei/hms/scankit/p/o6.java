package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: Token.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class o6 {
    static final o6 b = new h6(null, 0, 0);
    private final o6 a;

    o6(o6 o6Var) {
        this.a = o6Var;
    }

    final o6 a() {
        return this.a;
    }

    abstract void a(r rVar, byte[] bArr);

    final o6 b(int i, int i2) {
        return new q(this, i, i2);
    }

    final o6 a(int i, int i2) {
        return new h6(this, i, i2);
    }
}

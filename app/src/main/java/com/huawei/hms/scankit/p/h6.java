package com.huawei.hms.scankit.p;

import kotlin.text.Typography;

/* JADX INFO: compiled from: SimpleToken.java */
/* JADX INFO: loaded from: classes4.dex */
final class h6 extends o6 {
    private final short c;
    private final short d;

    h6(o6 o6Var, int i, int i2) {
        super(o6Var);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // com.huawei.hms.scankit.p.o6
    void a(r rVar, byte[] bArr) {
        rVar.a(this.c, this.d);
    }

    public String toString() {
        short s = this.c;
        int i = 1 << this.d;
        return "<" + Integer.toBinaryString((s & (i - 1)) | i | (1 << this.d)).substring(1) + Typography.greater;
    }
}

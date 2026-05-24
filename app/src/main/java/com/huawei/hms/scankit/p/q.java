package com.huawei.hms.scankit.p;

import kotlin.text.Typography;

/* JADX INFO: compiled from: BinaryShiftToken.java */
/* JADX INFO: loaded from: classes4.dex */
final class q extends o6 {
    private final short c;
    private final short d;

    q(o6 o6Var, int i, int i2) {
        super(o6Var);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // com.huawei.hms.scankit.p.o6
    public void a(r rVar, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.d;
            if (i >= s) {
                return;
            }
            if (i == 0 || (i == 31 && s <= 62)) {
                rVar.a(31, 5);
                short s2 = this.d;
                if (s2 > 62) {
                    rVar.a(s2 - 31, 16);
                } else if (i == 0) {
                    rVar.a(Math.min((int) s2, 31), 5);
                } else {
                    rVar.a(s2 - 31, 5);
                }
            }
            rVar.a(bArr[this.c + i], 8);
            i++;
        }
    }

    public String toString() {
        return "<" + ((int) this.c) + "::" + ((this.c + this.d) - 1) + Typography.greater;
    }
}

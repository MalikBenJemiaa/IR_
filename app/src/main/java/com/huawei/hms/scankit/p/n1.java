package com.huawei.hms.scankit.p;

import java.util.Map;

/* JADX INFO: compiled from: Decoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n1 {
    private f7 b = null;
    private final w5 a = new w5(z2.m);

    public p1 a(s sVar, Map<g1, ?> map) throws a {
        u uVar = new u(sVar);
        f7 f7VarA = uVar.a();
        this.b = f7VarA;
        a1[] a1VarArrA = a1.a(uVar.b(), f7VarA);
        int iB = 0;
        for (a1 a1Var : a1VarArrA) {
            iB += a1Var.b();
        }
        byte[] bArr = new byte[iB];
        int length = a1VarArrA.length;
        for (int i = 0; i < length; i++) {
            a1 a1Var2 = a1VarArrA[i];
            byte[] bArrA = a1Var2.a();
            int iB2 = a1Var2.b();
            a(bArrA, iB2);
            for (int i2 = 0; i2 < iB2; i2++) {
                bArr[(i2 * length) + i] = bArrA[i2];
            }
        }
        return j1.a(bArr, map);
    }

    private void a(byte[] bArr, int i) throws a {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (a unused) {
            throw a.a();
        }
    }

    public f7 a() {
        return this.b;
    }
}

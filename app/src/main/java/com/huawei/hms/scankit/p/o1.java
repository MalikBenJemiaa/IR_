package com.huawei.hms.scankit.p;

import java.util.Map;

/* JADX INFO: compiled from: Decoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o1 {
    private final w5 a = new w5(z2.l);

    public p1 a(s sVar, Map<g1, ?> map) throws a {
        t tVar = new t(sVar);
        try {
            return a(tVar, map);
        } catch (a e) {
            try {
                tVar.e();
                tVar.a(true);
                tVar.d();
                tVar.c();
                tVar.a();
                p1 p1VarA = a(tVar, map);
                p1VarA.a(new q5(true));
                return p1VarA;
            } catch (a unused) {
                throw e;
            }
        }
    }

    private p1 a(t tVar, Map<g1, ?> map) throws a {
        g7 g7VarD = tVar.d();
        s2 s2VarB = tVar.c().b();
        z0[] z0VarArrA = z0.a(tVar.b(), g7VarD, s2VarB);
        int iB = 0;
        for (z0 z0Var : z0VarArrA) {
            iB += z0Var.b();
        }
        byte[] bArr = new byte[iB];
        int i = 0;
        for (z0 z0Var2 : z0VarArrA) {
            byte[] bArrA = z0Var2.a();
            int iB2 = z0Var2.b();
            a(bArrA, iB2);
            int i2 = 0;
            while (i2 < iB2) {
                bArr[i] = bArrA[i2];
                i2++;
                i++;
            }
        }
        return l1.a(bArr, g7VarD, s2VarB, map);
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
}

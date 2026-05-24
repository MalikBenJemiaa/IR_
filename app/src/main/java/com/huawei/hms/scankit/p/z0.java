package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.p.g7;

/* JADX INFO: compiled from: DataBlock.java */
/* JADX INFO: loaded from: classes4.dex */
final class z0 {
    private final int a;
    private final byte[] b;

    private z0(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    static z0[] a(byte[] bArr, g7 g7Var, s2 s2Var) {
        if (bArr.length != g7Var.e()) {
            throw new IllegalArgumentException();
        }
        g7.b bVarA = g7Var.a(s2Var);
        g7.a[] aVarArrA = bVarA.a();
        int iA = 0;
        for (g7.a aVar : aVarArrA) {
            iA += aVar.a();
        }
        z0[] z0VarArr = new z0[iA];
        int i = 0;
        for (g7.a aVar2 : aVarArrA) {
            int i2 = 0;
            while (i2 < aVar2.a()) {
                int iB = aVar2.b();
                z0VarArr[i] = new z0(iB, new byte[bVarA.b() + iB]);
                i2++;
                i++;
            }
        }
        int length = z0VarArr[0].b.length;
        int i3 = iA - 1;
        while (i3 >= 0 && z0VarArr[i3].b.length != length) {
            i3--;
        }
        return a(z0VarArr, bArr, length, bVarA, i, i3 + 1);
    }

    int b() {
        return this.a;
    }

    private static z0[] a(z0[] z0VarArr, byte[] bArr, int i, g7.b bVar, int i2, int i3) {
        int iB = i - bVar.b();
        int i4 = 0;
        for (int i5 = 0; i5 < iB; i5++) {
            int i6 = 0;
            while (i6 < i2) {
                z0VarArr[i6].b[i5] = bArr[i4];
                i6++;
                i4++;
            }
        }
        int i7 = i3;
        while (i7 < i2) {
            z0VarArr[i7].b[iB] = bArr[i4];
            i7++;
            i4++;
        }
        int length = z0VarArr[0].b.length;
        while (iB < length) {
            int i8 = 0;
            while (i8 < i2) {
                int i9 = i8 < i3 ? iB : iB + 1;
                if (i8 >= 0 && i8 < z0VarArr.length && c7.a(z0VarArr[i8].b, i9) && c7.a(bArr, i4)) {
                    z0VarArr[i8].b[i9] = bArr[i4];
                    i8++;
                    i4++;
                } else {
                    throw new ArrayIndexOutOfBoundsException();
                }
            }
            iB++;
        }
        return z0VarArr;
    }

    byte[] a() {
        return this.b;
    }
}

package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: compiled from: DataMatrixWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e1 implements k7 {
    @Override // com.huawei.hms.scankit.p.k7
    public s a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<l2, ?> map) {
        c2 c2Var;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + barcodeFormat);
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i + 'x' + i2);
        }
        l6 l6Var = l6.FORCE_SQUARE;
        if (map != null) {
            l6 l6Var2 = (l6) map.get(l2.DATA_MATRIX_SHAPE);
            if (l6Var2 != null) {
                l6Var = l6Var2;
            }
            c2 c2Var2 = (c2) map.get(l2.MIN_SIZE);
            if (c2Var2 == null) {
                c2Var2 = null;
            }
            c2 c2Var3 = (c2) map.get(l2.MAX_SIZE);
            c2Var = c2Var3 != null ? c2Var3 : null;
            l2 l2Var = l2.MARGIN;
            i = map.containsKey(l2Var) ? Integer.parseInt(map.get(l2Var).toString()) : 4;
            c2Var = c2Var;
            c2Var = c2Var2;
        } else {
            c2Var = null;
        }
        String strA = n3.a(str, l6Var, c2Var, c2Var);
        k6 k6VarA = k6.a(strA.length(), l6Var, c2Var, c2Var, true);
        r1 r1Var = new r1(q2.a(strA, k6VarA), k6VarA.f(), k6VarA.e());
        r1Var.a();
        return a(r1Var, k6VarA, i, i2, i);
    }

    private static s a(r1 r1Var, k6 k6Var, int i, int i2, int i3) {
        int iF = k6Var.f();
        int iE = k6Var.e();
        a0 a0Var = new a0(k6Var.h(), k6Var.g());
        int i4 = 0;
        for (int i5 = 0; i5 < iE; i5++) {
            if (i5 % k6Var.e == 0) {
                int i6 = 0;
                for (int i7 = 0; i7 < k6Var.h(); i7++) {
                    a0Var.a(i6, i4, i7 % 2 == 0);
                    i6++;
                }
                i4++;
            }
            int i8 = 0;
            for (int i9 = 0; i9 < iF; i9++) {
                if (i9 % k6Var.d == 0) {
                    a0Var.a(i8, i4, true);
                    i8++;
                }
                a0Var.a(i8, i4, r1Var.a(i9, i5));
                int i10 = i8 + 1;
                int i11 = k6Var.d;
                if (i9 % i11 == i11 - 1) {
                    a0Var.a(i10, i4, i5 % 2 == 0);
                    i8 += 2;
                } else {
                    i8 = i10;
                }
            }
            int i12 = i4 + 1;
            int i13 = k6Var.e;
            if (i5 % i13 == i13 - 1) {
                int i14 = 0;
                for (int i15 = 0; i15 < k6Var.h(); i15++) {
                    a0Var.a(i14, i12, true);
                    i14++;
                }
                i4 += 2;
            } else {
                i4 = i12;
            }
        }
        return a(a0Var, i, i2, i3);
    }

    private static s a(a0 a0Var, int i, int i2, int i3) {
        s sVar;
        int iC = a0Var.c();
        int iB = a0Var.b();
        int i4 = i3 * 2;
        int i5 = iC + i4;
        int i6 = i4 + iB;
        int iMax = Math.max(i, i5);
        int iMax2 = Math.max(i2, i6);
        int iMin = Math.min(iMax / i5, iMax2 / i6);
        int i7 = (iMax - (iC * iMin)) / 2;
        int i8 = (iMax2 - (iB * iMin)) / 2;
        if (i2 >= iB && i >= iC) {
            sVar = new s(i, i2);
        } else {
            sVar = new s(iC, iB);
            i7 = 0;
            i8 = 0;
        }
        sVar.a();
        int i9 = 0;
        while (i9 < iB) {
            int i10 = 0;
            int i11 = i7;
            while (i10 < iC) {
                if (a0Var.a(i10, i9) == 1) {
                    sVar.a(i11, i8, iMin, iMin);
                }
                i10++;
                i11 += iMin;
            }
            i9++;
            i8 += iMin;
        }
        return sVar;
    }
}

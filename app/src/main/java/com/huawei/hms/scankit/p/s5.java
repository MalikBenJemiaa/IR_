package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: compiled from: QRCodeWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class s5 implements k7 {
    @Override // com.huawei.hms.scankit.p.k7
    public s a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<l2, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + barcodeFormat);
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
        }
        s2 s2VarValueOf = s2.L;
        Boolean bool = Boolean.FALSE;
        if (map != null) {
            l2 l2Var = l2.ERROR_CORRECTION;
            if (map.containsKey(l2Var)) {
                s2VarValueOf = s2.valueOf(map.get(l2Var).toString());
            }
            l2 l2Var2 = l2.MARGIN;
            i = map.containsKey(l2Var2) ? Integer.parseInt(map.get(l2Var2).toString()) : 4;
            l2 l2Var3 = l2.LOGO;
            if (map.containsKey(l2Var3)) {
                bool = (Boolean) map.get(l2Var3);
            }
        }
        return a(n2.a(str, s2VarValueOf, map), i, i2, i, bool.booleanValue());
    }

    private static s a(p5 p5Var, int i, int i2, int i3, boolean z) {
        int iMax;
        int iMax2;
        int iMin;
        a0 a0VarA = p5Var.a();
        if (a0VarA != null) {
            int iC = a0VarA.c();
            int iB = a0VarA.b();
            if (z) {
                iMax = Math.max(i, iC);
                iMax2 = Math.max(i2, iB);
                int i4 = i3 * 2;
                iMin = Math.min((iMax - i4) / iC, (iMax2 - i4) / iB);
            } else {
                int i5 = i3 * 2;
                int i6 = iC + i5;
                int i7 = i5 + iB;
                iMax = Math.max(i, i6);
                iMax2 = Math.max(i2, i7);
                iMin = Math.min(iMax / i6, iMax2 / i7);
            }
            int i8 = (iMax - (iC * iMin)) / 2;
            int i9 = (iMax2 - (iB * iMin)) / 2;
            s sVar = new s(iMax, iMax2);
            int i10 = 0;
            while (i10 < iB) {
                int i11 = 0;
                int i12 = i8;
                while (i11 < iC) {
                    if (a0VarA.a(i11, i10) == 1) {
                        sVar.a(i12, i9, iMin, iMin);
                    }
                    i11++;
                    i12 += iMin;
                }
                i10++;
                i9 += iMin;
            }
            return sVar;
        }
        throw new IllegalStateException();
    }
}

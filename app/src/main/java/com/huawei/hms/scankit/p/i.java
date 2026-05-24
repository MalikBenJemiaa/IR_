package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: compiled from: AztecWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements k7 {
    @Override // com.huawei.hms.scankit.p.k7
    public s a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<l2, ?> map) {
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i3 = 4;
        if (map != null) {
            l2 l2Var = l2.CHARACTER_SET;
            if (map.containsKey(l2Var)) {
                charsetForName = Charset.forName(map.get(l2Var).toString());
            }
            l2 l2Var2 = l2.ERROR_CORRECTION;
            i = map.containsKey(l2Var2) ? Integer.parseInt(map.get(l2Var2).toString()) : 33;
            l2 l2Var3 = l2.AZTEC_LAYERS;
            i = map.containsKey(l2Var3) ? Integer.parseInt(map.get(l2Var3).toString()) : 0;
            l2 l2Var4 = l2.MARGIN;
            if (map.containsKey(l2Var4)) {
                i3 = Integer.parseInt(map.get(l2Var4).toString());
            }
        }
        return a(str, barcodeFormat, i, i2, charsetForName, i, i, i3);
    }

    private static s a(String str, BarcodeFormat barcodeFormat, int i, int i2, Charset charset, int i3, int i4, int i5) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return a(o2.a(str.getBytes(charset), i3, i4), i, i2, i5);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got " + barcodeFormat);
    }

    private static s a(f fVar, int i, int i2, int i3) {
        s sVarA = fVar.a();
        if (sVarA != null) {
            int iE = sVarA.e();
            int iC = sVarA.c();
            int i4 = i3 * 2;
            int i5 = iE + i4;
            int i6 = i4 + iC;
            int iMax = Math.max(i, i5);
            int iMax2 = Math.max(i2, i6);
            int iMin = Math.min(iMax / i5, iMax2 / i6);
            int i7 = (iMax - (iE * iMin)) / 2;
            int i8 = (iMax2 - (iC * iMin)) / 2;
            s sVar = new s(iMax, iMax2);
            int i9 = 0;
            while (i9 < iC) {
                int i10 = 0;
                int i11 = i7;
                while (i10 < iE) {
                    if (sVarA.b(i10, i9)) {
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
        throw new IllegalStateException();
    }
}

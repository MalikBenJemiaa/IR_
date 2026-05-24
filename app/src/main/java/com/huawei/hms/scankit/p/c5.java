package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: compiled from: PDF417Writer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c5 implements k7 {
    @Override // com.huawei.hms.scankit.p.k7
    public s a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<l2, ?> map) throws WriterException {
        if (barcodeFormat != BarcodeFormat.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got " + barcodeFormat);
        }
        t4 t4Var = new t4();
        if (map != null) {
            l2 l2Var = l2.PDF417_COMPACT;
            if (map.containsKey(l2Var)) {
                t4Var.a(Boolean.valueOf(map.get(l2Var).toString()).booleanValue());
            }
            l2 l2Var2 = l2.PDF417_COMPACTION;
            if (map.containsKey(l2Var2)) {
                t4Var.a(w0.valueOf(map.get(l2Var2).toString()));
            }
            l2 l2Var3 = l2.PDF417_DIMENSIONS;
            if (map.containsKey(l2Var3)) {
                d2 d2Var = (d2) map.get(l2Var3);
                t4Var.b(d2Var.a(), d2Var.c(), d2Var.b(), d2Var.d());
            }
            l2 l2Var4 = l2.MARGIN;
            i = map.containsKey(l2Var4) ? Integer.parseInt(map.get(l2Var4).toString()) : 30;
            l2 l2Var5 = l2.ERROR_CORRECTION;
            i = map.containsKey(l2Var5) ? Integer.parseInt(map.get(l2Var5).toString()) : 2;
            l2 l2Var6 = l2.CHARACTER_SET;
            if (map.containsKey(l2Var6)) {
                t4Var.a(Charset.forName(map.get(l2Var6).toString()));
            }
        }
        return a(t4Var, str, i, i, i2, i);
    }

    private static s a(t4 t4Var, String str, int i, int i2, int i3, int i4) throws WriterException {
        t4Var.a(str, i);
        byte[][] bArrA = t4Var.a().a(1, 4);
        int length = i2 / bArrA[0].length;
        int length2 = i3 / bArrA.length;
        if (length >= length2) {
            length = length2;
        }
        if (length > 1) {
            return a(t4Var.a().a(length, length * 4), i4);
        }
        return a(bArrA, i4);
    }

    private static s a(byte[][] bArr, int i) {
        int i2 = i * 2;
        s sVar = new s(bArr[0].length + i2, bArr.length + i2);
        sVar.a();
        int iC = (sVar.c() - i) - 1;
        int i3 = 0;
        while (i3 < bArr.length) {
            byte[] bArr2 = bArr[i3];
            for (int i4 = 0; i4 < bArr[0].length; i4++) {
                if (bArr2[i4] == 1) {
                    sVar.c(i4 + i, iC);
                }
            }
            i3++;
            iC--;
        }
        return sVar;
    }
}

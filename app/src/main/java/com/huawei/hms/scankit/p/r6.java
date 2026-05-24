package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: compiled from: UPCAReader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class r6 extends w6 {
    private final w6 h = new f2();

    @Override // com.huawei.hms.scankit.p.w6
    public boolean a(int i, int i2, r rVar) {
        return rVar.a(i2, (i2 - i) + i2, false, false);
    }

    @Override // com.huawei.hms.scankit.p.w6
    public z5 a(int i, r rVar, int[] iArr, Map<g1, ?> map) throws a {
        return a(this.h.a(i, rVar, iArr, map));
    }

    @Override // com.huawei.hms.scankit.p.w6, com.huawei.hms.scankit.p.p4
    public z5 a(int i, r rVar, Map<g1, ?> map) throws a {
        return a(this.h.a(i, rVar, map));
    }

    @Override // com.huawei.hms.scankit.p.p4, com.huawei.hms.scankit.p.v5
    public z5 a(p pVar, Map<g1, ?> map) throws a {
        return a(this.h.a(pVar, map));
    }

    @Override // com.huawei.hms.scankit.p.w6
    BarcodeFormat a() {
        return BarcodeFormat.UPC_A;
    }

    @Override // com.huawei.hms.scankit.p.w6
    protected int a(r rVar, int[] iArr, StringBuilder sb) throws a {
        return this.h.a(rVar, iArr, sb);
    }

    private static z5 a(z5 z5Var) throws a {
        String strK = z5Var.k();
        if (strK.charAt(0) == '0') {
            return new z5(strK.substring(1), null, z5Var.j(), BarcodeFormat.UPC_A);
        }
        throw a.a();
    }

    @Override // com.huawei.hms.scankit.p.w6
    boolean a(int[] iArr, int[] iArr2) throws a {
        int i = iArr2[1];
        int i2 = i - iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr[0];
        return Math.abs(((int) Math.round(((double) (i - i4)) / (((double) (i2 + (i3 - i4))) / 6.0d))) + (-113)) <= 5;
    }
}

package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MultiFormatOneDReader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i4 extends p4 {
    private static final p4[] b = new p4[0];
    private final p4[] a;

    public i4(Map<g1, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(g1.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new k4(map));
            }
            if (collection.contains(BarcodeFormat.CODE_39)) {
                arrayList.add(new r0(false));
            }
            if (collection.contains(BarcodeFormat.CODE_93)) {
                arrayList.add(new t0());
            }
            if (collection.contains(BarcodeFormat.CODE_128)) {
                arrayList.add(new p0());
            }
            if (collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new t3());
            }
            if (collection.contains(BarcodeFormat.CODABAR)) {
                arrayList.add(new n0());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new k4(map));
            arrayList.add(new r0());
            arrayList.add(new n0());
            arrayList.add(new t0());
            arrayList.add(new p0());
            arrayList.add(new t3());
        }
        this.a = (p4[]) arrayList.toArray(b);
    }

    @Override // com.huawei.hms.scankit.p.p4
    public z5 a(int i, r rVar, Map<g1, ?> map) throws a {
        for (p4 p4Var : this.a) {
            try {
                return p4Var.a(i, rVar, map);
            } catch (a unused) {
            }
        }
        throw a.a();
    }
}

package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MultiFormatUPCEANReader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class k4 extends p4 {
    private final w6[] a;

    public k4(Map<g1, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(g1.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new f2());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new r6());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new h2());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new y6());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new f2());
            arrayList.add(new h2());
            arrayList.add(new y6());
        }
        this.a = (w6[]) arrayList.toArray(new w6[arrayList.size()]);
    }

    @Override // com.huawei.hms.scankit.p.p4
    public z5 a(int i, r rVar, Map<g1, ?> map) throws a {
        for (int[] iArr : w6.b(rVar)) {
            for (w6 w6Var : this.a) {
                try {
                    z5 z5VarA = w6Var.a(i, rVar, iArr, map);
                    boolean z = z5VarA.c() == BarcodeFormat.EAN_13 && z5VarA.k().charAt(0) == '0';
                    Collection collection = map == null ? null : (Collection) map.get(g1.POSSIBLE_FORMATS);
                    return (z && (collection == null || collection.contains(BarcodeFormat.UPC_A))) ? new z5(z5VarA.k().substring(1), z5VarA.i(), z5VarA.j(), BarcodeFormat.UPC_A) : z5VarA;
                } catch (a unused) {
                }
            }
        }
        throw a.a();
    }
}

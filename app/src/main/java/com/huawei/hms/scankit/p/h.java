package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: compiled from: AztecReader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements v5 {
    @Override // com.huawei.hms.scankit.p.v5
    public z5 a(p pVar, Map<g1, ?> map) throws a {
        b6[] b6VarArrD;
        b6[] b6VarArrD2;
        a aVar;
        c6 c6Var;
        v1 v1Var = new v1(pVar.b());
        p1 p1VarA = null;
        try {
            g gVarA = v1Var.a(false);
            b6VarArrD = gVarA.d();
            try {
                b6VarArrD2 = b6VarArrD;
                aVar = null;
                p1VarA = new m1().a(gVarA, map);
            } catch (a e) {
                e = e;
                b6VarArrD2 = b6VarArrD;
                aVar = e;
            }
        } catch (a e2) {
            e = e2;
            b6VarArrD = null;
        }
        if (p1VarA == null) {
            try {
                g gVarA2 = v1Var.a(true);
                b6VarArrD2 = gVarA2.d();
                p1VarA = new m1().a(gVarA2, map);
            } catch (a e3) {
                if (b6VarArrD2 != null && !c3.c) {
                    return new z5(null, null, 0, (b6[]) b6VarArrD2.clone(), BarcodeFormat.AZTEC, System.currentTimeMillis());
                }
                if (aVar != null) {
                    throw aVar;
                }
                throw e3;
            }
        }
        b6[] b6VarArr = b6VarArrD2;
        if (map != null && (c6Var = (c6) map.get(g1.NEED_RESULT_POINT_CALLBACK)) != null && b6VarArr != null) {
            for (b6 b6Var : b6VarArr) {
                c6Var.a(b6Var);
            }
        }
        return new z5(p1VarA.d(), p1VarA.c(), p1VarA.a(), b6VarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
    }
}

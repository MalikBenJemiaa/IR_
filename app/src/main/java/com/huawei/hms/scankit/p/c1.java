package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: compiled from: DataMatrixReader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c1 implements v5 {
    private static final b6[] b = new b6[0];
    private final n1 a = new n1();

    @Override // com.huawei.hms.scankit.p.v5
    public z5 a(p pVar, Map<g1, ?> map) throws a {
        a2 a2VarA = new w1(pVar.b()).a();
        try {
            p1 p1VarA = this.a.a(a2VarA.a(), map);
            return new z5(p1VarA.d(), p1VarA.c(), a2VarA.d(), BarcodeFormat.DATA_MATRIX);
        } catch (a e) {
            if (a2VarA.d() == null || c3.c) {
                throw e;
            }
            double dSqrt = Math.sqrt(Math.pow(a2VarA.d()[0].b() - a2VarA.d()[1].b(), 2.0d) + Math.pow(a2VarA.d()[0].c() - a2VarA.d()[1].c(), 2.0d));
            double dSqrt2 = Math.sqrt(Math.pow(a2VarA.d()[0].b() - a2VarA.d()[3].b(), 2.0d) + Math.pow(a2VarA.d()[0].c() - a2VarA.d()[3].c(), 2.0d));
            if (this.a.a() == null || Math.abs(dSqrt - dSqrt2) / dSqrt >= 0.1d) {
                throw e;
            }
            return new z5(null, null, a2VarA.d(), BarcodeFormat.DATA_MATRIX);
        }
    }
}

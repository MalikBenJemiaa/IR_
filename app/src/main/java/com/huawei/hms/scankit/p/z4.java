package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: PDF417Reader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class z4 implements v5 {
    private static final z5[] a = new z5[0];

    private static int b(b6 b6Var, b6 b6Var2) {
        if (b6Var == null || b6Var2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(b6Var.b() - b6Var2.b());
    }

    @Override // com.huawei.hms.scankit.p.v5
    public z5 a(p pVar, Map<g1, ?> map) throws a {
        z5 z5Var;
        z5[] z5VarArrA = a(pVar, map, false);
        if (z5VarArrA.length == 0 || (z5Var = z5VarArrA[0]) == null) {
            throw a.a();
        }
        return z5Var;
    }

    private static int b(b6[] b6VarArr) {
        return Math.min(Math.min(b(b6VarArr[0], b6VarArr[4]), (b(b6VarArr[6], b6VarArr[2]) * 17) / 18), Math.min(b(b6VarArr[1], b6VarArr[5]), (b(b6VarArr[7], b6VarArr[3]) * 17) / 18));
    }

    private static z5[] a(p pVar, Map<g1, ?> map, boolean z) throws a {
        ArrayList arrayList = new ArrayList();
        w4 w4VarA = x1.a(pVar, map, z);
        for (b6[] b6VarArr : w4VarA.b()) {
            p1 p1VarA = b5.a(w4VarA.a(), b6VarArr[4], b6VarArr[5], b6VarArr[6], b6VarArr[7], b(b6VarArr), a(b6VarArr), map);
            if (x1.a()) {
                for (int i = 0; i < b6VarArr.length; i++) {
                    if (b6VarArr[i] != null) {
                        b6VarArr[i] = new b6((pVar.e() - 1) - b6VarArr[i].b(), (pVar.c() - 1) - b6VarArr[i].c());
                    }
                }
            }
            if (b6VarArr.length == 8) {
                b6 b6Var = b6VarArr[0];
                if (b6Var == null && b6VarArr[1] == null && b6VarArr[4] == null && b6VarArr[5] == null) {
                    b6VarArr[0] = b6VarArr[6];
                    b6VarArr[1] = b6VarArr[7];
                    b6VarArr[4] = b6VarArr[2];
                    b6VarArr[5] = b6VarArr[3];
                } else if (b6VarArr[2] == null && b6VarArr[3] == null && b6VarArr[6] == null && b6VarArr[7] == null) {
                    b6VarArr[2] = b6VarArr[4];
                    b6VarArr[3] = b6VarArr[5];
                    b6VarArr[6] = b6Var;
                    b6VarArr[7] = b6VarArr[1];
                }
                arrayList.add(new z5(p1VarA.d(), p1VarA.c(), b6VarArr, BarcodeFormat.PDF_417));
            } else {
                throw a.a("pdf417 points size incorrect!");
            }
        }
        return (z5[]) arrayList.toArray(a);
    }

    private static int a(b6 b6Var, b6 b6Var2) {
        if (b6Var == null || b6Var2 == null) {
            return 0;
        }
        return (int) Math.abs(b6Var.b() - b6Var2.b());
    }

    private static int a(b6[] b6VarArr) {
        return Math.max(Math.max(a(b6VarArr[0], b6VarArr[4]), (a(b6VarArr[6], b6VarArr[2]) * 17) / 18), Math.max(a(b6VarArr[1], b6VarArr[5]), (a(b6VarArr[7], b6VarArr[3]) * 17) / 18));
    }
}

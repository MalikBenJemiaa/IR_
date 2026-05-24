package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;

/* JADX INFO: compiled from: ParserRegister.java */
/* JADX INFO: loaded from: classes4.dex */
public class d5 {
    private static final a6[] a = {new k2(), new x3(), new m6(), new d6(), new j7(), new y(), new d7(), new e7(), new e3(), new a7(), new a4(), new w(), new c(), new s3(), new o5(), new e2()};

    public static HmsScan a(z5 z5Var) {
        if (z5Var == null) {
            return null;
        }
        for (a6 a6Var : a) {
            HmsScan hmsScanB = a6Var.b(z5Var);
            if (hmsScanB != null) {
                return hmsScanB;
            }
        }
        return null;
    }
}

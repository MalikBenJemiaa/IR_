package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanBase;

/* JADX INFO: compiled from: ISBNResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class s3 extends a6 {
    @Override // com.huawei.hms.scankit.p.a6
    public HmsScan b(z5 z5Var) {
        if (a6.a(z5Var.c()) != HmsScanBase.EAN13_SCAN_TYPE) {
            return null;
        }
        String strA = a6.a(z5Var);
        if (strA.length() != 13) {
            return null;
        }
        if (strA.startsWith("978") || strA.startsWith("979")) {
            return new HmsScan(z5Var.k(), a6.a(z5Var.c()), strA, HmsScan.ISBN_NUMBER_FORM, z5Var.i(), a6.a(z5Var.j()), null, null);
        }
        return null;
    }
}

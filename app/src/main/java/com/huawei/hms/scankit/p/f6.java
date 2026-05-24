package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;

/* JADX INFO: compiled from: ScanParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class f6 {
    public static HmsScan a(z5 z5Var) {
        HmsScan hmsScanA;
        if (z5Var == null) {
            return null;
        }
        return (!c3.f || (hmsScanA = d5.a(z5Var)) == null) ? new HmsScan(z5Var.k(), a6.a(z5Var.c()), z5Var.k(), HmsScan.PURE_TEXT_FORM, z5Var.i(), a6.a(z5Var.j()), null, null).setZoomValue(z5Var.l()) : hmsScanA;
    }

    public static HmsScan[] a(z5[] z5VarArr) {
        if (z5VarArr != null && z5VarArr.length > 0) {
            HmsScan[] hmsScanArr = new HmsScan[z5VarArr.length];
            for (int i = 0; i < z5VarArr.length; i++) {
                hmsScanArr[i] = a(z5VarArr[i]);
            }
            return hmsScanArr;
        }
        return new HmsScan[0];
    }
}

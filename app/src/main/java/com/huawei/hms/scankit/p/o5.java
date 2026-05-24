package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanBase;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: ProductResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o5 extends a6 {
    private static final Pattern b = Pattern.compile("\\d+");

    protected static boolean a(CharSequence charSequence, int i) {
        return charSequence != null && i > 0 && i == charSequence.length() && b.matcher(charSequence).matches();
    }

    @Override // com.huawei.hms.scankit.p.a6
    public HmsScan b(z5 z5Var) {
        int iA = a6.a(z5Var.c());
        if (iA != HmsScanBase.EAN13_SCAN_TYPE && iA != HmsScanBase.EAN8_SCAN_TYPE && iA != HmsScanBase.UPCCODE_A_SCAN_TYPE && iA != HmsScanBase.UPCCODE_E_SCAN_TYPE) {
            return null;
        }
        String strA = a6.a(z5Var);
        if (a(strA, strA.length())) {
            return new HmsScan(strA, a6.a(z5Var.c()), strA, HmsScan.ARTICLE_NUMBER_FORM, z5Var.i(), a6.a(z5Var.j()), null, null);
        }
        return null;
    }
}

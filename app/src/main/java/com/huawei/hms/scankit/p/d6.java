package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SMSTOMMSTOResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d6 extends a6 {
    private static final Pattern b = Pattern.compile("(?:mmsto|smsto):([\\s\\S]+)", 2);

    @Override // com.huawei.hms.scankit.p.a6
    public HmsScan b(z5 z5Var) {
        String strSubstring;
        String strSubstring2;
        String strA = a6.a(z5Var);
        if (TextUtils.isEmpty(strA) || !b.matcher(strA).matches()) {
            return null;
        }
        String strSubstring3 = strA.substring(6);
        int iIndexOf = strSubstring3.indexOf(58);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring3.substring(0, iIndexOf);
            strSubstring2 = strSubstring3.substring(iIndexOf + 1);
        } else {
            strSubstring = strSubstring3;
            strSubstring2 = "";
        }
        return new HmsScan(z5Var.k(), a6.a(z5Var.c()), strSubstring2.isEmpty() ? strSubstring : strSubstring + "\n" + strSubstring2, HmsScan.SMS_FORM, z5Var.i(), a6.a(z5Var.j()), null, new g6(new HmsScan.SmsContent(strSubstring2, strSubstring)));
    }
}

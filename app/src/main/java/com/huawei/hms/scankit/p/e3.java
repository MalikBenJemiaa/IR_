package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: HTTPResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e3 extends a6 {
    private static final Pattern b = Pattern.compile("(?:http:|http//|https://)([\\s\\S]+)", 2);
    private static final Pattern c = Pattern.compile("(?:http:/?(?!/)|http//)([\\s\\S]+)", 2);

    @Override // com.huawei.hms.scankit.p.a6
    public HmsScan b(z5 z5Var) {
        String strA = a6.a(z5Var);
        if (!b.matcher(strA).matches()) {
            return null;
        }
        Matcher matcher = c.matcher(strA);
        if (matcher.matches()) {
            strA = strA.substring(0, 4) + "://" + matcher.group(1);
        }
        String strA2 = a6.a(strA);
        if (strA2.length() == 7) {
            return null;
        }
        return new HmsScan(z5Var.k(), a6.a(z5Var.c()), strA2, HmsScan.URL_FORM, z5Var.i(), a6.a(z5Var.j()), null, new g6(new HmsScan.LinkUrl("", strA2)));
    }
}

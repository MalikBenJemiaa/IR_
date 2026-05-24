package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: URIResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a7 extends a6 {
    private static final Pattern b = Pattern.compile("(?:uri|url):([\\s\\S]*)", 2);
    private static final Pattern c = Pattern.compile("(?:http:/?(?!/)|http//)([\\s\\S]+)", 2);

    @Override // com.huawei.hms.scankit.p.a6
    public HmsScan b(z5 z5Var) {
        String strA = a6.a(z5Var);
        if (TextUtils.isEmpty(strA) || !b.matcher(strA).matches()) {
            return null;
        }
        String strSubstring = strA.substring(4);
        Matcher matcher = c.matcher(strSubstring);
        if (matcher.matches()) {
            strSubstring = strSubstring.substring(0, 4) + "://" + matcher.group(1);
        }
        return new HmsScan(z5Var.k(), a6.a(z5Var.c()), a6.a(strSubstring), HmsScan.URL_FORM, z5Var.i(), a6.a(z5Var.j()), null, new g6(new HmsScan.LinkUrl("", "")));
    }
}

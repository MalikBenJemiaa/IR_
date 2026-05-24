package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: BookmarkDoCoMoResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends a6 {
    private static final Pattern b = Pattern.compile("(?:MEBKM:)([\\s\\S]+)", 2);
    private static final Pattern c = Pattern.compile("(?:http:/?(?!/)|http//)([\\s\\S]+)", 2);

    private static String a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str2.startsWith(str)) {
                return a6.b(str2.substring(str.length()));
            }
        }
        return "";
    }

    @Override // com.huawei.hms.scankit.p.a6
    public HmsScan b(z5 z5Var) {
        String strA = a6.a(z5Var);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        Matcher matcher = b.matcher(strA);
        if (!matcher.matches()) {
            return null;
        }
        String[] strArrSplit = matcher.group(1).split("(?<=(?<!\\\\)(?:\\\\\\\\){0,100});");
        String strA2 = a(strArrSplit, "TITLE:");
        String strA3 = a6.a(a(strArrSplit, "URL:"));
        if (strA3.length() == 0) {
            return null;
        }
        Matcher matcher2 = c.matcher(strA3);
        if (matcher2.matches()) {
            strA3 = strA3.substring(0, 4) + "://" + matcher2.group(1);
        }
        String str = strA3;
        return new HmsScan(z5Var.k(), a6.a(z5Var.c()), str, HmsScan.URL_FORM, z5Var.i(), a6.a(z5Var.j()), null, new g6(new HmsScan.LinkUrl(strA2, str)));
    }
}

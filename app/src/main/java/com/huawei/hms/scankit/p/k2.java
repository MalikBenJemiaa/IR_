package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: EmailContentAddressResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class k2 extends a6 {
    private static final Pattern b = Pattern.compile("(?:MATMSG:TO:|mailto:|SMTP:)([\\s\\S]+)", 2);
    private static final Pattern c = Pattern.compile("mailto:([\\s\\S]+)\\?subject=([\\s\\S]+)&body=([\\s\\S]+)", 2);
    private static final Pattern d = Pattern.compile("MATMSG:TO:([\\s\\S]+);SUB:([\\s\\S]+);BODY:([\\s\\S]+)", 2);
    private static final Pattern e = Pattern.compile("SMTP:([\\s\\S]+):([\\s\\S]+):([\\s\\S]+)", 2);

    static String c(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    @Override // com.huawei.hms.scankit.p.a6
    public HmsScan b(z5 z5Var) {
        Matcher matcher;
        Matcher matcher2;
        Matcher matcher3;
        String strGroup;
        String str;
        String strGroup2;
        String strGroup3;
        String strA = a6.a(z5Var);
        if (TextUtils.isEmpty(strA) || !b.matcher(strA).matches()) {
            return null;
        }
        try {
            matcher = c.matcher(strA);
            matcher2 = d.matcher(strA);
            matcher3 = e.matcher(strA);
        } catch (RuntimeException | Exception unused) {
        }
        if (matcher.matches()) {
            strGroup3 = matcher.group(1);
            strGroup = matcher.group(2);
            strGroup2 = matcher.group(3);
        } else {
            if (!matcher2.matches()) {
                if (matcher3.matches()) {
                    String strGroup4 = matcher3.group(1);
                    strGroup = matcher3.group(2);
                    str = strGroup4;
                    strGroup2 = matcher3.group(3);
                    return new HmsScan(z5Var.k(), a6.a(z5Var.c()), str, HmsScan.EMAIL_CONTENT_FORM, z5Var.i(), a6.a(z5Var.j()), null, new g6(new HmsScan.EmailContent(str, c(strGroup), c(strGroup2), HmsScan.EmailContent.OTHER_USE_TYPE)));
                }
                return null;
            }
            strGroup3 = matcher2.group(1);
            String strGroup5 = matcher2.group(2);
            String strGroup6 = matcher2.group(3);
            strGroup = strGroup5;
            strGroup2 = strGroup6;
        }
        str = strGroup3;
        return new HmsScan(z5Var.k(), a6.a(z5Var.c()), str, HmsScan.EMAIL_CONTENT_FORM, z5Var.i(), a6.a(z5Var.j()), null, new g6(new HmsScan.EmailContent(str, c(strGroup), c(strGroup2), HmsScan.EmailContent.OTHER_USE_TYPE)));
    }
}

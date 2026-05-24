package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: TelPhoneNumberResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m6 extends a6 {
    private static final Pattern b = Pattern.compile("tel:([\\s\\S]+)", 2);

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
        String strGroup = matcher.group(1);
        return new HmsScan(z5Var.k(), a6.a(z5Var.c()), strGroup, HmsScan.TEL_PHONE_NUMBER_FORM, z5Var.i(), a6.a(z5Var.j()), null, new g6(new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.OTHER_USE_TYPE, strGroup)));
    }
}

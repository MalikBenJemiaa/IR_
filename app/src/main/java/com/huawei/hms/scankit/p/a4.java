package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MarketResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a4 extends a6 {
    private static final Pattern b = Pattern.compile("market://[\\s\\S]*", 2);

    @Override // com.huawei.hms.scankit.p.a6
    public HmsScan b(z5 z5Var) {
        String strA = a6.a(z5Var);
        if (TextUtils.isEmpty(strA) || !b.matcher(strA).matches()) {
            return null;
        }
        return new HmsScan(z5Var.k(), a6.a(z5Var.c()), strA, HmsScan.URL_FORM, z5Var.i(), a6.a(z5Var.j()), null, new g6(new HmsScan.LinkUrl("", "")));
    }
}

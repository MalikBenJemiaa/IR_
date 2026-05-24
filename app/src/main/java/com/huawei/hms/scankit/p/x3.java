package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: LocationCoordinateResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class x3 extends a6 {
    private static final Pattern b = Pattern.compile("geo:([\\s\\-0-9.]+),([\\s\\-0-9.]+)(?:[,?].*)?", 2);

    @Override // com.huawei.hms.scankit.p.a6
    public HmsScan b(z5 z5Var) {
        String strA = a6.a(z5Var);
        Matcher matcher = b.matcher(strA);
        if (!matcher.matches()) {
            return null;
        }
        try {
            return new HmsScan(z5Var.k(), a6.a(z5Var.c()), strA, HmsScan.LOCATION_COORDINATE_FORM, z5Var.i(), a6.a(z5Var.j()), null, new g6(new HmsScan.LocationCoordinate(Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}

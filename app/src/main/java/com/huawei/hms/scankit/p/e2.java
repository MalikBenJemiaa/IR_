package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DriverInfoResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class e2 extends a6 {
    private static final List<String> c = new a();
    private String b = "";

    /* JADX INFO: compiled from: DriverInfoResultParser.java */
    class a extends ArrayList<String> {
        a() {
            add("");
            add("DCT");
            add("DAD");
            add("DCS");
            add("DBC");
            add("DBB");
            add("DAG");
            add("DAI");
            add("DAJ");
            add("DAK");
            add("DAQ");
            add("DCG");
            add("DBD");
            add("DBA");
        }
    }

    public HmsScan.DriverInfo a(String[] strArr, String str) {
        char c2 = 2;
        char c3 = 4;
        char c4 = 5;
        String[] strArr2 = {"", "", "", "", "", "", "", "", "", "", "", "", "", ""};
        strArr2[0] = str;
        int length = strArr.length;
        boolean z = false;
        int i = 0;
        while (i < length) {
            char c5 = c2;
            String str2 = strArr[i];
            char c6 = c3;
            if (str2.length() <= 3) {
                return null;
            }
            char c7 = c4;
            int iIndexOf = c.indexOf(str2.substring(0, 3));
            if (iIndexOf != -1) {
                strArr2[iIndexOf] = str2.substring(3).trim();
                z = true;
            }
            i++;
            c2 = c5;
            c3 = c6;
            c4 = c7;
        }
        char c8 = c2;
        char c9 = c3;
        char c10 = c4;
        if (!z) {
            return null;
        }
        this.b = strArr2[0] + " " + strArr2[3] + " " + strArr2[1];
        return new HmsScan.DriverInfo(strArr2[0], strArr2[1], strArr2[c8], strArr2[3], strArr2[c9], strArr2[c10], strArr2[6], strArr2[7], strArr2[8], strArr2[9], strArr2[10], strArr2[11], strArr2[12], strArr2[13], null, null, null, null);
    }

    @Override // com.huawei.hms.scankit.p.a6
    public HmsScan b(z5 z5Var) {
        String strA = a6.a(z5Var);
        if (!TextUtils.isEmpty(strA) && strA.startsWith("@") && strA.length() > 34 && strA.substring(4, 8).equals("ANSI")) {
            String strValueOf = String.valueOf(strA.charAt(1));
            String strValueOf2 = String.valueOf(strA.charAt(3));
            String strSubstring = strA.substring(21, 23);
            HmsScan.DriverInfo driverInfoA = a(strA.substring(strA.indexOf(strSubstring, 23) + 2).split(strValueOf2)[0].split(strValueOf), strSubstring);
            if (driverInfoA != null) {
                return new HmsScan(z5Var.k(), a6.a(z5Var.c()), this.b, HmsScan.DRIVER_INFO_FORM, z5Var.i(), a6.a(z5Var.j()), null, new g6(driverInfoA));
            }
        }
        return null;
    }
}

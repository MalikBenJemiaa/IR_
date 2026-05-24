package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: VCardResultParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d7 extends a6 {
    private static final Pattern b = Pattern.compile("\r?\n[ \t]");
    private static final Pattern c = Pattern.compile("=");
    private static final Pattern d = Pattern.compile(";");
    private static final Pattern e = Pattern.compile("(?<!\\\\);+");
    static final String[] f = new String[0];

    protected static int a(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        if (c2 >= 'a' && c2 <= 'f') {
            return c2 - 'W';
        }
        if (c2 < 'A' || c2 > 'F') {
            return -1;
        }
        return c2 - '7';
    }

    static int a(int i, String str, boolean z) {
        int iIndexOf;
        while (true) {
            iIndexOf = str.indexOf(10, i);
            if (iIndexOf < 0) {
                break;
            }
            if (iIndexOf < str.length() - 1) {
                int i2 = iIndexOf + 1;
                if (str.charAt(i2) == ' ' || str.charAt(i2) == '\t') {
                    i = iIndexOf + 2;
                }
            }
            if (!z || (!a(iIndexOf, 1, str) && !a(iIndexOf, 2, str))) {
                break;
            }
            i = iIndexOf + 1;
        }
        return iIndexOf;
    }

    private static HmsScan.TelPhoneNumber[] c(String[] strArr, String[] strArr2) {
        if (strArr.length != strArr2.length) {
            return new HmsScan.TelPhoneNumber[0];
        }
        HmsScan.TelPhoneNumber[] telPhoneNumberArr = new HmsScan.TelPhoneNumber[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            int i2 = HmsScan.TelPhoneNumber.OTHER_USE_TYPE;
            HmsScan.TelPhoneNumber telPhoneNumber = new HmsScan.TelPhoneNumber(i2, strArr2[i]);
            String str = strArr[i];
            if (str != null) {
                if (str.equals("WORK")) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.OFFICE_USE_TYPE;
                } else if (strArr[i].equals("HOME")) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.RESIDENTIAL_USE_TYPE;
                } else if (strArr[i].equals("CELL")) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.CELLPHONE_NUMBER_USE_TYPE;
                } else if (strArr[i].equals("FAX")) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.FAX_USE_TYPE;
                } else {
                    telPhoneNumber.useType = i2;
                }
            }
            telPhoneNumberArr[i] = telPhoneNumber;
        }
        return telPhoneNumberArr;
    }

    @Override // com.huawei.hms.scankit.p.a6
    public HmsScan b(z5 z5Var) {
        String str;
        String strA;
        String strA2 = a6.a(z5Var);
        if (!strA2.startsWith("BEGIN:VCARD") || (strA = a("N", (str = strA2 + "\n"), true, false)) == null || strA.isEmpty() || strA.split(";").length == 0) {
            return null;
        }
        String strA3 = a("FN", str, true, false);
        if (strA3 == null || strA3.isEmpty()) {
            strA3 = c(strA);
        }
        String str2 = strA3;
        List<List<String>> listB = b("TEL", str, true, false);
        List<List<String>> listB2 = b("EMAIL", str, true, false);
        List<List<String>> listB3 = b("ADR", str, true, true);
        return new HmsScan(z5Var.k(), a6.a(z5Var.c()), str2, HmsScan.CONTACT_DETAIL_FORM, z5Var.i(), a6.a(z5Var.j()), null, new g6(new HmsScan.ContactDetail(a(strA, str2), a("TITLE", str, true, false), a("ORG", str, true, true), c(b(listB), a(listB)), b(b(listB2), a(listB2)), a(b(listB3), a(listB3)), a(b("URL", str, true, false)), null)));
    }

    static void a(String str, boolean z, boolean z2, String str2, boolean z3, List<String> list, List<List<String>> list2) {
        String strReplaceAll;
        if (z) {
            str = str.trim();
        }
        if (z2) {
            strReplaceAll = a((CharSequence) str, str2);
            if (z3) {
                strReplaceAll = e.matcher(strReplaceAll).replaceAll(" ").trim();
            }
        } else {
            if (z3) {
                str = e.matcher(str).replaceAll(" ").trim();
            }
            strReplaceAll = b.matcher(str).replaceAll("");
        }
        if (list == null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(strReplaceAll);
            list2.add(arrayList);
        } else {
            list.add(0, strReplaceAll);
            list2.add(list);
        }
    }

    private static String c(String str) {
        int iIndexOf;
        if (str == null || str.isEmpty()) {
            return null;
        }
        String[] strArr = new String[5];
        int i = 0;
        int i2 = 0;
        while (i < 4 && (iIndexOf = str.indexOf(59, i2)) >= 0) {
            strArr[i] = str.substring(i2, iIndexOf);
            i++;
            i2 = iIndexOf + 1;
        }
        strArr[i] = str.substring(i2);
        StringBuilder sb = new StringBuilder(100);
        a(strArr, 3, sb);
        a(strArr, 1, sb);
        a(strArr, 2, sb);
        a(strArr, 0, sb);
        a(strArr, 4, sb);
        return sb.toString().trim();
    }

    private static String a(CharSequence charSequence, String str) {
        char cCharAt;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        while (i < length) {
            char cCharAt2 = charSequence.charAt(i);
            if (cCharAt2 != '\n' && cCharAt2 != '\r') {
                if (cCharAt2 != '=') {
                    a(byteArrayOutputStream, str, sb);
                    sb.append(cCharAt2);
                } else if (i < length - 2 && (cCharAt = charSequence.charAt(i + 1)) != '\r' && cCharAt != '\n') {
                    i += 2;
                    char cCharAt3 = charSequence.charAt(i);
                    int iA = a(cCharAt);
                    int iA2 = a(cCharAt3);
                    if (iA >= 0 && iA2 >= 0) {
                        byteArrayOutputStream.write((iA << 4) + iA2);
                    }
                }
            }
            i++;
        }
        a(byteArrayOutputStream, str, sb);
        return sb.toString();
    }

    static List<List<String>> b(CharSequence charSequence, String str, boolean z, boolean z2) {
        boolean z3;
        String str2;
        ArrayList arrayList;
        int length = str.length();
        Pattern patternCompile = Pattern.compile("(?:^|\n)" + ((Object) charSequence) + "(?:;([^:\n(?![ |\t])]*))?:");
        int i = 0;
        ArrayList arrayList2 = null;
        while (i < length) {
            Matcher matcher = patternCompile.matcher(str);
            if (i > 0) {
                i--;
            }
            if (!matcher.find(i)) {
                break;
            }
            int iEnd = matcher.end(0);
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                z3 = false;
                ArrayList arrayList3 = null;
                String str3 = null;
                for (String str4 : d.split(strGroup)) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList(1);
                    }
                    arrayList3.add(str4);
                    String[] strArrSplit = c.split(str4, 2);
                    if (strArrSplit.length > 1) {
                        if ("ENCODING".equalsIgnoreCase(strArrSplit[0]) && "QUOTED-PRINTABLE".equalsIgnoreCase(strArrSplit[1])) {
                            z3 = true;
                        } else if ("CHARSET".equalsIgnoreCase(strArrSplit[0])) {
                            str3 = strArrSplit[1];
                        }
                    }
                }
                arrayList = arrayList3;
                str2 = str3;
            } else {
                z3 = false;
                str2 = null;
                arrayList = null;
            }
            int iA = a(iEnd, str, z3);
            if (iA < 0) {
                iA = length;
            } else if (iA > iEnd) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                }
                ArrayList arrayList4 = arrayList2;
                if (iA >= 1 && str.charAt(iA - 1) == '\r') {
                    iA--;
                }
                a(str.substring(iEnd, iA), z, z3, str2, z2, arrayList, arrayList4);
                arrayList2 = arrayList4;
            }
            i = iA + 1;
        }
        return arrayList2;
    }

    private static void a(ByteArrayOutputStream byteArrayOutputStream, String str, StringBuilder sb) {
        String str2;
        if (byteArrayOutputStream.size() > 0) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (str == null) {
                str2 = new String(byteArray, StandardCharsets.UTF_8);
            } else {
                try {
                    str2 = new String(byteArray, str);
                } catch (UnsupportedEncodingException unused) {
                    str2 = new String(byteArray, StandardCharsets.UTF_8);
                }
            }
            byteArrayOutputStream.reset();
            sb.append(str2);
        }
    }

    private static String a(CharSequence charSequence, String str, boolean z, boolean z2) {
        List<List<String>> listB = b(charSequence, str, z, z2);
        String str2 = "";
        if (listB != null && !listB.isEmpty()) {
            for (List<String> list : listB) {
                if (list.get(0) != null && !list.get(0).isEmpty()) {
                    str2 = list.get(0);
                }
            }
        }
        return str2;
    }

    private static String[] b(Collection<List<String>> collection) {
        String strSubstring;
        if (collection != null && !collection.isEmpty()) {
            ArrayList arrayList = new ArrayList(collection.size());
            for (List<String> list : collection) {
                String str = list.get(0);
                if (str != null && !str.isEmpty()) {
                    int i = 1;
                    while (true) {
                        if (i >= list.size()) {
                            strSubstring = null;
                            break;
                        }
                        strSubstring = list.get(i);
                        int iIndexOf = strSubstring.indexOf(61);
                        if (iIndexOf < 0) {
                            break;
                        }
                        if ("TYPE".equals(strSubstring.substring(0, iIndexOf))) {
                            strSubstring = strSubstring.substring(iIndexOf + 1);
                            break;
                        }
                        i++;
                    }
                    arrayList.add(strSubstring);
                }
            }
            return (String[]) arrayList.toArray(f);
        }
        return new String[0];
    }

    private static String[] a(Collection<List<String>> collection) {
        if (collection != null && !collection.isEmpty()) {
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator<List<String>> it2 = collection.iterator();
            while (it2.hasNext()) {
                String str = it2.next().get(0);
                if (str != null && !str.isEmpty()) {
                    arrayList.add(str);
                }
            }
            return (String[]) arrayList.toArray(f);
        }
        return new String[0];
    }

    private static HmsScan.PeopleName a(String str, String str2) {
        HmsScan.PeopleName peopleName = new HmsScan.PeopleName("", "", "", "", "", "", "");
        if (str != null) {
            String[] strArrSplit = str.split(";");
            if (strArrSplit.length > 0) {
                peopleName.familyName = strArrSplit[0];
            }
            if (strArrSplit.length > 1) {
                peopleName.givenName = strArrSplit[1];
            }
            if (strArrSplit.length > 2) {
                peopleName.middleName = strArrSplit[2];
            }
            if (strArrSplit.length > 3) {
                peopleName.namePrefix = strArrSplit[3];
            }
            if (strArrSplit.length > 4) {
                peopleName.nameSuffix = strArrSplit[4];
            }
        }
        if (str2 != null) {
            peopleName.fullName = str2;
        }
        return peopleName;
    }

    private static HmsScan.EmailContent[] b(String[] strArr, String[] strArr2) {
        if (strArr.length != strArr2.length) {
            return new HmsScan.EmailContent[0];
        }
        HmsScan.EmailContent[] emailContentArr = new HmsScan.EmailContent[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            HmsScan.EmailContent emailContent = new HmsScan.EmailContent(strArr2[i], "", "", HmsScan.EmailContent.OTHER_USE_TYPE);
            String str = strArr[i];
            if (str != null) {
                if (str.equals("WORK")) {
                    emailContent.addressType = HmsScan.EmailContent.OFFICE_USE_TYPE;
                } else if (strArr[i].equals("HOME")) {
                    emailContent.addressType = HmsScan.TelPhoneNumber.RESIDENTIAL_USE_TYPE;
                }
            }
            emailContentArr[i] = emailContent;
        }
        return emailContentArr;
    }

    private static HmsScan.AddressInfo[] a(String[] strArr, String[] strArr2) {
        if (strArr.length != strArr2.length) {
            return new HmsScan.AddressInfo[0];
        }
        HmsScan.AddressInfo[] addressInfoArr = new HmsScan.AddressInfo[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            HmsScan.AddressInfo addressInfo = new HmsScan.AddressInfo(new String[]{strArr2[i]}, HmsScan.AddressInfo.OTHER_USE_TYPE);
            String str = strArr[i];
            if (str != null) {
                if (str.equals("WORK")) {
                    addressInfo.addressType = HmsScan.AddressInfo.OFFICE_TYPE;
                } else if (strArr[i].equals("HOME")) {
                    addressInfo.addressType = HmsScan.AddressInfo.RESIDENTIAL_USE_TYPE;
                }
            }
            addressInfoArr[i] = addressInfo;
        }
        return addressInfoArr;
    }

    private static void a(String[] strArr, int i, StringBuilder sb) {
        String str = strArr[i];
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(' ');
        }
        sb.append(strArr[i]);
    }

    private static boolean a(int i, int i2, String str) {
        return i >= i2 && str.charAt(i - i2) == '=';
    }
}

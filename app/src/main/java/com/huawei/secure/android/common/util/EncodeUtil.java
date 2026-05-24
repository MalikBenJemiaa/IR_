package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes4.dex */
public class EncodeUtil {
    private static final String a = "EncodeUtil";
    private static final char[] b = {',', FilenameUtils.EXTENSION_SEPARATOR, '-', '_'};
    private static final String[] c = new String[256];

    static {
        for (char c2 = 0; c2 < 255; c2 = (char) (c2 + 1)) {
            if ((c2 < '0' || c2 > '9') && ((c2 < 'A' || c2 > 'Z') && (c2 < 'a' || c2 > 'z'))) {
                c[c2] = b(c2).intern();
            } else {
                c[c2] = null;
            }
        }
    }

    private static String a(char[] cArr, String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            sb.append(a(cArr, Character.valueOf(str.charAt(i))));
        }
        return sb.toString();
    }

    private static String b(char c2) {
        return Integer.toHexString(c2);
    }

    public static String decodeForJavaScript(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            b bVar = new b(str);
            while (bVar.a()) {
                Character chA = a(bVar);
                if (chA != null) {
                    sb.append(chA);
                } else {
                    sb.append(bVar.d());
                }
            }
            return sb.toString();
        } catch (Exception e) {
            Log.e(a, "decode js: " + e.getMessage());
            return "";
        }
    }

    public static String encodeForJavaScript(String str) {
        return encodeForJavaScript(str, b);
    }

    public static String encodeForJavaScript(String str, char[] cArr) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return a(cArr, str);
        } catch (Exception e) {
            Log.e(a, "encode js: " + e.getMessage());
            return "";
        }
    }

    private static String a(char[] cArr, Character ch) {
        if (a(ch.charValue(), cArr)) {
            return "" + ch;
        }
        if (a(ch.charValue()) == null) {
            return "" + ch;
        }
        String hexString = Integer.toHexString(ch.charValue());
        if (ch.charValue() < 256) {
            return "\\x" + "00".substring(hexString.length()) + hexString.toUpperCase(Locale.ENGLISH);
        }
        return "\\u" + "0000".substring(hexString.length()) + hexString.toUpperCase(Locale.ENGLISH);
    }

    private static boolean a(char c2, char[] cArr) {
        for (char c3 : cArr) {
            if (c2 == c3) {
                return true;
            }
        }
        return false;
    }

    private static String a(char c2) {
        if (c2 < 255) {
            return c[c2];
        }
        return b(c2);
    }

    private static Character a(b bVar) {
        bVar.c();
        Character chD = bVar.d();
        if (chD == null) {
            bVar.i();
            return null;
        }
        if (chD.charValue() != '\\') {
            bVar.i();
            return null;
        }
        Character chD2 = bVar.d();
        if (chD2 == null) {
            bVar.i();
            return null;
        }
        if (chD2.charValue() == 'b') {
            return '\b';
        }
        if (chD2.charValue() == 't') {
            return '\t';
        }
        if (chD2.charValue() == 'n') {
            return '\n';
        }
        if (chD2.charValue() == 'v') {
            return (char) 11;
        }
        if (chD2.charValue() == 'f') {
            return '\f';
        }
        if (chD2.charValue() == 'r') {
            return '\r';
        }
        if (chD2.charValue() == '\"') {
            return Character.valueOf(Typography.quote);
        }
        if (chD2.charValue() == '\'') {
            return '\'';
        }
        if (chD2.charValue() == '\\') {
            return Character.valueOf(IOUtils.DIR_SEPARATOR_WINDOWS);
        }
        int i = 0;
        if (Character.toLowerCase(chD2.charValue()) == 'x') {
            StringBuilder sb = new StringBuilder();
            while (i < 2) {
                Character chE = bVar.e();
                if (chE != null) {
                    sb.append(chE);
                    i++;
                } else {
                    bVar.i();
                    return null;
                }
            }
            try {
                int i2 = Integer.parseInt(sb.toString(), 16);
                if (Character.isValidCodePoint(i2)) {
                    return Character.valueOf((char) i2);
                }
            } catch (NumberFormatException unused) {
                bVar.i();
                return null;
            }
        } else if (Character.toLowerCase(chD2.charValue()) == 'u') {
            StringBuilder sb2 = new StringBuilder();
            while (i < 4) {
                Character chE2 = bVar.e();
                if (chE2 != null) {
                    sb2.append(chE2);
                    i++;
                } else {
                    bVar.i();
                    return null;
                }
            }
            try {
                int i3 = Integer.parseInt(sb2.toString(), 16);
                if (Character.isValidCodePoint(i3)) {
                    return Character.valueOf((char) i3);
                }
            } catch (NumberFormatException unused2) {
                bVar.i();
                return null;
            }
        } else if (b.c(chD2)) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(chD2);
            Character chD3 = bVar.d();
            if (!b.c(chD3)) {
                bVar.a(chD3);
            } else {
                sb3.append(chD3);
                Character chD4 = bVar.d();
                if (!b.c(chD4)) {
                    bVar.a(chD4);
                } else {
                    sb3.append(chD4);
                }
            }
            try {
                int i4 = Integer.parseInt(sb3.toString(), 8);
                if (Character.isValidCodePoint(i4)) {
                    return Character.valueOf((char) i4);
                }
            } catch (NumberFormatException unused3) {
                bVar.i();
                return null;
            }
        }
        return chD2;
    }
}

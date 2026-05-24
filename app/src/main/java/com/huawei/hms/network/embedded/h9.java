package com.huawei.hms.network.embedded;

import com.google.common.net.HttpHeaders;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.huawei.hms.network.okhttp.PublicSuffixDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class h9 {
    public static final Pattern j = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public static final class a {

        @Nullable
        public String a;

        @Nullable
        public String b;

        @Nullable
        public String d;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public long c = nb.a;
        public String e = RemoteSettings.FORWARD_SLASH_STRING;

        private a a(String str, boolean z) {
            if (str == null) {
                throw new NullPointerException("domain == null");
            }
            String strA = la.a(str);
            if (strA == null) {
                throw new IllegalArgumentException("unexpected domain: " + str);
            }
            this.d = strA;
            this.i = z;
            return this;
        }

        public a a(long j) {
            if (j <= 0) {
                j = Long.MIN_VALUE;
            }
            if (j > nb.a) {
                j = 253402300799999L;
            }
            this.c = j;
            this.h = true;
            return this;
        }

        public a a(String str) {
            return a(str, false);
        }

        public h9 a() {
            return new h9(this);
        }

        public a b() {
            this.g = true;
            return this;
        }

        public a b(String str) {
            return a(str, true);
        }

        public a c() {
            this.f = true;
            return this;
        }

        public a c(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (!str.trim().equals(str)) {
                throw new IllegalArgumentException("name is not trimmed");
            }
            this.a = str;
            return this;
        }

        public a d(String str) {
            if (!str.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                throw new IllegalArgumentException("path must start with '/'");
            }
            this.e = str;
            return this;
        }

        public a e(String str) {
            if (str == null) {
                throw new NullPointerException("value == null");
            }
            if (!str.trim().equals(str)) {
                throw new IllegalArgumentException("value is not trimmed");
            }
            this.b = str;
            return this;
        }
    }

    public h9(a aVar) {
        String str = aVar.a;
        if (str == null) {
            throw new NullPointerException("builder.name == null");
        }
        String str2 = aVar.b;
        if (str2 == null) {
            throw new NullPointerException("builder.value == null");
        }
        String str3 = aVar.d;
        if (str3 == null) {
            throw new NullPointerException("builder.domain == null");
        }
        this.a = str;
        this.b = str2;
        this.c = aVar.c;
        this.d = str3;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
    }

    public h9(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = str2;
        this.c = j2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = z2;
        this.i = z3;
        this.h = z4;
    }

    public static int a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long a(java.lang.String r12, int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.h9.a(java.lang.String, int, int):long");
    }

    @Nullable
    public static h9 a(long j2, s9 s9Var, String str) {
        long j3;
        String str2;
        String str3;
        int length = str.length();
        char c = ';';
        int iA = la.a(str, 0, length, ';');
        int iA2 = la.a(str, 0, iA, '=');
        String strA = null;
        if (iA2 == iA) {
            return null;
        }
        String strD = la.d(str, 0, iA2);
        if (strD.isEmpty() || la.c(strD) != -1) {
            return null;
        }
        String strD2 = la.d(str, iA2 + 1, iA);
        if (la.c(strD2) != -1) {
            return null;
        }
        int i = iA + 1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = true;
        long jA = 253402300799999L;
        long jB = -1;
        String strSubstring = null;
        while (i < length) {
            int iA3 = la.a(str, i, length, c);
            int iA4 = la.a(str, i, iA3, '=');
            String strD3 = la.d(str, i, iA4);
            String strD4 = iA4 < iA3 ? la.d(str, iA4 + 1, iA3) : "";
            if (strD3.equalsIgnoreCase("expires")) {
                try {
                    jA = a(strD4, 0, strD4.length());
                    z3 = true;
                } catch (NumberFormatException | IllegalArgumentException unused) {
                }
            } else if (strD3.equalsIgnoreCase("max-age")) {
                jB = b(strD4);
                z3 = true;
            } else if (strD3.equalsIgnoreCase("domain")) {
                strA = a(strD4);
                z4 = false;
            } else if (strD3.equalsIgnoreCase("path")) {
                strSubstring = strD4;
            } else if (strD3.equalsIgnoreCase("secure")) {
                z = true;
            } else if (strD3.equalsIgnoreCase("httponly")) {
                z2 = true;
            }
            i = iA3 + 1;
            c = ';';
        }
        if (jB == Long.MIN_VALUE) {
            j3 = Long.MIN_VALUE;
        } else if (jB != -1) {
            long j4 = j2 + (jB <= 9223372036854775L ? jB * 1000 : Long.MAX_VALUE);
            j3 = (j4 < j2 || j4 > nb.a) ? 253402300799999L : j4;
        } else {
            j3 = jA;
        }
        String strH = s9Var.h();
        if (strA == null) {
            str2 = strH;
        } else {
            if (!a(strH, strA)) {
                return null;
            }
            str2 = strA;
        }
        if (strH.length() != str2.length() && PublicSuffixDatabase.a().a(str2) == null) {
            return null;
        }
        if (strSubstring == null || !strSubstring.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
            String strC = s9Var.c();
            int iLastIndexOf = strC.lastIndexOf(47);
            if (iLastIndexOf != 0) {
                strSubstring = strC.substring(0, iLastIndexOf);
                str3 = strSubstring;
            } else {
                str3 = RemoteSettings.FORWARD_SLASH_STRING;
            }
        } else {
            str3 = strSubstring;
        }
        return new h9(strD, strD2, j3, str2, str3, z, z2, z4, z3);
    }

    @Nullable
    public static h9 a(s9 s9Var, String str) {
        return a(System.currentTimeMillis(), s9Var, str);
    }

    public static String a(String str) {
        if (str.endsWith(".")) {
            throw new IllegalArgumentException();
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        String strA = la.a(str);
        if (strA != null) {
            return strA;
        }
        throw new IllegalArgumentException();
    }

    public static List<h9> a(s9 s9Var, p9 p9Var) {
        List<String> listD = p9Var.d(HttpHeaders.SET_COOKIE);
        int size = listD.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            h9 h9VarA = a(s9Var, listD.get(i));
            if (h9VarA != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(h9VarA);
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
    }

    public static boolean a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !la.d(str);
    }

    public static long b(String str) {
        try {
            long j2 = Long.parseLong(str);
            if (j2 <= 0) {
                return Long.MIN_VALUE;
            }
            return j2;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return str.startsWith(d1.m) ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    public static boolean b(s9 s9Var, String str) {
        String strC = s9Var.c();
        if (strC.equals(str)) {
            return true;
        }
        if (strC.startsWith(str)) {
            return str.endsWith(RemoteSettings.FORWARD_SLASH_STRING) || strC.charAt(str.length()) == '/';
        }
        return false;
    }

    public String a() {
        return this.d;
    }

    public String a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('=');
        sb.append(this.b);
        if (this.h) {
            if (this.c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=").append(nb.a(new Date(this.c)));
            }
        }
        if (!this.i) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.d);
        }
        sb.append("; path=").append(this.e);
        if (this.f) {
            sb.append("; secure");
        }
        if (this.g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public boolean a(s9 s9Var) {
        if ((this.i ? s9Var.h().equals(this.d) : a(s9Var.h(), this.d)) && b(s9Var, this.e)) {
            return !this.f || s9Var.i();
        }
        return false;
    }

    public long b() {
        return this.c;
    }

    public boolean c() {
        return this.i;
    }

    public boolean d() {
        return this.g;
    }

    public String e() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof h9)) {
            return false;
        }
        h9 h9Var = (h9) obj;
        return h9Var.a.equals(this.a) && h9Var.b.equals(this.b) && h9Var.d.equals(this.d) && h9Var.e.equals(this.e) && h9Var.c == this.c && h9Var.f == this.f && h9Var.g == this.g && h9Var.h == this.h && h9Var.i == this.i;
    }

    public String f() {
        return this.e;
    }

    public boolean g() {
        return this.h;
    }

    public boolean h() {
        return this.f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.a.hashCode() + 527) * 31) + this.b.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        long j2 = this.c;
        return ((((((((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (!this.f ? 1 : 0)) * 31) + (!this.g ? 1 : 0)) * 31) + (!this.h ? 1 : 0)) * 31) + (!this.i ? 1 : 0);
    }

    public String i() {
        return this.b;
    }

    public String toString() {
        return a(false);
    }
}

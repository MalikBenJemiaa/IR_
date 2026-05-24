package com.huawei.hms.network.embedded;

import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.network.embedded.p9;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
public final class ob {
    public static final kd a = kd.d("\"\\");
    public static final kd b = kd.d("\t ,=");

    public static int a(hd hdVar, byte b2) {
        int i = 0;
        while (!hdVar.f() && hdVar.j(0L) == b2) {
            i++;
            hdVar.readByte();
        }
        return i;
    }

    public static int a(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static int a(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static long a(ba baVar) {
        return a(baVar.y());
    }

    public static long a(p9 p9Var) {
        return a(p9Var.a("Content-Length"));
    }

    public static long a(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static p9 a(p9 p9Var, p9 p9Var2) {
        Set<String> setC = c(p9Var2);
        if (setC.isEmpty()) {
            return la.c;
        }
        p9.a aVar = new p9.a();
        int iD = p9Var.d();
        for (int i = 0; i < iD; i++) {
            String strA = p9Var.a(i);
            if (setC.contains(strA)) {
                aVar.a(strA, p9Var.b(i));
            }
        }
        return aVar.a();
    }

    public static String a(char c, int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, c);
        return new String(cArr);
    }

    public static String a(hd hdVar) {
        if (hdVar.readByte() != 34) {
            throw new IllegalArgumentException();
        }
        hd hdVar2 = new hd();
        while (true) {
            long jC = hdVar.c(a);
            if (jC == -1) {
                return null;
            }
            if (hdVar.j(jC) == 34) {
                hdVar2.b(hdVar, jC);
                hdVar.readByte();
                return hdVar2.o();
            }
            if (hdVar.B() == jC + 1) {
                return null;
            }
            hdVar2.b(hdVar, jC);
            hdVar.readByte();
            hdVar2.b(hdVar, 1L);
        }
    }

    public static List<c9> a(p9 p9Var, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < p9Var.d(); i++) {
            if (str.equalsIgnoreCase(p9Var.a(i))) {
                a(arrayList, new hd().a(p9Var.b(i)));
            }
        }
        return arrayList;
    }

    public static void a(i9 i9Var, s9 s9Var, p9 p9Var) {
        if (i9Var == i9.a) {
            return;
        }
        List<h9> listA = h9.a(s9Var, p9Var);
        if (listA.isEmpty()) {
            return;
        }
        i9Var.a(s9Var, listA);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0081, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0081, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.util.List<com.huawei.hms.network.embedded.c9> r8, com.huawei.hms.network.embedded.hd r9) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.ob.a(java.util.List, com.huawei.hms.network.embedded.hd):void");
    }

    public static boolean a(ba baVar, p9 p9Var, z9 z9Var) {
        for (String str : d(baVar)) {
            if (!Objects.equals(p9Var.d(str), z9Var.b(str))) {
                return false;
            }
        }
        return true;
    }

    public static int b(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    public static String b(hd hdVar) {
        try {
            long jC = hdVar.c(b);
            if (jC == -1) {
                jC = hdVar.B();
            }
            if (jC != 0) {
                return hdVar.e(jC);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public static boolean b(ba baVar) {
        if (baVar.H().h().equals("HEAD")) {
            return false;
        }
        int iW = baVar.w();
        return (((iW >= 100 && iW < 200) || iW == 204 || iW == 304) && a(baVar) == -1 && !"chunked".equalsIgnoreCase(baVar.b(HttpHeaders.TRANSFER_ENCODING))) ? false : true;
    }

    public static boolean b(p9 p9Var) {
        return c(p9Var).contains(ProxyConfig.MATCH_ALL_SCHEMES);
    }

    public static Set<String> c(p9 p9Var) {
        Set<String> setEmptySet = Collections.emptySet();
        int iD = p9Var.d();
        for (int i = 0; i < iD; i++) {
            if (HttpHeaders.VARY.equalsIgnoreCase(p9Var.a(i))) {
                String strB = p9Var.b(i);
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strB.split(",")) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        return setEmptySet;
    }

    public static boolean c(ba baVar) {
        return b(baVar.y());
    }

    public static boolean c(hd hdVar) {
        boolean z = false;
        while (!hdVar.f()) {
            byte bJ = hdVar.j(0L);
            if (bJ != 44) {
                if (bJ != 32 && bJ != 9) {
                    break;
                }
                hdVar.readByte();
            } else {
                hdVar.readByte();
                z = true;
            }
        }
        return z;
    }

    public static Set<String> d(ba baVar) {
        return c(baVar.y());
    }

    public static p9 e(ba baVar) {
        return a(baVar.C().H().e(), baVar.y());
    }
}

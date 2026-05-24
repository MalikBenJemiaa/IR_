package com.huawei.hms.scankit.p;

import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: compiled from: C40Encoder.java */
/* JADX INFO: loaded from: classes4.dex */
class b0 implements m2 {
    b0() {
    }

    static void b(p2 p2Var, StringBuilder sb) {
        p2Var.a(a(sb, 0));
        sb.delete(0, 3);
    }

    public int a() {
        return 1;
    }

    @Override // com.huawei.hms.scankit.p.m2
    public void a(p2 p2Var) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!p2Var.i()) {
                break;
            }
            char c = p2Var.c();
            p2Var.f++;
            int iA = a(c, sb);
            int iA2 = p2Var.a() + ((sb.length() / 3) * 2);
            p2Var.c(iA2);
            int iA3 = p2Var.g().a() - iA2;
            if (!p2Var.i()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (iA3 < 2 || iA3 > 2)) {
                    iA = a(p2Var, sb, sb2, iA);
                }
                while (sb.length() % 3 == 1 && ((iA <= 3 && iA3 != 1) || iA > 3)) {
                    iA = a(p2Var, sb, sb2, iA);
                }
            } else if (sb.length() % 3 == 0 && n3.a(p2Var.d(), p2Var.f, a()) != a()) {
                p2Var.b(0);
                break;
            }
        }
        a(p2Var, sb);
    }

    private int a(p2 p2Var, StringBuilder sb, StringBuilder sb2, int i) {
        int length = sb.length();
        sb.delete(length - i, length);
        p2Var.f--;
        int iA = a(p2Var.c(), sb2);
        p2Var.k();
        return iA;
    }

    void a(p2 p2Var, StringBuilder sb) {
        int length = (sb.length() / 3) * 2;
        int length2 = sb.length() % 3;
        int iA = p2Var.a() + length;
        p2Var.c(iA);
        int iA2 = p2Var.g().a() - iA;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                b(p2Var, sb);
            }
            if (p2Var.i()) {
                p2Var.a((char) 254);
            }
        } else if (iA2 == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                b(p2Var, sb);
            }
            if (p2Var.i()) {
                p2Var.a((char) 254);
            }
            p2Var.f--;
        } else if (length2 == 0) {
            while (sb.length() >= 3) {
                b(p2Var, sb);
            }
            if (iA2 > 0 || p2Var.i()) {
                p2Var.a((char) 254);
            }
        } else {
            try {
                throw new IllegalStateException("Unexpected case. Please report!");
            } catch (Exception unused) {
                y3.b(Constants.EXCEPTION, "Exception");
            }
        }
        p2Var.b(0);
    }

    int a(char c, StringBuilder sb) {
        if (c == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
            return 1;
        }
        if (c >= 'A' && c <= 'Z') {
            sb.append((char) (c - '3'));
            return 1;
        }
        if (c < ' ') {
            sb.append((char) 0);
            sb.append(c);
            return 2;
        }
        if (c >= '!' && c <= '/') {
            sb.append((char) 1);
            sb.append((char) (c - '!'));
            return 2;
        }
        if (c >= ':' && c <= '@') {
            sb.append((char) 1);
            sb.append((char) (c - '+'));
            return 2;
        }
        if (c >= '[' && c <= '_') {
            sb.append((char) 1);
            sb.append((char) (c - 'E'));
            return 2;
        }
        if (c >= '`' && c <= 127) {
            sb.append((char) 2);
            sb.append((char) (c - '`'));
            return 2;
        }
        sb.append("\u0001\u001e");
        return a((char) (c - 128), sb) + 2;
    }

    private static String a(CharSequence charSequence, int i) {
        int iCharAt = (charSequence.charAt(i) * 1600) + (charSequence.charAt(i + 1) * com.huawei.hms.network.embedded.i6.j) + charSequence.charAt(i + 2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }
}

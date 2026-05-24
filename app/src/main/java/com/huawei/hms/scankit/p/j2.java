package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: EdifactEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
final class j2 implements m2 {
    j2() {
    }

    public int a() {
        return 4;
    }

    @Override // com.huawei.hms.scankit.p.m2
    public void a(p2 p2Var) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!p2Var.i()) {
                break;
            }
            a(p2Var.c(), sb);
            p2Var.f++;
            if (sb.length() >= 4) {
                p2Var.a(a(sb, 0));
                sb.delete(0, 4);
                if (n3.a(p2Var.d(), p2Var.f, a()) != a()) {
                    p2Var.b(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        a(p2Var, sb);
    }

    private static void a(p2 p2Var, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                return;
            }
            boolean z = true;
            if (length == 1) {
                p2Var.l();
                int iA = p2Var.g().a() - p2Var.a();
                int iF = p2Var.f();
                if (iF > iA) {
                    p2Var.c(p2Var.a() + 1);
                    iA = p2Var.g().a() - p2Var.a();
                }
                if (iF <= iA && iA <= 2) {
                    return;
                }
            }
            if (length <= 4) {
                int i = length - 1;
                String strA = a(charSequence, 0);
                if (p2Var.i() || i > 2) {
                    z = false;
                }
                if (i <= 2) {
                    p2Var.c(p2Var.a() + i);
                    if (p2Var.g().a() - p2Var.a() >= 3) {
                        p2Var.c(p2Var.a() + strA.length());
                        z = false;
                    }
                }
                if (z) {
                    p2Var.k();
                    p2Var.f -= i;
                } else {
                    p2Var.a(strA);
                }
                return;
            }
            throw new IllegalStateException("Count must not exceed 4");
        } finally {
            p2Var.b(0);
        }
    }

    private static void a(char c, StringBuilder sb) {
        if (c >= ' ' && c <= '?') {
            sb.append(c);
        } else if (c >= '@' && c <= '^') {
            sb.append((char) (c - '@'));
        } else {
            n3.a(c);
        }
    }

    private static String a(CharSequence charSequence, int i) {
        int length = charSequence.length() - i;
        if (length != 0) {
            int iCharAt = (charSequence.charAt(i) << 18) + ((length >= 2 ? charSequence.charAt(i + 1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(i + 2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(i + 3) : (char) 0);
            char c = (char) ((iCharAt >> 16) & 255);
            char c2 = (char) ((iCharAt >> 8) & 255);
            char c3 = (char) (iCharAt & 255);
            StringBuilder sb = new StringBuilder(3);
            sb.append(c);
            if (length >= 2) {
                sb.append(c2);
            }
            if (length >= 3) {
                sb.append(c3);
            }
            return sb.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }
}

package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: X12Encoder.java */
/* JADX INFO: loaded from: classes4.dex */
final class l7 extends b0 {
    l7() {
    }

    @Override // com.huawei.hms.scankit.p.b0
    public int a() {
        return 3;
    }

    @Override // com.huawei.hms.scankit.p.b0, com.huawei.hms.scankit.p.m2
    public void a(p2 p2Var) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!p2Var.i()) {
                break;
            }
            char c = p2Var.c();
            p2Var.f++;
            a(c, sb);
            if (sb.length() % 3 == 0) {
                b0.b(p2Var, sb);
                if (n3.a(p2Var.d(), p2Var.f, a()) != a()) {
                    p2Var.b(0);
                    break;
                }
            }
        }
        a(p2Var, sb);
    }

    @Override // com.huawei.hms.scankit.p.b0
    int a(char c, StringBuilder sb) {
        if (c == '\r') {
            sb.append((char) 0);
        } else if (c == ' ') {
            sb.append((char) 3);
        } else if (c == '*') {
            sb.append((char) 1);
        } else if (c == '>') {
            sb.append((char) 2);
        } else if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
        } else if (c >= 'A' && c <= 'Z') {
            sb.append((char) (c - '3'));
        } else {
            n3.a(c);
        }
        return 1;
    }

    @Override // com.huawei.hms.scankit.p.b0
    void a(p2 p2Var, StringBuilder sb) {
        p2Var.l();
        int iA = p2Var.g().a() - p2Var.a();
        p2Var.f -= sb.length();
        if (p2Var.f() > 1 || iA > 1 || p2Var.f() != iA) {
            p2Var.a((char) 254);
        }
        if (p2Var.e() < 0) {
            p2Var.b(0);
        }
    }
}

package com.huawei.hms.scankit.p;

import androidx.media3.extractor.ts.TsExtractor;

/* JADX INFO: compiled from: ASCIIEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
final class b implements m2 {
    b() {
    }

    public int a() {
        return 0;
    }

    @Override // com.huawei.hms.scankit.p.m2
    public void a(p2 p2Var) {
        if (n3.a(p2Var.d(), p2Var.f) >= 2) {
            p2Var.a(a(p2Var.d().charAt(p2Var.f), p2Var.d().charAt(p2Var.f + 1)));
            p2Var.f += 2;
            return;
        }
        char c = p2Var.c();
        int iA = n3.a(p2Var.d(), p2Var.f, a());
        if (iA == a()) {
            if (!n3.c(c)) {
                p2Var.a((char) (c + 1));
                p2Var.f++;
                return;
            } else {
                p2Var.a((char) 235);
                p2Var.a((char) (c - 127));
                p2Var.f++;
                return;
            }
        }
        if (iA == 1) {
            p2Var.a((char) 230);
            p2Var.b(1);
            return;
        }
        if (iA == 2) {
            p2Var.a((char) 239);
            p2Var.b(2);
            return;
        }
        if (iA == 3) {
            p2Var.a((char) 238);
            p2Var.b(3);
        } else if (iA == 4) {
            p2Var.a((char) 240);
            p2Var.b(4);
        } else {
            if (iA != 5) {
                throw new IllegalStateException("Illegal mode: " + iA);
            }
            p2Var.a((char) 231);
            p2Var.b(5);
        }
    }

    private static char a(char c, char c2) {
        if (n3.b(c) && n3.b(c2)) {
            return (char) (((c - '0') * 10) + (c2 - '0') + TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        }
        throw new IllegalArgumentException("not digits: " + c + c2);
    }
}

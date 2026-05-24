package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: BitMatrixParser.java */
/* JADX INFO: loaded from: classes4.dex */
final class t {
    private final s a;
    private g7 b;
    private x2 c;
    private boolean d;

    t(s sVar) throws a {
        int iC = sVar.c();
        if (iC < 21 || (iC & 3) != 1) {
            throw a.a();
        }
        this.a = sVar;
    }

    private int a(int i, int i2, int i3) {
        return this.d ? this.a.b(i2, i) : this.a.b(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    byte[] b() throws a {
        x2 x2VarC = c();
        g7 g7VarD = d();
        b1 b1Var = b1.values()[x2VarC.a()];
        int iC = this.a.c();
        b1Var.a(this.a, iC);
        s sVarA = g7VarD.a();
        byte[] bArr = new byte[g7VarD.e()];
        int i = iC - 1;
        boolean z = true;
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i2 == 6) {
                i2--;
            }
            for (int i6 = 0; i6 < iC; i6++) {
                int i7 = z ? i - i6 : i6;
                for (int i8 = 0; i8 < 2; i8++) {
                    int i9 = i2 - i8;
                    if (!sVarA.b(i9, i7)) {
                        i5++;
                        i4 <<= 1;
                        if (this.a.b(i9, i7)) {
                            i4 |= 1;
                        }
                        if (i5 == 8) {
                            bArr[i3] = (byte) i4;
                            i3++;
                            i4 = 0;
                            i5 = 0;
                        }
                    }
                }
            }
            z = !z;
            i2 -= 2;
        }
        if (i3 == g7VarD.e()) {
            return bArr;
        }
        throw a.a();
    }

    x2 c() throws a {
        x2 x2Var = this.c;
        if (x2Var != null) {
            return x2Var;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i = 0; i < 6; i++) {
            iA2 = a(i, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i2 = 5; i2 >= 0; i2--) {
            iA3 = a(8, i2, iA3);
        }
        int iC = this.a.c();
        int i3 = iC - 7;
        for (int i4 = iC - 1; i4 >= i3; i4--) {
            iA = a(8, i4, iA);
        }
        for (int i5 = iC - 8; i5 < iC; i5++) {
            iA = a(i5, 8, iA);
        }
        x2 x2VarA = x2.a(iA3, iA);
        this.c = x2VarA;
        if (x2VarA != null) {
            return x2VarA;
        }
        throw a.a();
    }

    g7 d() throws a {
        g7 g7Var = this.b;
        if (g7Var != null) {
            return g7Var;
        }
        int iC = this.a.c();
        int i = (iC - 17) / 4;
        if (i <= 6) {
            return g7.c(i);
        }
        int i2 = iC - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i3 = 5; i3 >= 0; i3--) {
            for (int i4 = iC - 9; i4 >= i2; i4--) {
                iA2 = a(i4, i3, iA2);
            }
        }
        g7 g7VarA = g7.a(iA2);
        if (g7VarA != null && g7VarA.d() == iC) {
            this.b = g7VarA;
            return g7VarA;
        }
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = iC - 9; i6 >= i2; i6--) {
                iA = a(i5, i6, iA);
            }
        }
        g7 g7VarA2 = g7.a(iA);
        if (g7VarA2 == null || g7VarA2.d() != iC) {
            throw a.a();
        }
        this.b = g7VarA2;
        return g7VarA2;
    }

    void e() {
        if (this.c == null) {
            return;
        }
        b1.values()[this.c.a()].a(this.a, this.a.c());
    }

    void a(boolean z) {
        this.b = null;
        this.c = null;
        this.d = z;
    }

    void a() {
        int i = 0;
        while (i < this.a.e()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.a.c(); i3++) {
                if (this.a.b(i, i3) != this.a.b(i3, i)) {
                    this.a.a(i3, i);
                    this.a.a(i, i3);
                }
            }
            i = i2;
        }
    }
}

package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: ErrorCorrection.java */
/* JADX INFO: loaded from: classes4.dex */
public final class r2 {
    private final f4 a = f4.f;

    public int a(int[] iArr, int i, int[] iArr2) throws a {
        g4 g4Var = new g4(this.a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int iA = g4Var.a(this.a.a(i2));
            iArr3[i - i2] = iA;
            if (iA != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        g4 g4VarA = this.a.a();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int iA2 = this.a.a((iArr.length - 1) - i3);
                f4 f4Var = this.a;
                g4VarA = g4VarA.b(new g4(f4Var, new int[]{f4Var.d(0, iA2), 1}));
            }
        }
        g4[] g4VarArrA = a(this.a.b(i, 1), new g4(this.a, iArr3), i);
        g4 g4Var2 = g4VarArrA[0];
        g4 g4Var3 = g4VarArrA[1];
        int[] iArrA = a(g4Var2);
        int[] iArrA2 = a(g4Var3, g4Var2, iArrA);
        for (int i4 = 0; i4 < iArrA.length; i4++) {
            int length = (iArr.length - 1) - this.a.c(iArrA[i4]);
            if (length < 0) {
                throw a.a();
            }
            iArr[length] = this.a.d(iArr[length], iArrA2[i4]);
        }
        return iArrA.length;
    }

    private g4[] a(g4 g4Var, g4 g4Var2, int i) throws a {
        if (g4Var.a() >= g4Var2.a()) {
            g4Var2 = g4Var;
            g4Var = g4Var2;
        }
        g4 g4VarC = this.a.c();
        g4 g4VarA = this.a.a();
        while (true) {
            g4 g4Var3 = g4VarA;
            g4 g4Var4 = g4VarC;
            g4VarC = g4Var3;
            if (g4Var.a() >= i / 2) {
                if (!g4Var.b()) {
                    g4 g4VarC2 = this.a.c();
                    int iB = this.a.b(g4Var.b(g4Var.a()));
                    while (g4Var2.a() >= g4Var.a() && !g4Var2.b()) {
                        int iA = g4Var2.a() - g4Var.a();
                        int iC = this.a.c(g4Var2.b(g4Var2.a()), iB);
                        g4VarC2 = g4VarC2.a(this.a.b(iA, iC));
                        g4Var2 = g4Var2.c(g4Var.a(iA, iC));
                    }
                    g4VarA = g4VarC2.b(g4VarC).c(g4Var4).c();
                    g4 g4Var5 = g4Var2;
                    g4Var2 = g4Var;
                    g4Var = g4Var5;
                } else {
                    throw a.a();
                }
            } else {
                int iB2 = g4VarC.b(0);
                if (iB2 != 0) {
                    int iB3 = this.a.b(iB2);
                    return new g4[]{g4VarC.c(iB3), g4Var.c(iB3)};
                }
                throw a.a();
            }
        }
    }

    private int[] a(g4 g4Var) throws a {
        int iA = g4Var.a();
        int[] iArr = new int[iA];
        int i = 0;
        for (int i2 = 1; i2 < this.a.b() && i < iA; i2++) {
            if (g4Var.a(i2) == 0) {
                iArr[i] = this.a.b(i2);
                i++;
            }
        }
        if (i == iA) {
            return iArr;
        }
        throw a.a();
    }

    private int[] a(g4 g4Var, g4 g4Var2, int[] iArr) {
        int iA = g4Var2.a();
        int[] iArr2 = new int[iA];
        for (int i = 1; i <= iA; i++) {
            iArr2[iA - i] = this.a.c(i, g4Var2.b(i));
        }
        g4 g4Var3 = new g4(this.a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int iB = this.a.b(iArr[i2]);
            iArr3[i2] = this.a.c(this.a.d(0, g4Var.a(iB)), this.a.b(g4Var3.a(iB)));
        }
        return iArr3;
    }
}

package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: ReedSolomonDecoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class w5 {
    private final z2 a;

    public w5(z2 z2Var) {
        this.a = z2Var;
    }

    public void a(int[] iArr, int i) throws a {
        a3 a3Var = new a3(this.a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            z2 z2Var = this.a;
            int iA = a3Var.a(z2Var.a(z2Var.a() + i2));
            iArr2[(i - 1) - i2] = iA;
            if (iA != 0) {
                z = false;
            }
        }
        if (z) {
            return;
        }
        a3[] a3VarArrA = a(this.a.b(i, 1), new a3(this.a, iArr2), i);
        a3 a3Var2 = a3VarArrA[0];
        a3 a3Var3 = a3VarArrA[1];
        int[] iArrA = a(a3Var2);
        int[] iArrA2 = a(a3Var3, iArrA);
        for (int i3 = 0; i3 < iArrA.length; i3++) {
            int length = (iArr.length - 1) - this.a.c(iArrA[i3]);
            if (length < 0) {
                throw a.a("Bad error location");
            }
            iArr[length] = z2.a(iArr[length], iArrA2[i3]);
        }
    }

    private a3[] a(a3 a3Var, a3 a3Var2, int i) throws a {
        if (a3Var.b() >= a3Var2.b()) {
            a3Var2 = a3Var;
            a3Var = a3Var2;
        }
        a3 a3VarD = this.a.d();
        a3 a3VarB = this.a.b();
        while (true) {
            a3 a3Var3 = a3VarB;
            a3 a3Var4 = a3VarD;
            a3VarD = a3Var3;
            if (a3Var.b() >= i / 2) {
                if (!a3Var.c()) {
                    a3 a3VarD2 = this.a.d();
                    int iB = this.a.b(a3Var.b(a3Var.b()));
                    while (a3Var2.b() >= a3Var.b() && !a3Var2.c()) {
                        int iB2 = a3Var2.b() - a3Var.b();
                        int iC = this.a.c(a3Var2.b(a3Var2.b()), iB);
                        a3VarD2 = a3VarD2.a(this.a.b(iB2, iC));
                        a3Var2 = a3Var2.a(a3Var.a(iB2, iC));
                    }
                    a3VarB = a3VarD2.c(a3VarD).a(a3Var4);
                    if (a3Var2.b() >= a3Var.b()) {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
                    }
                    a3 a3Var5 = a3Var2;
                    a3Var2 = a3Var;
                    a3Var = a3Var5;
                } else {
                    throw a.a("r_{i-1} was zero");
                }
            } else {
                int iB3 = a3VarD.b(0);
                if (iB3 != 0) {
                    int iB4 = this.a.b(iB3);
                    return new a3[]{a3VarD.c(iB4), a3Var.c(iB4)};
                }
                throw a.a("sigmaTilde(0) was zero");
            }
        }
    }

    private int[] a(a3 a3Var) throws a {
        int iB = a3Var.b();
        if (iB == 1) {
            return new int[]{a3Var.b(1)};
        }
        int[] iArr = new int[iB];
        int i = 0;
        for (int i2 = 1; i2 < this.a.c() && i < iB; i2++) {
            if (a3Var.a(i2) == 0) {
                iArr[i] = this.a.b(i2);
                i++;
            }
        }
        if (i == iB) {
            return iArr;
        }
        throw a.a("Error locator degree does not match number of roots");
    }

    private int[] a(a3 a3Var, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int iB = this.a.b(iArr[i]);
            int iC = 1;
            for (int i2 = 0; i2 < length; i2++) {
                if (i != i2) {
                    int iC2 = this.a.c(iArr[i2], iB);
                    iC = this.a.c(iC, (iC2 & 1) == 0 ? iC2 | 1 : iC2 & (-2));
                }
            }
            iArr2[i] = this.a.c(a3Var.a(iB), this.a.b(iC));
            if (this.a.a() != 0) {
                iArr2[i] = this.a.c(iArr2[i], iB);
            }
        }
        return iArr2;
    }
}

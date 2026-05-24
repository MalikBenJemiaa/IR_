package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: classes4.dex */
public final class w1 {
    private final s a;
    private final i7 b;

    public w1(s sVar) throws a {
        this.a = sVar;
        this.b = new i7(sVar);
    }

    private b6[] b(b6[] b6VarArr) {
        b6 b6Var = b6VarArr[0];
        b6 b6Var2 = b6VarArr[1];
        b6 b6Var3 = b6VarArr[3];
        b6 b6Var4 = b6VarArr[2];
        int iA = a(b6Var, b6Var2);
        int iA2 = a(b6Var2, b6Var3);
        int iA3 = a(b6Var3, b6Var4);
        int iA4 = a(b6Var4, b6Var);
        b6[] b6VarArr2 = {b6Var4, b6Var, b6Var2, b6Var3};
        if (iA > iA2) {
            b6VarArr2[0] = b6Var;
            b6VarArr2[1] = b6Var2;
            b6VarArr2[2] = b6Var3;
            b6VarArr2[3] = b6Var4;
            iA = iA2;
        }
        if (iA > iA3) {
            b6VarArr2[0] = b6Var2;
            b6VarArr2[1] = b6Var3;
            b6VarArr2[2] = b6Var4;
            b6VarArr2[3] = b6Var;
        } else {
            iA3 = iA;
        }
        if (iA3 > iA4) {
            b6VarArr2[0] = b6Var3;
            b6VarArr2[1] = b6Var4;
            b6VarArr2[2] = b6Var;
            b6VarArr2[3] = b6Var2;
        }
        return b6VarArr2;
    }

    private b6[] c(b6[] b6VarArr) {
        b6 b6Var = b6VarArr[0];
        b6 b6Var2 = b6VarArr[1];
        b6 b6Var3 = b6VarArr[2];
        b6 b6Var4 = b6VarArr[3];
        int iA = (a(b6Var, b6Var4) + 1) * 4;
        if (a(a(b6Var2, b6Var3, iA), b6Var) < a(a(b6Var3, b6Var2, iA), b6Var4)) {
            b6VarArr[0] = b6Var;
            b6VarArr[1] = b6Var2;
            b6VarArr[2] = b6Var3;
            b6VarArr[3] = b6Var4;
            return b6VarArr;
        }
        b6VarArr[0] = b6Var2;
        b6VarArr[1] = b6Var3;
        b6VarArr[2] = b6Var4;
        b6VarArr[3] = b6Var;
        return b6VarArr;
    }

    private b6[] d(b6[] b6VarArr) {
        b6 b6Var = b6VarArr[0];
        b6 b6Var2 = b6VarArr[1];
        b6 b6Var3 = b6VarArr[2];
        b6 b6Var4 = b6VarArr[3];
        int iA = a(b6Var, b6Var4) + 1;
        b6 b6VarA = a(b6Var, b6Var2, (a(b6Var3, b6Var4) + 1) * 4);
        b6 b6VarA2 = a(b6Var3, b6Var2, iA * 4);
        int iA2 = a(b6VarA, b6Var4);
        int i = iA2 + 1;
        int iA3 = a(b6VarA2, b6Var4);
        int i2 = iA3 + 1;
        if ((i & 1) == 1) {
            i = iA2 + 2;
        }
        if ((i2 & 1) == 1) {
            i2 = iA3 + 2;
        }
        float fB = (((b6Var.b() + b6Var2.b()) + b6Var3.b()) + b6Var4.b()) / 4.0f;
        float fC = (((b6Var.c() + b6Var2.c()) + b6Var3.c()) + b6Var4.c()) / 4.0f;
        b6 b6VarA3 = a(b6Var, fB, fC);
        b6 b6VarA4 = a(b6Var2, fB, fC);
        b6 b6VarA5 = a(b6Var3, fB, fC);
        b6 b6VarA6 = a(b6Var4, fB, fC);
        int i3 = i2 * 4;
        int i4 = i * 4;
        return new b6[]{a(a(b6VarA3, b6VarA4, i3), b6VarA6, i4), a(a(b6VarA4, b6VarA3, i3), b6VarA5, i4), a(a(b6VarA5, b6VarA6, i3), b6VarA4, i4), a(a(b6VarA6, b6VarA5, i3), b6VarA3, i4)};
    }

    public a2 a() throws a {
        int iMax;
        b6[] b6VarArrC = c(b(this.b.a()));
        b6 b6VarA = a(b6VarArrC);
        b6VarArrC[3] = b6VarA;
        if (b6VarA == null) {
            throw a.a();
        }
        b6[] b6VarArrD = d(b6VarArrC);
        b6 b6Var = b6VarArrD[0];
        b6 b6Var2 = b6VarArrD[1];
        b6 b6Var3 = b6VarArrD[2];
        b6 b6Var4 = b6VarArrD[3];
        int iA = a(b6Var, b6Var4);
        int i = iA + 1;
        int iA2 = a(b6Var3, b6Var4);
        int i2 = iA2 + 1;
        if ((i & 1) == 1) {
            i = iA + 2;
        }
        if ((i2 & 1) == 1) {
            i2 = iA2 + 2;
        }
        if (i * 4 >= i2 * 7 || i2 * 4 >= i * 7) {
            iMax = i;
        } else {
            iMax = Math.max(i, i2);
            i2 = iMax;
        }
        return new a2(a(this.a, b6Var, b6Var2, b6Var3, b6Var4, iMax, i2), new b6[]{b6Var, b6Var2, b6Var3, b6Var4});
    }

    private static b6 a(b6 b6Var, b6 b6Var2, int i) {
        float f = i + 1;
        return new b6(b6Var.b() + ((b6Var2.b() - b6Var.b()) / f), b6Var.c() + ((b6Var2.c() - b6Var.c()) / f));
    }

    private static b6 a(b6 b6Var, float f, float f2) {
        float fB = b6Var.b();
        float fC = b6Var.c();
        return new b6(fB < f ? fB - 1.0f : fB + 1.0f, fC < f2 ? fC - 1.0f : fC + 1.0f);
    }

    private b6 a(b6[] b6VarArr) {
        b6 b6Var = b6VarArr[0];
        b6 b6Var2 = b6VarArr[1];
        b6 b6Var3 = b6VarArr[2];
        b6 b6Var4 = b6VarArr[3];
        int iA = a(b6Var, b6Var4);
        b6 b6VarA = a(b6Var, b6Var2, (a(b6Var2, b6Var4) + 1) * 4);
        b6 b6VarA2 = a(b6Var3, b6Var2, (iA + 1) * 4);
        int iA2 = a(b6VarA, b6Var4);
        int iA3 = a(b6VarA2, b6Var4);
        float f = iA2 + 1;
        b6 b6Var5 = new b6(b6Var4.b() + ((b6Var3.b() - b6Var2.b()) / f), b6Var4.c() + ((b6Var3.c() - b6Var2.c()) / f));
        float f2 = iA3 + 1;
        b6 b6Var6 = new b6(b6Var4.b() + ((b6Var.b() - b6Var2.b()) / f2), b6Var4.c() + ((b6Var.c() - b6Var2.c()) / f2));
        if (!a(b6Var5)) {
            if (!a(b6Var6)) {
                return null;
            }
        } else if (!a(b6Var6) || a(b6VarA, b6Var5) + a(b6VarA2, b6Var5) > a(b6VarA, b6Var6) + a(b6VarA2, b6Var6)) {
            return b6Var5;
        }
        return b6Var6;
    }

    private boolean a(b6 b6Var) {
        return b6Var.b() >= 0.0f && b6Var.b() < ((float) this.a.e()) && b6Var.c() > 0.0f && b6Var.c() < ((float) this.a.c());
    }

    private static s a(s sVar, b6 b6Var, b6 b6Var2, b6 b6Var3, b6 b6Var4, int i, int i2) throws a {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return d3.a().a(sVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, b6Var.b(), b6Var.c(), b6Var4.b(), b6Var4.c(), b6Var3.b(), b6Var3.c(), b6Var2.b(), b6Var2.c());
    }

    private int a(b6 b6Var, b6 b6Var2) {
        int i;
        boolean z;
        w1 w1Var = this;
        int iB = (int) b6Var.b();
        int iC = (int) b6Var.c();
        int iB2 = (int) b6Var2.b();
        int iC2 = (int) b6Var2.c();
        boolean z2 = Math.abs(iC2 - iC) > Math.abs(iB2 - iB);
        if (!z2) {
            iC = iB;
            iB = iC;
            iC2 = iB2;
            iB2 = iC2;
        }
        int iAbs = Math.abs(iC2 - iC);
        int iAbs2 = Math.abs(iB2 - iB);
        int i2 = (-iAbs) / 2;
        int i3 = iB < iB2 ? 1 : -1;
        int i4 = iC < iC2 ? 1 : -1;
        boolean zB = w1Var.a.b(z2 ? iB : iC, z2 ? iC : iB);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (iC != iC2) {
            boolean zB2 = w1Var.a.b(z2 ? iB : iC, z2 ? iC : iB);
            i5++;
            if (zB2 != zB) {
                i = iC2;
                z = z2;
                if (i5 > Math.ceil(((double) i6) / 1.5d)) {
                    i7++;
                    i6 -= (i6 - i5) / i7;
                    zB = zB2;
                    i5 = 0;
                }
            } else {
                i = iC2;
                z = z2;
            }
            i2 += iAbs2;
            if (i2 > 0) {
                if (iB == iB2) {
                    return i7;
                }
                iB += i3;
                i2 -= iAbs;
            }
            iC += i4;
            w1Var = this;
            z2 = z;
            iC2 = i;
        }
        return i7;
    }
}

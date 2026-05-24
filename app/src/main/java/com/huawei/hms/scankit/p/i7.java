package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: WhiteRectangleDetector.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i7 {
    private final s a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;

    public i7(s sVar) throws a {
        this(sVar, 10, sVar.e() / 2, sVar.c() / 2);
    }

    private b6[] b(int[] iArr) throws a {
        int i = iArr[1] - iArr[0];
        b6 b6VarA = null;
        b6 b6VarA2 = null;
        for (int i2 = 1; b6VarA2 == null && i2 < i; i2++) {
            b6VarA2 = a(iArr[0], r6 - i2, r4 + i2, iArr[3]);
        }
        if (b6VarA2 == null) {
            throw a.a();
        }
        b6 b6VarA3 = null;
        for (int i3 = 1; b6VarA3 == null && i3 < i; i3++) {
            b6VarA3 = a(iArr[0], r8 + i3, r5 + i3, iArr[2]);
        }
        if (b6VarA3 == null) {
            throw a.a();
        }
        b6 b6VarA4 = null;
        for (int i4 = 1; b6VarA4 == null && i4 < i; i4++) {
            b6VarA4 = a(iArr[1], r10 + i4, r2 - i4, iArr[2]);
        }
        if (b6VarA4 == null) {
            throw a.a();
        }
        for (int i5 = 1; b6VarA == null && i5 < i; i5++) {
            b6VarA = a(iArr[1], r9 - i5, r3 - i5, iArr[3]);
        }
        if (b6VarA != null) {
            return a(b6VarA, b6VarA2, b6VarA4, b6VarA3);
        }
        throw a.a();
    }

    private void c(int[] iArr) {
        int i;
        boolean z = true;
        while (true) {
            if ((!z && iArr[9] == 1) || (i = iArr[0]) < 0) {
                return;
            }
            boolean zA = a(iArr[2], iArr[3], i, false);
            if (zA) {
                iArr[0] = iArr[0] - 1;
                iArr[5] = 1;
                iArr[9] = 1;
            } else if (iArr[9] != 1) {
                iArr[0] = iArr[0] - 1;
            }
            z = zA;
        }
    }

    private void d(int[] iArr) {
        int i;
        boolean zA = true;
        while (true) {
            if ((!zA && iArr[7] == 1) || (i = iArr[1]) >= this.c) {
                return;
            }
            zA = a(iArr[2], iArr[3], i, false);
            if (zA) {
                iArr[1] = iArr[1] + 1;
                iArr[5] = 1;
                iArr[7] = 1;
            } else if (iArr[7] != 1) {
                iArr[1] = iArr[1] + 1;
            }
        }
    }

    private void e(int[] iArr) {
        int i;
        boolean z = true;
        while (true) {
            if ((!z && iArr[10] == 1) || (i = iArr[2]) < 0) {
                return;
            }
            boolean zA = a(iArr[0], iArr[1], i, true);
            if (zA) {
                iArr[2] = iArr[2] - 1;
                iArr[5] = 1;
                iArr[10] = 1;
            } else if (iArr[10] != 1) {
                iArr[2] = iArr[2] - 1;
            }
            z = zA;
        }
    }

    public b6[] a() throws a {
        int[] iArr = {this.d, this.e, this.g, this.f, 0, 1, 0, 0, 0, 0, 0};
        while (true) {
            if (iArr[5] != 1) {
                break;
            }
            iArr[5] = 0;
            d(iArr);
            if (iArr[1] >= this.c) {
                iArr[4] = 1;
                break;
            }
            a(iArr);
            if (iArr[3] >= this.b) {
                iArr[4] = 1;
                break;
            }
            c(iArr);
            if (iArr[0] < 0) {
                iArr[4] = 1;
                break;
            }
            e(iArr);
            if (iArr[2] < 0) {
                iArr[4] = 1;
                break;
            }
            if (iArr[5] == 1) {
                iArr[6] = 1;
            }
        }
        if (iArr[4] == 1 || iArr[6] != 1) {
            throw a.a();
        }
        return b(iArr);
    }

    public i7(s sVar, int i, int i2, int i3) throws a {
        this.a = sVar;
        int iC = sVar.c();
        this.b = iC;
        int iE = sVar.e();
        this.c = iE;
        int i4 = i / 2;
        int i5 = i2 - i4;
        this.d = i5;
        int i6 = i2 + i4;
        this.e = i6;
        int i7 = i3 - i4;
        this.g = i7;
        int i8 = i3 + i4;
        this.f = i8;
        if (i7 < 0 || i5 < 0 || i8 >= iC || i6 >= iE) {
            throw a.a();
        }
    }

    private void a(int[] iArr) {
        int i;
        boolean z = true;
        while (true) {
            if ((!z && iArr[8] == 1) || (i = iArr[3]) >= this.b) {
                return;
            }
            boolean zA = a(iArr[0], iArr[1], i, true);
            if (zA) {
                iArr[3] = iArr[3] + 1;
                iArr[5] = 1;
                iArr[8] = 1;
            } else if (iArr[8] != 1) {
                iArr[3] = iArr[3] + 1;
            }
            z = zA;
        }
    }

    private b6 a(float f, float f2, float f3, float f4) {
        int iA = c4.a(c4.a(f, f2, f3, f4));
        float f5 = iA;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < iA; i++) {
            float f8 = i;
            int iA2 = c4.a((f8 * f6) + f);
            int iA3 = c4.a((f8 * f7) + f2);
            if (this.a.b(iA2, iA3)) {
                return new b6(iA2, iA3);
            }
        }
        return null;
    }

    private b6[] a(b6 b6Var, b6 b6Var2, b6 b6Var3, b6 b6Var4) {
        float fB = b6Var.b();
        float fC = b6Var.c();
        float fB2 = b6Var2.b();
        float fC2 = b6Var2.c();
        float fB3 = b6Var3.b();
        float fC3 = b6Var3.c();
        float fB4 = b6Var4.b();
        float fC4 = b6Var4.c();
        if (fB < this.c / 2.0f) {
            return new b6[]{new b6(fB4 - 1.0f, fC4 + 1.0f), new b6(fB2 + 1.0f, fC2 + 1.0f), new b6(fB3 - 1.0f, fC3 - 1.0f), new b6(fB + 1.0f, fC - 1.0f)};
        }
        return new b6[]{new b6(fB4 + 1.0f, fC4 + 1.0f), new b6(fB2 + 1.0f, fC2 - 1.0f), new b6(fB3 - 1.0f, fC3 + 1.0f), new b6(fB - 1.0f, fC - 1.0f)};
    }

    private boolean a(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.a.b(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.a.b(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }
}

package com.huawei.hms.scankit.p;

import kotlin.text.Typography;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: classes4.dex */
public final class v1 {
    private static final int[] g = {3808, 476, 2107, 1799};
    private final s a;
    private boolean b;
    private int c;
    private int d;
    private int e;
    private int f;

    /* JADX INFO: compiled from: Detector.java */
    static final class a {
        private final int a;
        private final int b;

        a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        b6 c() {
            return new b6(this.a, this.b);
        }

        public String toString() {
            return "<" + this.a + ' ' + this.b + Typography.greater;
        }

        int a() {
            return this.a;
        }

        int b() {
            return this.b;
        }
    }

    public v1(s sVar) {
        this.a = sVar;
    }

    private a b() {
        b6 b6VarC;
        b6 b6Var;
        b6 b6Var2;
        b6 b6Var3;
        b6 b6VarC2;
        b6 b6VarC3;
        b6 b6VarC4;
        b6 b6VarC5;
        try {
            b6[] b6VarArrA = new i7(this.a).a();
            b6Var2 = b6VarArrA[0];
            b6Var3 = b6VarArrA[1];
            b6Var = b6VarArrA[2];
            b6VarC = b6VarArrA[3];
        } catch (com.huawei.hms.scankit.p.a unused) {
            int iE = this.a.e() / 2;
            int iC = this.a.c() / 2;
            int i = iE + 7;
            int i2 = iC - 7;
            b6 b6VarC6 = a(new a(i, i2), false, 1, -1).c();
            int i3 = iC + 7;
            b6 b6VarC7 = a(new a(i, i3), false, 1, 1).c();
            int i4 = iE - 7;
            b6 b6VarC8 = a(new a(i4, i3), false, -1, 1).c();
            b6VarC = a(new a(i4, i2), false, -1, -1).c();
            b6Var = b6VarC8;
            b6Var2 = b6VarC6;
            b6Var3 = b6VarC7;
        }
        int iA = c4.a((((b6Var2.b() + b6VarC.b()) + b6Var3.b()) + b6Var.b()) / 4.0f);
        int iA2 = c4.a((((b6Var2.c() + b6VarC.c()) + b6Var3.c()) + b6Var.c()) / 4.0f);
        try {
            b6[] b6VarArrA2 = new i7(this.a, 15, iA, iA2).a();
            b6VarC2 = b6VarArrA2[0];
            b6VarC3 = b6VarArrA2[1];
            b6VarC4 = b6VarArrA2[2];
            b6VarC5 = b6VarArrA2[3];
        } catch (com.huawei.hms.scankit.p.a unused2) {
            int i5 = iA + 7;
            int i6 = iA2 - 7;
            b6VarC2 = a(new a(i5, i6), false, 1, -1).c();
            int i7 = iA2 + 7;
            b6VarC3 = a(new a(i5, i7), false, 1, 1).c();
            int i8 = iA - 7;
            b6VarC4 = a(new a(i8, i7), false, -1, 1).c();
            b6VarC5 = a(new a(i8, i6), false, -1, -1).c();
        }
        return new a(c4.a((((b6VarC2.b() + b6VarC5.b()) + b6VarC3.b()) + b6VarC4.b()) / 4.0f), c4.a((((b6VarC2.c() + b6VarC5.c()) + b6VarC3.c()) + b6VarC4.c()) / 4.0f));
    }

    public g a(boolean z) throws com.huawei.hms.scankit.p.a {
        b6[] b6VarArrA = a(b());
        if (z) {
            b6 b6Var = b6VarArrA[0];
            b6VarArrA[0] = b6VarArrA[2];
            b6VarArrA[2] = b6Var;
        }
        a(b6VarArrA);
        s sVar = this.a;
        int i = this.f;
        return new g(a(sVar, b6VarArrA[i % 4], b6VarArrA[(i + 1) % 4], b6VarArrA[(i + 2) % 4], b6VarArrA[(i + 3) % 4]), b(b6VarArrA), this.b, this.d, this.c);
    }

    private void a(b6[] b6VarArr) throws com.huawei.hms.scankit.p.a {
        long j;
        long j2;
        if (a(b6VarArr[0]) && a(b6VarArr[1]) && a(b6VarArr[2]) && a(b6VarArr[3])) {
            int i = this.e * 2;
            int[] iArr = {a(b6VarArr[0], b6VarArr[1], i), a(b6VarArr[1], b6VarArr[2], i), a(b6VarArr[2], b6VarArr[3], i), a(b6VarArr[3], b6VarArr[0], i)};
            this.f = a(iArr, i);
            long j3 = 0;
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = iArr[(this.f + i2) % 4];
                if (this.b) {
                    j = j3 << 7;
                    j2 = (i3 >> 1) & 127;
                } else {
                    j = j3 << 10;
                    j2 = ((i3 >> 2) & 992) + ((i3 >> 1) & 31);
                }
                j3 = j + j2;
            }
            int iA = a(j3, this.b);
            if (this.b) {
                this.c = (iA >> 6) + 1;
                this.d = (iA & 63) + 1;
                return;
            } else {
                this.c = (iA >> 11) + 1;
                this.d = (iA & 2047) + 1;
                return;
            }
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private b6[] b(b6[] b6VarArr) {
        return a(b6VarArr, this.e * 2, a());
    }

    private boolean b(a aVar, a aVar2, a aVar3, a aVar4) {
        a aVar5 = new a(aVar.a() - 3, aVar.b() + 3);
        a aVar6 = new a(aVar2.a() - 3, aVar2.b() - 3);
        a aVar7 = new a(aVar3.a() + 3, aVar3.b() - 3);
        a aVar8 = new a(aVar4.a() + 3, aVar4.b() + 3);
        int iB = b(aVar8, aVar5);
        return iB != 0 && b(aVar5, aVar6) == iB && b(aVar6, aVar7) == iB && b(aVar7, aVar8) == iB;
    }

    private int b(a aVar, a aVar2) {
        float fA = a(aVar, aVar2);
        float fA2 = (aVar2.a() - aVar.a()) / fA;
        float fB = (aVar2.b() - aVar.b()) / fA;
        float fA3 = aVar.a();
        float fB2 = aVar.b();
        boolean zB = this.a.b(aVar.a(), aVar.b());
        int iCeil = (int) Math.ceil(fA);
        int i = 0;
        for (int i2 = 0; i2 < iCeil; i2++) {
            fA3 += fA2;
            fB2 += fB;
            if (this.a.b(c4.a(fA3), c4.a(fB2)) != zB) {
                i++;
            }
        }
        float f = i / fA;
        if (f <= 0.1f || f >= 0.9f) {
            return (f <= 0.1f) == zB ? 1 : -1;
        }
        return 0;
    }

    private static int a(int[] iArr, int i) throws com.huawei.hms.scankit.p.a {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(g[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private static int a(long j, boolean z) throws com.huawei.hms.scankit.p.a {
        int i;
        int i2;
        if (z) {
            i = 7;
            i2 = 2;
        } else {
            i = 10;
            i2 = 4;
        }
        int i3 = i - i2;
        int[] iArr = new int[i];
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iArr[i4] = ((int) j) & 15;
            j >>= 4;
        }
        try {
            new w5(z2.k).a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return i5;
        } catch (com.huawei.hms.scankit.p.a unused) {
            throw com.huawei.hms.scankit.p.a.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private b6[] a(a aVar) throws com.huawei.hms.scankit.p.a {
        int i;
        int i2;
        int i3 = 1;
        this.e = 1;
        a aVar2 = aVar;
        a aVar3 = aVar2;
        a aVar4 = aVar3;
        a aVar5 = aVar4;
        boolean z = true;
        while (true) {
            if (this.e >= 9) {
                i = i3;
                break;
            }
            a aVarA = a(aVar5, z, i3, -1);
            a aVarA2 = a(aVar4, z, i3, i3);
            a aVarA3 = a(aVar3, z, -1, i3);
            a aVarA4 = a(aVar2, z, -1, -1);
            if (this.e > 2) {
                i = i3;
                double dA = (a(aVarA4, aVarA) * this.e) / (a(aVar2, aVar5) * (this.e + 2));
                if (dA < 0.75d || dA > 1.25d || !a(aVarA, aVarA2, aVarA3, aVarA4) || (!b(aVarA, aVarA2, aVarA3, aVarA4) && ((i2 = this.e) == 5 || i2 == 7))) {
                    break;
                }
            } else {
                i = i3;
            }
            z = !z;
            this.e++;
            aVar2 = aVarA4;
            aVar5 = aVarA;
            aVar4 = aVarA2;
            aVar3 = aVarA3;
            i3 = i;
        }
        int i4 = this.e;
        if (i4 != 5 && i4 != 7) {
            throw com.huawei.hms.scankit.p.a.a();
        }
        this.b = i4 == 5 ? i : 0;
        b6 b6Var = new b6(aVar5.a() + 0.5f, aVar5.b() - 0.5f);
        b6 b6Var2 = new b6(aVar4.a() + 0.5f, aVar4.b() + 0.5f);
        b6 b6Var3 = new b6(aVar3.a() - 0.5f, aVar3.b() + 0.5f);
        b6 b6Var4 = new b6(aVar2.a() - 0.5f, aVar2.b() - 0.5f);
        b6[] b6VarArr = new b6[4];
        b6VarArr[0] = b6Var;
        b6VarArr[i] = b6Var2;
        b6VarArr[2] = b6Var3;
        b6VarArr[3] = b6Var4;
        int i5 = this.e * 2;
        return a(b6VarArr, i5 - 3, i5);
    }

    private s a(s sVar, b6 b6Var, b6 b6Var2, b6 b6Var3, b6 b6Var4) throws com.huawei.hms.scankit.p.a {
        d3 d3VarA = d3.a();
        int iA = a();
        float f = iA / 2.0f;
        float f2 = this.e;
        float f3 = f - f2;
        float f4 = f + f2;
        return d3VarA.a(sVar, iA, iA, f3, f3, f4, f3, f4, f4, f3, f4, b6Var.b(), b6Var.c(), b6Var2.b(), b6Var2.c(), b6Var3.b(), b6Var3.c(), b6Var4.b(), b6Var4.c());
    }

    private int a(b6 b6Var, b6 b6Var2, int i) {
        float fA = a(b6Var, b6Var2);
        float f = fA / i;
        float fB = b6Var.b();
        float fC = b6Var.c();
        float fB2 = ((b6Var2.b() - b6Var.b()) * f) / fA;
        float fC2 = (f * (b6Var2.c() - b6Var.c())) / fA;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.a.b(c4.a((f2 * fB2) + fB), c4.a((f2 * fC2) + fC))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    private boolean a(a aVar, a aVar2, a aVar3, a aVar4) {
        a aVar5 = new a((int) Math.ceil((((aVar.a + aVar2.a) + aVar3.a) + aVar4.a) / 4.0f), (int) Math.ceil((((aVar.b + aVar2.b) + aVar3.b) + aVar4.b) / 4.0f));
        float fA = a(aVar5, aVar);
        float fA2 = a(aVar5, aVar2);
        float fA3 = a(aVar5, aVar3);
        float fA4 = a(aVar5, aVar4);
        double d = fA / fA2;
        if (d <= 0.75d || d >= 1.25d) {
            return false;
        }
        double d2 = fA / fA3;
        if (d2 <= 0.75d || d2 >= 1.25d) {
            return false;
        }
        double d3 = fA / fA4;
        return d3 > 0.75d && d3 < 1.25d;
    }

    private a a(a aVar, boolean z, int i, int i2) {
        int iA = aVar.a() + i;
        int iB = aVar.b();
        while (true) {
            iB += i2;
            if (!a(iA, iB) || this.a.b(iA, iB) != z) {
                break;
            }
            iA += i;
        }
        int i3 = iA - i;
        int i4 = iB - i2;
        while (a(i3, i4) && this.a.b(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (a(i5, i4) && this.a.b(i5, i4) == z) {
            i4 += i2;
        }
        return new a(i5, i4 - i2);
    }

    private static b6[] a(b6[] b6VarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float fB = b6VarArr[0].b() - b6VarArr[2].b();
        float fC = b6VarArr[0].c() - b6VarArr[2].c();
        float fB2 = (b6VarArr[0].b() + b6VarArr[2].b()) / 2.0f;
        float fC2 = (b6VarArr[0].c() + b6VarArr[2].c()) / 2.0f;
        float f2 = fB * f;
        float f3 = fC * f;
        b6 b6Var = new b6(fB2 + f2, fC2 + f3);
        b6 b6Var2 = new b6(fB2 - f2, fC2 - f3);
        float fB3 = b6VarArr[1].b() - b6VarArr[3].b();
        float fC3 = b6VarArr[1].c() - b6VarArr[3].c();
        float fB4 = (b6VarArr[1].b() + b6VarArr[3].b()) / 2.0f;
        float fC4 = (b6VarArr[1].c() + b6VarArr[3].c()) / 2.0f;
        float f4 = fB3 * f;
        float f5 = f * fC3;
        return new b6[]{b6Var, new b6(fB4 + f4, fC4 + f5), b6Var2, new b6(fB4 - f4, fC4 - f5)};
    }

    private boolean a(int i, int i2) {
        return i >= 0 && i < this.a.e() && i2 > 0 && i2 < this.a.c();
    }

    private boolean a(b6 b6Var) {
        return a(c4.a(b6Var.b()), c4.a(b6Var.c()));
    }

    private static float a(a aVar, a aVar2) {
        return c4.a(aVar.a(), aVar.b(), aVar2.a(), aVar2.b());
    }

    private static float a(b6 b6Var, b6 b6Var2) {
        return c4.a(b6Var.b(), b6Var.c(), b6Var2.b(), b6Var2.c());
    }

    private int a() {
        if (this.b) {
            return (this.c * 4) + 11;
        }
        int i = this.c;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }
}

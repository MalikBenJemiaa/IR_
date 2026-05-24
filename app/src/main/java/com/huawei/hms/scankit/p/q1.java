package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: DefaultGridSampler.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q1 extends d3 {
    @Override // com.huawei.hms.scankit.p.d3
    public s a(s sVar, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws a {
        return a(sVar, i, i2, l5.a(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16), false);
    }

    public s b(s sVar, int i, int i2, l5 l5Var) throws a {
        if (i <= 0 || i2 <= 0) {
            throw a.a();
        }
        s sVar2 = new s(i, i2);
        int i3 = i * 2;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i2; i4++) {
            float f = i4 + 0.5f;
            for (int i5 = 0; i5 < i3; i5 += 2) {
                fArr[i5] = (i5 / 2) + 0.5f;
                fArr[i5 + 1] = f;
            }
            if (c3.p && c3.m) {
                l5Var.b(fArr);
            } else {
                l5Var.a(fArr);
            }
            int iE = sVar.e();
            int iC = sVar.c();
            for (int i6 = 0; i6 < i3; i6 += 2) {
                try {
                    int i7 = (int) fArr[i6];
                    int i8 = (int) fArr[i6 + 1];
                    if (i7 < -1 || i7 > iE || i8 < -1 || i8 > iC) {
                        sVar2.c(i6 / 2, i4);
                    } else if (sVar.b(i7, i8)) {
                        sVar2.c(i6 / 2, i4);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw a.a();
                }
            }
        }
        return sVar2;
    }

    @Override // com.huawei.hms.scankit.p.d3
    public s a(s sVar, int i, int i2, l5 l5Var, boolean z) throws a {
        boolean z2 = c3.n;
        if ((z2 && z) || ((!z2 && !z) || c3.u)) {
            return b(sVar, i, i2, l5Var);
        }
        return a(sVar, i, i2, l5Var);
    }

    public s a(s sVar, int i, int i2, l5 l5Var) throws a {
        if (i > 0 && i2 > 0) {
            s sVar2 = new s(i, i2);
            int i3 = 0;
            int i4 = 0;
            while (i4 < i2) {
                int i5 = i3;
                while (i5 < i) {
                    float f = i5;
                    float f2 = (f - 0.2f) + 0.5f;
                    float f3 = i4;
                    float f4 = f3 + 0.5f;
                    float f5 = f + 0.2f + 0.5f;
                    float f6 = f + 0.5f;
                    float[] fArr = new float[10];
                    fArr[i3] = f2;
                    fArr[1] = f4;
                    fArr[2] = f5;
                    fArr[3] = f4;
                    fArr[4] = f6;
                    fArr[5] = (f3 - 0.2f) + 0.5f;
                    fArr[6] = f6;
                    fArr[7] = f3 + 0.2f + 0.5f;
                    fArr[8] = f6;
                    fArr[9] = f4;
                    if (c3.p && c3.m) {
                        l5Var.b(fArr);
                    } else {
                        l5Var.a(fArr);
                    }
                    int iE = sVar.e();
                    int iC = sVar.c();
                    int i6 = i3;
                    int i7 = i6;
                    while (i6 < 5) {
                        int i8 = i6 * 2;
                        try {
                            int i9 = (int) fArr[i8];
                            int i10 = (int) fArr[i8 + 1];
                            if (i9 >= -1 && i9 <= iE && i10 >= -1 && i10 <= iC) {
                                if (sVar.b(i9, i10)) {
                                    i7++;
                                }
                            }
                            i6++;
                        } catch (ArrayIndexOutOfBoundsException unused) {
                            throw a.a();
                        }
                    }
                    if (i7 >= 3) {
                        sVar2.c(i5, i4);
                    }
                    i5++;
                    i3 = 0;
                }
                i4++;
                i3 = 0;
            }
            return sVar2;
        }
        throw a.a();
    }
}

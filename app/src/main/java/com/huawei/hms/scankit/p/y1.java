package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.Map;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: classes4.dex */
public class y1 {
    private final s a;
    private c6 b;

    public y1(s sVar) {
        this.a = sVar;
    }

    private static l5 a(b6 b6Var, b6 b6Var2, b6 b6Var3, b6 b6Var4, b6 b6Var5, int i) {
        float fB;
        float fC;
        float fB2;
        float fC2;
        float f = i - 3.5f;
        if (b6Var4 != null) {
            fB = b6Var4.b();
            fC = b6Var4.c();
            fB2 = b6Var5.b();
            fC2 = b6Var5.c();
        } else {
            fB = (b6Var2.b() - b6Var.b()) + b6Var3.b();
            fC = (b6Var2.c() - b6Var.c()) + b6Var3.c();
            fB2 = f;
            fC2 = fB2;
        }
        return l5.a(3.5f, 3.5f, f, 3.5f, fB2, fC2, 3.5f, f, b6Var.b(), b6Var.c(), b6Var2.b(), b6Var2.c(), fB, fC, b6Var3.b(), b6Var3.c());
    }

    private float b(int i, int i2, int i3, int i4) {
        float fE;
        float fC;
        float fA = a(i, i2, i3, i4);
        int iE = i - (i3 - i);
        if (i == iE) {
            return Float.NaN;
        }
        int iC = 0;
        if (iE < 0) {
            fE = i / (i - iE);
            iE = 0;
        } else if (iE >= this.a.e()) {
            fE = ((this.a.e() - 1) - i) / (iE - i);
            iE = this.a.e() - 1;
        } else {
            fE = 1.0f;
        }
        float f = i2;
        int i5 = (int) (f - ((i4 - i2) * fE));
        if (i2 == i5) {
            return Float.NaN;
        }
        if (i5 < 0) {
            fC = f / (i2 - i5);
        } else if (i5 >= this.a.c()) {
            fC = ((this.a.c() - 1) - i2) / (i5 - i2);
            iC = this.a.c() - 1;
        } else {
            iC = i5;
            fC = 1.0f;
        }
        float fA2 = a(i, i2, (int) (i + ((iE - i) * fC)), iC);
        if (Math.max(fA, fA2) > ((double) Math.min(fA, fA2)) * 1.5d) {
            return Float.NaN;
        }
        return (fA + fA2) - 1.0f;
    }

    private static s a(s sVar, l5 l5Var, int i) throws a {
        return d3.a().a(sVar, i, i, l5Var, true);
    }

    private static int a(b6 b6Var, b6 b6Var2, b6 b6Var3, float f) throws a {
        int iA;
        int i;
        try {
            iA = ((c4.a(b6.a(b6Var, b6Var2) / f) + c4.a(b6.a(b6Var, b6Var3) / f)) / 2) + 7;
            i = iA & 3;
        } catch (a unused) {
            int iA2 = (((int) (b6.a(b6Var, b6Var2) / f)) + ((int) (b6.a(b6Var, b6Var3) / f))) / 2;
            iA = iA2 + 7;
            int i2 = iA & 3;
            if (i2 != 0) {
                if (i2 != 2) {
                    return i2 != 3 ? iA : iA2 + 9;
                }
            }
            return iA + 1;
        }
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    return iA;
                }
                throw a.a();
            }
            return iA - 1;
        }
        return iA + 1;
    }

    public final a2 a(Map<g1, ?> map) throws a {
        this.b = map == null ? null : (c6) map.get(g1.NEED_RESULT_POINT_CALLBACK);
        return a(new v2(this.a, this.b).b());
    }

    protected final a2 a(w2 w2Var) throws a {
        u2 u2VarB = w2Var.b();
        u2 u2VarC = w2Var.c();
        u2 u2VarA = w2Var.a();
        try {
            float fA = a(u2VarB, u2VarC, u2VarA);
            if (fA >= 1.0f) {
                return a(u2VarB, u2VarC, u2VarA, fA);
            }
            throw a.a();
        } catch (a unused) {
            float fE = ((u2VarB.e() + u2VarC.e()) + u2VarA.e()) / 3.0f;
            if (fE >= 1.0f) {
                return a(u2VarB, u2VarC, u2VarA, fE);
            }
            throw a.a();
        }
    }

    private a2 a(u2 u2Var, u2 u2Var2, u2 u2Var3, float f) throws a {
        int i;
        int iA;
        y1 y1Var;
        l5 l5Var;
        b6[] b6VarArr;
        int iA2 = a((b6) u2Var, (b6) u2Var2, (b6) u2Var3, f);
        c3.w.push(Integer.valueOf(iA2));
        g7 g7VarB = g7.b(iA2);
        if (c3.s && c3.c) {
            return a(u2Var, u2Var2, u2Var3, f, iA2);
        }
        int iD = g7VarB.d() - 7;
        int length = g7VarB.c().length;
        int i2 = length * length;
        d[] dVarArr = new d[i2];
        d[] dVarArr2 = new d[i2];
        d[] dVarArr3 = new d[2];
        if (g7VarB.c().length > 0) {
            i = length;
            iA = a(u2Var, u2Var2, u2Var3, f, iA2, g7VarB, dVarArr, dVarArr2, i, iD, dVarArr3);
        } else {
            i = length;
            iA = 0;
        }
        d dVar = dVarArr3[0];
        l5 l5VarA = a(u2Var, u2Var2, u2Var3, dVar, dVarArr3[1], iA2);
        if (c3.p && c3.m) {
            y1Var = this;
            l5Var = l5VarA;
            y1Var.a(l5Var, i, iA2, u2Var, u2Var2, u2Var3, dVarArr, iA, dVarArr2);
            iA2 = iA2;
        } else {
            y1Var = this;
            l5Var = l5VarA;
        }
        s sVarA = a(y1Var.a, l5Var, iA2);
        if (dVar == null) {
            b6VarArr = new b6[]{u2Var3, u2Var, u2Var2};
        } else {
            b6VarArr = new b6[]{u2Var3, u2Var, u2Var2, dVar};
        }
        float f2 = iA2;
        float[] fArr = {0.0f, 0.0f, f2, 0.0f, f2, f2, 0.0f, f2};
        l5Var.a(fArr);
        return new a2(sVarA, b6VarArr, new b6[]{y1Var.a(new b6(fArr[6], fArr[7])), y1Var.a(new b6(fArr[0], fArr[1], u2Var.d())), y1Var.a(new b6(fArr[2], fArr[3], u2Var2.d())), y1Var.a(new b6(fArr[4], fArr[5], u2Var3.d()))}, f);
    }

    private int a(u2 u2Var, u2 u2Var2, u2 u2Var3, float f, int i, g7 g7Var, d[] dVarArr, d[] dVarArr2, int i2, int i3, d[] dVarArr3) {
        int i4;
        int i5;
        float f2;
        float fB = (u2Var2.b() - u2Var.b()) + u2Var3.b();
        float fC = (u2Var2.c() - u2Var.c()) + u2Var3.c();
        float f3 = i3;
        float f4 = 3.0f / f3;
        float f5 = 1.0f - f4;
        int iB = (int) (u2Var.b() + ((fB - u2Var.b()) * f5));
        int iC = (int) (u2Var.c() + (f5 * (fC - u2Var.c())));
        if (c3.v[0] && i3 == 22) {
            i5 = 8;
            i4 = 2;
        } else {
            i4 = 4;
            i5 = 16;
        }
        for (int i6 = i4; i6 <= i5; i6 <<= 1) {
            try {
                dVarArr3[0] = a(f, iB, iC, i6);
                break;
            } catch (a unused) {
            }
        }
        float f6 = i - 6.5f;
        dVarArr3[1] = new d(f6, f6, u2Var3.e());
        d dVar = dVarArr3[0];
        if (dVar != null) {
            f2 = 3.0f;
            if (c4.a(iB, iC, dVar.b(), dVarArr3[0].c()) > f * 4.0f) {
                dVarArr3[0] = null;
            }
        } else {
            f2 = 3.0f;
        }
        if (dVarArr3[0] == null && i2 > 2) {
            int i7 = i2 - 2;
            dVarArr3[1] = new d(g7Var.c()[i7] + 0.5f, f6, u2Var3.e());
            int iC2 = (int) (u2Var3.c() - (f4 * (u2Var3.c() - u2Var.c())));
            int iB2 = (int) ((((g7Var.c()[i7] - f2) / f3) * (u2Var2.b() - u2Var.b())) + u2Var3.b());
            while (i4 <= i5) {
                try {
                    dVarArr3[0] = a(f, iB2, iC2, i4);
                    break;
                } catch (a unused2) {
                    i4 <<= 1;
                }
            }
            d dVar2 = dVarArr3[0];
            if (dVar2 != null && c4.a(iB2, iC2, dVar2.b(), dVarArr3[0].c()) > f * 4.0f) {
                dVarArr3[0] = null;
            }
        }
        if (c3.p && c3.m) {
            return a(g7Var, i3, u2Var2, u2Var, u2Var3, f, i2, 0, dVarArr, dVarArr2);
        }
        return 0;
    }

    private int a(g7 g7Var, int i, u2 u2Var, u2 u2Var2, u2 u2Var3, float f, int i2, int i3, d[] dVarArr, d[] dVarArr2) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = i2;
        int i9 = i3;
        int i10 = 0;
        while (i10 < i8) {
            if (i10 == 0) {
                i4 = i8 - 1;
                i5 = 1;
            } else {
                i4 = i8;
                i5 = 0;
            }
            int i11 = i10 != i8 + (-1) ? i5 : 1;
            float f2 = 3.0f;
            float f3 = i;
            float fB = (((g7Var.c()[i10] - 3.0f) * (u2Var.b() - u2Var2.b())) / f3) + u2Var2.b();
            float fC = (((g7Var.c()[i10] - 3.0f) * (u2Var.c() - u2Var2.c())) / f3) + u2Var2.c();
            while (i11 < i4) {
                int iC = (int) (fC - (((g7Var.c()[i11] - f2) * (u2Var2.c() - u2Var3.c())) / f3));
                int iB = (int) (fB - (((g7Var.c()[i11] - f2) * (u2Var2.b() - u2Var3.b())) / f3));
                int i12 = 4;
                int i13 = 4;
                while (true) {
                    if (i13 > i12) {
                        i6 = i10;
                        break;
                    }
                    int i14 = (i10 * i8) + i11;
                    try {
                        dVarArr[i14] = a(f, iB, iC, i13);
                        i7 = i9;
                    } catch (a unused) {
                        i7 = i9;
                    }
                    try {
                        i6 = i10;
                        try {
                            dVarArr2[i14] = new d(g7Var.c()[i10] + 0.5f, g7Var.c()[i11] + 0.5f, u2Var3.e());
                            i9 = i7 + 1;
                            break;
                        } catch (a unused2) {
                            continue;
                            i13 <<= 1;
                            i8 = i2;
                            i10 = i6;
                            i9 = i7;
                            i12 = 4;
                        }
                    } catch (a unused3) {
                        i6 = i10;
                    }
                    i13 <<= 1;
                    i8 = i2;
                    i10 = i6;
                    i9 = i7;
                    i12 = 4;
                }
                i11++;
                i8 = i2;
                i10 = i6;
                f2 = 3.0f;
            }
            i10++;
            i8 = i2;
        }
        return i9;
    }

    private void a(l5 l5Var, int i, int i2, u2 u2Var, u2 u2Var2, u2 u2Var3, d[] dVarArr, int i3, d[] dVarArr2) {
        int i4 = i3 + 3;
        int i5 = i4 * 2;
        float[] fArr = new float[i5];
        float[] fArr2 = new float[i5];
        fArr[0] = u2Var.b();
        fArr[1] = u2Var.c();
        fArr[2] = u2Var2.b();
        fArr[3] = u2Var2.c();
        fArr[4] = u2Var3.b();
        fArr[5] = u2Var3.c();
        fArr2[0] = 3.5f;
        fArr2[1] = 3.5f;
        float f = i2 - 3.5f;
        fArr2[2] = f;
        fArr2[3] = 3.5f;
        fArr2[4] = 3.5f;
        fArr2[5] = f;
        int i6 = 6;
        int i7 = 6;
        for (int i8 = 0; i8 < i * i; i8++) {
            d dVar = dVarArr[i8];
            if (dVar != null) {
                int i9 = i7 + 1;
                fArr[i7] = dVar.b();
                i7 += 2;
                fArr[i9] = dVarArr[i8].c();
                int i10 = i6 + 1;
                fArr2[i6] = dVarArr2[i8].b();
                i6 += 2;
                fArr2[i10] = dVarArr2[i8].c();
            }
        }
        float[] fArrQuadFitting = LoadOpencvJNIUtil.QuadFitting(fArr2, i4, fArr);
        if (fArrQuadFitting.length != 0) {
            l5Var.a(fArrQuadFitting[0], fArrQuadFitting[1], fArrQuadFitting[2], fArrQuadFitting[3], fArrQuadFitting[4], fArrQuadFitting[5], fArrQuadFitting[6], fArrQuadFitting[7], fArrQuadFitting[8], fArrQuadFitting[9], fArrQuadFitting[10], fArrQuadFitting[11], fArrQuadFitting[12], fArrQuadFitting[13]);
        }
    }

    private a2 a(u2 u2Var, u2 u2Var2, u2 u2Var3, float f, int i) {
        s sVar = new s(i, i);
        float f2 = i;
        float fC = this.a.c() / f2;
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                double d = ((double) fC) * 0.5d;
                int i4 = (int) (((double) (i3 * fC)) + d);
                int i5 = (int) (((double) (i2 * fC)) + d);
                if (i4 >= -1 && i4 <= this.a.e() && i5 >= -1 && i5 <= this.a.c()) {
                    if (this.a.b(i4, i5)) {
                        sVar.c(i3, i2);
                    }
                } else {
                    sVar.c(i3, i2);
                }
            }
        }
        b6[] b6VarArr = {u2Var3, u2Var, u2Var2};
        float[] fArr = {0.0f, 0.0f, f2, 0.0f, f2, f2, 0.0f, f2};
        a(u2Var, u2Var2, u2Var3, null, null, i).a(fArr);
        return new a2(sVar, b6VarArr, new b6[]{a(new b6(fArr[6], fArr[7])), a(new b6(fArr[0], fArr[1])), a(new b6(fArr[2], fArr[3])), a(new b6(fArr[4], fArr[5]))}, f);
    }

    protected final float a(b6 b6Var, b6 b6Var2, b6 b6Var3) {
        return (a(b6Var, b6Var2) + a(b6Var, b6Var3)) / 2.0f;
    }

    private float a(b6 b6Var, b6 b6Var2) {
        float fB = b((int) b6Var.b(), (int) b6Var.c(), (int) b6Var2.b(), (int) b6Var2.c());
        float fB2 = b((int) b6Var2.b(), (int) b6Var2.c(), (int) b6Var.b(), (int) b6Var.c());
        return Float.isNaN(fB) ? fB2 / 7.0f : Float.isNaN(fB2) ? fB / 7.0f : (fB + fB2) / 14.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0083, code lost:
    
        if (r15 != r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0089, code lost:
    
        return com.huawei.hms.scankit.p.c4.a(r5, r6, r1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008a, code lost:
    
        return Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float a(int r18, int r19, int r20, int r21) {
        /*
            r17 = this;
            int r0 = r21 - r19
            int r0 = java.lang.Math.abs(r0)
            int r1 = r20 - r18
            int r1 = java.lang.Math.abs(r1)
            r3 = 1
            if (r0 <= r1) goto L11
            r0 = r3
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L1d
            r4 = r18
            r1 = r19
            r6 = r20
            r5 = r21
            goto L25
        L1d:
            r1 = r18
            r4 = r19
            r5 = r20
            r6 = r21
        L25:
            int r7 = r5 - r1
            int r7 = java.lang.Math.abs(r7)
            int r8 = r6 - r4
            int r8 = java.lang.Math.abs(r8)
            int r9 = -r7
            r10 = 2
            int r9 = r9 / r10
            r11 = -1
            if (r1 >= r5) goto L39
            r12 = r3
            goto L3a
        L39:
            r12 = r11
        L3a:
            if (r4 >= r6) goto L3d
            r11 = r3
        L3d:
            int r5 = r5 + r12
            r13 = r1
            r14 = r4
            r15 = 0
        L41:
            if (r13 == r5) goto L80
            if (r0 == 0) goto L47
            r2 = r14
            goto L48
        L47:
            r2 = r13
        L48:
            if (r0 == 0) goto L4c
            r10 = r13
            goto L4d
        L4c:
            r10 = r14
        L4d:
            r16 = r0
            if (r15 != r3) goto L57
            r0 = r3
            r19 = r7
            r3 = r17
            goto L5c
        L57:
            r0 = 0
            r3 = r17
            r19 = r7
        L5c:
            com.huawei.hms.scankit.p.s r7 = r3.a
            boolean r2 = r7.b(r2, r10)
            if (r0 != r2) goto L6e
            r0 = 2
            if (r15 != r0) goto L6c
            float r0 = com.huawei.hms.scankit.p.c4.a(r13, r14, r1, r4)
            return r0
        L6c:
            int r15 = r15 + 1
        L6e:
            int r9 = r9 + r8
            if (r9 <= 0) goto L78
            if (r14 != r6) goto L75
            r0 = 2
            goto L83
        L75:
            int r14 = r14 + r11
            int r9 = r9 - r19
        L78:
            int r13 = r13 + r12
            r7 = r19
            r0 = r16
            r3 = 1
            r10 = 2
            goto L41
        L80:
            r3 = r17
            r0 = r10
        L83:
            if (r15 != r0) goto L8a
            float r0 = com.huawei.hms.scankit.p.c4.a(r5, r6, r1, r4)
            return r0
        L8a:
            r0 = 2143289344(0x7fc00000, float:NaN)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.y1.a(int, int, int, int):float");
    }

    protected final d a(float f, int i, int i2, float f2) throws a {
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        int iMin = Math.min(this.a.e() - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin >= f3) {
            int iMax2 = Math.max(0, i2 - i3);
            int iMin2 = Math.min(this.a.c() - 1, i2 + i3) - iMax2;
            if (iMin2 >= f3) {
                return new e(this.a, iMax, iMax2, iMin, iMin2, f, this.b).a();
            }
            throw a.a();
        }
        throw a.a();
    }

    private b6 a(b6 b6Var) {
        float fB = b6Var.b();
        float fC = b6Var.c();
        int iE = this.a.e() - 1;
        int iC = this.a.c() - 1;
        if (fB < 0.0f) {
            fB = 0.0f;
        }
        float f = iE;
        if (fB > f) {
            fB = f;
        }
        if (fC < 0.0f) {
            fC = 0.0f;
        }
        float f2 = iC;
        if (fC > f2) {
            fC = f2;
        }
        return new b6(fB, fC, b6Var.d());
    }
}

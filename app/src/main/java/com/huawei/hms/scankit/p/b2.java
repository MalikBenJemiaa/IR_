package com.huawei.hms.scankit.p;

import androidx.camera.video.AudioStats;
import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.List;

/* JADX INFO: compiled from: DetectorRotate.java */
/* JADX INFO: loaded from: classes4.dex */
public class b2 {
    private static m4 a;
    private static p b;

    public static List<z1> a(boolean z, p pVar, int i, boolean z2) {
        int iE = pVar.e();
        int iC = pVar.c();
        byte[] bArrB = pVar.a().c().b();
        m4 m4Var = new m4();
        a = m4Var;
        m4Var.a(z, bArrB, iC, iE, i, z2);
        return a.a;
    }

    public static boolean a(boolean z, p pVar, z1 z1Var) throws a {
        float fI;
        int iE = pVar.e();
        int iC = pVar.c();
        float[] fArr = {z1Var.j(), z1Var.k(), z1Var.f(), z1Var.c()};
        if (z) {
            z1Var.n = Math.max(z1Var.m(), z1Var.l());
            z1Var.o = Math.min(z1Var.m(), z1Var.l());
            fI = z1Var.i();
            if (z1Var.g() == 11.0f || z1Var.g() == 0.0f) {
                fI = 0.0f;
            }
            z1Var.v = Math.max(fArr[2], fArr[3]);
            z1Var.r = (int) Math.max(((double) fArr[0]) - (((double) fArr[2]) * 0.5d), AudioStats.AUDIO_AMPLITUDE_NONE);
            z1Var.s = (int) Math.max(((double) fArr[1]) - (((double) fArr[3]) * 0.5d), AudioStats.AUDIO_AMPLITUDE_NONE);
        } else {
            fI = z1Var.i();
            z1Var.v = Math.max(fArr[2], fArr[3]);
            z1Var.r = (int) z1Var.d();
            z1Var.s = (int) z1Var.e();
        }
        z1Var.p = Math.min(iE - z1Var.r, (int) fArr[2]);
        int iMin = Math.min(iC - z1Var.s, (int) fArr[3]);
        z1Var.q = iMin;
        int i = z1Var.p;
        if (i > 0 && iMin > 0) {
            p pVarA = pVar.a(z1Var.r, z1Var.s, i, iMin);
            b = pVarA;
            a(pVarA, fI, z1Var, fArr);
            return true;
        }
        throw a.a("crop_w <= 0 || crop_h <= 0");
    }

    private static void a(p pVar, float f, z1 z1Var, float[] fArr) {
        byte[] bArrB;
        float fMin;
        float fMax;
        float radians = (float) Math.toRadians(f);
        double d = radians;
        int iAbs = (int) ((((double) z1Var.p) * Math.abs(Math.sin(d))) + (((double) z1Var.q) * Math.abs(Math.cos(d))));
        int iAbs2 = (int) ((((double) z1Var.q) * Math.abs(Math.sin(d))) + (((double) z1Var.p) * Math.abs(Math.cos(d))));
        float[] fArr2 = z1Var.m;
        fArr2[0] = iAbs2 * 0.5f;
        fArr2[1] = iAbs * 0.5f;
        fArr2[2] = (iAbs2 - z1Var.p) * 0.5f;
        fArr2[3] = (iAbs - z1Var.q) * 0.5f;
        fArr2[4] = radians;
        if (!c3.b) {
            bArrB = LoadOpencvJNIUtil.removeMoirePattern(pVar.a().c().b(), z1Var.q, z1Var.p);
        } else {
            bArrB = pVar.a().c().b();
        }
        if (f == 0.0f) {
            z1Var.t = 0;
            z1Var.u = 0;
            int i = z1Var.p;
            int i2 = z1Var.q;
            z1Var.l = new p(new b3(new m5(bArrB, i, i2, 0, 0, i, i2, false)));
            return;
        }
        p pVar2 = new p(new b3(new m5(LoadOpencvJNIUtil.imageRotate(bArrB, z1Var.q, z1Var.p, iAbs, iAbs2, f, 1.0d), iAbs2, iAbs, 0, 0, iAbs2, iAbs, false)));
        if ((z1Var.g() == 3.0f || z1Var.g() == 4.0f) && pVar2.c() > pVar2.e()) {
            fMin = Math.min(fArr[2], fArr[3]);
            fMax = Math.max(fArr[2], fArr[3]);
        } else {
            fMin = Math.max(fArr[2], fArr[3]);
            fMax = Math.min(fArr[2], fArr[3]);
        }
        z1Var.t = (int) Math.max((((double) iAbs2) * 0.5d) - (((double) fMin) * 0.5d), AudioStats.AUDIO_AMPLITUDE_NONE);
        z1Var.u = (int) Math.max((((double) iAbs) * 0.5d) - (((double) fMax) * 0.5d), AudioStats.AUDIO_AMPLITUDE_NONE);
        z1Var.l = pVar2.a(z1Var.t, z1Var.u, Math.min(iAbs2 - z1Var.t, (int) fMin), Math.min(iAbs - z1Var.u, (int) fMax));
    }

    public static void a(s sVar, z5 z5Var, float f, z1 z1Var) {
        int iC;
        int iC2;
        b6[] b6VarArrJ = z5Var.j();
        float fMin = Math.min(b6VarArrJ[0].b(), b6VarArrJ[1].b());
        float fMax = Math.max(b6VarArrJ[0].b(), b6VarArrJ[1].b());
        float fC = b6VarArrJ[0].c();
        if (fMax > sVar.e() - 1) {
            fMax = sVar.e() - 1;
        }
        if (fC > sVar.c() - 1) {
            fC = sVar.c() - 1;
        }
        float f2 = fC;
        int iC3 = sVar.c();
        float f3 = fMax;
        try {
            int[] iArrA = a(sVar, b6VarArrJ, fMin, f3, f2, iC3, new int[iC3]);
            iC = iArrA[0];
            iC2 = iArrA[1];
        } catch (IndexOutOfBoundsException unused) {
            iC = (int) b6VarArrJ[0].c();
            iC2 = (int) b6VarArrJ[0].c();
        }
        float f4 = iC;
        float f5 = iC2;
        b6[] b6VarArr = {new b6(fMin, f4), new b6(f3, f4), new b6(f3, f5), new b6(fMin, f5)};
        if (z1Var != null) {
            a(b6VarArr, f, z1Var);
        }
        z5Var.a();
        z5Var.a(b6VarArr);
    }

    private static int[] a(s sVar, b6[] b6VarArr, float f, float f2, float f3, int i, int[] iArr) {
        int i2;
        int iC;
        int iC2;
        int i3 = (int) f;
        int i4 = i3;
        int i5 = 0;
        while (true) {
            i2 = ((int) f2) - 1;
            if (i4 >= i2) {
                break;
            }
            int i6 = (int) f3;
            boolean zB = sVar.b(i4, i6);
            i4++;
            if (sVar.b(i4, i6) ^ zB) {
                i5++;
            }
        }
        int i7 = 0;
        for (int i8 = 0; i8 < i; i8++) {
            int i9 = i3;
            int i10 = 0;
            while (i9 < i2) {
                boolean zB2 = sVar.b(i9, i8);
                i9++;
                if (zB2 ^ sVar.b(i9, i8)) {
                    i10++;
                }
            }
            float f4 = i5;
            if (i10 > 1.5f * f4) {
                i10 = 0;
            }
            if (i10 < f4 * 0.5f) {
                i10 = 0;
            }
            iArr[i8] = i10;
            if (i10 > i7) {
                i7 = i10;
            }
        }
        if (i7 > 0) {
            float[] fArr = new float[i];
            for (int i11 = 0; i11 < i; i11++) {
                fArr[i11] = iArr[i11] / i7;
            }
            float f5 = 0.0f;
            for (int i12 = 0; i12 < i; i12++) {
                f5 += fArr[i12];
            }
            float f6 = f5 / i;
            if (f6 > 1.0d) {
                f6 = 0.99f;
            }
            iC = (int) f3;
            iC2 = iC;
            while (true) {
                if (iC2 < 0) {
                    iC2 = 0;
                    break;
                }
                if (fArr[iC2] < f6) {
                    break;
                }
                iC2--;
            }
            while (true) {
                if (iC >= i) {
                    iC = 0;
                    break;
                }
                if (fArr[iC] < f6) {
                    break;
                }
                iC++;
            }
        } else {
            iC = 0;
            iC2 = 0;
        }
        if (iC2 == 0 && iC == 0) {
            iC2 = ((int) b6VarArr[0].c()) + (-10) < 0 ? 0 : ((int) b6VarArr[0].c()) - 10;
            iC = i - 1;
            if (((int) b6VarArr[0].c()) + 10 <= iC) {
                iC = ((int) b6VarArr[0].c()) + 10;
            }
        }
        return new int[]{iC2, iC};
    }

    private static b6 a(float f, float f2, z1 z1Var) {
        float[] fArr = z1Var.m;
        if (fArr != null && fArr.length == 5) {
            float f3 = -fArr[4];
            double d = f - fArr[0];
            double d2 = f3;
            double dCos = (d * Math.cos(d2)) + (((double) (f2 - z1Var.m[1])) * Math.sin(d2));
            float f4 = z1Var.m[0];
            int i = (int) (dCos + ((double) f4));
            int iSin = (int) ((((double) (-(f - f4))) * Math.sin(d2)) + (((double) (f2 - z1Var.m[1])) * Math.cos(d2)) + ((double) z1Var.m[1]));
            float[] fArr2 = z1Var.m;
            return new b6((i - fArr2[2]) + z1Var.r, (iSin - fArr2[3]) + z1Var.s);
        }
        return new b6(f, f2);
    }

    public static void a(b6[] b6VarArr, float f, z1 z1Var) {
        if (z1Var == null || b6VarArr == null) {
            return;
        }
        for (int i = 0; i < b6VarArr.length; i++) {
            b6VarArr[i] = a((b6VarArr[i].b() * f) + z1Var.t, (b6VarArr[i].c() * f) + z1Var.u, z1Var);
        }
    }
}

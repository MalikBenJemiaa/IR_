package com.huawei.hms.scankit.p;

import androidx.camera.video.AudioStats;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.Collection;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: compiled from: TwoDimDecoder.java */
/* JADX INFO: loaded from: classes4.dex */
public class q6 {
    public static byte[] a(p pVar, Map<g1, Object> map, z5 z5Var, int[] iArr, double[] dArr) throws a {
        if (pVar == null) {
            return null;
        }
        Collection collection = map != null ? (Collection) map.get(g1.POSSIBLE_FORMATS) : null;
        if ((collection != null && !collection.contains(BarcodeFormat.QR_CODE) && !collection.contains(BarcodeFormat.PDF_417)) || z5Var == null || z5Var.k() != null) {
            iArr[0] = pVar.e();
            iArr[1] = pVar.c();
            return pVar.d();
        }
        if (collection != null) {
            collection.clear();
            g1 g1Var = g1.POSSIBLE_FORMATS;
            map.remove(g1Var);
            collection.add(z5Var.c());
            map.put(g1Var, collection);
        } else if (map != null) {
            g1 g1Var2 = g1.POSSIBLE_FORMATS;
            map.remove(g1Var2);
            Vector vector = new Vector();
            vector.add(z5Var.c());
            map.put(g1Var2, vector);
        }
        float f = 3.0f / c3.i;
        if (f < 1.0f) {
            f = 1.0f;
        }
        dArr[5] = f;
        return a(pVar, z5Var.j(), dArr, iArr);
    }

    private static byte[] a(p pVar, b6[] b6VarArr, double[] dArr, int[] iArr) throws a {
        if (b6VarArr == null) {
            iArr[0] = pVar.e();
            iArr[1] = pVar.c();
            return pVar.d();
        }
        int iE = pVar.e();
        int iB = iE;
        int iC = pVar.c();
        int iB2 = 0;
        int iC2 = 0;
        for (b6 b6Var : b6VarArr) {
            if (b6Var != null) {
                if (((int) b6Var.b()) < iB) {
                    iB = (int) b6Var.b();
                }
                if (((int) b6Var.c()) < iC) {
                    iC = (int) b6Var.c();
                }
                if (((int) b6Var.b()) > iB2) {
                    iB2 = (int) b6Var.b();
                }
                if (((int) b6Var.c()) > iC2) {
                    iC2 = (int) b6Var.c();
                }
            }
        }
        return a(b6VarArr, pVar, iArr, Math.max(iB2 - iB, iC2 - iC), dArr);
    }

    private static byte[] a(b6[] b6VarArr, p pVar, int[] iArr, float f, double[] dArr) throws a {
        float fB = b6VarArr[0].b();
        float fB2 = b6VarArr[1].b();
        float fB3 = b6VarArr[2].b();
        float fC = b6VarArr[0].c();
        float fC2 = b6VarArr[1].c();
        float fC3 = b6VarArr[2].c();
        if (fB >= 0.0f && fB2 >= 0.0f && fB3 >= 0.0f && fC >= 0.0f && fC2 >= 0.0f && fC3 >= 0.0f && fB <= pVar.e() && fB2 <= pVar.e() && fB3 <= pVar.e() && fC <= pVar.c() && fC2 <= pVar.c() && fC3 <= pVar.c()) {
            int i = ((int) (fC + fC3)) / 2;
            int i2 = (int) ((((int) (fB + fB3)) / 2) - f);
            if (i2 < 0) {
                i2 = 0;
            }
            int i3 = (int) (i - f);
            if (i3 < 0) {
                i3 = 0;
            }
            int iC = ((int) f) * 2;
            int iE = i2 + iC <= pVar.e() ? iC : pVar.e() - i2;
            if (i3 + iC > pVar.c()) {
                iC = pVar.c() - i3;
            }
            p pVarA = pVar.a(i2, i3, iE, iC);
            double degrees = dArr[0] + Math.toDegrees(a(b6VarArr[0], b6VarArr[1])) + 90.0d;
            dArr[0] = degrees;
            dArr[1] = i2;
            dArr[2] = i3;
            double d = iE;
            dArr[3] = d;
            double d2 = iC;
            dArr[4] = d2;
            double radians = Math.toRadians(degrees);
            int iAbs = (int) (((Math.abs(Math.sin(radians)) * d) + (Math.abs(Math.cos(radians)) * d2)) * dArr[5]);
            int iAbs2 = (int) (((d2 * Math.abs(Math.sin(radians))) + (d * Math.abs(Math.cos(radians)))) * dArr[5]);
            iArr[0] = iAbs2;
            iArr[1] = iAbs;
            byte[] bArrImageRotate = LoadOpencvJNIUtil.imageRotate(pVarA.d(), pVarA.c(), pVarA.e(), iAbs, iAbs2, (float) dArr[0], dArr[5]);
            if (bArrImageRotate != null) {
                return bArrImageRotate;
            }
            iArr[0] = pVar.e();
            iArr[1] = pVar.c();
            return pVar.d();
        }
        iArr[0] = pVar.e();
        iArr[1] = pVar.c();
        throw a.a();
    }

    public static double a(b6 b6Var, b6 b6Var2) {
        return Math.atan2(b6Var2.c() - b6Var.c(), b6Var2.b() - b6Var.b());
    }

    public static b6[] a(b6[] b6VarArr, int i, int i2, double[] dArr) {
        double d;
        double d2;
        b6[] b6VarArr2 = b6VarArr;
        if (b6VarArr2 == null) {
            return null;
        }
        double d3 = dArr[3];
        double d4 = AudioStats.AUDIO_AMPLITUDE_NONE;
        int i3 = d3 != AudioStats.AUDIO_AMPLITUDE_NONE ? (int) d3 : i;
        double d5 = dArr[4];
        int i4 = d5 != AudioStats.AUDIO_AMPLITUDE_NONE ? (int) d5 : i2;
        double d6 = dArr[5];
        b6[] b6VarArr3 = new b6[b6VarArr2.length];
        int i5 = 0;
        double radians = Math.toRadians(dArr[0]);
        double dCos = Math.cos(radians) * d6;
        double dSin = Math.sin(radians) * d6;
        double d7 = i4;
        double d8 = i3;
        double dAbs = (((Math.abs(dSin) - dSin) * d7) + ((Math.abs(dCos) - dCos) * d8)) / 2.0d;
        double d9 = -dSin;
        double dAbs2 = ((d7 * (Math.abs(dCos) - dCos)) + ((Math.abs(dSin) + dSin) * d8)) / 2.0d;
        while (i5 < b6VarArr2.length) {
            b6 b6Var = b6VarArr2[i5];
            if (b6Var != null) {
                d2 = d4;
                d = d9;
                double dB = (((((double) b6Var.b()) - dAbs) * dCos) + ((dAbs2 - ((double) b6Var.c())) * dSin)) / ((dCos * dCos) - (dSin * d));
                b6VarArr3[i5] = new b6(Math.round(dB) + ((long) ((int) dArr[1])), Math.round(dSin == d2 ? (((double) b6Var.c()) - dAbs2) / dCos : ((((double) b6Var.b()) - dAbs) - (dCos * dB)) / dSin) + ((long) ((int) dArr[2])));
            } else {
                d = d9;
                d2 = d4;
                b6VarArr3[i5] = null;
            }
            i5++;
            b6VarArr2 = b6VarArr;
            d4 = d2;
            d9 = d;
        }
        return b6VarArr3;
    }
}

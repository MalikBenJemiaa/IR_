package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: ITFReader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class t3 extends p4 {
    private static final int[] c = {6, 8, 10, 12, 14};
    private static final int[] d = {1, 1, 1, 1};
    private static final int[][] e = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};
    public static final int[][] f = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};
    private int a = -1;
    private int b = -1;

    private int[] b(r rVar) throws a {
        int iC = c(rVar);
        while (true) {
            int[] iArrC = c(rVar, iC, d);
            int i = iArrC[1];
            int i2 = iArrC[0];
            this.a = (i - i2) / 4;
            if (a(rVar, i2)) {
                return iArrC;
            }
            iC = iArrC[2];
        }
    }

    private static int c(r rVar) throws a {
        int iE = rVar.e();
        int iC = rVar.c(0);
        if (iC != iE) {
            return iC;
        }
        throw a.a();
    }

    @Override // com.huawei.hms.scankit.p.p4
    public z5 a(int i, r rVar, Map<g1, ?> map) throws a {
        boolean z;
        int[] iArrB = b(rVar);
        int[] iArrA = a(rVar);
        StringBuilder sb = new StringBuilder(20);
        a(rVar, iArrB[1], iArrA[0], sb);
        String string = sb.toString();
        int[] iArr = c;
        int length = string.length();
        int length2 = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length2) {
                z = false;
                break;
            }
            int i4 = iArr[i2];
            if (length == i4) {
                z = true;
                break;
            }
            if (i4 > i3) {
                i3 = i4;
            }
            i2++;
        }
        if (!z && length > i3) {
            z = true;
        }
        if (!z) {
            throw a.a();
        }
        float f2 = i;
        return new z5(string, null, new b6[]{new b6(iArrB[0], f2), new b6(iArrA[1], f2)}, BarcodeFormat.ITF);
    }

    private int[] c(r rVar, int i, int[] iArr) throws a {
        int i2;
        int i3;
        int i4;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iE = rVar.e();
        int i5 = 0;
        int i6 = i;
        int i7 = i6;
        boolean z = false;
        int i8 = 0;
        while (i6 < iE) {
            if (rVar.b(i6) == z) {
                if (i8 == length - 1) {
                    int[] iArr3 = (int[]) iArr2.clone();
                    Arrays.sort(iArr3);
                    int i9 = iArr3[i5];
                    double d2 = ((double) (iArr3[1] + i9)) * 0.5d;
                    i4 = 1;
                    int i10 = iArr3[2];
                    int i11 = iArr3[3];
                    int i12 = i5;
                    int i13 = i6;
                    if ((((double) (i10 + i11)) * 0.5d) / d2 < 4.0d && (((double) i11) * 1.0d) / ((double) i9) <= 3.0d) {
                        int[] iArr4 = new int[10];
                        p4.a(rVar, i13, iArr4);
                        this.b = -1;
                        for (int i14 = i12; i14 < 10; i14++) {
                            int i15 = iArr4[i14];
                            if (i15 > this.b) {
                                this.b = i15;
                            }
                        }
                        return new int[]{i7, i13, iArr2[i12] + i7 + iArr2[1]};
                    }
                    i3 = i13;
                    i7 += iArr2[i12] + iArr2[1];
                    int i16 = i8 - 1;
                    i2 = i12;
                    System.arraycopy(iArr2, 2, iArr2, i2, i16);
                    iArr2[i16] = i2;
                    iArr2[i8] = i2;
                    i8--;
                } else {
                    i2 = i5;
                    i3 = i6;
                    i4 = 1;
                    i8++;
                }
                iArr2[i8] = i4;
                z = !z;
            } else if (i8 >= 0 && i8 < length) {
                iArr2[i8] = iArr2[i8] + 1;
                i2 = i5;
                i3 = i6;
            } else {
                throw a.a();
            }
            i6 = i3 + 1;
            i5 = i2;
        }
        throw a.a();
    }

    private int[] b(r rVar, int i, int[] iArr) throws a {
        int i2;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iE = rVar.e();
        int i3 = i;
        int i4 = i3;
        boolean z = false;
        int i5 = 0;
        while (i3 < iE) {
            if (rVar.b(i3) == z) {
                if (i5 != length - 1) {
                    i2 = 1;
                    i5++;
                } else if (Math.min(iArr2[0], iArr2[1]) != 0 && Math.max(iArr2[0], iArr2[1]) != 0) {
                    float fMax = Math.max(iArr2[0], iArr2[1]) / Math.min(iArr2[0], iArr2[1]);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    float f2 = (iArr2[2] * 2.0f) / (i6 + i7);
                    i2 = 1;
                    if (fMax <= 3.0f && f2 > 1.5d && f2 < 4.0f) {
                        return new int[]{i4, i3, i6 + i4 + i7};
                    }
                    i4 += i6 + i7;
                    int i8 = i5 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i8);
                    iArr2[i8] = 0;
                    iArr2[i5] = 0;
                    i5--;
                } else {
                    throw a.a();
                }
                iArr2[i5] = i2;
                z = !z;
            } else if (i5 >= 0 && i5 < length) {
                iArr2[i5] = iArr2[i5] + 1;
            } else {
                throw a.a();
            }
            i3++;
        }
        throw a.a();
    }

    private static void a(r rVar, int i, int i2, StringBuilder sb) throws a {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            p4.a(rVar, i, iArr);
            int i3 = -1;
            int i4 = 10000;
            for (int i5 = 0; i5 < 10; i5++) {
                int i6 = iArr[i5];
                if (i3 <= i6) {
                    i3 = i6;
                }
                if (i4 >= i6) {
                    i4 = i6;
                }
            }
            if (i3 / i4 <= 8) {
                for (int i7 = 0; i7 < 5; i7++) {
                    int i8 = i7 * 2;
                    iArr2[i7] = iArr[i8];
                    iArr3[i7] = iArr[i8 + 1];
                }
                sb.append((char) (b(iArr2) + 48));
                sb.append((char) (b(iArr3) + 48));
                for (int i9 = 0; i9 < 10; i9++) {
                    i += iArr[i9];
                }
            } else {
                throw a.a();
            }
        }
        if (i != i2) {
            throw a.a();
        }
    }

    private static int b(int[] iArr) throws a {
        int length = f.length;
        float f2 = 0.3f;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            float fA = p4.a(iArr, f[i2], 0.75f);
            if (fA < f2) {
                i = i2;
                f2 = fA;
            } else if (Math.abs(fA - f2) < 1.0E-7d) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw a.a();
    }

    private boolean a(r rVar, int i) {
        int i2 = this.a * 10;
        int i3 = (int) (((double) this.b) * 1.5d);
        if (i2 < i3) {
            i2 = i3;
        }
        for (int i4 = i - 1; i2 > 0 && i4 >= 0 && !rVar.b(i4); i4--) {
            i2--;
        }
        return i2 == 0;
    }

    private int[] a(r rVar) throws a {
        try {
            rVar.h();
            int iC = c(rVar);
            while (true) {
                int[] iArrB = b(rVar, iC, e[0]);
                if (a(rVar, iArrB[0])) {
                    int i = iArrB[0];
                    iArrB[0] = rVar.e() - iArrB[1];
                    iArrB[1] = rVar.e() - i;
                    return iArrB;
                }
                iC = iArrB[2];
            }
        } finally {
            rVar.h();
        }
    }
}

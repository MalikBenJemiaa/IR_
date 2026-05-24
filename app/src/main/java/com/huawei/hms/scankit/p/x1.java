package com.huawei.hms.scankit.p;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: classes4.dex */
public final class x1 {
    private static final int[] a = {0, 4, 1, 5};
    private static final int[] b = {6, 2, 7, 3};
    private static final int[] c = {8, 1, 1, 1, 1, 1, 1, 3};
    private static final int[] d = {7, 1, 1, 3, 1, 1, 1, 2, 1};
    private static boolean e = false;

    public static w4 a(p pVar, Map<g1, ?> map, boolean z) throws a {
        s sVarB = pVar.b();
        a(false);
        List<b6[]> listA = a(z, sVarB);
        if (listA.isEmpty()) {
            sVarB = sVarB.clone();
            sVarB.f();
            listA = a(z, sVarB);
            a(true);
        }
        return new w4(sVarB, listA);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r4 != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        r3 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r3.hasNext() == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        r4 = (com.huawei.hms.scankit.p.b6[]) r3.next();
        r7 = r4[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r7 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r2 = (int) java.lang.Math.max(r2, r7.c());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        r4 = r4[3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r4 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r2 = java.lang.Math.max(r2, (int) r4.c());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<com.huawei.hms.scankit.p.b6[]> a(boolean r8, com.huawei.hms.scankit.p.s r9) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r1
            r3 = r2
        L8:
            r4 = r3
        L9:
            int r5 = r9.c()
            if (r2 >= r5) goto L79
            com.huawei.hms.scankit.p.b6[] r3 = a(r9, r2, r3)
            r5 = r3[r1]
            r6 = 1
            if (r5 != 0) goto L50
            r5 = 3
            r7 = r3[r5]
            if (r7 != 0) goto L50
            if (r4 != 0) goto L20
            goto L79
        L20:
            java.util.Iterator r3 = r0.iterator()
        L24:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4c
            java.lang.Object r4 = r3.next()
            com.huawei.hms.scankit.p.b6[] r4 = (com.huawei.hms.scankit.p.b6[]) r4
            r7 = r4[r6]
            if (r7 == 0) goto L3e
            float r2 = (float) r2
            float r7 = r7.c()
            float r2 = java.lang.Math.max(r2, r7)
            int r2 = (int) r2
        L3e:
            r4 = r4[r5]
            if (r4 == 0) goto L24
            float r4 = r4.c()
            int r4 = (int) r4
            int r2 = java.lang.Math.max(r2, r4)
            goto L24
        L4c:
            int r2 = r2 + 5
            r3 = r1
            goto L8
        L50:
            r0.add(r3)
            if (r8 != 0) goto L56
            goto L79
        L56:
            r2 = 2
            r4 = r3[r2]
            if (r4 == 0) goto L67
            float r4 = r4.b()
            int r4 = (int) r4
            r2 = r3[r2]
            float r2 = r2.c()
            goto L75
        L67:
            r2 = 4
            r4 = r3[r2]
            float r4 = r4.b()
            int r4 = (int) r4
            r2 = r3[r2]
            float r2 = r2.c()
        L75:
            int r2 = (int) r2
            r3 = r4
            r4 = r6
            goto L9
        L79:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.x1.a(boolean, com.huawei.hms.scankit.p.s):java.util.List");
    }

    private static b6[] a(s sVar, int i, int i2) {
        int iC = sVar.c();
        int iE = sVar.e();
        b6[] b6VarArr = new b6[8];
        int iC2 = i;
        int i3 = i2;
        a(b6VarArr, a(sVar, iC, iE, iC2, i3, c), a);
        b6 b6Var = b6VarArr[4];
        if (b6Var != null) {
            int iB = (int) b6Var.b();
            iC2 = (int) b6VarArr[4].c();
            i3 = iB;
        }
        a(b6VarArr, a(sVar, iC, iE, iC2, i3, d), b);
        return b6VarArr;
    }

    private static void a(b6[] b6VarArr, b6[] b6VarArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            b6VarArr[iArr[i]] = b6VarArr2[i];
        }
    }

    private static b6[] a(s sVar, int i, int i2, int i3, int i4, int[] iArr) {
        int i5;
        boolean z;
        int[] iArr2;
        b6[] b6VarArr = new b6[4];
        int[] iArr3 = iArr;
        int[] iArr4 = new int[iArr3.length];
        int i6 = i3;
        while (true) {
            if (i6 >= i) {
                i5 = i6;
                z = false;
                break;
            }
            int[] iArrA = a(sVar, i4, i6, i2, false, iArr3, iArr4);
            if (iArrA != null) {
                do {
                    i5 = i6;
                    iArr2 = iArrA;
                    if (i5 <= 0) {
                        break;
                    }
                    i6 = i5 - 1;
                    iArrA = a(sVar, i4, i6, i2, false, iArr, iArr4);
                } while (iArrA != null);
                float f = i5;
                b6VarArr[0] = new b6(iArr2[0], f);
                b6VarArr[1] = new b6(iArr2[1], f);
                z = true;
            } else {
                i6 += 5;
                iArr3 = iArr;
            }
        }
        int i7 = i5 + 1;
        if (z) {
            int[] iArr5 = {(int) b6VarArr[0].b(), (int) b6VarArr[1].b()};
            int i8 = i7;
            int i9 = 0;
            while (i8 < i) {
                int[] iArrA2 = a(sVar, iArr5[0], i8, i2, false, iArr, iArr4);
                if (iArrA2 != null && Math.abs(iArr5[0] - iArrA2[0]) < 5 && Math.abs(iArr5[1] - iArrA2[1]) < 5) {
                    iArr5 = iArrA2;
                    i9 = 0;
                } else {
                    if (i9 > 25) {
                        break;
                    }
                    i9++;
                }
                i8++;
            }
            i7 = i8 - (i9 + 1);
            float f2 = i7;
            b6VarArr[2] = new b6(iArr5[0], f2);
            b6VarArr[3] = new b6(iArr5[1], f2);
        }
        if (i7 - i5 < 10) {
            Arrays.fill(b6VarArr, (Object) null);
        }
        return b6VarArr;
    }

    private static int[] a(s sVar, int i, int i2, int i3, boolean z, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (sVar.b(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int length = iArr.length;
        boolean z2 = z;
        int i6 = 0;
        int i7 = i;
        while (i < i3) {
            if (sVar.b(i, i2) != z2) {
                iArr2[i6] = iArr2[i6] + 1;
            } else {
                if (i6 != length - 1) {
                    i6++;
                } else {
                    if (a(iArr2, iArr, 0.8f) < 0.42f) {
                        return new int[]{i7, i};
                    }
                    i7 += iArr2[0] + iArr2[1];
                    int i8 = i6 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i8);
                    iArr2[i8] = 0;
                    iArr2[i6] = 0;
                    i6--;
                }
                iArr2[i6] = 1;
                z2 = !z2;
            }
            i++;
        }
        if (i6 != length - 1 || a(iArr2, iArr, 0.8f) >= 0.42f) {
            return null;
        }
        return new int[]{i7, i - 1};
    }

    private static float a(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }

    public static void a(boolean z) {
        e = z;
    }

    public static boolean a() {
        return e;
    }
}

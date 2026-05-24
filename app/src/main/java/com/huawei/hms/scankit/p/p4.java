package com.huawei.hms.scankit.p;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: OneDReader.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p4 implements v5 {
    private z5 b(p pVar, Map<g1, ?> map) throws a {
        int iE = pVar.e();
        int iC = pVar.c();
        r rVar = new r(iE);
        int iMax = Math.max(1, iC >> 5);
        int iIntValue = iC / 2;
        if (map != null) {
            g1 g1Var = g1.PHOTO_MODE_NUM;
            if (map.containsKey(g1Var)) {
                iIntValue += (((Integer) map.get(g1Var)).intValue() * iMax) / 3;
            }
        }
        int i = iIntValue;
        int i2 = 0;
        while (i2 < 15) {
            int i3 = i2 + 1;
            int i4 = i3 / 2;
            if ((i2 & 1) != 0) {
                i4 = -i4;
            }
            int i5 = i + (i4 * iMax);
            if (i5 < 0 || i5 >= iC) {
                break;
            }
            p pVar2 = pVar;
            Map<g1, ?> map2 = map;
            z5 z5VarA = a(pVar2, rVar, map2, i5, iE);
            if (z5VarA != null && z5VarA.k() != null) {
                return z5VarA;
            }
            pVar = pVar2;
            map = map2;
            i2 = i3;
        }
        throw a.a();
    }

    public abstract z5 a(int i, r rVar, Map<g1, ?> map) throws a;

    @Override // com.huawei.hms.scankit.p.v5
    public z5 a(p pVar, Map<g1, ?> map) throws a {
        return b(pVar, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.huawei.hms.scankit.p.z5 a(com.huawei.hms.scankit.p.p r10, com.huawei.hms.scankit.p.r r11, java.util.Map<com.huawei.hms.scankit.p.g1, ?> r12, int r13, int r14) throws com.huawei.hms.scankit.p.a {
        /*
            r9 = this;
            r0 = 0
        L1:
            r1 = 3
            if (r0 >= r1) goto L56
            r2 = 1
            if (r0 != 0) goto Lc
            com.huawei.hms.scankit.p.r r11 = r10.a(r13, r11)     // Catch: com.huawei.hms.scankit.p.a -> L20
            goto L28
        Lc:
            if (r0 != r2) goto L19
            com.huawei.hms.scankit.p.s r1 = r10.b()
            com.huawei.hms.scankit.p.r r11 = r1.a(r13, r11)
            r4 = r11
            r1 = r2
            goto L29
        L19:
            r3 = 2
            if (r0 != r3) goto L28
            boolean r3 = com.huawei.hms.scankit.p.c3.t
            if (r3 != 0) goto L24
        L20:
            r6 = r12
            r7 = r13
            r8 = r14
            goto L50
        L24:
            com.huawei.hms.scankit.p.r r11 = r10.a(r13, r2)
        L28:
            r4 = r11
        L29:
            int[] r11 = r4.d()
            boolean r11 = a(r11)
            if (r11 != 0) goto L37
            r6 = r12
            r7 = r13
            r8 = r14
            goto L4f
        L37:
            boolean r11 = com.huawei.hms.scankit.p.c3.c
            if (r11 != 0) goto L3d
            r5 = r2
            goto L3e
        L3d:
            r5 = r1
        L3e:
            r3 = r9
            r6 = r12
            r7 = r13
            r8 = r14
            com.huawei.hms.scankit.p.z5 r11 = r3.a(r4, r5, r6, r7, r8)
            if (r11 == 0) goto L4f
            java.lang.String r12 = r11.k()
            if (r12 == 0) goto L4f
            return r11
        L4f:
            r11 = r4
        L50:
            int r0 = r0 + 1
            r12 = r6
            r13 = r7
            r14 = r8
            goto L1
        L56:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.p4.a(com.huawei.hms.scankit.p.p, com.huawei.hms.scankit.p.r, java.util.Map, int, int):com.huawei.hms.scankit.p.z5");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.huawei.hms.scankit.p.z5 a(com.huawei.hms.scankit.p.r r20, int r21, java.util.Map<com.huawei.hms.scankit.p.g1, ?> r22, int r23, int r24) {
        /*
            r19 = this;
            r0 = r24
            r1 = 0
            r3 = r21
            r2 = r22
            r4 = r1
        L8:
            if (r4 >= r3) goto Lad
            if (r4 != 0) goto Lf
            r20.c()
        Lf:
            r5 = 1
            if (r4 != r5) goto L15
            r20.i()
        L15:
            r6 = 2
            if (r4 != r6) goto L1e
            r20.g()
            r20.j()
        L1e:
            r7 = r1
        L1f:
            if (r7 >= r6) goto La1
            if (r7 != r5) goto L45
            r20.h()
            if (r2 == 0) goto L45
            com.huawei.hms.scankit.p.g1 r8 = com.huawei.hms.scankit.p.g1.NEED_RESULT_POINT_CALLBACK
            boolean r9 = r2.containsKey(r8)
            if (r9 == 0) goto L45
            java.util.EnumMap r9 = new java.util.EnumMap
            java.lang.Class<com.huawei.hms.scankit.p.g1> r10 = com.huawei.hms.scankit.p.g1.class
            r9.<init>(r10)
            r9.putAll(r2)
            r9.remove(r8)
            r2 = r9
            r8 = r19
            r10 = r23
            r9 = r20
            goto L4b
        L45:
            r8 = r19
            r9 = r20
            r10 = r23
        L4b:
            com.huawei.hms.scankit.p.z5 r11 = r8.a(r10, r9, r2)     // Catch: com.huawei.hms.scankit.p.a -> L94
            if (r7 != r5) goto L8a
            com.huawei.hms.scankit.p.b6[] r12 = r11.j()     // Catch: com.huawei.hms.scankit.p.a -> L94
            if (r12 == 0) goto L8a
            com.huawei.hms.scankit.p.b6 r13 = new com.huawei.hms.scankit.p.b6     // Catch: com.huawei.hms.scankit.p.a -> L94
            float r14 = (float) r0     // Catch: com.huawei.hms.scankit.p.a -> L94
            r15 = r12[r1]     // Catch: com.huawei.hms.scankit.p.a -> L94
            float r15 = r15.b()     // Catch: com.huawei.hms.scankit.p.a -> L94
            float r15 = r14 - r15
            r16 = 1065353216(0x3f800000, float:1.0)
            float r15 = r15 - r16
            r17 = r12[r1]     // Catch: com.huawei.hms.scankit.p.a -> L94
            r18 = r1
            float r1 = r17.c()     // Catch: com.huawei.hms.scankit.p.a -> L96
            r13.<init>(r15, r1)     // Catch: com.huawei.hms.scankit.p.a -> L96
            r12[r18] = r13     // Catch: com.huawei.hms.scankit.p.a -> L96
            com.huawei.hms.scankit.p.b6 r1 = new com.huawei.hms.scankit.p.b6     // Catch: com.huawei.hms.scankit.p.a -> L96
            r13 = r12[r5]     // Catch: com.huawei.hms.scankit.p.a -> L96
            float r13 = r13.b()     // Catch: com.huawei.hms.scankit.p.a -> L96
            float r14 = r14 - r13
            float r14 = r14 - r16
            r13 = r12[r5]     // Catch: com.huawei.hms.scankit.p.a -> L96
            float r13 = r13.c()     // Catch: com.huawei.hms.scankit.p.a -> L96
            r1.<init>(r14, r13)     // Catch: com.huawei.hms.scankit.p.a -> L96
            r12[r5] = r1     // Catch: com.huawei.hms.scankit.p.a -> L96
            goto L8c
        L8a:
            r18 = r1
        L8c:
            boolean r1 = a(r11, r0)     // Catch: com.huawei.hms.scankit.p.a -> L96
            if (r1 != 0) goto L93
            goto L9b
        L93:
            return r11
        L94:
            r18 = r1
        L96:
            if (r7 != r5) goto L9b
            r9.h()
        L9b:
            int r7 = r7 + 1
            r1 = r18
            goto L1f
        La1:
            r8 = r19
            r9 = r20
            r10 = r23
            r18 = r1
            int r4 = r4 + 1
            goto L8
        Lad:
            r8 = r19
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.p4.a(com.huawei.hms.scankit.p.r, int, java.util.Map, int, int):com.huawei.hms.scankit.p.z5");
    }

    private static boolean a(int[] iArr) {
        int iBitCount = 0;
        int i = 0;
        for (int i2 = 0; i2 < iArr.length && iBitCount < 20; i2++) {
            int i3 = iArr[i2];
            iBitCount += Integer.bitCount((i | (i3 << 1)) ^ i3);
            i = (iArr[i2] >> 31) & 1;
        }
        return iBitCount >= 20;
    }

    private static boolean a(z5 z5Var, int i) {
        b6[] b6VarArrJ = z5Var.j();
        return Math.abs(((double) b6VarArrJ[1].b()) - ((double) b6VarArrJ[0].b())) / ((double) i) > 0.4d;
    }

    protected static void a(r rVar, int i, int[] iArr) throws a {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iE = rVar.e();
        if (i < iE) {
            boolean z = !rVar.b(i);
            while (i < iE) {
                if (rVar.b(i) == z) {
                    i2++;
                    if (i2 == length) {
                        break;
                    }
                    if (i2 >= 0 && i2 < iArr.length) {
                        iArr[i2] = 1;
                        z = !z;
                    } else {
                        throw a.a();
                    }
                } else if (i2 >= 0 && i2 < iArr.length) {
                    iArr[i2] = iArr[i2] + 1;
                } else {
                    throw a.a();
                }
                i++;
            }
            if (i2 != length) {
                if (i2 != length - 1 || i != iE) {
                    throw a.a();
                }
                return;
            }
            return;
        }
        throw a.a();
    }

    protected static float a(int[] iArr, int[] iArr2, float f) {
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
}

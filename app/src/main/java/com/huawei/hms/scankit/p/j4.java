package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MultiFormatReader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class j4 implements v5 {
    public static boolean a(z5 z5Var, float f, float f2) {
        double dAbs = Math.abs(z5Var.j()[0].b() - z5Var.j()[1].b()) / f;
        return (dAbs < 0.55d && ((double) f2) > 1.5d) || dAbs < 0.3d;
    }

    public z5 b(p pVar, p pVar2, p pVar3, Map<g1, ?> map, w3 w3Var, z1 z1Var) throws a {
        return pVar3 != null ? b(pVar3, w3Var, map, z1Var) : a(pVar, pVar2, w3Var, map);
    }

    public z5 c(p pVar, w3 w3Var, Map<g1, ?> map, z1 z1Var) throws a {
        z5 z5VarA;
        int iE = pVar.e();
        int iC = pVar.c();
        if (iE >= iC) {
            iE = iC;
        }
        float f = (iE * 1.0f) / 500.0f;
        p pVarG = w3Var.g(pVar, f);
        try {
            z5VarA = a(pVarG, a(map), map);
            if (z5VarA != null) {
                try {
                    if (z5VarA.k() != null) {
                        b2.a(z5VarA.j(), f, z1Var);
                        return z5VarA;
                    }
                } catch (a unused) {
                    try {
                        pVarG.a(i1.a(pVarG.d(), pVarG.e(), pVarG.c(), true));
                        z5 z5VarA2 = a(pVarG, a(map), map);
                        if (z5VarA2 == null || z5VarA2.k() == null) {
                            throw a.a();
                        }
                        b2.a(z5VarA2.j(), f, z1Var);
                        return z5VarA2;
                    } catch (a unused2) {
                        if (z5VarA != null) {
                            return z5VarA;
                        }
                        throw a.a();
                    }
                }
            }
            throw a.a();
        } catch (a unused3) {
            z5VarA = null;
        }
    }

    @Override // com.huawei.hms.scankit.p.v5
    public z5 a(p pVar, Map<g1, ?> map) throws a {
        return a(pVar, a(map), map);
    }

    public v5[] a(Map<g1, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(g1.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.UPC_E) || collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.CODABAR) || collection.contains(BarcodeFormat.CODE_39) || collection.contains(BarcodeFormat.CODE_93) || collection.contains(BarcodeFormat.CODE_128) || collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new i4(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new r5());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new c1());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new h());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new z4());
            }
        }
        return (v5[]) arrayList.toArray(new v5[arrayList.size()]);
    }

    public z5 b(p pVar, w3 w3Var, Map<g1, ?> map, z1 z1Var) throws a {
        int iE = pVar.e();
        int iC = pVar.c();
        int i = iE < iC ? iE : iC;
        float f = i * 1.0f;
        float f2 = f / 128.0f;
        if (f2 < 1.0f && c3.c) {
            pVar = w3Var.e(pVar, f2);
        }
        p pVar2 = pVar;
        float f3 = f / 500.0f;
        float f4 = f3 >= 1.0f ? f3 : 1.0f;
        try {
            z5 z5VarA = a(w3Var.g(pVar2, f4), a(map), map);
            if (z5VarA != null && z5VarA.k() != null) {
                b2.a(z5VarA.j(), f4, z1Var);
                return z5VarA;
            }
            if (!c3.c && z5VarA != null && z5VarA.k() == null && z5VarA.j().length >= 3) {
            }
            throw a.a();
        } catch (a unused) {
            z5 z5VarA2 = a(i, pVar2, w3Var, map, z1Var);
            if (z5VarA2 == null) {
                throw a.a();
            }
            if (0 != 0) {
                z5VarA2.a();
                z5VarA2.b((b6[]) null);
                b2.a(z5VarA2.j(), f4, z1Var);
            }
            return z5VarA2;
        }
    }

    private z5 a(p pVar, v5[] v5VarArr, Map<g1, ?> map) throws a {
        if (v5VarArr != null) {
            for (v5 v5Var : v5VarArr) {
                try {
                    z5 z5VarA = v5Var.a(pVar, map);
                    if (z5VarA != null && z5VarA.j() != null) {
                        int i = 0;
                        for (b6 b6Var : z5VarA.j()) {
                            if (b6Var != null) {
                                i++;
                            }
                        }
                        if (i == 0 && z5VarA.c() == BarcodeFormat.PDF_417) {
                            throw a.a();
                        }
                    }
                    return z5VarA;
                } catch (a unused) {
                }
            }
        }
        throw a.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.huawei.hms.scankit.p.z5 a(com.huawei.hms.scankit.p.p r10, com.huawei.hms.scankit.p.p r11, java.util.Map<com.huawei.hms.scankit.p.g1, java.lang.Object> r12, com.huawei.hms.scankit.p.w3 r13, com.huawei.hms.scankit.p.z1 r14) throws com.huawei.hms.scankit.p.a {
        /*
            r9 = this;
            com.huawei.hms.scankit.p.g1 r0 = com.huawei.hms.scankit.p.g1.PHOTO_MODE
            boolean r0 = r12.containsKey(r0)
            r1 = 2
            float[] r6 = new float[r1]
            r6 = {x0068: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            r1 = 1
            r8 = 0
            if (r11 == 0) goto L1b
            r2 = r9
            r3 = r11
            r5 = r12
            r4 = r13
            r7 = r14
            com.huawei.hms.scankit.p.z5 r11 = r2.a(r3, r4, r5, r6, r7)
        L19:
            r12 = r8
            goto L34
        L1b:
            r2 = r9
            r5 = r12
            r4 = r13
            if (r0 != 0) goto L27
            boolean r11 = com.huawei.hms.scankit.p.c3.a
            if (r11 != 0) goto L25
            goto L27
        L25:
            r11 = 0
            goto L19
        L27:
            com.huawei.hms.scankit.p.z5 r11 = r9.a(r10, r4, r5, r6)
            r12 = r6[r1]
            r13 = 1065353216(0x3f800000, float:1.0)
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 <= 0) goto L19
            r12 = r1
        L34:
            if (r11 == 0) goto L63
            if (r12 == 0) goto L62
            com.huawei.hms.scankit.p.b6[] r12 = r11.j()
            if (r12 == 0) goto L62
        L3e:
            int r13 = r12.length
            if (r8 >= r13) goto L62
            r13 = r12[r8]
            if (r13 == 0) goto L5f
            com.huawei.hms.scankit.p.b6 r13 = new com.huawei.hms.scankit.p.b6
            r14 = r12[r8]
            float r14 = r14.c()
            int r0 = r10.c()
            int r0 = r0 - r1
            float r0 = (float) r0
            r3 = r12[r8]
            float r3 = r3.b()
            float r0 = r0 - r3
            r13.<init>(r14, r0)
            r12[r8] = r13
        L5f:
            int r8 = r8 + 1
            goto L3e
        L62:
            return r11
        L63:
            com.huawei.hms.scankit.p.a r10 = com.huawei.hms.scankit.p.a.a()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.j4.a(com.huawei.hms.scankit.p.p, com.huawei.hms.scankit.p.p, java.util.Map, com.huawei.hms.scankit.p.w3, com.huawei.hms.scankit.p.z1):com.huawei.hms.scankit.p.z5");
    }

    private z5 a(p pVar, w3 w3Var, Map<g1, Object> map, float[] fArr, z1 z1Var) throws a {
        z5 z5VarA;
        float fN = z1Var.n();
        float fE = pVar.e() < pVar.c() ? pVar.e() : pVar.c();
        float f = fE / 500.0f;
        if (f < 1.0f) {
            f = 1.0f;
        }
        p pVarG = w3Var.g(pVar, f);
        v5[] v5VarArrA = a(map);
        float fB = z1Var.a() > 0.0f ? z1Var.b() / z1Var.a() : 1.0f;
        z5 z5Var = null;
        try {
            z5VarA = a(pVarG, v5VarArrA, (Map<g1, ?>) map);
        } catch (a unused) {
        }
        try {
            if (a(z5VarA, fN / f, fB)) {
                throw a.a();
            }
        } catch (a unused2) {
            z5Var = z5VarA;
            if (c3.p) {
                float f2 = fE / 250.0f;
                float f3 = f2 >= 1.0f ? f2 : 1.0f;
                pVarG = w3Var.f(pVar, f3);
                try {
                    map.put(g1.PHOTO_MODE_NUM, 2);
                    z5VarA = a(w3Var.e(pVarG), v5VarArrA, (Map<g1, ?>) map);
                    if (a(z5VarA, fN / f3, fB)) {
                        throw a.a();
                    }
                } catch (a unused3) {
                    map.put(g1.PHOTO_MODE_NUM, 1);
                    z5VarA = a(w3Var.f(pVarG), v5VarArrA, (Map<g1, ?>) map);
                    if (a(z5VarA, fN / f3, fB)) {
                        throw a.a();
                    }
                }
                f = f3;
            } else {
                z5VarA = z5Var;
            }
        }
        fArr[0] = f;
        if (z5VarA != null) {
            b2.a(pVarG.b(), z5VarA, f, z1Var);
        }
        return z5VarA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        r10 = r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.huawei.hms.scankit.p.w3] */
    /* JADX WARN: Type inference failed for: r10v10, types: [com.huawei.hms.scankit.p.z5] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v7, types: [com.huawei.hms.scankit.p.z5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.huawei.hms.scankit.p.z5 a(com.huawei.hms.scankit.p.p r9, com.huawei.hms.scankit.p.w3 r10, java.util.Map<com.huawei.hms.scankit.p.g1, java.lang.Object> r11, float[] r12) throws com.huawei.hms.scankit.p.a {
        /*
            r8 = this;
            int r0 = r9.c()
            int r1 = r9.e()
            int r0 = java.lang.Math.min(r0, r1)
            float r0 = (float) r0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 * r1
            r2 = 1149698048(0x44870000, float:1080.0)
            float r0 = r0 / r2
            boolean r2 = com.huawei.hms.scankit.p.c3.a
            if (r2 == 0) goto L1c
            com.huawei.hms.scankit.p.p r9 = r10.a(r9, r0)
            goto L28
        L1c:
            r2 = 1069547520(0x3fc00000, float:1.5)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L23
            r1 = r0
        L23:
            com.huawei.hms.scankit.p.p r9 = r10.a(r9, r1)
            r0 = r1
        L28:
            com.huawei.hms.scankit.p.v5[] r1 = r8.a(r11)
            boolean r2 = com.huawei.hms.scankit.p.c3.b
            r3 = 0
            r4 = 0
            if (r2 != 0) goto L44
            boolean r2 = com.huawei.hms.scankit.p.c3.a
            if (r2 == 0) goto L44
            com.huawei.hms.scankit.p.g1 r10 = com.huawei.hms.scankit.p.g1.PHOTO_MODE_NUM
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r11.put(r10, r2)
            com.huawei.hms.scankit.p.z5 r10 = r8.a(r9, r1, r11)
            goto L80
        L44:
            r2 = r3
            r5 = r4
        L46:
            r6 = 2
            if (r2 >= r6) goto L7f
            r6 = 1
            if (r2 != r6) goto L5d
            com.huawei.hms.scankit.p.p r7 = com.huawei.hms.scankit.p.v3.a(r9)
            com.huawei.hms.scankit.p.p r7 = r10.c(r7)     // Catch: com.huawei.hms.scankit.p.a -> L7c
            com.huawei.hms.scankit.p.z5 r5 = r8.a(r7, r1, r11)     // Catch: com.huawei.hms.scankit.p.a -> L7c
            r7 = 1073741824(0x40000000, float:2.0)
            r12[r6] = r7     // Catch: com.huawei.hms.scankit.p.a -> L7c
            goto L7f
        L5d:
            com.huawei.hms.scankit.p.p r7 = r10.b(r9)     // Catch: com.huawei.hms.scankit.p.a -> L66
            com.huawei.hms.scankit.p.z5 r10 = r8.a(r7, r1, r11)     // Catch: com.huawei.hms.scankit.p.a -> L66
            goto L80
        L66:
            boolean r7 = com.huawei.hms.scankit.p.c3.p     // Catch: com.huawei.hms.scankit.p.a -> L7c
            if (r7 == 0) goto L7c
            com.huawei.hms.scankit.p.g1 r7 = com.huawei.hms.scankit.p.g1.PHOTO_MODE_NUM     // Catch: com.huawei.hms.scankit.p.a -> L7c
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: com.huawei.hms.scankit.p.a -> L7c
            r11.put(r7, r6)     // Catch: com.huawei.hms.scankit.p.a -> L7c
            com.huawei.hms.scankit.p.p r6 = r10.d(r9)     // Catch: com.huawei.hms.scankit.p.a -> L7c
            com.huawei.hms.scankit.p.z5 r10 = r8.a(r6, r1, r11)     // Catch: com.huawei.hms.scankit.p.a -> L7c
            goto L80
        L7c:
            int r2 = r2 + 1
            goto L46
        L7f:
            r10 = r5
        L80:
            if (r10 == 0) goto L89
            com.huawei.hms.scankit.p.s r9 = r9.b()
            com.huawei.hms.scankit.p.b2.a(r9, r10, r0, r4)
        L89:
            r12[r3] = r0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.j4.a(com.huawei.hms.scankit.p.p, com.huawei.hms.scankit.p.w3, java.util.Map, float[]):com.huawei.hms.scankit.p.z5");
    }

    public z5 a(p pVar, p pVar2, p pVar3, Map<g1, ?> map, w3 w3Var, z1 z1Var) throws a {
        z5 z5VarA = pVar3 != null ? a(pVar3, w3Var, map, z1Var) : null;
        if (z5VarA != null) {
            return z5VarA;
        }
        throw a.a();
    }

    private z5 a(p pVar, w3 w3Var, Map<g1, ?> map, z1 z1Var) throws a {
        b6[] b6VarArr;
        boolean z;
        z5 z5VarA;
        int iE = pVar.e();
        int iC = pVar.c();
        if (iE >= iC) {
            iE = iC;
        }
        float f = (iE * 1.0f) / 900.0f;
        p pVarI = w3Var.i(pVar, f);
        z5 z5Var = null;
        b6VarArr = null;
        b6[] b6VarArr2 = null;
        try {
            z5 z5VarA2 = a(pVarI, a(map), map);
            if (z5VarA2 != null) {
                try {
                    if (z5VarA2.k() != null) {
                        b2.a(z5VarA2.j(), f, z1Var);
                        return z5VarA2;
                    }
                } catch (a unused) {
                    b6VarArr = null;
                    z5Var = z5VarA2;
                    z = false;
                    try {
                        pVarI.a(i1.a(pVarI.d(), pVarI.e(), pVarI.c(), false));
                        z5VarA = a(pVarI, a(map), map);
                        if (z5VarA == null) {
                        }
                        throw a.a();
                    } catch (a unused2) {
                        if (z5Var == null) {
                            throw a.a();
                        }
                        if (z) {
                            z5Var.a();
                            z5Var.b(b6VarArr);
                            b2.a(z5Var.j(), f, z1Var);
                        }
                        return z5Var;
                    }
                }
            }
            if (c3.c || z5VarA2 == null || z5VarA2.k() != null || z5VarA2.j().length < 3) {
                z = false;
            } else {
                z = true;
                try {
                    b6VarArr2 = (b6[]) z5VarA2.j().clone();
                } catch (a unused3) {
                    b6VarArr = b6VarArr2;
                    z5Var = z5VarA2;
                    pVarI.a(i1.a(pVarI.d(), pVarI.e(), pVarI.c(), false));
                    z5VarA = a(pVarI, a(map), map);
                    if (z5VarA == null && z5VarA.k() != null) {
                        b2.a(z5VarA.j(), f, z1Var);
                        return z5VarA;
                    }
                    throw a.a();
                }
            }
            throw a.a();
        } catch (a unused4) {
            b6VarArr = null;
        }
    }

    private z5 a(int i, p pVar, w3 w3Var, Map<g1, ?> map, z1 z1Var) throws a {
        float f = (i * 1.0f) / 250.0f;
        if (f < 1.0f) {
            f = 1.0f;
        }
        p pVarF = w3Var.f(pVar, f);
        v5[] v5VarArrA = a(map);
        try {
            try {
                z5 z5VarA = a(w3Var.e(pVarF), v5VarArrA, map);
                if (z5VarA != null && z5VarA.k() != null) {
                    b2.a(z5VarA.j(), f, z1Var);
                    return z5VarA;
                }
                throw a.a();
            } catch (a unused) {
                z5 z5VarA2 = a(w3Var.f(pVarF), v5VarArrA, map);
                if (z5VarA2 != null && z5VarA2.k() != null) {
                    b2.a(z5VarA2.j(), f, z1Var);
                    return z5VarA2;
                }
                throw a.a();
            }
        } catch (a unused2) {
            z5 z5VarA3 = a(new p(new o3(pVar.a().c())), v5VarArrA, map);
            if (z5VarA3 != null && z5VarA3.k() != null) {
                b2.a(z5VarA3.j(), 1.0f, z1Var);
            }
            return z5VarA3;
        }
    }

    public z5 a(p pVar, p pVar2, w3 w3Var, Map<g1, ?> map) throws a {
        p pVarA;
        int iE = pVar.e();
        int iC = pVar.c();
        int i = iE < iC ? iE : iC;
        float f = (i * 1.0f) / 1080.0f;
        if (f <= 1.0f) {
            f = 1.0f;
        }
        if (c3.a) {
            pVarA = w3Var.a(pVar, f);
        } else {
            float f2 = f > 1.5f ? f : 1.0f;
            float f3 = f2;
            pVarA = w3Var.a(pVar, f2);
            f = f3;
        }
        try {
            z5 z5VarA = a(pVarA, a(map), map);
            if (z5VarA != null && z5VarA.k() != null) {
                b2.a(z5VarA.j(), f, (z1) null);
                return z5VarA;
            }
            if (!c3.c && z5VarA != null && z5VarA.k() == null && z5VarA.j().length >= 3) {
            }
            throw a.a();
        } catch (a unused) {
            z5 z5VarA2 = a(i, w3Var, pVar, pVar2, map);
            if (z5VarA2 == null) {
                throw a.a();
            }
            if (0 != 0) {
                z5VarA2.a();
                z5VarA2.b((b6[]) null);
            }
            return z5VarA2;
        }
    }

    private z5 a(int i, w3 w3Var, p pVar, p pVar2, Map<g1, ?> map) throws a {
        v5[] v5VarArrA = a(map);
        try {
            if (c3.a) {
                float f = (i * 1.0f) / 500.0f;
                if (f <= 1.0f) {
                    f = 1.0f;
                }
                z5 z5VarA = a(w3Var.g(w3Var.g(pVar, f)), v5VarArrA, map);
                if (z5VarA != null && z5VarA.k() != null) {
                    b2.a(z5VarA.j(), f, (z1) null);
                    return z5VarA;
                }
            }
            throw a.a();
        } catch (a unused) {
            float f2 = (i * 1.0f) / 1080.0f;
            float f3 = f2 > 1.0f ? f2 : 1.0f;
            z5 z5VarA2 = a(w3Var.b(pVar2, f3), v5VarArrA, map);
            if (z5VarA2 != null && z5VarA2.k() != null) {
                b2.a(z5VarA2.j(), f3, (z1) null);
            }
            return z5VarA2;
        }
    }
}

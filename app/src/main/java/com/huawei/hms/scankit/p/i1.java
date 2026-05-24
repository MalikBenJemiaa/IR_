package com.huawei.hms.scankit.p;

import android.util.Log;
import androidx.camera.video.AudioStats;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodeProcessor.java */
/* JADX INFO: loaded from: classes4.dex */
public class i1 {
    private z3 a;
    private p b;
    private p c;
    private p d;
    private boolean e;
    private float g;
    private float f = 0.0f;
    private float h = 0.0f;
    private float j = 1.778f;
    private int k = 0;
    private int l = 0;
    public w3 i = new w3();

    i1(z3 z3Var) {
        this.e = false;
        this.g = 0.0f;
        this.a = z3Var;
        this.b = new p(new b3(this.a));
        this.c = new p(new o3(this.a));
        this.e = false;
        this.g = 0.0f;
    }

    static z5 a(List<z1> list, i1 i1Var) {
        for (z1 z1Var : list) {
            if (c3.b || z1Var.h() > 0.4d) {
                int iJ = (int) z1Var.j();
                int iK = (int) z1Var.k();
                if (iJ > i1Var.a.c() / 3 && iJ < (i1Var.a.c() * 2) / 3 && iK > i1Var.a.a() / 3 && iK < (i1Var.a.a() * 2) / 3) {
                    float fC = i1Var.c(i1Var.d);
                    z5 z5Var = new z5(1.0f);
                    z5Var.a(fC);
                    z5Var.a(z1Var);
                    return z5Var;
                }
            }
        }
        return null;
    }

    public z5 b(List<BarcodeFormat> list, z1 z1Var) {
        z5 z5VarB;
        j4 j4Var = new j4();
        HashMap map = new HashMap();
        map.put(g1.POSSIBLE_FORMATS, list);
        try {
            z5VarB = z1Var != null ? j4Var.b(this.b, this.c, this.d, map, this.i, z1Var) : j4Var.b(this.b, this.c, null, map, this.i, null);
            try {
                if (!c3.c && z5VarB != null && z5VarB.k() == null && z5VarB.j() != null && z5VarB.j().length >= 3) {
                    float fB = m7.b(this.a.c(), this.a.a(), z5VarB.j());
                    if (Math.abs(1.0f - fB) > 0.001d) {
                        this.h = fB;
                        this.e = true;
                    }
                }
                return z5VarB;
            } catch (a unused) {
                Log.e("DecodeProcessor", "decode2d AIScanException");
                return z5VarB;
            }
        } catch (a unused2) {
            z5VarB = null;
        }
    }

    public z5 c(List<BarcodeFormat> list, z1 z1Var) {
        z1 z1Var2;
        j4 j4Var = new j4();
        HashMap map = new HashMap();
        map.put(g1.POSSIBLE_FORMATS, list);
        z5 z5VarA = null;
        if (z1Var != null) {
            try {
                Log.i("DecodeProcessor", "decodeHarm start.");
                z1Var2 = z1Var;
                z5VarA = j4Var.a(this.b, this.c, this.d, map, this.i, z1Var2);
            } catch (a unused) {
                Log.e("DecodeProcessor", "decodeHarm AIScanException");
                return z5VarA;
            }
        } else {
            z1Var2 = z1Var;
        }
        if (!c3.c && z5VarA != null && z5VarA.k() == null && z5VarA.j() != null && z5VarA.j().length >= 3) {
            float fB = m7.b(this.a.c(), this.a.a(), new b6[]{new b6(z1Var2.d(), z1Var2.e()), new b6(z1Var2.d() + z1Var2.f(), z1Var2.e()), new b6(z1Var2.d(), z1Var2.e() + z1Var2.c())});
            if (Math.abs(1.0f - fB) > 0.001d) {
                this.h = fB;
                this.e = true;
            }
            if (this.e) {
                Log.i("DecodeProcessor", "decodeHarm need zoom");
            }
        }
        return z5VarA;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008f A[Catch: a -> 0x00f6, TryCatch #1 {a -> 0x00f6, blocks: (B:10:0x0039, B:39:0x00ee, B:18:0x005d, B:20:0x006b, B:26:0x0085, B:28:0x008f, B:33:0x009d, B:31:0x0097, B:17:0x0058, B:13:0x0047, B:15:0x004b), top: B:60:0x0039, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ee A[Catch: a -> 0x00f6, TRY_ENTER, TRY_LEAVE, TryCatch #1 {a -> 0x00f6, blocks: (B:10:0x0039, B:39:0x00ee, B:18:0x005d, B:20:0x006b, B:26:0x0085, B:28:0x008f, B:33:0x009d, B:31:0x0097, B:17:0x0058, B:13:0x0047, B:15:0x004b), top: B:60:0x0039, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.huawei.hms.scankit.p.z5 d(java.util.List<com.huawei.hms.scankit.aiscan.common.BarcodeFormat> r28, com.huawei.hms.scankit.p.z1 r29) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.i1.d(java.util.List, com.huawei.hms.scankit.p.z1):com.huawei.hms.scankit.p.z5");
    }

    public z5 e(List<BarcodeFormat> list, z1 z1Var) {
        HashMap map = new HashMap();
        map.put(g1.POSSIBLE_FORMATS, list);
        if (z1Var == null) {
            z5 z5VarA = a(map);
            if (z5VarA != null && z5VarA.k() == null && c3.q) {
                c3.m = true;
                z5VarA = a(map);
                c3.m = false;
            }
            if (z5VarA == null || z5VarA.k() != null || !c3.r) {
                return z5VarA;
            }
            c3.n = true;
            z5 z5VarA2 = a(map);
            c3.n = false;
            return z5VarA2;
        }
        c3.l = true;
        z5 z5VarA3 = a(map, z1Var);
        c3.l = false;
        if (z5VarA3 != null && z5VarA3.k() == null && c3.p) {
            c3.m = true;
            z5VarA3 = g(list, z1Var);
            c3.m = false;
        }
        if (z5VarA3 != null && z5VarA3.k() == null && c3.q) {
            c3.n = true;
            z5VarA3 = a(map, z1Var);
            c3.n = false;
        }
        if ((z5VarA3 != null && z5VarA3.k() != null) || !c3.r) {
            return z5VarA3;
        }
        c3.o = true;
        z5 z5VarA4 = a(map, z1Var);
        c3.o = false;
        return z5VarA4;
    }

    public z5 f(List<BarcodeFormat> list, z1 z1Var) {
        float fE;
        p pVar;
        HashMap map = new HashMap();
        map.put(g1.POSSIBLE_FORMATS, list);
        try {
            z3 z3VarC = z1Var != null ? this.d.a().c() : this.a;
            if (!c3.a || (this.b.e() <= 800 && this.b.c() <= 800)) {
                fE = 1.0f;
            } else {
                fE = (this.b.e() > this.b.c() ? this.b.e() : this.b.c()) / 800.0f;
                z3VarC = this.i.h(new p(new b3(z3VarC)), fE).a().c();
            }
            z3 z3Var = z3VarC;
            float f = fE;
            if (z3Var == null) {
                throw a.a();
            }
            if (!c3.a || c3.b) {
                pVar = new p(new b3(z3Var));
            } else {
                s sVarA = a(z3Var.b(), z3Var.c(), z3Var.a(), false);
                pVar = new p(new b3(z3Var));
                pVar.a(sVarA);
            }
            j4 j4Var = new j4();
            try {
                z5 z5VarA = j4Var.a(pVar, map);
                if (z5VarA == null || z5VarA.k() == null) {
                    throw a.a();
                }
                b2.a(z5VarA.j(), f, z1Var);
                return z5VarA;
            } catch (a unused) {
                return a(j4Var, z3Var, pVar, map, f, z1Var);
            }
        } catch (a unused2) {
            Log.e("DecodeProcessor", "decodeQRMulti AIScanException");
            return null;
        }
    }

    public z5 g(List<BarcodeFormat> list, z1 z1Var) {
        p pVarG;
        p pVar;
        z5 z5VarA;
        j4 j4Var = new j4();
        HashMap map = new HashMap();
        map.put(g1.POSSIBLE_FORMATS, list);
        float fE = 1.0f;
        if (z1Var == null) {
            if (!c3.a || (this.b.e() <= 500 && this.b.c() <= 500)) {
                pVarG = this.b;
            } else {
                fE = (this.b.e() > this.b.c() ? this.b.e() : this.b.c()) / 500.0f;
                pVarG = this.i.c(this.b, fE);
            }
        } else if (!c3.a || (pVar = this.d) == null || (pVar.e() <= 500 && this.d.c() <= 500)) {
            pVarG = this.d;
        } else {
            fE = (this.d.e() > this.d.c() ? this.d.e() : this.d.c()) / 500.0f;
            pVarG = this.i.g(this.d, fE);
        }
        try {
            z5VarA = j4Var.a(pVarG, map);
            if (z5VarA != null) {
                try {
                    if (z5VarA.k() != null) {
                        b2.a(z5VarA.j(), fE, z1Var);
                    }
                } catch (a unused) {
                    Log.e("DecodeProcessor", "decodeQRSimple AIScanException");
                    return z5VarA;
                }
            }
            return z5VarA;
        } catch (a unused2) {
            z5VarA = null;
        }
    }

    public z5 h(List<BarcodeFormat> list, z1 z1Var) {
        j4 j4Var = new j4();
        HashMap map = new HashMap();
        map.put(g1.POSSIBLE_FORMATS, list);
        z5 z5VarC = null;
        if (z1Var != null) {
            try {
                z5VarC = j4Var.c(this.d, this.i, map, z1Var);
            } catch (a unused) {
                Log.e("DecodeProcessor", "decode2d AIScanException");
                return z5VarC;
            }
        }
        if (!c3.c && z5VarC != null && z5VarC.k() == null && z5VarC.j() != null && z5VarC.j().length >= 3) {
            float fB = m7.b(this.a.c(), this.a.a(), z5VarC.j());
            if (Math.abs(1.0f - fB) > 0.001d) {
                this.h = fB;
                this.e = true;
            }
        }
        return z5VarC;
    }

    public p a() {
        return this.b;
    }

    static z5 a(i1 i1Var) {
        float fC = i1Var.c(i1Var.b);
        z5 z5Var = new z5(1.0f);
        z5Var.b(fC);
        z5Var.b(new z1(false, 0.0f, 0.0f, i1Var.b.e(), i1Var.b.e(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        return z5Var;
    }

    private p b(p pVar) {
        int iE = pVar.e();
        int iC = pVar.c();
        if (iE < iC) {
            if (iC / iE <= 1.2d) {
                return pVar;
            }
            int i = (int) (((double) iE) * 1.2d);
            int i2 = (iC - i) / 2;
            this.l = i2;
            return pVar.a(0, i2, iE, i);
        }
        if (iE / iC <= 1.2d) {
            return pVar;
        }
        int i3 = (int) (((double) iC) * 1.2d);
        int i4 = (iE - i3) / 2;
        this.k = i4;
        return pVar.a(i4, 0, i3, iC);
    }

    public static boolean a(List<z1> list, boolean z) {
        if (!z && !c3.b) {
            float[] fArrA = a(list.get(0));
            float fA = a(fArrA);
            c3.y = fArrA;
            if (fA >= 0.6f) {
                c3.z++;
            } else {
                c3.z = 1;
            }
            y3.d("DecodeProcessor", "iou: " + fA + " focusAreaFrameCount: " + c3.z);
            if (c3.z < 8) {
                return false;
            }
            y3.d("DecodeProcessor", "need area focus");
            c3.z = 1;
            return true;
        }
        c3.y = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        c3.z = 0;
        return false;
    }

    public float c(p pVar) {
        byte[] bArrB = (pVar == null || (pVar.a() == null && pVar.a().c() == null)) ? null : pVar.a().c().b();
        if (bArrB == null) {
            return 1.0f;
        }
        int iE = pVar.e();
        int iC = pVar.c();
        long j = 0;
        for (int i = iC / 4; i < (iC * 3) / 4; i++) {
            for (int i2 = iE / 4; i2 < (iE * 3) / 4; i2++) {
                j += (long) (bArrB[(i * iE) + i2] & 255);
            }
        }
        return (j / ((long) bArrB.length)) * 4;
    }

    public float e() {
        return this.g;
    }

    public void b(z1 z1Var) {
        try {
            if (c3.a) {
                b2.a(c3.b, this.b, z1Var);
                this.d = z1Var.l;
            }
        } catch (a unused) {
            Log.e("DecodeProcessor", "cropAndRotate AIScanException");
        }
    }

    public boolean b() {
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.huawei.hms.scankit.p.z5 a(java.util.Map<com.huawei.hms.scankit.p.g1, java.lang.Object> r12, com.huawei.hms.scankit.p.z1 r13) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.i1.a(java.util.Map, com.huawei.hms.scankit.p.z1):com.huawei.hms.scankit.p.z5");
    }

    public boolean b(List<z1> list) {
        int i;
        for (z1 z1Var : list) {
            boolean z = z1Var.g() == 1.0f && ((double) z1Var.h()) > 0.7d;
            boolean z2 = z1Var.g() == 1.0f && ((double) z1Var.h()) > 0.4d;
            boolean z3 = z1Var.g() == 2.0f && ((double) z1Var.h()) > 0.7d;
            boolean z4 = z1Var.g() == 3.0f && ((double) z1Var.h()) > 0.7d;
            boolean z5 = z1Var.g() == 6.0f && ((double) z1Var.h()) > 0.7d;
            boolean z6 = z1Var.g() == 7.0f && ((double) z1Var.h()) > 0.7d;
            if (z2 || z3 || z4 || z5 || z6) {
                if (!z && !a(this.b, z1Var) && (i = c3.k) <= 4) {
                    c3.k = i + 2;
                } else {
                    c3.k = 0;
                    float fB = m7.b(this.a.c(), this.a.a(), new b6[]{new b6(z1Var.d(), z1Var.e()), new b6(z1Var.d() + z1Var.f(), z1Var.e()), new b6(z1Var.d(), z1Var.e() + z1Var.c())});
                    if (fB > 1.001f) {
                        this.g = fB;
                        this.e = true;
                    }
                }
            }
        }
        return this.e;
    }

    public float c() {
        return this.f;
    }

    public boolean c(List<z1> list) {
        int i;
        for (z1 z1Var : list) {
            boolean z = z1Var.g() == 1.0f && ((double) z1Var.h()) > 0.7d;
            boolean z2 = z1Var.g() == 1.0f && ((double) z1Var.h()) > 0.4d;
            boolean z3 = z1Var.g() == 2.0f && ((double) z1Var.h()) > 0.7d;
            boolean z4 = z1Var.g() == 3.0f && ((double) z1Var.h()) > 0.7d;
            boolean z5 = z1Var.g() == 4.0f && ((double) z1Var.h()) > 0.7d;
            boolean z6 = z1Var.g() == 5.0f && ((double) z1Var.h()) > 0.7d;
            boolean z7 = z1Var.g() == 6.0f && ((double) z1Var.h()) > 0.7d;
            boolean z8 = z1Var.g() == 7.0f && ((double) z1Var.h()) > 0.7d;
            if (z2 || z3 || z4 || z7 || z8 || z5 || z6) {
                if (!z && !a(this.b, z1Var) && (i = c3.k) <= 4) {
                    c3.k = i + 2;
                } else {
                    c3.k = 0;
                    float fB = m7.b(this.a.c(), this.a.a(), new b6[]{new b6(z1Var.d(), z1Var.e()), new b6(z1Var.d() + z1Var.f(), z1Var.e()), new b6(z1Var.d(), z1Var.e() + z1Var.c())});
                    if (fB > 1.001f) {
                        this.g = fB;
                        return true;
                    }
                }
            }
        }
        return this.e;
    }

    public float d() {
        return this.h;
    }

    static boolean b(p pVar, z1 z1Var) {
        if (c3.a && !c3.b) {
            float fD = z1Var.d();
            float fE = z1Var.e();
            float f = z1Var.f();
            float fC = z1Var.c();
            float f2 = fD - ((f * 0.2f) / 2.0f);
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            float f3 = fE - ((0.2f * fC) / 2.0f);
            float f4 = f3 >= 0.0f ? f3 : 0.0f;
            float fE2 = (f * 1.2f) + f2;
            if (fE2 > pVar.e()) {
                fE2 = pVar.e();
            }
            float fC2 = (fC * 1.2f) + f4;
            if (fC2 > pVar.c()) {
                fC2 = pVar.c();
            }
            List<z1> listA = b2.a(c3.b, pVar.a((int) f2, (int) f4, (int) (fE2 - f2), (int) (fC2 - f4)), 0, true);
            if (!listA.isEmpty() && listA.get(0).g() == 6.0f) {
                return true;
            }
        }
        return false;
    }

    public static float a(float[] fArr) {
        float[] fArr2 = c3.y;
        float f = fArr2[2] - fArr2[0];
        float f2 = fArr2[3];
        float f3 = fArr2[1];
        float f4 = f * (f2 - f3);
        if (f4 == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return 0.0f;
        }
        float f5 = fArr[2] - fArr[0];
        float f6 = fArr[3];
        float f7 = fArr[1];
        float f8 = f4 + (f5 * (f6 - f7));
        float fMax = Math.max(f3, f7);
        float fMin = Math.min(c3.y[3], fArr[3]);
        float fMax2 = Math.max(c3.y[0], fArr[0]);
        float fMin2 = Math.min(c3.y[2], fArr[2]);
        if (fMax >= fMin || fMax2 >= fMin2) {
            return 0.0f;
        }
        float f9 = (fMin - fMax) * (fMin2 - fMax2);
        return (f9 / (f8 - f9)) * 1.0f;
    }

    public static float[] a(z1 z1Var) {
        return new float[]{z1Var.s, z1Var.r, r0 + z1Var.q, r2 + z1Var.p};
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c A[Catch: a -> 0x00af, TryCatch #4 {a -> 0x00af, blocks: (B:35:0x0086, B:37:0x009c, B:39:0x00a2, B:41:0x00aa, B:42:0x00ae), top: B:105:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00eb A[Catch: a -> 0x00fe, TryCatch #3 {a -> 0x00fe, blocks: (B:53:0x00c8, B:55:0x00eb, B:57:0x00f1, B:59:0x00f9, B:60:0x00fd), top: B:104:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015d A[Catch: a -> 0x01e9, TRY_LEAVE, TryCatch #0 {a -> 0x01e9, blocks: (B:69:0x0113, B:71:0x015d, B:85:0x01b2, B:87:0x01bf, B:89:0x01c5, B:91:0x01ca, B:92:0x01e0, B:94:0x01e4, B:95:0x01e8, B:73:0x017b, B:75:0x0181, B:77:0x0187, B:79:0x018c, B:80:0x01a6, B:82:0x01aa, B:83:0x01ae), top: B:100:0x0113, inners: #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.huawei.hms.scankit.p.z5 a(com.huawei.hms.scankit.p.p r22, com.huawei.hms.scankit.p.z5 r23, com.huawei.hms.scankit.p.z5 r24, com.huawei.hms.scankit.p.j4 r25, java.util.Map<com.huawei.hms.scankit.p.g1, java.lang.Object> r26, float r27, com.huawei.hms.scankit.p.z1 r28) {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.i1.a(com.huawei.hms.scankit.p.p, com.huawei.hms.scankit.p.z5, com.huawei.hms.scankit.p.z5, com.huawei.hms.scankit.p.j4, java.util.Map, float, com.huawei.hms.scankit.p.z1):com.huawei.hms.scankit.p.z5");
    }

    public z5 a(Map<g1, Object> map) {
        z3 z3VarC;
        float f;
        i1 i1Var;
        z5 z5VarA;
        j4 j4Var = new j4();
        z3 z3Var = this.a;
        if (!c3.a || (this.b.e() <= 800 && this.b.c() <= 800)) {
            z3VarC = z3Var;
            f = 1.0f;
        } else {
            float fMax = Math.max(this.b.e(), this.b.c()) / 800.0f;
            if (c3.c && (this.b.e() > this.b.c() * this.j || this.b.c() > this.b.e() * this.j)) {
                fMax = Math.min(this.b.e(), this.b.c()) / 860.0f;
            }
            z3VarC = this.i.d(this.b, fMax).a().c();
            f = fMax;
        }
        if (z3VarC == null) {
            return null;
        }
        p pVar = new p(new b3(z3VarC));
        r5.a(this.a);
        try {
            if (c3.a) {
                pVar.a(a(z3VarC.b(), z3VarC.c(), z3VarC.a(), false));
            }
            z5VarA = j4Var.a(pVar, map);
        } catch (a unused) {
            Log.e("DecodeProcessor", "decodeQRUseFullImg AIScanException");
        }
        if (z5VarA != null && z5VarA.k() != null) {
            return a(z5VarA, f, 0, 0);
        }
        z5 z5Var = (z5VarA == null || z5VarA.j() == null || z5VarA.j().length < 3) ? null : new z5(null, null, z5VarA.j(), BarcodeFormat.QR_CODE);
        z5 z5Var2 = z5Var == null ? new z5(null, null, null, BarcodeFormat.QR_CODE) : z5Var;
        if (c3.c) {
            i1Var = this;
            z5Var2 = i1Var.a(j4Var, z3VarC, z5Var2, map, f, 0, 0);
        } else {
            i1Var = this;
        }
        if (z5Var2 != null && z5Var2.k() != null) {
            return z5Var2;
        }
        if (z5Var2 != null && z5Var2.j() != null) {
            z5Var = z5Var2;
        }
        if (!c3.c && z5Var != null && z5Var.j() != null && z5Var.j().length >= 3) {
            a(z5Var, f, 0, 0);
            float fA = m7.a(i1Var.a.c(), i1Var.a.a(), z5Var.j());
            if (Math.abs(1.0f - fA) > 0.001d) {
                i1Var.f = fA;
                i1Var.e = true;
            }
        }
        return z5Var;
    }

    private z5 a(j4 j4Var, z3 z3Var, z5 z5Var, Map<g1, Object> map, float f, int i, int i2) {
        p pVar;
        z5 z5VarA;
        z5 z5VarA2;
        p pVar2 = null;
        if (!c3.a) {
            return null;
        }
        try {
            pVar = new p(new b3(z3Var));
        } catch (a unused) {
        }
        try {
            z5VarA2 = j4Var.a(pVar, map);
        } catch (a unused2) {
            pVar2 = pVar;
            Log.e("DecodeProcessor", "decodeQRUseFullImgTryHard AIScanException");
            pVar = pVar2;
        }
        if (z5VarA2 != null && z5VarA2.k() != null) {
            return a(z5VarA2, f, i, i2);
        }
        if (z5VarA2 != null && z5VarA2.j() != null && z5VarA2.j().length >= 3) {
            z5Var.b(z5VarA2.j());
        }
        if (z5Var != null) {
            try {
                if (z5Var.j() != null && z5Var.j().length >= 3 && !c3.m && (z5VarA = a(pVar, map, z5Var, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 1.0d})) != null && z5VarA.k() != null) {
                    return a(z5VarA, f, i, i2);
                }
            } catch (a unused3) {
                Log.e("DecodeProcessor", "decodeQRUseFullImgTryHard AIScanException");
            }
        }
        return a(pVar, j4Var, z3Var, z5Var, map, f);
    }

    private z5 a(p pVar, j4 j4Var, z3 z3Var, z5 z5Var, Map<g1, Object> map, float f) {
        z5 z5VarA = null;
        try {
            r5.a(this.a, z5Var);
            if (c3.c && c3.v[1]) {
                c3.s = true;
                z5VarA = j4Var.a(this.b, map);
                c3.s = false;
                if (z5VarA != null && z5VarA.k() != null) {
                    return a(z5VarA, f, 0, 0);
                }
            }
        } catch (a unused) {
            c3.s = false;
        }
        float fE = pVar.e() / pVar.c();
        if (fE < 1.0f) {
            fE = 1.0f / fE;
        }
        if (!c3.m && !c3.n) {
            double d = fE;
            if (d > 1.27d && d < 1.272d) {
                c3.u = true;
                try {
                    z5VarA = j4Var.a(new p(new o3(z3Var)), map);
                    if (z5VarA != null && z5VarA.k() != null) {
                        return a(z5VarA, f, 0, 0);
                    }
                } catch (a unused2) {
                    Log.e("DecodeProcessor", "decodeQRUseFullImgTryHardSpecialCase AIScanException");
                }
                c3.u = false;
            }
        }
        return z5VarA;
    }

    private z5 a(j4 j4Var, z3 z3Var, p pVar, Map<g1, Object> map, float f, z1 z1Var) throws a {
        p pVar2;
        z5 z5VarA = null;
        if (c3.a && !c3.b) {
            try {
                pVar2 = new p(new b3(z3Var));
                try {
                    z5 z5VarA2 = j4Var.a(pVar2, map);
                    if (z5VarA2 != null) {
                        try {
                            if (z5VarA2.k() != null) {
                                b2.a(z5VarA2.j(), f, z1Var);
                                return z5VarA2;
                            }
                        } catch (a unused) {
                            z5VarA = z5VarA2;
                            pVar = pVar2;
                            Log.e("DecodeProcessor", "decodeQRMultiHard AIScanException");
                            pVar2 = pVar;
                        }
                    }
                    z5VarA = z5VarA2;
                } catch (a unused2) {
                }
            } catch (a unused3) {
            }
            if (z5VarA != null && z5VarA.j() != null && z5VarA.j().length >= 3) {
                try {
                    z5VarA = a(pVar2, map, z5VarA, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 1.0d});
                    if (z5VarA != null && z5VarA.k() != null) {
                        b2.a(z5VarA.j(), f, z1Var);
                        return z5VarA;
                    }
                } catch (a unused4) {
                    Log.e("DecodeProcessor", "decodeQRMultiHard AIScanException");
                }
            }
        }
        p pVar3 = new p(new o3(z3Var));
        try {
            z5 z5VarA3 = j4Var.a(pVar3, map);
            if (z5VarA3 != null && z5VarA3.k() != null) {
                b2.a(z5VarA3.j(), f, z1Var);
                return z5VarA3;
            }
            throw a.a();
        } catch (a unused5) {
            if (c3.a && !c3.b && z5VarA != null && z5VarA.j() != null && z5VarA.j().length >= 3 && (z5VarA = a(pVar3, map, z5VarA, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 1.0d})) != null && z5VarA.k() != null) {
                b2.a(z5VarA.j(), f, z1Var);
            }
            return z5VarA;
        }
    }

    public z5 a(List<BarcodeFormat> list, z1 z1Var) {
        z5 z5VarA;
        j4 j4Var = new j4();
        HashMap map = new HashMap();
        map.put(g1.POSSIBLE_FORMATS, list);
        if (c3.c) {
            map.put(g1.PHOTO_MODE, Boolean.valueOf(c3.c));
        }
        try {
            if (z1Var != null) {
                z5VarA = j4Var.a(this.b, this.d, map, this.i, z1Var);
            } else {
                z5VarA = j4Var.a(this.b, (p) null, map, this.i, (z1) null);
            }
        } catch (a unused) {
            Log.e("DecodeProcessor", "decode1d AIScanException");
            z5VarA = null;
        }
        z5 z5Var = z5VarA;
        if (z5Var != null || c3.b || z1Var == null || !c3.c || z1Var.h() >= 0.8d) {
            return z5Var;
        }
        float fI = z1Var.i() % 180.0f;
        boolean z = true;
        boolean z2 = ((double) z1Var.c()) > ((double) this.b.c()) * 0.97d && ((fI < 5.0f && fI > -5.0f) || fI < -175.0f || fI > 175.0f);
        if (z1Var.b() <= ((double) this.b.e()) * 0.97d || ((fI >= 95.0f || fI <= 85.0f) && (fI >= -85.0f || fI <= -95.0f))) {
            z = false;
        }
        if (!z2 && !z) {
            return z5Var;
        }
        this.i.a();
        try {
            return j4Var.a(this.b, (p) null, map, this.i, (z1) null);
        } catch (a unused2) {
            Log.e("DecodeProcessor", "decode1d AIScanException");
            return z5Var;
        }
    }

    public List<z1> a(int i, boolean z) {
        List<z1> listA;
        ArrayList arrayList = new ArrayList();
        if (!c3.a) {
            return arrayList;
        }
        boolean z2 = c3.b;
        if (!z2) {
            byte[] bArrC = h4.c();
            byte[] bArrA = h4.a();
            byte[] bArrB = h4.b();
            LoadOpencvJNIUtil.setModel(bArrC, bArrC.length, bArrA, bArrA.length, bArrB, bArrB.length);
            p pVarA = this.b;
            long jCurrentTimeMillis = System.currentTimeMillis() % 10;
            boolean z3 = jCurrentTimeMillis % 2 == 0;
            boolean z4 = jCurrentTimeMillis % 3 == 0;
            if (i == 0 && !c3.c && z3) {
                pVarA = b(this.b);
            } else if (i == 0 && !c3.c && z4) {
                pVarA = a(b(this.b));
            }
            listA = b2.a(c3.b, pVarA, i, z);
        } else {
            listA = b2.a(z2, this.b, i, z);
        }
        a(listA);
        return listA;
    }

    private p a(p pVar) {
        int iE = pVar.e();
        int iC = pVar.c();
        int i = (int) (((double) iE) * 0.75d);
        int i2 = (int) (((double) iC) * 0.75d);
        int i3 = (iE - i) / 2;
        this.k += i3;
        int i4 = (iC - i2) / 2;
        this.l += i4;
        return pVar.a(i3, i4, i, i2);
    }

    private void a(List<z1> list) {
        for (z1 z1Var : list) {
            z1Var.a(this.a.c(), this.a.a(), this.k, this.l);
            float fMin = Math.min(Math.abs(z1Var.i() % 90.0f), 90.0f - Math.abs(z1Var.i() % 90.0f));
            if (z1Var.c() * z1Var.f() > this.a.a() * 0.9f * this.a.c() && fMin < 5.0f) {
                z1Var.b(this.a.c(), this.a.a());
            }
        }
    }

    private z5 a(p pVar, Map<g1, Object> map, z5 z5Var, double[] dArr) throws a {
        z5 z5VarA;
        if (pVar == null) {
            return null;
        }
        j4 j4Var = new j4();
        int[] iArr = {0, 0};
        byte[] bArrA = q6.a(pVar, map, z5Var, iArr, dArr);
        int i = iArr[0];
        int i2 = iArr[1];
        m5 m5Var = new m5(bArrA, i, i2, 0, 0, i, i2, false);
        try {
            z5VarA = j4Var.a(new p(new b3(m5Var)), map);
            if (z5VarA != null) {
                try {
                    if (z5VarA.k() != null) {
                        b6[] b6VarArrA = q6.a(z5VarA.j(), pVar.e(), pVar.c(), dArr);
                        z5VarA.a();
                        z5VarA.b(b6VarArrA);
                        return z5VarA;
                    }
                } catch (a unused) {
                    p pVar2 = new p(new o3(m5Var));
                    try {
                        z5 z5VarA2 = j4Var.a(pVar2, map);
                        if (z5VarA2 != null && z5VarA2.k() != null) {
                            b6[] b6VarArrA2 = q6.a(z5VarA2.j(), pVar.e(), pVar.c(), dArr);
                            z5VarA2.a();
                            z5VarA2.b(b6VarArrA2);
                            return z5VarA2;
                        }
                        throw a.a();
                    } catch (a unused2) {
                        pVar2.a(a(m5Var.b(), m5Var.c(), m5Var.a(), false));
                        try {
                            z5 z5VarA3 = j4Var.a(pVar2, map);
                            if (z5VarA3 != null && z5VarA3.k() != null) {
                                b6[] b6VarArrA3 = q6.a(z5VarA3.j(), pVar.e(), pVar.c(), dArr);
                                z5VarA3.a();
                                z5VarA3.b(b6VarArrA3);
                                return z5VarA3;
                            }
                            throw a.a();
                        } catch (a unused3) {
                            Log.e("DecodeProcessor", "rotatedQRBinarizer  AIScanException");
                            return z5VarA;
                        }
                    }
                }
            }
            throw a.a();
        } catch (a unused4) {
            z5VarA = z5Var;
        }
    }

    private z5 a(z5 z5Var, float f, int i, int i2) {
        if (z5Var != null && z5Var.j().length == 4 && (Math.abs(f - 1.0f) >= 1.0E-6f || i != 0 || i2 != 0)) {
            b6[] b6VarArr = new b6[4];
            for (int i3 = 0; i3 < 4; i3++) {
                b6VarArr[i3] = new b6((z5Var.j()[i3].b() * f) + i, (z5Var.j()[i3].c() * f) + i2);
            }
            z5Var.a();
            z5Var.a(b6VarArr);
        }
        return z5Var;
    }

    public static s a(byte[] bArr, int i, int i2, boolean z) throws a {
        int i3 = i / 11;
        byte[] bArrAdaptivebinary = LoadOpencvJNIUtil.adaptivebinary(bArr, i2, i, (i3 + (i3 % 2)) - 1, z);
        if (bArrAdaptivebinary != null) {
            s sVar = new s(i, i2);
            for (int i4 = 0; i4 < i2; i4++) {
                for (int i5 = 0; i5 < i; i5++) {
                    if (bArrAdaptivebinary[(i4 * i) + i5] == 0) {
                        sVar.c(i5, i4);
                    }
                }
            }
            return sVar;
        }
        throw a.a();
    }

    public static p a(byte[] bArr, int i, int i2) throws a {
        byte[] bArrSharpen = LoadOpencvJNIUtil.sharpen(bArr, i2, i);
        if (bArrSharpen != null) {
            return new p(new o3(new m5(bArrSharpen, i, i2, 0, 0, i, i2, false)));
        }
        throw a.a();
    }

    private static boolean a(p pVar, z1 z1Var) {
        if (c3.a && !c3.b) {
            float fD = z1Var.d();
            float fE = z1Var.e();
            float f = z1Var.f();
            float fC = z1Var.c();
            float f2 = fD - ((f * 0.2f) / 2.0f);
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            float f3 = fE - ((0.2f * fC) / 2.0f);
            float f4 = f3 >= 0.0f ? f3 : 0.0f;
            float fE2 = (f * 1.2f) + f2;
            if (fE2 > pVar.e()) {
                fE2 = pVar.e();
            }
            float fC2 = (fC * 1.2f) + f4;
            if (fC2 > pVar.c()) {
                fC2 = pVar.c();
            }
            float f5 = fE2 - f2;
            float f6 = fC2 - f4;
            if (f5 < pVar.e() / 2.0f && f6 < pVar.c() / 2.0f) {
                for (z1 z1Var2 : b2.a(c3.b, pVar.a((int) f2, (int) f4, (int) f5, (int) f6), 0, true)) {
                    boolean z = z1Var2.g() == 1.0f && ((double) z1Var2.h()) > 0.5d;
                    boolean z2 = z1Var.g() == 2.0f && z1Var2.g() == 2.0f && ((double) z1Var2.h()) > 0.7d;
                    boolean z3 = z1Var.g() == 3.0f && z1Var2.g() == 3.0f && ((double) z1Var2.h()) > 0.7d;
                    boolean z4 = z1Var.g() == 7.0f && z1Var2.g() == 7.0f && ((double) z1Var2.h()) > 0.7d;
                    boolean z5 = z1Var.g() == 6.0f && z1Var2.g() == 6.0f && ((double) z1Var2.h()) > 0.7d;
                    if (z || z2 || z3 || z4 || z5) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }
}

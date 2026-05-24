package com.huawei.hms.scankit.p;

import android.graphics.Bitmap;
import android.util.Log;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: DecodeMultiCodes.java */
/* JADX INFO: loaded from: classes4.dex */
public class h1 {
    private static boolean a = true;
    private static boolean b = false;
    private static boolean c = false;
    private static int d;
    private static LinkedList<z1> e = new LinkedList<>();
    private static LinkedList<k5> f = new LinkedList<>();
    private static LinkedList<k5> g = new LinkedList<>();
    private static boolean h;
    private static boolean i;
    private static long j;
    private static boolean k;

    static {
        h = !c3.a || c3.c;
        i = false;
        k = false;
        if (DynamicModuleInitializer.getContext() == null) {
            Log.e("ScankitDecode", "static initializer: context null");
            return;
        }
        Log.i("ScankitDecode", "static initializer: InitModuleBegin");
        h4.c(DynamicModuleInitializer.getContext(), "detect.ms");
        h4.a(DynamicModuleInitializer.getContext(), "angle.ms");
        h4.b(DynamicModuleInitializer.getContext(), "corner.ms");
        Log.i("ScankitDecode", "static initializer: InitModuleEnd");
    }

    public static z5 a(List<BarcodeFormat> list, i1 i1Var) {
        if (list.size() > 0) {
            return i1Var.e(list, null);
        }
        return null;
    }

    public static z5[] b(Bitmap bitmap, e6 e6Var) {
        byte[] bArrB = null;
        try {
            e6Var.a = bitmap.getWidth();
            e6Var.b = bitmap.getHeight();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byteBufferAllocate.flip();
            bArrB = new t5(e6Var.a, e6Var.b, byteBufferAllocate).b();
            byteBufferAllocate.clear();
        } catch (IllegalArgumentException unused) {
            y3.b(Constants.EXCEPTION, "IllegalArgumentException");
        } catch (Exception unused2) {
            y3.b(Constants.EXCEPTION, "Exception");
        } catch (OutOfMemoryError unused3) {
            y3.b(Constants.EXCEPTION, "OutOfMemoryError");
        } catch (UnsatisfiedLinkError unused4) {
            y3.b(Constants.EXCEPTION, "UnsatisfiedLinkError");
        } catch (UnsupportedOperationException unused5) {
            y3.b(Constants.EXCEPTION, "UnsupportedArgumentException");
        }
        return c(bArrB, e6Var);
    }

    public static z5[] c(byte[] bArr, e6 e6Var) {
        z5[] z5VarArr = new z5[0];
        try {
            return a(bArr, e6Var, true);
        } catch (IllegalArgumentException unused) {
            y3.b(Constants.EXCEPTION, "IllegalArgumentException");
            return z5VarArr;
        } catch (UnsatisfiedLinkError unused2) {
            y3.b(Constants.EXCEPTION, "UnsatisfiedLinkError");
            return z5VarArr;
        } catch (UnsupportedOperationException unused3) {
            y3.b(Constants.EXCEPTION, "UnsupportedArgumentException");
            return z5VarArr;
        } catch (Exception unused4) {
            y3.b(Constants.EXCEPTION, "Exception");
            return z5VarArr;
        } catch (OutOfMemoryError unused5) {
            y3.b(Constants.EXCEPTION, "OutOfMemoryError");
            return z5VarArr;
        }
    }

    public static z5[] a(Bitmap bitmap, e6 e6Var) {
        y3.b("scankit mul", "start decodeMultiCode pre");
        byte[] bArrB = null;
        try {
            e6Var.a = bitmap.getWidth();
            e6Var.b = bitmap.getHeight();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byteBufferAllocate.flip();
            bArrB = new t5(e6Var.a, e6Var.b, byteBufferAllocate).b();
            byteBufferAllocate.clear();
        } catch (IllegalArgumentException unused) {
            y3.b(Constants.EXCEPTION, "IllegalArgumentException");
        } catch (UnsupportedOperationException unused2) {
            y3.b(Constants.EXCEPTION, "UnsupportedArgumentException");
        } catch (Exception unused3) {
            y3.b(Constants.EXCEPTION, "Exception");
        } catch (OutOfMemoryError unused4) {
            y3.b(Constants.EXCEPTION, "OutOfMemoryError");
        } catch (UnsatisfiedLinkError unused5) {
            y3.b(Constants.EXCEPTION, "UnsatisfiedLinkError");
        }
        y3.b("scankit mul", "end decodeMultiCode pre");
        return b(bArrB, e6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b9  */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.huawei.hms.scankit.p.z5[] b(com.huawei.hms.scankit.p.z3 r32, com.huawei.hms.scankit.p.e6 r33) {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.h1.b(com.huawei.hms.scankit.p.z3, com.huawei.hms.scankit.p.e6):com.huawei.hms.scankit.p.z5[]");
    }

    public static z5[] a(ByteBuffer byteBuffer, e6 e6Var) {
        return b(byteBuffer.array(), e6Var);
    }

    public static z5[] a(z3 z3Var, e6 e6Var) {
        z5 z5VarA;
        boolean zP;
        List arrayList = new ArrayList();
        c3.a(e6Var);
        c3.a(1);
        if (e6Var.a >= 30 && e6Var.b >= 30 && z3Var != null) {
            List<List<BarcodeFormat>> listA = y2.a(e6Var.c);
            List<BarcodeFormat> list = listA.get(0);
            List<BarcodeFormat> list2 = listA.get(1);
            List<BarcodeFormat> list3 = listA.get(2);
            List<BarcodeFormat> list4 = listA.get(3);
            i1 i1Var = new i1(z3Var);
            y3.b("scankit mul", "start detectCodes");
            List<z1> listA2 = i1Var.a(1, c3.q);
            y3.b("scankit mul", "end detectCodes");
            if (listA2.size() > 0) {
                arrayList = a(listA2, i1Var, listA);
            } else if ((c3.c || !c3.a) && (z5VarA = a(i1Var, list, list2, list3, list4)) != null && z5VarA.k() != null) {
                arrayList.add(z5VarA);
            }
            List<z5> listA3 = b7.a(arrayList);
            if (c3.g && listA3.size() > 0 && listA3.get(0).k() != null) {
                return (z5[]) listA3.toArray(new z5[0]);
            }
            float fMax = 1.0f;
            if (c3.c || !c3.g) {
                zP = false;
            } else {
                if (listA3.size() > 0) {
                    zP = listA3.get(0).p();
                    fMax = Math.max(1.0f, listA3.get(0).l());
                } else {
                    zP = false;
                }
                int i2 = c3.k - 1;
                if (i2 <= 0) {
                    i2 = 0;
                }
                c3.k = i2;
                if (listA2.size() > 0) {
                    zP = zP || i1Var.c(listA2);
                }
                if (zP && i1Var.c(i1Var.a()) < 20.0f) {
                    zP = false;
                }
                if (zP) {
                    fMax = Math.max(fMax, i1Var.e());
                }
            }
            if (c3.g && zP) {
                z5 z5Var = new z5(fMax);
                z5Var.c(true);
                listA3.clear();
                listA3.add(z5Var);
                return (z5[]) listA3.toArray(new z5[0]);
            }
            if (listA3.size() > 0) {
                return (z5[]) listA3.toArray(new z5[0]);
            }
            return new z5[0];
        }
        throw new IllegalArgumentException("width or Height is Illeagle");
    }

    private static z5 a(i1 i1Var, List<BarcodeFormat> list, List<BarcodeFormat> list2, List<BarcodeFormat> list3, List<BarcodeFormat> list4) {
        z5 z5VarF = list.size() > 0 ? i1Var.f(list, null) : null;
        if (a(z5VarF) && list3.size() > 0) {
            z5VarF = i1Var.d(list3, null);
        }
        if (a(z5VarF) && list2.size() > 0 && h) {
            z5VarF = i1Var.a(list2, (z1) null);
        }
        return (!a(z5VarF) || list4.size() <= 0) ? z5VarF : i1Var.b(list4, (z1) null);
    }

    public static List<z5> a(List<z1> list, i1 i1Var, List<List<BarcodeFormat>> list2) {
        z5 z5VarG;
        z5 z5Var;
        List<BarcodeFormat> list3;
        boolean z;
        float fMax;
        boolean z2 = false;
        List<BarcodeFormat> list4 = list2.get(0);
        boolean z3 = true;
        List<BarcodeFormat> list5 = list2.get(1);
        List<BarcodeFormat> list6 = list2.get(2);
        List<BarcodeFormat> list7 = list2.get(3);
        List<BarcodeFormat> list8 = list2.get(4);
        List<BarcodeFormat> list9 = list2.get(5);
        List<BarcodeFormat> list10 = list2.get(6);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < list.size()) {
            i1Var.i.a();
            z1 z1Var = list.get(i2);
            boolean z4 = z1Var.g() == 5.0f ? z3 : z2;
            boolean z5 = z1Var.g() == 1.0f ? z3 : false;
            boolean z6 = z1Var.g() == 3.0f ? z3 : false;
            boolean z7 = z1Var.g() == 2.0f ? z3 : false;
            boolean z8 = z1Var.g() == 4.0f ? z3 : false;
            boolean z9 = z1Var.g() == 6.0f ? z3 : false;
            boolean z10 = z1Var.g() == 7.0f ? z3 : false;
            if (c3.b) {
                z4 = z1Var.g() == 1.0f ? z3 : false;
                z5 = z1Var.g() == 2.0f ? z3 : false;
                z6 = z1Var.g() == 2.0f ? z3 : false;
                z8 = z1Var.g() == 1.0f ? z3 : false;
                if (z1Var.g() == 2.0f) {
                    z7 = z3;
                    z5Var = null;
                } else {
                    z5Var = null;
                    z7 = false;
                }
            } else {
                z5Var = null;
            }
            y3.d("scankit mul", "start cropAndRotate");
            i1Var.b(z1Var);
            y3.d("scankit mul", "end cropAndRotate");
            y3.d("scankit mul", "start decode");
            z5 z5VarE = (a(z5Var) && list4.size() > 0 && z5) ? i1Var.e(list4, z1Var) : z5Var;
            if (a(z5VarE) && list7.size() > 0 && z6) {
                z5VarE = i1Var.b(list7, z1Var);
            }
            if (a(z5VarE) && list6.size() > 0 && z8) {
                z5VarE = i1Var.d(list6, z1Var);
            }
            if (a(z5VarE) && list8.size() > 0 && z7) {
                z5VarE = i1Var.b(list8, z1Var);
            }
            if (a(z5VarE) && list5.size() > 0 && z4) {
                z5VarE = i1Var.a(list5, z1Var);
            }
            if (a(z5VarE) && list9.size() > 0 && z10) {
                z5VarE = i1Var.c(list9, z1Var);
            }
            if (a(z5VarE) && list10.size() > 0 && z9) {
                list3 = list5;
                if (z1Var.h() > 0.6d || c3.c) {
                    z5 z5VarH = i1Var.h(list10, z1Var);
                    z5VarE = (z5VarH == null || i1.b(i1Var.a(), z1Var)) ? z5VarH : z5Var;
                }
            } else {
                list3 = list5;
            }
            if (c3.g && z5VarE != null && i1Var.b()) {
                if (i1Var.e() > 0.0f) {
                    fMax = Math.max(1.0f, i1Var.e());
                } else {
                    fMax = Math.max(1.0f, Math.max(i1Var.c(), i1Var.d()));
                }
                z5 z5Var2 = new z5(fMax);
                z = true;
                z5Var2.c(true);
                arrayList.add(z5Var2);
            } else {
                z = true;
                if (z5VarE != null && z5VarE.k() != null) {
                    arrayList.add(z5VarE);
                }
            }
            i2++;
            z3 = z;
            list5 = list3;
            z2 = false;
        }
        if (arrayList.size() == 0 && list4.size() > 0 && !c3.g && (z5VarG = i1Var.g(list4, null)) != null && z5VarG.k() != null) {
            arrayList.add(z5VarG);
        }
        y3.d("scankit mul", "end decode");
        return arrayList;
    }

    public static z5 b(List<z1> list, i1 i1Var, List<List<BarcodeFormat>> list2) {
        List<BarcodeFormat> list3;
        boolean z = false;
        List<BarcodeFormat> list4 = list2.get(0);
        List<BarcodeFormat> list5 = list2.get(1);
        List<BarcodeFormat> list6 = list2.get(2);
        List<BarcodeFormat> list7 = list2.get(3);
        List<BarcodeFormat> list8 = list2.get(4);
        List<BarcodeFormat> list9 = list2.get(5);
        List<BarcodeFormat> list10 = list2.get(6);
        int i2 = 0;
        z5 z5VarC = null;
        while (i2 < list.size()) {
            if (i2 > 0) {
                i1Var.i.a();
            }
            z1 z1Var = list.get(i2);
            boolean z2 = z1Var.g() == 5.0f ? true : z;
            boolean z3 = z1Var.g() == 1.0f ? true : z;
            boolean z4 = z1Var.g() == 2.0f ? true : z;
            boolean z5 = z1Var.g() == 3.0f ? true : z;
            boolean z6 = z1Var.g() == 4.0f ? true : z;
            boolean z7 = z1Var.g() == 6.0f ? true : z;
            boolean z8 = z1Var.g() == 7.0f ? true : z;
            if (c3.b) {
                z2 = z1Var.g() == 1.0f ? true : z;
                z3 = z1Var.g() == 2.0f ? true : z;
                z4 = z1Var.g() == 2.0f ? true : z;
                z5 = z1Var.g() == 2.0f ? true : z;
                z6 = z1Var.g() == 1.0f ? true : z;
            }
            i1Var.b(z1Var);
            if (a(z5VarC) && list4.size() > 0 && z3) {
                b = true;
                z5VarC = i1Var.e(list4, z1Var);
            }
            if (a(z5VarC) && list7.size() > 0 && z5) {
                z5VarC = i1Var.b(list7, z1Var);
            }
            if (a(z5VarC) && list8.size() > 0 && z4) {
                z5VarC = i1Var.b(list8, z1Var);
            }
            if (a(z5VarC) && list6.size() > 0 && z6) {
                z5VarC = i1Var.d(list6, z1Var);
            }
            if (a(z5VarC) && list5.size() > 0 && z2) {
                z5VarC = i1Var.a(list5, z1Var);
            }
            if (a(z5VarC) && list9.size() > 0 && z8) {
                z5VarC = i1Var.c(list9, z1Var);
            }
            if (a(z5VarC) && list10.size() > 0 && z7) {
                list3 = list4;
                if (z1Var.h() > 0.6d || c3.c) {
                    z5 z5VarH = i1Var.h(list10, z1Var);
                    z5VarC = (z5VarH == null || i1.b(i1Var.a(), z1Var)) ? z5VarH : null;
                }
            } else {
                list3 = list4;
            }
            if (z5VarC != null && z5VarC.k() != null) {
                return z5VarC;
            }
            i2++;
            list4 = list3;
            z = false;
        }
        return z5VarC;
    }

    private static z3 a(byte[] bArr, e6 e6Var) {
        int i2 = e6Var.a;
        int i3 = e6Var.b;
        if (e6Var.d) {
            int i4 = i2 * i3;
            byte[] bArr2 = new byte[i4];
            float f2 = 0.0f;
            for (int i5 = 0; i5 < i3; i5++) {
                for (int i6 = 0; i6 < i2; i6++) {
                    f2 += r9 & 255;
                    bArr2[(((i6 * i3) + i3) - i5) - 1] = bArr[(i5 * i2) + i6];
                }
            }
            float f3 = f2 / i4;
            if (f3 < 25.0f) {
                c3.e = true;
            } else if (f3 > 215.0f) {
                c3.d = true;
            }
            e6Var.a = i3;
            e6Var.b = i2;
            return new m5(bArr2, i3, i2, 0, 0, i3, i2, false);
        }
        return new m5(bArr, i2, i3, 0, 0, i2, i3, false);
    }

    public static z5[] b(byte[] bArr, e6 e6Var) {
        y3.b("scankit mul", "start decodeMultiCode");
        z5[] z5VarArr = new z5[0];
        try {
            z5[] z5VarArrA = a(bArr, e6Var, false);
            if (c3.g && z5VarArrA.length > 0 && z5VarArrA[0].p()) {
                return z5VarArrA;
            }
            int length = z5VarArrA.length;
            int[] iArr = new int[length];
            int i2 = 0;
            int i3 = 0;
            while (i2 < z5VarArrA.length) {
                int i4 = i2 + 1;
                for (int i5 = i4; i5 < z5VarArrA.length; i5++) {
                    if (b7.a(z5VarArrA[i2].j(), z5VarArrA[i5].j()) > 0.7d) {
                        iArr[i5] = 1;
                        i3++;
                    }
                }
                i2 = i4;
            }
            int length2 = z5VarArrA.length - i3;
            z5VarArr = new z5[length2];
            for (int i6 = 0; i6 < length2; i6++) {
                int i7 = i6;
                while (i7 < length) {
                    if (iArr[i7] != 1) {
                        break;
                    }
                    i7++;
                }
                z5VarArr[i6] = z5VarArrA[i7];
            }
        } catch (IllegalArgumentException unused) {
            y3.b(Constants.EXCEPTION, "IllegalArgumentException");
        } catch (OutOfMemoryError unused2) {
            y3.b(Constants.EXCEPTION, "OutOfMemoryError");
        } catch (UnsupportedOperationException unused3) {
            y3.b(Constants.EXCEPTION, "UnsupportedArgumentException");
        } catch (Exception unused4) {
            y3.b(Constants.EXCEPTION, "Exception");
        } catch (UnsatisfiedLinkError unused5) {
            y3.b(Constants.EXCEPTION, "UnsatisfiedLinkError");
        }
        y3.b("scankit mul", "end decodeMultiCode");
        return z5VarArr;
    }

    public static void a(boolean z) {
        c3.a = z;
    }

    private static void a() {
        c = false;
        e = new LinkedList<>();
        f = new LinkedList<>();
        g = new LinkedList<>();
        c3.d = false;
        c3.e = false;
    }

    public static z5[] a(byte[] bArr, e6 e6Var, boolean z) {
        int i2;
        int i3;
        y3.d("scankit mul", "start pre");
        LinkedList linkedList = new LinkedList();
        a();
        int iMin = Math.min(e6Var.a, e6Var.b);
        float f2 = iMin;
        float fMax = Math.max(e6Var.a, e6Var.b) / f2;
        int i4 = (int) (f2 * 1.78f);
        z3 z3VarA = a(bArr, e6Var);
        y3.d("Scankit", "init " + k);
        if ((c3.d || c3.e) && k) {
            return new z5[0];
        }
        k = true;
        e6 e6Var2 = new e6(e6Var);
        y3.d("scankit mul", "end pre");
        if (iMin > 500 && e6Var.a >= e6Var.b && e6Var.e && fMax > 3.0f) {
            c = true;
            e6Var2.a = i4;
            int i5 = e6Var.a - 1;
            while (i5 >= 0) {
                i5 -= i4;
                int i6 = i5 >= 0 ? i5 : 0;
                e6Var2.h = i6;
                e6Var2.i = 0;
                a(z3VarA, i6, 0, e6Var2);
            }
            Collections.sort(e);
            z5 z5VarA = a(z3VarA, e6Var2, linkedList, z, true, i4);
            if (z5VarA != null) {
                return new z5[]{z5VarA};
            }
            e = new LinkedList<>();
            Collections.sort(f);
            HashSet hashSet = new HashSet();
            for (k5 k5Var : f) {
                if (hashSet.add(Integer.valueOf(k5Var.b)) && (i3 = k5Var.b) >= i4 && i3 <= (e6Var.a - 1) - i4) {
                    e6Var2.a = i4;
                    e6Var2.j = true;
                    int i7 = i3 - (i4 / 2);
                    e6Var2.h = i7;
                    e6Var2.i = 0;
                    a(z3VarA, i7, 0, e6Var2);
                }
            }
            Collections.sort(e);
            z5 z5VarA2 = a(z3VarA, e6Var2, linkedList, z, true, i4);
            if (z5VarA2 != null) {
                return new z5[]{z5VarA2};
            }
        } else if (iMin > 500 && e6Var.e && fMax > 3.0f) {
            c = true;
            e6Var2.b = i4;
            int i8 = e6Var.b - 1;
            while (i8 >= 0) {
                i8 -= i4;
                int i9 = i8 >= 0 ? i8 : 0;
                e6Var2.h = 0;
                e6Var2.i = i9;
                a(z3VarA, 0, i9, e6Var2);
            }
            Collections.sort(e);
            z5 z5VarA3 = a(z3VarA, e6Var, linkedList, z, false, i4);
            if (z5VarA3 != null) {
                return new z5[]{z5VarA3};
            }
            e = new LinkedList<>();
            Collections.sort(g);
            HashSet hashSet2 = new HashSet();
            for (k5 k5Var2 : g) {
                if (hashSet2.add(Integer.valueOf(k5Var2.b)) && (i2 = k5Var2.b) >= i4 && i2 <= (e6Var.b - 1) - i4) {
                    int i10 = i2 - (i4 / 2);
                    e6Var2.b = i4;
                    e6Var2.j = true;
                    e6Var2.h = 0;
                    e6Var2.i = i10;
                    a(z3VarA, 0, i10, e6Var2);
                }
            }
            Collections.sort(e);
            z5 z5VarA4 = a(z3VarA, e6Var, linkedList, z, false, i4);
            if (z5VarA4 != null) {
                return new z5[]{z5VarA4};
            }
        } else {
            c = false;
            if (z) {
                return b(z3VarA, e6Var);
            }
            return a(z3VarA, e6Var);
        }
        z5[] z5VarArr = new z5[linkedList.size()];
        linkedList.toArray(z5VarArr);
        return z5VarArr;
    }

    private static void a(z3 z3Var, int i2, int i3, e6 e6Var) {
        c3.a(e6Var);
        byte[] bArrB = z3Var.a(i2, i3, e6Var.a, e6Var.b).b();
        int i4 = e6Var.a;
        int i5 = e6Var.b;
        List<z1> listA = new i1(new m5(bArrB, i4, i5, 0, 0, i4, i5, false)).a(0, c3.q);
        if (!e6Var.j) {
            a(listA, e6Var);
        }
        for (z1 z1Var : listA) {
            z1Var.a(e6Var.h, e6Var.i);
            e.offer(z1Var);
        }
    }

    private static z5 a(z3 z3Var, e6 e6Var, LinkedList<z5> linkedList, boolean z, boolean z2, int i2) {
        i1 i1Var = new i1(z3Var);
        List<List<BarcodeFormat>> listA = y2.a(e6Var.c);
        if (z) {
            z5 z5VarB = b(e, i1Var, listA);
            if (z5VarB == null || z5VarB.k() == null) {
                return null;
            }
            return z5VarB;
        }
        Iterator<z5> it2 = a(e, i1Var, listA).iterator();
        while (it2.hasNext()) {
            linkedList.offer(it2.next());
        }
        return null;
    }

    private static void a(List<z1> list, e6 e6Var) {
        for (z1 z1Var : list) {
            if (z1Var.d() < e6Var.a * 0.1f) {
                f.offer(new k5(z1Var, e6Var.h));
            } else {
                float fD = z1Var.d() + z1Var.f();
                int i2 = e6Var.a;
                if (fD > i2 * 0.9f) {
                    f.offer(new k5(z1Var, e6Var.h + i2));
                }
            }
            if (z1Var.e() < e6Var.b * 0.1f) {
                g.offer(new k5(z1Var, e6Var.i));
            } else {
                float fE = z1Var.e() + z1Var.c();
                int i3 = e6Var.b;
                if (fE > i3 * 0.9f) {
                    g.offer(new k5(z1Var, e6Var.i + i3));
                }
            }
        }
    }

    private static boolean a(z5 z5Var) {
        return z5Var == null || z5Var.k() == null;
    }
}

package com.huawei.hms.network.embedded;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class vd extends AbstractList<kd> implements RandomAccess {
    public final kd[] a;
    public final int[] b;

    public vd(kd[] kdVarArr, int[] iArr) {
        this.a = kdVarArr;
        this.b = iArr;
    }

    public static int a(hd hdVar) {
        return (int) (hdVar.B() / 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b8, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.huawei.hms.network.embedded.vd a(com.huawei.hms.network.embedded.kd... r11) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.vd.a(com.huawei.hms.network.embedded.kd[]):com.huawei.hms.network.embedded.vd");
    }

    public static void a(long j, hd hdVar, int i, List<kd> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        long j2;
        int i6;
        List<Integer> list3;
        long j3;
        int i7;
        List<kd> list4 = list;
        List<Integer> list5 = list2;
        if (i2 >= i3) {
            throw new AssertionError();
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (list4.get(i8).k() < i) {
                throw new AssertionError();
            }
        }
        kd kdVar = list.get(i2);
        kd kdVar2 = list4.get(i3 - 1);
        if (i == kdVar.k()) {
            int iIntValue = list5.get(i2).intValue();
            int i9 = i2 + 1;
            kd kdVar3 = list4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            kdVar = kdVar3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        long j4 = 2;
        if (kdVar.d(i) == kdVar2.d(i)) {
            int iMin = Math.min(kdVar.k(), kdVar2.k());
            int i10 = 0;
            int i11 = i;
            while (true) {
                if (i11 >= iMin) {
                    j2 = j4;
                    break;
                }
                j2 = j4;
                if (kdVar.d(i11) != kdVar2.d(i11)) {
                    break;
                }
                i10++;
                i11++;
                j4 = j2;
            }
            long jA = j + ((long) a(hdVar)) + j2 + ((long) i10) + 1;
            hdVar.writeInt(-i10);
            hdVar.writeInt(i5);
            int i12 = i;
            while (true) {
                i6 = i + i10;
                if (i12 >= i6) {
                    break;
                }
                hdVar.writeInt(kdVar.d(i12) & 255);
                i12++;
            }
            if (i4 + 1 == i3) {
                if (i6 != list4.get(i4).k()) {
                    throw new AssertionError();
                }
                hdVar.writeInt(list5.get(i4).intValue());
                return;
            } else {
                hd hdVar2 = new hd();
                hdVar.writeInt((int) ((((long) a(hdVar2)) + jA) * (-1)));
                a(jA, hdVar2, i6, list4, i4, i3, list5);
                hdVar.b(hdVar2, hdVar2.B());
                return;
            }
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (list4.get(i14 - 1).d(i) != list4.get(i14).d(i)) {
                i13++;
            }
        }
        long jA2 = j + ((long) a(hdVar)) + 2 + ((long) (i13 * 2));
        hdVar.writeInt(i13);
        hdVar.writeInt(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            byte bD = list4.get(i15).d(i);
            if (i15 == i4 || bD != list4.get(i15 - 1).d(i)) {
                hdVar.writeInt(bD & 255);
            }
        }
        hd hdVar3 = new hd();
        int i16 = i4;
        while (i16 < i3) {
            byte bD2 = list4.get(i16).d(i);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i18 = i3;
                    break;
                } else if (bD2 != list4.get(i18).d(i)) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i17 == i18 && i + 1 == list4.get(i16).k()) {
                hdVar.writeInt(list5.get(i16).intValue());
                list3 = list5;
                j3 = jA2;
                i7 = i18;
            } else {
                hdVar.writeInt((int) ((((long) a(hdVar3)) + jA2) * (-1)));
                list3 = list5;
                j3 = jA2;
                i7 = i18;
                a(j3, hdVar3, i + 1, list, i16, i7, list3);
                list4 = list;
            }
            jA2 = j3;
            i16 = i7;
            list5 = list3;
        }
        hdVar.b(hdVar3, hdVar3.B());
    }

    @Override // java.util.AbstractList, java.util.List
    public kd get(int i) {
        return this.a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.length;
    }
}

package com.huawei.hms.scankit.p;

import com.huawei.hms.network.embedded.bd;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: HighLevelEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m3 {
    static final String[] b = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};
    static final int[][] c = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};
    private static final int[][] d;
    static final int[][] e;
    private final byte[] a;

    /* JADX INFO: compiled from: HighLevelEncoder.java */
    static class a<State> implements Comparator<i6> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i6 i6Var, i6 i6Var2) {
            return i6Var.b() - i6Var2.b();
        }
    }

    static {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 5, 256);
        d = iArr;
        iArr[0][32] = 1;
        for (int i = 65; i <= 90; i++) {
            d[0][i] = i - 63;
        }
        d[1][32] = 1;
        for (int i2 = 97; i2 <= 122; i2++) {
            d[1][i2] = i2 - 95;
        }
        d[2][32] = 1;
        for (int i3 = 48; i3 <= 57; i3++) {
            d[2][i3] = i3 - 46;
        }
        int[] iArr2 = d[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, bd.r, 127};
        for (int i4 = 0; i4 < 28; i4++) {
            d[3][iArr3[i4]] = i4;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i5 = 0; i5 < 31; i5++) {
            int i6 = iArr4[i5];
            if (i6 > 0) {
                d[4][i6] = i5;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 6, 6);
        e = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = e;
        if (c7.a(iArr7, 0) && c7.a(iArr7[0], 4)) {
            iArr7[0][4] = 0;
        }
        if (c7.a(iArr7, 1) && c7.a(iArr7[1], 4)) {
            iArr7[1][4] = 0;
        }
        if (c7.a(iArr7, 1) && c7.a(iArr7[1], 0)) {
            iArr7[1][0] = 28;
        }
        if (c7.a(iArr7, 3) && c7.a(iArr7[3], 4)) {
            iArr7[3][4] = 0;
        }
        if (c7.a(iArr7, 2) && c7.a(iArr7[2], 4)) {
            iArr7[2][4] = 0;
        }
        if (c7.a(iArr7, 2) && c7.a(iArr7[2], 0)) {
            iArr7[2][0] = 15;
        }
    }

    public m3(byte[] bArr) {
        this.a = bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.huawei.hms.scankit.p.r a() {
        /*
            r8 = this;
            com.huawei.hms.scankit.p.i6 r0 = com.huawei.hms.scankit.p.i6.e
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1 = 0
            r2 = r1
        L8:
            byte[] r3 = r8.a
            int r4 = r3.length
            if (r2 >= r4) goto L4d
            int r4 = r2 + 1
            int r5 = r3.length
            if (r4 >= r5) goto L15
            r5 = r3[r4]
            goto L16
        L15:
            r5 = r1
        L16:
            r3 = r3[r2]
            r6 = 13
            if (r3 == r6) goto L37
            r6 = 44
            r7 = 32
            if (r3 == r6) goto L33
            r6 = 46
            if (r3 == r6) goto L2f
            r6 = 58
            if (r3 == r6) goto L2b
            goto L3d
        L2b:
            if (r5 != r7) goto L3d
            r3 = 5
            goto L3e
        L2f:
            if (r5 != r7) goto L3d
            r3 = 3
            goto L3e
        L33:
            if (r5 != r7) goto L3d
            r3 = 4
            goto L3e
        L37:
            r3 = 10
            if (r5 != r3) goto L3d
            r3 = 2
            goto L3e
        L3d:
            r3 = r1
        L3e:
            if (r3 <= 0) goto L46
            java.util.Collection r0 = a(r0, r2, r3)
            r2 = r4
            goto L4a
        L46:
            java.util.Collection r0 = r8.a(r0, r2)
        L4a:
            int r2 = r2 + 1
            goto L8
        L4d:
            com.huawei.hms.scankit.p.m3$a r1 = new com.huawei.hms.scankit.p.m3$a
            r1.<init>()
            java.lang.Object r0 = java.util.Collections.min(r0, r1)
            com.huawei.hms.scankit.p.i6 r0 = (com.huawei.hms.scankit.p.i6) r0
            byte[] r1 = r8.a
            com.huawei.hms.scankit.p.r r0 = r0.a(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.m3.a():com.huawei.hms.scankit.p.r");
    }

    private Collection<i6> a(Iterable<i6> iterable, int i) {
        LinkedList linkedList = new LinkedList();
        Iterator<i6> it2 = iterable.iterator();
        while (it2.hasNext()) {
            a(it2.next(), i, linkedList);
        }
        return a(linkedList);
    }

    private void a(i6 i6Var, int i, Collection<i6> collection) {
        if (c7.a(this.a, i)) {
            char c2 = (char) (this.a[i] & 255);
            int[][] iArr = d;
            boolean z = c7.a(iArr, i6Var.c()) && c7.a(iArr[i6Var.c()], (int) c2) && iArr[i6Var.c()][c2] > 0;
            i6 i6VarB = null;
            for (int i2 = 0; i2 <= 4; i2++) {
                int[][] iArr2 = d;
                int i3 = (c7.a(iArr2, i2) && c7.a(iArr2[i2], (int) c2)) ? iArr2[i2][c2] : 0;
                if (i3 > 0) {
                    if (i6VarB == null) {
                        i6VarB = i6Var.b(i);
                    }
                    if (!z || i2 == i6Var.c() || i2 == 2) {
                        collection.add(i6VarB.a(i2, i3));
                    }
                    if (!z && e[i6Var.c()][i2] >= 0) {
                        collection.add(i6VarB.b(i2, i3));
                    }
                }
            }
            int[][] iArr3 = d;
            if (c7.a(iArr3, i6Var.c()) && c7.a(iArr3[i6Var.c()], (int) c2)) {
                if (i6Var.a() > 0 || iArr3[i6Var.c()][c2] == 0) {
                    collection.add(i6Var.a(i));
                }
            }
        }
    }

    private static Collection<i6> a(Iterable<i6> iterable, int i, int i2) {
        LinkedList linkedList = new LinkedList();
        Iterator<i6> it2 = iterable.iterator();
        while (it2.hasNext()) {
            a(it2.next(), i, i2, linkedList);
        }
        return a(linkedList);
    }

    private static void a(i6 i6Var, int i, int i2, Collection<i6> collection) {
        i6 i6VarB = i6Var.b(i);
        collection.add(i6VarB.a(4, i2));
        if (i6Var.c() != 4) {
            collection.add(i6VarB.b(4, i2));
        }
        if (i2 == 3 || i2 == 4) {
            collection.add(i6VarB.a(2, 16 - i2).a(2, 1));
        }
        if (i6Var.a() > 0) {
            collection.add(i6Var.a(i).a(i + 1));
        }
    }

    private static Collection<i6> a(Iterable<i6> iterable) {
        LinkedList linkedList = new LinkedList();
        for (i6 i6Var : iterable) {
            Iterator it2 = linkedList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    i6 i6Var2 = (i6) it2.next();
                    if (i6Var2.a(i6Var)) {
                        break;
                    }
                    if (i6Var.a(i6Var2)) {
                        it2.remove();
                    }
                } else {
                    linkedList.add(i6Var);
                    break;
                }
            }
        }
        return linkedList;
    }
}

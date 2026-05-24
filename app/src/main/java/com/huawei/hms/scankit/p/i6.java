package com.huawei.hms.scankit.p;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* JADX INFO: compiled from: State.java */
/* JADX INFO: loaded from: classes4.dex */
final class i6 {
    static final i6 e = new i6(o6.b, 0, 0, 0);
    private final int a;
    private final o6 b;
    private final int c;
    private final int d;

    private i6(o6 o6Var, int i, int i2, int i3) {
        this.b = o6Var;
        this.a = i;
        this.c = i2;
        this.d = i3;
    }

    int a() {
        return this.c;
    }

    int b() {
        return this.d;
    }

    int c() {
        return this.a;
    }

    public String toString() {
        String[] strArr = m3.b;
        if (c7.a(strArr, this.a)) {
            return String.format(Locale.ENGLISH, "%s bits=%d bytes=%d", strArr[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    i6 a(int i, int i2) {
        int i3 = this.d;
        o6 o6VarA = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = m3.c[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            o6VarA = o6VarA.a(i6, i7);
            i3 += i7;
        }
        int i8 = i == 2 ? 4 : 5;
        return new i6(o6VarA.a(i2, i8), i, 0, i3 + i8);
    }

    i6 b(int i, int i2) {
        o6 o6VarA = this.b;
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        if (i3 >= 0) {
            int[][] iArr = m3.e;
            if (i3 < iArr.length && i > 0) {
                int[] iArr2 = iArr[i3];
                if (i < iArr2.length) {
                    o6VarA = o6VarA.a(iArr2[i], i4);
                }
            }
        }
        return new i6(o6VarA.a(i2, 5), this.a, 0, this.d + i4 + 5);
    }

    i6 a(int i) {
        o6 o6VarA = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int i4 = m3.c[i2][0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            o6VarA = o6VarA.a(i5, i6);
            i3 += i6;
            i2 = 0;
        }
        int i7 = this.c;
        i6 i6Var = new i6(o6VarA, i2, i7 + 1, i3 + ((i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8));
        return i6Var.c == 2078 ? i6Var.b(i + 1) : i6Var;
    }

    i6 b(int i) {
        int i2 = this.c;
        return i2 == 0 ? this : new i6(this.b.b(i - i2, i2), this.a, 0, this.d);
    }

    boolean a(i6 i6Var) {
        int i;
        int i2 = this.d + (m3.c[this.a][i6Var.a] >> 16);
        int i3 = i6Var.c;
        if (i3 > 0 && ((i = this.c) == 0 || i > i3)) {
            i2 += 10;
        }
        return i2 <= i6Var.d;
    }

    r a(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (o6 o6VarA = b(bArr.length).b; o6VarA != null; o6VarA = o6VarA.a()) {
            linkedList.addFirst(o6VarA);
        }
        r rVar = new r();
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            ((o6) it2.next()).a(rVar, bArr);
        }
        return rVar;
    }
}

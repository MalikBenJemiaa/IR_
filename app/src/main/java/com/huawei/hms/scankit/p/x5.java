package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ReedSolomonEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class x5 {
    private final z2 a;
    private final List<a3> b;

    public x5(z2 z2Var) {
        this.a = z2Var;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new a3(z2Var, new int[]{1}));
    }

    private a3 a(int i) {
        if (i >= this.b.size()) {
            List<a3> list = this.b;
            a3 a3VarC = list.get(list.size() - 1);
            for (int size = this.b.size(); size <= i; size++) {
                z2 z2Var = this.a;
                a3VarC = a3VarC.c(new a3(z2Var, new int[]{1, z2Var.a((size - 1) + z2Var.a())}));
                this.b.add(a3VarC);
            }
        }
        return this.b.get(i);
    }

    public void a(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                a3 a3VarA = a(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] iArrA = new a3(this.a, iArr2).a(i, 1).b(a3VarA)[1].a();
                int length2 = i - iArrA.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    iArr[length + i2] = 0;
                }
                System.arraycopy(iArrA, 0, iArr, length + length2, iArrA.length);
                return;
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}

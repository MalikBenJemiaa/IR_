package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: UPCEANExtensionSupport.java */
/* JADX INFO: loaded from: classes4.dex */
final class v6 {
    private static final int[] c = {1, 1, 2};
    private final t6 a = new t6();
    private final u6 b = new u6();

    v6() {
    }

    z5 a(int i, r rVar, int i2) throws a {
        int[] iArrA = w6.a(rVar, i2, false, c);
        try {
            return this.b.a(i, rVar, iArrA);
        } catch (a unused) {
            return this.a.a(i, rVar, iArrA);
        }
    }
}

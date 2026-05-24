package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: BarcodeRow.java */
/* JADX INFO: loaded from: classes4.dex */
final class l {
    private final byte[] a;
    private int b = 0;

    l(int i) {
        this.a = new byte[i];
    }

    private void a(int i, boolean z) {
        if (!c7.a(this.a, i)) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.a[i] = z ? (byte) 1 : (byte) 0;
    }

    void a(boolean z, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.b;
            this.b = i3 + 1;
            a(i3, z);
        }
    }

    byte[] a(int i) {
        int length = this.a.length * i;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = this.a[i2 / i];
        }
        return bArr;
    }
}

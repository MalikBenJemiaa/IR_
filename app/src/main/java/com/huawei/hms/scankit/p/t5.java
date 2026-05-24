package com.huawei.hms.scankit.p;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: RGBLuminanceSource.java */
/* JADX INFO: loaded from: classes4.dex */
public final class t5 extends z3 {
    private final byte[] c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;

    public t5(int i, int i2, ByteBuffer byteBuffer) {
        super(i, i2);
        this.d = i;
        this.e = i2;
        this.f = 0;
        this.g = 0;
        byte[] bArrArray = byteBuffer.array();
        int i3 = i * i2;
        this.c = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * 4;
            if ((bArrArray[i5 + 3] & 255) == 0) {
                this.c[i4] = -1;
            } else {
                this.c[i4] = (byte) ((((((bArrArray[i5] & 255) * 306) + ((bArrArray[i5 + 1] & 255) * TypedValues.Motion.TYPE_PATH_ROTATE)) + ((bArrArray[i5 + 2] & 255) * 117)) + 512) >> 10);
            }
        }
    }

    @Override // com.huawei.hms.scankit.p.z3
    public byte[] a(int i, byte[] bArr) {
        if (i < 0 || i >= a()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i);
        }
        int iC = c();
        if (bArr == null || bArr.length < iC) {
            bArr = new byte[iC];
        }
        System.arraycopy(this.c, ((i + this.g) * this.d) + this.f, bArr, 0, iC);
        return bArr;
    }

    @Override // com.huawei.hms.scankit.p.z3
    public byte[] b() {
        int iC = c();
        int iA = a();
        int i = this.d;
        if (iC == i && iA == this.e) {
            return this.c;
        }
        int i2 = iC * iA;
        byte[] bArr = new byte[i2];
        int i3 = (this.g * i) + this.f;
        if (iC == i) {
            System.arraycopy(this.c, i3, bArr, 0, i2);
            return bArr;
        }
        for (int i4 = 0; i4 < iA; i4++) {
            System.arraycopy(this.c, i3, bArr, i4 * iC, iC);
            i3 += this.d;
        }
        return bArr;
    }

    @Override // com.huawei.hms.scankit.p.z3
    public z3 a(int i, int i2, int i3, int i4) {
        return new t5(this.c, this.d, this.e, this.f + i, this.g + i2, i3, i4);
    }

    private t5(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6) {
        super(i5, i6);
        if (i5 + i3 <= i && i6 + i4 <= i2) {
            this.c = bArr;
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }
}

package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class de extends kd {
    public final transient byte[][] g;
    public final transient int[] h;

    public de(hd hdVar, int i) {
        super(null);
        ie.a(hdVar.b, 0L, i);
        be beVar = hdVar.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = beVar.c;
            int i6 = beVar.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            beVar = beVar.f;
        }
        this.g = new byte[i4][];
        this.h = new int[i4 * 2];
        be beVar2 = hdVar.a;
        int i7 = 0;
        while (i2 < i) {
            this.g[i7] = beVar2.a;
            i2 += beVar2.c - beVar2.b;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.h;
            iArr[i7] = i2;
            iArr[this.g.length + i7] = beVar2.b;
            beVar2.d = true;
            i7++;
            beVar2 = beVar2.f;
        }
    }

    private int f(int i) {
        int iBinarySearch = Arrays.binarySearch(this.h, 0, this.g.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private kd p() {
        return new kd(n());
    }

    private Object q() {
        return p();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public int a(byte[] bArr, int i) {
        return p().a(bArr, i);
    }

    @Override // com.huawei.hms.network.embedded.kd
    public kd a(int i, int i2) {
        return p().a(i, i2);
    }

    @Override // com.huawei.hms.network.embedded.kd
    public String a(Charset charset) {
        return p().a(charset);
    }

    @Override // com.huawei.hms.network.embedded.kd
    public void a(hd hdVar) {
        int length = this.g.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.h;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            be beVar = new be(this.g[i], i3, (i3 + i4) - i2, true, false);
            be beVar2 = hdVar.a;
            if (beVar2 == null) {
                beVar.g = beVar;
                beVar.f = beVar;
                hdVar.a = beVar;
            } else {
                beVar2.g.a(beVar);
            }
            i++;
            i2 = i4;
        }
        hdVar.b += (long) i2;
    }

    @Override // com.huawei.hms.network.embedded.kd
    public void a(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        int length = this.g.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.h;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            outputStream.write(this.g[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
    }

    @Override // com.huawei.hms.network.embedded.kd
    public boolean a(int i, kd kdVar, int i2, int i3) {
        if (i < 0 || i > k() - i3) {
            return false;
        }
        int iF = f(i);
        while (i3 > 0) {
            int i4 = iF == 0 ? 0 : this.h[iF - 1];
            int iMin = Math.min(i3, ((this.h[iF] - i4) + i4) - i);
            int[] iArr = this.h;
            byte[][] bArr = this.g;
            if (!kdVar.a(i2, bArr[iF], (i - i4) + iArr[bArr.length + iF], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iF++;
        }
        return true;
    }

    @Override // com.huawei.hms.network.embedded.kd
    public boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > k() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iF = f(i);
        while (i3 > 0) {
            int i4 = iF == 0 ? 0 : this.h[iF - 1];
            int iMin = Math.min(i3, ((this.h[iF] - i4) + i4) - i);
            int[] iArr = this.h;
            byte[][] bArr2 = this.g;
            if (!ie.a(bArr2[iF], (i - i4) + iArr[bArr2.length + iF], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iF++;
        }
        return true;
    }

    @Override // com.huawei.hms.network.embedded.kd
    public int b(byte[] bArr, int i) {
        return p().b(bArr, i);
    }

    @Override // com.huawei.hms.network.embedded.kd
    public ByteBuffer b() {
        return ByteBuffer.wrap(n()).asReadOnlyBuffer();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public kd c(kd kdVar) {
        return p().c(kdVar);
    }

    @Override // com.huawei.hms.network.embedded.kd
    public String c() {
        return p().c();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public byte d(int i) {
        ie.a(this.h[this.g.length - 1], i, 1L);
        int iF = f(i);
        int i2 = iF == 0 ? 0 : this.h[iF - 1];
        int[] iArr = this.h;
        byte[][] bArr = this.g;
        return bArr[iF][(i - i2) + iArr[bArr.length + iF]];
    }

    @Override // com.huawei.hms.network.embedded.kd
    public kd d(kd kdVar) {
        return p().d(kdVar);
    }

    @Override // com.huawei.hms.network.embedded.kd
    public String d() {
        return p().d();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public kd e(int i) {
        return p().e(i);
    }

    @Override // com.huawei.hms.network.embedded.kd
    public String e() {
        return p().e();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kd) {
            kd kdVar = (kd) obj;
            if (kdVar.k() == k() && a(0, kdVar, 0, k())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.huawei.hms.network.embedded.kd
    public byte[] f() {
        return n();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public kd g() {
        return p().g();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public kd h() {
        return p().h();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int length = this.g.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.g[i2];
            int[] iArr = this.h;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.b = i3;
        return i3;
    }

    @Override // com.huawei.hms.network.embedded.kd
    public kd i() {
        return p().i();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public int k() {
        return this.h[this.g.length - 1];
    }

    @Override // com.huawei.hms.network.embedded.kd
    public kd l() {
        return p().l();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public kd m() {
        return p().m();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public byte[] n() {
        int[] iArr = this.h;
        byte[][] bArr = this.g;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.h;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.g[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.huawei.hms.network.embedded.kd
    public String o() {
        return p().o();
    }

    @Override // com.huawei.hms.network.embedded.kd
    public String toString() {
        return p().toString();
    }
}

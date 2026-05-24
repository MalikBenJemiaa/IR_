package com.huawei.hms.network.embedded;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class be {
    public static final int h = 8192;
    public static final int i = 1024;
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public be f;
    public be g;

    public be() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public be(byte[] bArr, int i2, int i3, boolean z, boolean z2) {
        this.a = bArr;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = z2;
    }

    public final be a(int i2) {
        be beVarA;
        if (i2 <= 0 || i2 > this.c - this.b) {
            throw new IllegalArgumentException();
        }
        if (i2 >= 1024) {
            beVarA = c();
        } else {
            beVarA = ce.a();
            System.arraycopy(this.a, this.b, beVarA.a, 0, i2);
        }
        beVarA.c = beVarA.b + i2;
        this.b += i2;
        this.g.a(beVarA);
        return beVarA;
    }

    public final be a(be beVar) {
        beVar.g = this;
        beVar.f = this.f;
        this.f.g = beVar;
        this.f = beVar;
        return beVar;
    }

    public final void a() {
        be beVar = this.g;
        if (beVar == this) {
            throw new IllegalStateException();
        }
        if (beVar.e) {
            int i2 = this.c - this.b;
            if (i2 > (8192 - beVar.c) + (beVar.d ? 0 : beVar.b)) {
                return;
            }
            a(beVar, i2);
            b();
            ce.a(this);
        }
    }

    public final void a(be beVar, int i2) {
        if (!beVar.e) {
            throw new IllegalArgumentException();
        }
        int i3 = beVar.c;
        int i4 = i3 + i2;
        if (i4 > 8192) {
            if (beVar.d) {
                throw new IllegalArgumentException();
            }
            int i5 = beVar.b;
            if (i4 - i5 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = beVar.a;
            System.arraycopy(bArr, i5, bArr, 0, i3 - i5);
            beVar.c -= beVar.b;
            beVar.b = 0;
        }
        System.arraycopy(this.a, this.b, beVar.a, beVar.c, i2);
        beVar.c += i2;
        this.b += i2;
    }

    @Nullable
    public final be b() {
        be beVar = this.f;
        be beVar2 = beVar != this ? beVar : null;
        be beVar3 = this.g;
        beVar3.f = beVar;
        this.f.g = beVar3;
        this.f = null;
        this.g = null;
        return beVar2;
    }

    public final be c() {
        this.d = true;
        return new be(this.a, this.b, this.c, true, false);
    }

    public final be d() {
        return new be((byte[]) this.a.clone(), this.b, this.c, false, true);
    }
}

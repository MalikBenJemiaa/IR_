package com.huawei.hms.network.embedded;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class e extends h {
    public float[] g;

    public float a(int i) {
        return this.g[i];
    }

    @Override // com.huawei.hms.network.embedded.h
    public float a(q qVar, int i, int i2, int i3) {
        m[] mVarArr = this.f[i];
        if (i3 == 0) {
            i3 = mVarArr.length;
        }
        float fA = 0.0f;
        for (int i4 = 0; i4 < i3; i4++) {
            fA += this.g[i4] * mVarArr[i4].a(qVar, i2);
        }
        return fA;
    }

    @Override // com.huawei.hms.network.embedded.h, com.huawei.hms.network.embedded.i
    public void a(d dVar, t tVar, boolean z) throws IOException {
        super.a(dVar, tVar, z);
        if (this.d.a != 0) {
            this.g = tVar.f((int) tVar.readLong());
        }
    }
}

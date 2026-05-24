package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class g extends f {
    public float[] d;

    public static class a implements Serializable {
        public final int[] a;

        public a(t tVar) throws IOException {
            tVar.x();
            tVar.readInt();
            this.a = tVar.g(32);
        }
    }

    public float a(int i) {
        return this.d[(this.b * this.c) + i];
    }

    public float a(int i, int i2) {
        return this.d[(i * this.c) + i2];
    }

    public float a(q qVar, int i) {
        float fA = a(i);
        for (int i2 = 0; i2 < this.b; i2++) {
            float fA2 = qVar.a(i2);
            if (!Float.isNaN(fA2)) {
                fA += fA2 * a(i2, i);
            }
        }
        return fA;
    }

    public int a() {
        return this.b;
    }

    @Override // com.huawei.hms.network.embedded.i
    public void a(d dVar, t tVar, boolean z) throws IOException {
        new a(tVar);
        long j = tVar.readLong();
        if (j == 0) {
            this.d = new float[(this.b + 1) * this.c];
        } else {
            this.d = tVar.f((int) j);
        }
    }

    public int b() {
        return this.c;
    }

    @Override // com.huawei.hms.network.embedded.f, com.huawei.hms.network.embedded.i
    public /* bridge */ /* synthetic */ void b(int i) {
        super.b(i);
    }

    @Override // com.huawei.hms.network.embedded.i
    public String[] b(q qVar, int i) {
        throw new UnsupportedOperationException("gblinear does not support predict leaf path");
    }

    @Override // com.huawei.hms.network.embedded.f, com.huawei.hms.network.embedded.i
    public /* bridge */ /* synthetic */ void c(int i) {
        super.c(i);
    }

    @Override // com.huawei.hms.network.embedded.i
    public int[] c(q qVar, int i) {
        throw new UnsupportedOperationException("gblinear does not support predict leaf index");
    }

    @Override // com.huawei.hms.network.embedded.i
    public float[] d(q qVar, int i) {
        float[] fArr = new float[this.c];
        for (int i2 = 0; i2 < this.c; i2++) {
            fArr[i2] = a(qVar, i2);
        }
        return fArr;
    }

    @Override // com.huawei.hms.network.embedded.i
    public float e(q qVar, int i) {
        if (this.c == 1) {
            return a(qVar, 0);
        }
        throw new IllegalStateException("Can't invoke predictSingle() because this model outputs multiple values: " + this.c);
    }
}

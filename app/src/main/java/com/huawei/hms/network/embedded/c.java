package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.i;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Serializable {
    public a a;
    public k b;
    public String c;
    public String d;
    public j e;
    public i f;
    public float g;

    public static class a implements Serializable {
        public final float a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int[] h;

        public a(float f, int i, t tVar) throws IOException {
            this.a = f;
            this.b = i;
            this.c = tVar.readInt();
            this.d = tVar.readInt();
            this.e = tVar.readInt();
            this.f = tVar.x();
            this.g = tVar.x();
            this.h = tVar.g(27);
        }
    }

    public c(InputStream inputStream) throws IOException {
        this(inputStream, null);
    }

    public c(InputStream inputStream, d dVar) throws IOException {
        dVar = dVar == null ? d.c : dVar;
        t tVar = new t(inputStream);
        a(tVar);
        a(dVar);
        g();
        this.f.a(dVar, tVar, this.a.d != 0);
        this.g = this.a.f >= 1 ? this.e.b(this.a.a) : this.a.a;
    }

    public void a(d dVar) {
        j jVarA = dVar.a();
        this.e = jVarA;
        if (jVarA == null) {
            this.e = j.a(this.c);
        }
    }

    public void a(t tVar) throws IOException {
        int iB;
        float fT;
        byte[] bArrD = tVar.d(4);
        byte[] bArrD2 = tVar.d(4);
        byte b = bArrD[0];
        if (b != 98 || bArrD[1] != 105 || bArrD[2] != 110 || bArrD[3] != 102) {
            if (b == 0 && bArrD[1] == 5 && bArrD[2] == 95) {
                byte b2 = bArrD[3];
                String str = (b2 == 99 && bArrD2[0] == 108 && bArrD2[1] == 115 && bArrD2[2] == 95) ? k.g : (b2 == 114 && bArrD2[0] == 101 && bArrD2[1] == 103 && bArrD2[2] == 95) ? k.h : null;
                if (str != null) {
                    this.b = new k(str, tVar.i((bArrD2[3] << 8) + tVar.s()), tVar);
                    fT = tVar.t();
                }
            }
            float fA = tVar.a(bArrD);
            iB = tVar.b(bArrD2);
            fT = fA;
            this.a = new a(fT, iB, tVar);
            this.c = tVar.v();
            this.d = tVar.v();
        }
        fT = tVar.a(bArrD2);
        iB = tVar.x();
        this.a = new a(fT, iB, tVar);
        this.c = tVar.v();
        this.d = tVar.v();
    }

    public float[] a(q qVar, float f) {
        return a(qVar, f, 0);
    }

    public float[] a(q qVar, float f, int i) {
        return this.e.a(b(qVar, f, i));
    }

    public float[] a(q qVar, boolean z) {
        return a(qVar, z, 0);
    }

    public float[] a(q qVar, boolean z, int i) {
        float[] fArrB = b(qVar, this.g, i);
        return !z ? this.e.a(fArrB) : fArrB;
    }

    public float b() {
        return this.g;
    }

    public float b(q qVar, boolean z) {
        return b(qVar, z, 0);
    }

    public float b(q qVar, boolean z, int i) {
        float f = f(qVar, i);
        return !z ? this.e.a(f) : f;
    }

    public float[] b(q qVar) {
        return a(qVar, false);
    }

    public float[] b(q qVar, float f, int i) {
        float[] fArrD = this.f.d(qVar, i);
        for (int i2 = 0; i2 < fArrD.length; i2++) {
            fArrD[i2] = fArrD[i2] + f;
        }
        return fArrD;
    }

    public String[] b(q qVar, int i) {
        return this.f.b(qVar, i);
    }

    public i c() {
        return this.f;
    }

    public int[] c(q qVar) {
        return c(qVar, 0);
    }

    public int[] c(q qVar, int i) {
        return this.f.c(qVar, i);
    }

    public int d() {
        return this.a.c;
    }

    public String[] d(q qVar) {
        return b(qVar, 0);
    }

    public float e(q qVar) {
        return b(qVar, false);
    }

    public String e() {
        return this.c;
    }

    public float f(q qVar, int i) {
        return this.f.e(qVar, i) + this.g;
    }

    public k f() {
        return this.b;
    }

    public void g() {
        this.e = j.a(this.c);
        i iVarA = i.a.a(this.d);
        this.f = iVarA;
        iVarA.b(this.a.c);
        this.f.c(this.a.b);
    }
}

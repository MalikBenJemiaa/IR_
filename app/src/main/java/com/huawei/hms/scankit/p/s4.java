package com.huawei.hms.scankit.p;

import androidx.camera.video.AudioStats;

/* JADX INFO: compiled from: OtsuBinarizer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class s4 extends b3 {
    private s e;
    private z3 f;

    public s4(z3 z3Var) {
        super(z3Var);
        this.f = z3Var;
    }

    @Override // com.huawei.hms.scankit.p.b3, com.huawei.hms.scankit.p.o
    public s a() {
        s sVar = this.e;
        if (sVar != null) {
            return sVar;
        }
        z3 z3VarC = c();
        int iC = z3VarC.c();
        int iA = z3VarC.a();
        byte[] bArrB = z3VarC.b();
        s sVar2 = new s(iC, iA);
        byte[] bArrB2 = this.f.b();
        int iC2 = this.f.c();
        int iA2 = this.f.a();
        int i = 256;
        int[] iArr = new int[256];
        for (int i2 = 0; i2 < iA2; i2++) {
            int i3 = i2 * iC2;
            for (int i4 = 0; i4 < iC2; i4++) {
                int i5 = bArrB2[i3 + i4] & 255;
                iArr[i5] = iArr[i5] + 1;
            }
        }
        int i6 = 0;
        int i7 = 0;
        double d = AudioStats.AUDIO_AMPLITUDE_NONE;
        while (i6 < i) {
            int i8 = 0;
            int i9 = 0;
            double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
            while (i8 < i6) {
                int i10 = iArr[i8];
                i9 += i10;
                d2 += (double) (i10 * i8);
                i8++;
                iArr = iArr;
                i = 256;
            }
            int[] iArr2 = iArr;
            int i11 = 0;
            double d3 = AudioStats.AUDIO_AMPLITUDE_NONE;
            int i12 = i6;
            for (int i13 = i; i12 < i13; i13 = 256) {
                int i14 = iArr2[i12];
                i11 += i14;
                d3 += (double) (i14 * i12);
                i12++;
                i9 = i9;
            }
            int i15 = i9;
            double d4 = i15;
            int i16 = i6;
            int i17 = iC2;
            double d5 = iC2 * iA2;
            double d6 = d4 / d5;
            double d7 = i11;
            double d8 = d7 / d5;
            double d9 = i15 > 0 ? d2 / d4 : AudioStats.AUDIO_AMPLITUDE_NONE;
            double d10 = i11 > 0 ? d3 / d7 : AudioStats.AUDIO_AMPLITUDE_NONE;
            double d11 = (d6 * d9) + (d8 * d10);
            double d12 = d9 - d11;
            double d13 = d10 - d11;
            double d14 = (d6 * d12 * d12) + (d8 * d13 * d13);
            if (d14 > d) {
                i7 = i16;
                d = d14;
            }
            i6 = i16 + 1;
            iC2 = i17;
            iArr = iArr2;
            i = 256;
        }
        for (int i18 = 0; i18 < iA; i18++) {
            int i19 = i18 * iC;
            for (int i20 = 0; i20 < iC; i20++) {
                if ((bArrB[i19 + i20] & 255) <= i7) {
                    sVar2.c(i20, i18);
                }
            }
        }
        this.e = sVar2;
        return sVar2;
    }
}

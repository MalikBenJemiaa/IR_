package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* JADX INFO: compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zbkl extends zbkn {
    final /* synthetic */ zbkm zba;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zbkl(zbkm zbkmVar, zbko zbkoVar, CharSequence charSequence) {
        super(zbkoVar, charSequence);
        this.zba = zbkmVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkn
    public final int zbc(int i) {
        return i + this.zba.zba.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        r7 = r7 + 1;
     */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zbd(int r7) {
        /*
            r6 = this;
            java.lang.CharSequence r0 = r6.zbb
            int r0 = r0.length()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkm r1 = r6.zba
            java.lang.String r1 = r1.zba
            int r1 = r1.length()
            int r0 = r0 - r1
        Lf:
            if (r7 > r0) goto L2d
            r2 = 0
        L12:
            if (r2 >= r1) goto L2c
            java.lang.CharSequence r3 = r6.zbb
            int r4 = r2 + r7
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkm r5 = r6.zba
            java.lang.String r5 = r5.zba
            char r3 = r3.charAt(r4)
            char r4 = r5.charAt(r2)
            if (r3 == r4) goto L29
            int r7 = r7 + 1
            goto Lf
        L29:
            int r2 = r2 + 1
            goto L12
        L2c:
            return r7
        L2d:
            r7 = -1
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkl.zbd(int):int");
    }
}

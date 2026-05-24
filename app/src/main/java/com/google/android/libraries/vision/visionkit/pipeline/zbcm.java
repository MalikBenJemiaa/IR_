package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbun;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* JADX INFO: compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zbcm extends zbuf implements zbvn {
    private static final zbcm zbb;
    private zbun zbd = zby();

    static {
        zbcm zbcmVar = new zbcm();
        zbb = zbcmVar;
        zbuf.zbD(zbcm.class, zbcmVar);
    }

    private zbcm() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbck.class});
        }
        if (i2 == 3) {
            return new zbcm();
        }
        zbcg zbcgVar = null;
        if (i2 == 4) {
            return new zbcl(zbcgVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}

package com.google.mlkit.vision.text.pipeline;

import androidx.media3.common.C;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbaaw;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* JADX INFO: loaded from: classes3.dex */
final class zbg {
    static String zba(List list) {
        Iterator it2 = list.iterator();
        float fZbc = 0.0f;
        String strZbf = C.LANGUAGE_UNDETERMINED;
        while (it2.hasNext()) {
            zbaaw zbaawVar = (zbaaw) it2.next();
            if (fZbc < zbaawVar.zbc()) {
                fZbc = zbaawVar.zbc();
                strZbf = zbaawVar.zbf();
            }
        }
        return strZbf;
    }
}

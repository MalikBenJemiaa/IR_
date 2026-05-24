package com.google.android.gms.internal.common;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.7.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzaf extends zzac {
    public zzaf() {
        super(4);
    }

    public final zzaf zzb(Object obj) {
        super.zza(obj);
        return this;
    }

    public final zzaf zzc(Iterator it2) {
        while (it2.hasNext()) {
            super.zza(it2.next());
        }
        return this;
    }

    public final zzaj zzd() {
        this.zzc = true;
        return zzaj.zzq(this.zza, this.zzb);
    }

    zzaf(int i) {
        super(4);
    }
}

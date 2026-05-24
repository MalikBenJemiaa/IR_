package com.google.android.gms.measurement.internal;

import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class zzjv extends zzav {
    private final /* synthetic */ zziz zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzjv(zziz zzizVar, zzil zzilVar) {
        super(zzilVar);
        this.zza = zzizVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzav
    public final void zzb() {
        if (this.zza.zzu.zzah()) {
            this.zza.zzp.zza(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }
}

package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class zzkb implements Runnable {
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzdd zza;
    private final /* synthetic */ zziz zzb;

    zzkb(zziz zzizVar, com.google.android.gms.internal.measurement.zzdd zzddVar) {
        this.zza = zzddVar;
        this.zzb = zzizVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r7 = this;
            com.google.android.gms.measurement.internal.zziz r0 = r7.zzb
            com.google.android.gms.measurement.internal.zzml r0 = r0.zzp()
            com.google.android.gms.measurement.internal.zzgl r1 = r0.zzk()
            com.google.android.gms.measurement.internal.zzin r1 = r1.zzn()
            boolean r1 = r1.zzj()
            r2 = 0
            if (r1 != 0) goto L24
            com.google.android.gms.measurement.internal.zzfw r0 = r0.zzj()
            com.google.android.gms.measurement.internal.zzfy r0 = r0.zzv()
            java.lang.String r1 = "Analytics storage consent denied; will not get session id"
            r0.zza(r1)
        L22:
            r0 = r2
            goto L55
        L24:
            com.google.android.gms.measurement.internal.zzgl r1 = r0.zzk()
            com.google.android.gms.common.util.Clock r3 = r0.zzb()
            long r3 = r3.currentTimeMillis()
            boolean r1 = r1.zza(r3)
            if (r1 != 0) goto L22
            com.google.android.gms.measurement.internal.zzgl r1 = r0.zzk()
            com.google.android.gms.measurement.internal.zzgm r1 = r1.zzl
            long r3 = r1.zza()
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L47
            goto L22
        L47:
            com.google.android.gms.measurement.internal.zzgl r0 = r0.zzk()
            com.google.android.gms.measurement.internal.zzgm r0 = r0.zzl
            long r0 = r0.zza()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L55:
            if (r0 == 0) goto L69
            com.google.android.gms.measurement.internal.zziz r1 = r7.zzb
            com.google.android.gms.measurement.internal.zzhj r1 = r1.zzu
            com.google.android.gms.measurement.internal.zznt r1 = r1.zzt()
            com.google.android.gms.internal.measurement.zzdd r2 = r7.zza
            long r3 = r0.longValue()
            r1.zza(r2, r3)
            return
        L69:
            com.google.android.gms.internal.measurement.zzdd r0 = r7.zza     // Catch: android.os.RemoteException -> L6f
            r0.zza(r2)     // Catch: android.os.RemoteException -> L6f
            return
        L6f:
            r0 = move-exception
            com.google.android.gms.measurement.internal.zziz r1 = r7.zzb
            com.google.android.gms.measurement.internal.zzhj r1 = r1.zzu
            com.google.android.gms.measurement.internal.zzfw r1 = r1.zzj()
            com.google.android.gms.measurement.internal.zzfy r1 = r1.zzg()
            java.lang.String r2 = "getSessionId failed with exception"
            r1.zza(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkb.run():void");
    }
}

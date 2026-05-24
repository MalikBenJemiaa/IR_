package com.huawei.hms.network.embedded;

import android.support.v4.media.session.PlaybackStateCompat;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ce {
    public static final long a = 65536;

    @Nullable
    public static be b;
    public static long c;

    public static be a() {
        synchronized (ce.class) {
            be beVar = b;
            if (beVar == null) {
                return new be();
            }
            b = beVar.f;
            beVar.f = null;
            c -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            return beVar;
        }
    }

    public static void a(be beVar) {
        if (beVar.f != null || beVar.g != null) {
            throw new IllegalArgumentException();
        }
        if (beVar.d) {
            return;
        }
        synchronized (ce.class) {
            long j = c;
            if (j + PlaybackStateCompat.ACTION_PLAY_FROM_URI <= 65536) {
                c = j + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                beVar.f = b;
                beVar.c = 0;
                beVar.b = 0;
                b = beVar;
            }
        }
    }
}

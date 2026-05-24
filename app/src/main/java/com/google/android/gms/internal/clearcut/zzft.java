package com.google.android.gms.internal.clearcut;

import androidx.appcompat.app.AppCompatDelegate;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzft extends IOException {
    zzft(int i, int i2) {
        super(new StringBuilder(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR).append("CodedOutputStream was writing to a flat byte array and ran out of space (pos ").append(i).append(" limit ").append(i2).append(").").toString());
    }
}

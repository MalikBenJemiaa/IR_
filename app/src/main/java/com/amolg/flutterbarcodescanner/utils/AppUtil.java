package com.amolg.flutterbarcodescanner.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class AppUtil {
    public static int dpToPx(Context context, int i) {
        return Math.round(i * (context.getResources().getDisplayMetrics().xdpi / 160.0f));
    }
}

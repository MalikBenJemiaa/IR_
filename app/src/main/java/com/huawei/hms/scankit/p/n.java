package com.huawei.hms.scankit.p;

import androidx.core.view.InputDeviceCompat;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: compiled from: Base256Encoder.java */
/* JADX INFO: loaded from: classes4.dex */
final class n implements m2 {
    n() {
    }

    public int a() {
        return 5;
    }

    @Override // com.huawei.hms.scankit.p.m2
    public void a(p2 p2Var) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (true) {
            if (!p2Var.i()) {
                break;
            }
            sb.append(p2Var.c());
            p2Var.f++;
            if (n3.a(p2Var.d(), p2Var.f, a()) != a()) {
                p2Var.b(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int iA = p2Var.a() + length + 1;
        p2Var.c(iA);
        boolean z = p2Var.g().a() - iA > 0;
        if (p2Var.i() || z) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: " + length);
                }
                sb.setCharAt(0, (char) ((length / ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) + 249));
                sb.insert(1, (char) (length % ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
            }
        }
        int length2 = sb.length();
        for (int i = 0; i < length2; i++) {
            p2Var.a(a(sb.charAt(i), p2Var.a() + 1));
        }
    }

    private static char a(char c, int i) {
        int i2 = c + ((i * 149) % 255) + 1;
        return i2 <= 255 ? (char) i2 : (char) (i2 + InputDeviceCompat.SOURCE_ANY);
    }
}

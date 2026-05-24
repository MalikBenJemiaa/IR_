package com.huawei.hms.scankit.p;

import android.hardware.Camera;
import com.huawei.hms.scankit.p.h0;

/* JADX INFO: compiled from: PreviewCallbackProxy.java */
/* JADX INFO: loaded from: classes4.dex */
public class n5 implements Camera.PreviewCallback {
    private h0.e a;

    public n5(h0.e eVar) {
        this.a = eVar;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        this.a.a(bArr);
    }
}

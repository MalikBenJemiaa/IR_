package com.huawei.hms.scankit;

import com.huawei.hms.scankit.p.h0;
import com.huawei.hms.scankit.p.y3;

/* JADX INFO: compiled from: PreviewCallback.java */
/* JADX INFO: loaded from: classes4.dex */
public class j implements h0.e {
    private d a;

    public j(d dVar) {
        this.a = dVar;
    }

    @Override // com.huawei.hms.scankit.p.h0.e
    public void a(byte[] bArr) {
        y3.a("scan-time", "request frame time:" + System.currentTimeMillis());
        this.a.a().obtainMessage(R.id.scankit_decode, bArr).sendToTarget();
    }
}

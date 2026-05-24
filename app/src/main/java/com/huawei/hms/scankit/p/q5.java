package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: QRCodeDecoderMetaData.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q5 {
    private final boolean a;

    q5(boolean z) {
        this.a = z;
    }

    public void a(b6[] b6VarArr) {
        if (!this.a || b6VarArr == null || b6VarArr.length < 3) {
            return;
        }
        b6 b6Var = b6VarArr[0];
        b6VarArr[0] = b6VarArr[2];
        b6VarArr[2] = b6Var;
    }
}

package com.huawei.hms.hmsscankit;

import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.y3;

/* JADX INFO: compiled from: OnResultCallbackDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
class e extends IOnResultCallback.Stub {
    private final OnResultCallback a;
    private String b;
    private boolean c;

    e(OnResultCallback onResultCallback, boolean z) {
        this.a = onResultCallback;
        this.c = z;
    }

    @Override // com.huawei.hms.hmsscankit.api.IOnResultCallback
    public void onResult(HmsScan[] hmsScanArr) throws RemoteException {
        HmsScan hmsScan;
        y3.d("OnResultCallbackDelegat", "result callback sdk continueScan" + this.c);
        if (this.c) {
            this.a.onResult(hmsScanArr);
            return;
        }
        if (hmsScanArr == null || hmsScanArr.length <= 0 || (hmsScan = hmsScanArr[0]) == null || TextUtils.equals(this.b, hmsScan.getOriginalValue())) {
            return;
        }
        this.b = hmsScanArr[0].getOriginalValue();
        y3.d("OnResultCallbackDelegat", "result callback sdk continueScan" + this.c);
        this.a.onResult(hmsScanArr);
    }
}

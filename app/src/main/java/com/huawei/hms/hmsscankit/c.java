package com.huawei.hms.hmsscankit;

import android.os.RemoteException;
import android.util.Log;
import com.huawei.hms.hmsscankit.api.IOnErrorCallback;

/* JADX INFO: compiled from: OnErrorCallbackDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends IOnErrorCallback.Stub {
    private final OnErrorCallback a;

    c(OnErrorCallback onErrorCallback) {
        this.a = onErrorCallback;
    }

    @Override // com.huawei.hms.hmsscankit.api.IOnErrorCallback
    public void onError(int i) throws RemoteException {
        if (this.a != null) {
            Log.i("OnErrorCallbackDelegate", "onError: ErrorCode：" + i);
            this.a.onError(i);
        }
    }
}

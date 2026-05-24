package com.huawei.hms.hmsscankit;

import android.os.RemoteException;
import com.huawei.hms.hmsscankit.api.IOnLightCallback;

/* JADX INFO: compiled from: OnLightVisibleCallBackDelegata.java */
/* JADX INFO: loaded from: classes3.dex */
class d extends IOnLightCallback.Stub {
    private final OnLightVisibleCallBack a;

    d(OnLightVisibleCallBack onLightVisibleCallBack) {
        this.a = onLightVisibleCallBack;
    }

    @Override // com.huawei.hms.hmsscankit.api.IOnLightCallback
    public void onVisibleChanged(boolean z) throws RemoteException {
        this.a.onVisibleChanged(z);
    }
}

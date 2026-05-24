package com.huawei.hms.network.embedded;

import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.network.inner.api.NetworkReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class z1 implements NetworkReceiver {
    public static final String b = "DNSNetworkReceiver";
    public NetworkInfo a;

    public z1() {
        NetworkInfo networkInfo = NetworkUtil.getNetworkInfo(ContextHolder.getAppContext());
        this.a = networkInfo;
        Logger.v(b, "lastActivityNetInfo: %s", networkInfo == null ? "null" : networkInfo.toString());
    }

    private boolean a(NetworkInfo networkInfo, NetworkInfo networkInfo2) {
        return NetworkUtil.isChangeToConnected(networkInfo, networkInfo2) || NetworkUtil.isConnectTypeChange(networkInfo, networkInfo2);
    }

    @Override // com.huawei.hms.network.inner.api.NetworkReceiver
    public void onReceiveMsg(Context context, Intent intent) {
        NetworkInfo networkInfo = NetworkUtil.getNetworkInfo(context);
        if (networkInfo == null) {
            Logger.v(b, "Get NetworkInfo failed");
            return;
        }
        Logger.v(b, "networkInfo: %s", networkInfo);
        if (a(this.a, networkInfo)) {
            f2.a(networkInfo);
            this.a = networkInfo;
        }
    }
}

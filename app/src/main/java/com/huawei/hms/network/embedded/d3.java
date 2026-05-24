package com.huawei.hms.network.embedded;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.NetworkReceiver;
import com.huawei.secure.android.common.intent.SafeBroadcastReceiver;
import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class d3 extends SafeBroadcastReceiver {
    public static final String a = "NetworkStateReceiver";

    public static void registerNetworkState(Context context) {
        if (context == null) {
            Logger.w(a, "invalid parameter");
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
        try {
            context.registerReceiver(new d3(), intentFilter);
        } catch (RuntimeException unused) {
            Logger.w(a, "the broadcast register failed!");
        }
        Logger.v(a, "Register Network State Listen Success!");
    }

    @Override // com.huawei.secure.android.common.intent.SafeBroadcastReceiver
    public void onReceiveMsg(Context context, Intent intent) {
        Logger.v(a, "Capture network state change");
        Iterator<NetworkReceiver> it2 = NetworkKitInnerImpl.getInstance().getNetworkBroadcastManager().a().iterator();
        while (it2.hasNext()) {
            it2.next().onReceiveMsg(context, intent);
        }
    }
}

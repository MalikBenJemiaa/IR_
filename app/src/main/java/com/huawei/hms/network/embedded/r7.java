package com.huawei.hms.network.embedded;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.embedded.h8;
import com.huawei.hms.network.inner.api.NetworkReceiver;
import com.huawei.secure.android.common.intent.SafeIntent;
import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class r7 implements NetworkReceiver {
    public static final String b = "NetDiagBroadcaseReceive";
    public q7 a;

    public r7(q7 q7Var) {
        this.a = q7Var;
    }

    @Override // com.huawei.hms.network.inner.api.NetworkReceiver
    public void onReceiveMsg(Context context, Intent intent) {
        Logger.v(b, "the broadcast has received the event!");
        String actionReturnNotNull = new SafeIntent(intent).getActionReturnNotNull();
        Message messageObtain = Message.obtain();
        if (!ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(actionReturnNotNull)) {
            Logger.v(b, "the action is error,please check your action!");
            return;
        }
        messageObtain.what = 1002;
        messageObtain.obj = h8.m.a;
        this.a.b(messageObtain);
    }
}

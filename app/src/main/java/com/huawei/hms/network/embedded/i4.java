package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import java.util.Date;
import java.util.concurrent.Executor;
import org.chromium.net.NetworkQualityRttListener;

/* JADX INFO: loaded from: classes4.dex */
public class i4 extends NetworkQualityRttListener {
    public static final String a = "CronetNetworkQualityRtt";

    public i4(Executor executor) {
        super(executor);
    }

    public void onRttObservation(int i, long j, int i2) {
        Logger.v(a, "onRttObservation[%s]: %d, %d", new Date(j).toString(), Integer.valueOf(i), Integer.valueOf(i2));
    }
}

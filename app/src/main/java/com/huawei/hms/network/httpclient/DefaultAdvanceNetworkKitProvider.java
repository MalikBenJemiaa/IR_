package com.huawei.hms.network.httpclient;

import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.network.AdvanceNetworkKitProvider;
import com.huawei.hms.network.api.advance.AdvanceNetworkKit;
import com.huawei.hms.network.embedded.a0;
import com.huawei.hms.network.embedded.o3;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultAdvanceNetworkKitProvider extends AdvanceNetworkKitProvider {
    public AdvanceNetworkKit createAdvanceNetworkKit() {
        return a0.getInstance();
    }

    public int getApiLevel() {
        return o3.getApiLevel();
    }

    public String getName() {
        return "com.huawei.hms.network.httpclient.DefaultAdvanceNetworkKitProvider";
    }

    public String getVersion() {
        return o3.getVersion();
    }

    public boolean isDynamicProvider() {
        return ContextHolder.getKitContext() != null;
    }
}

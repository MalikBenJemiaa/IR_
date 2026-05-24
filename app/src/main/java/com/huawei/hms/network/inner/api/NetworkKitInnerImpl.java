package com.huawei.hms.network.inner.api;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.network.embedded.o6;
import com.huawei.hms.network.embedded.p6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkKitInnerImpl {
    public static final NetworkKitInnerImpl INSTANCE = new NetworkKitInnerImpl();
    public ProtocolStackManager protocolStackManager;

    public static NetworkKitInnerImpl getInstance() {
        return INSTANCE;
    }

    private p6 getNetworkServiceManager() {
        return p6.c();
    }

    public List<NetworkService> getAll() {
        return getNetworkServiceManager().a();
    }

    public List<String> getHostsInConnectionPool() {
        ProtocolStackManager protocolStackManager = this.protocolStackManager;
        return protocolStackManager != null ? protocolStackManager.getHostsInConnectionPool() : new ArrayList();
    }

    public InterceptorNetworkService getInterceptorNetworkService(String str) {
        NetworkService networkServiceA = getNetworkServiceManager().a(str);
        if (networkServiceA instanceof InterceptorNetworkService) {
            return (InterceptorNetworkService) networkServiceA;
        }
        return null;
    }

    public o6 getNetworkBroadcastManager() {
        return o6.b();
    }

    public PolicyNetworkService getPolicyNetworkService(String str) {
        NetworkService networkServiceA = getNetworkServiceManager().a(str);
        if (networkServiceA instanceof PolicyNetworkService) {
            return (PolicyNetworkService) networkServiceA;
        }
        return null;
    }

    public NetworkService getService(String str) {
        return getNetworkServiceManager().a(str);
    }

    public NetworkKitInnerImpl init(Context context, String str, Bundle bundle) {
        getNetworkServiceManager().a(context, str, bundle);
        return this;
    }

    public void setPolicyExecutor(PolicyNetworkService policyNetworkService) {
        getNetworkServiceManager().a(policyNetworkService);
    }

    public void setProtocolStackManager(ProtocolStackManager protocolStackManager) {
        this.protocolStackManager = protocolStackManager;
    }
}

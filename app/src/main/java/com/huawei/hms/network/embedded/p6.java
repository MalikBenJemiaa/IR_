package com.huawei.hms.network.embedded;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PackageManagerCompat;
import com.huawei.hms.network.inner.api.NetworkService;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class p6 {
    public static final String e = "NetworkServiceManager";
    public static final String f = "networkservice_";
    public static final String h = "networkservice_config";
    public PolicyNetworkService a;
    public Context b;
    public volatile ConcurrentHashMap<String, NetworkService> c = new ConcurrentHashMap<>(8);
    public q6 d;
    public static final p6 g = new p6();
    public static final List<String> i = Collections.unmodifiableList(Arrays.asList("core_switch_dns", "core_switch_config"));

    private Map<String, String> a(Context context, Bundle bundle) {
        NetworkService networkServiceB = b(context, PackageManagerCompat.getMetaDataFromKitOrApp(context, h, ""), bundle);
        if (!(networkServiceB instanceof PolicyNetworkService)) {
            throw new IllegalStateException("configPolicyService is error");
        }
        this.a = (PolicyNetworkService) networkServiceB;
        this.c.put(NetworkService.Constants.CONFIG_SERVICE, this.a);
        Map<String, String> metaDataMapFromKitOrApp = PackageManagerCompat.getMetaDataMapFromKitOrApp(context, f);
        if (!metaDataMapFromKitOrApp.isEmpty() && metaDataMapFromKitOrApp.containsKey(NetworkService.Constants.CONFIG_SERVICE)) {
            metaDataMapFromKitOrApp.remove(NetworkService.Constants.CONFIG_SERVICE);
        }
        return metaDataMapFromKitOrApp;
    }

    private NetworkService b(Context context, String str, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            Logger.w(e, "networkService classPath is null");
            return null;
        }
        try {
            ClassLoader classLoader = p6.class.getClassLoader();
            if (classLoader != null) {
                NetworkService networkService = (NetworkService) classLoader.loadClass(str).asSubclass(NetworkService.class).getConstructor(new Class[0]).newInstance(new Object[0]);
                networkService.onCreate(context, bundle);
                return networkService;
            }
        } catch (Throwable unused) {
            Logger.w(e, "network service load failed");
        }
        return null;
    }

    public static p6 c() {
        return g;
    }

    public NetworkService a(String str) {
        return this.c.get(str);
    }

    public List<NetworkService> a() {
        return new ArrayList(this.c.values());
    }

    public synchronized void a(Context context, String str, Bundle bundle) {
        this.b = context;
        Map<String, String> mapA = a(context, bundle);
        this.d = new q6(str);
        if (!mapA.isEmpty()) {
            for (Map.Entry<String, String> entry : mapA.entrySet()) {
                String key = entry.getKey();
                String str2 = PolicyNetworkService.NETWORK_SWITCH_CONFIG_PRE + key;
                if (i.contains(str2) || this.d.a(str2)) {
                    NetworkService networkServiceB = b(context, entry.getValue(), bundle);
                    if (networkServiceB != null) {
                        this.c.put(key, networkServiceB);
                    }
                }
            }
        }
        Logger.i(e, "networkServices map is: " + this.c);
    }

    public synchronized void a(PolicyNetworkService policyNetworkService) {
        if (this.b == null) {
            return;
        }
        for (String str : NetworkService.Constants.NETWORK_SERVICES) {
            NetworkService networkServiceA = a(str);
            if (networkServiceA != null) {
                Logger.i(e, str + "Service,setOptions:");
                networkServiceA.serviceOptions(policyNetworkService.getValues("", (String[]) PolicyNetworkService.GlobalConstants.GLOBAL_CONSTANTS.toArray(new String[0])));
            }
        }
    }

    public void b() {
        this.c.clear();
    }

    public void b(String str) {
        if (str == null || !this.c.containsKey(str)) {
            return;
        }
        this.c.remove(str);
    }
}

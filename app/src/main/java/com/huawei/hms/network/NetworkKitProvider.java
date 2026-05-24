package com.huawei.hms.network;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import com.huawei.hms.network.RemoteInitializer;
import com.huawei.hms.network.httpclient.internal.IHttpClientBuilder;
import com.huawei.hms.network.restclient.internal.IRestClientBuilder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NetworkKitProvider extends BaseProvider {
    private static final String a = "NetworkKitProvider";
    private static final String b = "com.huawei.hms.network.httpclient.DefaultNetworkKitProvider";
    private static final Object c = new Object();
    private static volatile NetworkKitProvider d;

    private static int a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    private static int a(String str) {
        if (str == null) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length < 4) {
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            try {
                String str2 = strArrSplit[i];
                if (Integer.parseInt(str2) <= 9 && (i == 1 || i == 2)) {
                    sb.append("0");
                }
                sb.append(str2);
            } catch (NumberFormatException unused) {
                Logger.e(a, "getVersionNumber error " + str);
                return 0;
            }
        }
        return Integer.parseInt(sb.toString());
    }

    private static List<NetworkKitProvider> a(Context context) {
        ArrayList arrayList = new ArrayList();
        Logger.i(a, "load hms result is: %s", Boolean.valueOf(a(arrayList)));
        return new ArrayList(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean a(Context context, List<NetworkKitProvider> list) {
        try {
            list.add(context.getClassLoader().loadClass(b).asSubclass(NetworkKitProvider.class).getConstructor(new Class[0]).newInstance(new Object[0]));
            return true;
        } catch (Exception e) {
            Logger.e(a, "com.huawei.hms.network.httpclient.DefaultNetworkKitProvider not found", e);
            return false;
        }
    }

    private static boolean a(List<NetworkKitProvider> list) {
        Context remoteContext = NetworkKit.getRemoteInitializer().getRemoteContext();
        if (remoteContext != null) {
            return a(remoteContext, list);
        }
        return false;
    }

    private static void b(Context context, List<NetworkKitProvider> list) {
        if (list.size() == 0) {
            Logger.d(a, "start load local");
            Logger.i(a, "load local result is: " + a(context, list));
        }
        if (list.size() <= 0) {
            throw new IllegalStateException("Unable to find NetworkKitProvider provider");
        }
        d = list.get(0);
        Logger.i(a, "provider client version code: %s, api level: %s", d.getVersion(), Integer.valueOf(d.getApiLevel()));
        DynamicLoaderHelper.getInstance().setDynamicStatus(d.isDynamicProvider());
        Logger.i(a, "NetworkKitProvider is dynamic provider result : %s", Boolean.valueOf(d.isDynamicProvider()));
    }

    public static NetworkKitProvider getEnableProvider() {
        return getEnableProvider(false);
    }

    static NetworkKitProvider getEnableProvider(boolean z) {
        NetworkKitProvider networkKitProvider;
        if (!z) {
            NetworkKit.getInstance();
        }
        synchronized (c) {
            if (d != null) {
                networkKitProvider = d;
            } else {
                List<NetworkKitProvider> listA = a(NetworkKit.getContext());
                int iA = a(Version.getVersion());
                for (int size = listA.size() - 1; size >= 0; size--) {
                    NetworkKitProvider networkKitProvider2 = listA.get(size);
                    new PLSharedPreferences(NetworkKit.getContext(), RemoteInitializer.b.i).putString("kit_version", networkKitProvider2.getVersion());
                    if (networkKitProvider2.getApiLevel() < Version.getApi() || a(a(networkKitProvider2.getVersion()), iA) <= 0) {
                        listA.remove(size);
                    }
                }
                b(NetworkKit.getContext(), listA);
                networkKitProvider = d;
            }
        }
        return networkKitProvider;
    }

    static NetworkKitProvider loadLocalProvider() {
        NetworkKitProvider networkKitProvider;
        synchronized (c) {
            if (d != null) {
                networkKitProvider = d;
            } else {
                b(NetworkKit.getContext(), new ArrayList());
                networkKitProvider = d;
            }
        }
        return networkKitProvider;
    }

    public abstract IHttpClientBuilder createHttpClientBuilder();

    public abstract NetworkKit createNetworkKit();

    public abstract IRestClientBuilder createRestClientBuilder();
}

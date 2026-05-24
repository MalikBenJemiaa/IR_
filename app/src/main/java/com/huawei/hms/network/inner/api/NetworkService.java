package com.huawei.hms.network.inner.api;

import android.content.Context;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NetworkService {

    public static final class Constants {
        public static final String AI_CONNECTTIMEOUT_SWITCH = "ai_connecttimeout_switch";
        public static final String AI_CONNECTTIMEOUT_THRESHOLD = "ai_connecttimeout_threshold";
        public static final String AI_IPSORT_SWITCH = "ai_ipsort_switch";
        public static final String AI_PING_ENABLE = "ai_ping_enable";
        public static final String AI_PING_MINTHRESHOLD = "ai_ping_minthreshold";
        public static final String AI_PING_NAT = "ai_ping_nat";
        public static final String AI_SERVICE = "ai";
        public static final String CONFIG_SERVICE = "config";
        public static final String DNS_SERVICE = "dns";
        public static final String NETDIAG_SERVICE = "netdiag";
        public static final String GRS_SERVICE = "grs";
        public static final List<String> NETWORK_SERVICES = Collections.unmodifiableList(Arrays.asList("ai", "dns", GRS_SERVICE, "netdiag"));
    }

    public void clear() {
    }

    public int getAiConnectTimeout() {
        return -1;
    }

    public abstract String getServiceName();

    public abstract String getServiceType();

    public abstract String getVersion();

    public abstract void onCreate(Context context, Bundle bundle);

    public abstract void onDestroy(Context context);

    public Map<String, String> pingResult(int i, Map<String, String> map) {
        return null;
    }

    public void serviceOptions(Map<String, String> map) {
    }
}

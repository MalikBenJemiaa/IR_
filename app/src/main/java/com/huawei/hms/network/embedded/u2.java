package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.network.NetworkKit;
import com.huawei.hms.network.embedded.d2;
import com.huawei.hms.network.inner.api.PolicyNetworkService;

/* JADX INFO: loaded from: classes4.dex */
public class u2 extends HianalyticsBaseData {
    public static final String a = "HttpDnsHianalyticsData";
    public static volatile boolean b = false;
    public static final String c = "sdk_version";
    public static final String d = "httpdns";
    public static final String e = "trace_id";
    public static final String f = "trigger_type";
    public static final String g = "dns_sync_query";
    public static final String h = "dns_network_change";
    public static final String i = "dns_init";
    public static final String j = "dns_server_name";
    public static final String k = "localdns_value";
    public static final String l = "httpdns_value";
    public static final String m = "network_type";
    public static final String n = "httpdns_time";
    public static final String o = "localdns_time";
    public static final String p = "dns_server_ips";

    public u2() {
        put("sdk_version", "6.0.7.300");
        put(d2.b.f, d);
    }

    public static void a() {
        synchronized (u2.class) {
            if (!b) {
                try {
                    String option = NetworkKit.getInstance().getOption(PolicyNetworkService.GlobalConstants.HA_TAG);
                    if (!option.isEmpty()) {
                        HianalyticsHelper.getInstance().setHaTag(option);
                    }
                } catch (NoSuchMethodError unused) {
                    Logger.w(a, "sdk version is too low,ha tag cannot be found");
                }
                b = true;
            }
        }
    }
}

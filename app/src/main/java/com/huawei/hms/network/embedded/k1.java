package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.ai.AIPolicyService;
import com.huawei.hms.network.conf.api.ConfigAPI;
import com.huawei.hms.network.inner.api.NetworkService;
import java.net.InetAddress;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class k1 {
    public boolean a;
    public i1 b;
    public j1 c;

    public static class b {
        public static final k1 a = new k1();
    }

    public k1() {
        boolean z = false;
        this.a = false;
        this.c = new j1();
        if (AIPolicyService.isAiEnable() && StringUtils.stringToBoolean(String.valueOf(ConfigAPI.getValue(NetworkService.Constants.AI_IPSORT_SWITCH)), false)) {
            z = true;
        }
        this.a = z;
        if (z) {
            this.b = new i1(this.c);
        }
    }

    public static k1 b() {
        return b.a;
    }

    public int a(InetAddress inetAddress, InetAddress inetAddress2) {
        if (this.a) {
            return this.b.a(inetAddress, inetAddress2);
        }
        return -1;
    }

    public List<InetAddress> a(List<InetAddress> list) {
        return (!this.a || list == null || list.isEmpty()) ? list : this.b.c(list);
    }

    public void a() {
        f0.c().a(d0.d, this.c);
        if (this.a) {
            j0.d().a(d0.d, this.b);
        }
    }
}

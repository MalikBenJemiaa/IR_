package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.ai.AIPolicyService;
import com.huawei.hms.network.conf.api.ConfigAPI;
import com.huawei.hms.network.inner.api.NetworkService;

/* JADX INFO: loaded from: classes4.dex */
public class x0 {
    public boolean a;
    public v0 b;
    public w0 c;

    public static class b {
        public static final x0 a = new x0();
    }

    public x0() {
        boolean z = false;
        this.a = false;
        this.c = new w0();
        if (AIPolicyService.isAiEnable() && StringUtils.stringToBoolean(String.valueOf(ConfigAPI.getValue(NetworkService.Constants.AI_CONNECTTIMEOUT_SWITCH)), false)) {
            z = true;
        }
        this.a = z;
        if (z) {
            this.b = new v0(this.c);
        }
    }

    public static x0 c() {
        return b.a;
    }

    public int a() {
        if (this.a) {
            return this.b.d();
        }
        return -1;
    }

    public void b() {
        f0.c().a(d0.e, this.c);
        if (this.a) {
            j0.d().a(d0.e, this.b);
        }
    }
}

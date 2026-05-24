package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.ai.AIPolicyService;
import com.huawei.hms.network.conf.api.ConfigAPI;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class e1 {
    public boolean a;
    public c1 b;
    public d1 c;

    public static class b {
        public static final e1 a = new e1();
    }

    public e1() {
        boolean z = false;
        this.a = false;
        this.c = new d1();
        if (AIPolicyService.isAiEnable() && StringUtils.stringToBoolean(String.valueOf(ConfigAPI.getValue("ai_ping_enable")), false)) {
            z = true;
        }
        this.a = z;
        if (z) {
            this.b = new c1(this.c);
        }
    }

    public static e1 b() {
        return b.a;
    }

    public Map<String, Integer> a(int i, Map<String, String> map) {
        if (this.a) {
            return this.b.a(i, map);
        }
        return null;
    }

    public void a() {
        f0.c().a("ping.model", this.c);
        if (this.a) {
            j0.d().a("ping.model", this.b);
        }
    }
}

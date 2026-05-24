package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.k2;

/* JADX INFO: loaded from: classes4.dex */
public interface m2 {
    public static final String a = "Dns";
    public static final m2 b = new a();
    public static final m2 c = new b();
    public static final m2 d = new c();

    public class a implements m2 {
        @Override // com.huawei.hms.network.embedded.m2
        public r2 lookup(String str) {
            return l2.a(new p2(str, "dns_sync_query", new k2.b()));
        }
    }

    public class b implements m2 {
        @Override // com.huawei.hms.network.embedded.m2
        public r2 lookup(String str) {
            return l2.a(new j2(str, null));
        }
    }

    public class c implements m2 {
        @Override // com.huawei.hms.network.embedded.m2
        public r2 lookup(String str) {
            return l2.a(new o2(str, "dns_sync_query", new k2.b()));
        }
    }

    r2 lookup(String str);
}

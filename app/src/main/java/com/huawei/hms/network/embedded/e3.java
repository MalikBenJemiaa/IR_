package com.huawei.hms.network.embedded;

import com.huawei.hms.network.inner.api.ProtocolStackManager;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e3 extends ProtocolStackManager {
    public j5 a;

    @Override // com.huawei.hms.network.inner.api.ProtocolStackManager
    public List<String> getHostsInConnectionPool() {
        if (this.a == null) {
            this.a = j5.getInstance();
        }
        return this.a.getHostsInConnectionPool();
    }
}

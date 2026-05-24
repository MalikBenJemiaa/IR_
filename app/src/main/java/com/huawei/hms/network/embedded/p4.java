package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.network.inner.api.DnsNetworkService;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.NetworkService;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface p4 {
    public static final p4 DEFAULT = new a();

    public class a implements p4 {
        public DnsNetworkService a;

        @Override // com.huawei.hms.network.embedded.p4
        public List<InetAddress> lookup(String str) throws UnknownHostException {
            if (TextUtils.isEmpty(str)) {
                throw new UnknownHostException("hostname == null");
            }
            if (this.a == null) {
                NetworkService service = NetworkKitInnerImpl.getInstance().getService("dns");
                if (!(service instanceof DnsNetworkService)) {
                    throw new IllegalStateException("DNS service not available");
                }
                this.a = (DnsNetworkService) service;
            }
            return this.a.lookup(str);
        }

        @Override // com.huawei.hms.network.embedded.p4
        public void setDnstime(int i) {
        }
    }

    List<InetAddress> lookup(String str) throws UnknownHostException;

    void setDnstime(int i);
}

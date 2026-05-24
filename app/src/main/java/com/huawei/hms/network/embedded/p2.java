package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.embedded.k2;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes4.dex */
public class p2 extends k2 {
    public static final String h = "LocalDNSResolver";

    public p2(String str, String str2, k2.a aVar) {
        super(str, 2, str2, aVar);
    }

    @Override // com.huawei.hms.network.embedded.k2
    public r2 c() {
        StringBuilder sb;
        r2 r2Var = new r2();
        try {
            r2Var = d2.a(InetAddress.getAllByName(this.a));
        } catch (IllegalArgumentException e) {
            e = e;
            sb = new StringBuilder("LocalDNSResolver query failed, IllegalArgumentException Exception: ");
            Logger.w(h, sb.append(this.a).toString(), e);
        } catch (NullPointerException e2) {
            e = e2;
            sb = new StringBuilder("LocalDNSResolver query failed, NullPointerException Exception: ");
            Logger.w(h, sb.append(this.a).toString(), e);
        } catch (UnknownHostException unused) {
            Logger.w(h, "LocalDNSResolver query failed,UnknownHostException:" + this.a);
        }
        r2Var.b(2);
        r2Var.a(0);
        return r2Var;
    }
}

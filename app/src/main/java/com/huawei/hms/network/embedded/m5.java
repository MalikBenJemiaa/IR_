package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.embedded.i3;
import com.huawei.hms.network.embedded.w9;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class m5 implements i3.a {
    public static final String b = "OkRequestTaskFactory";
    public w9 a;

    public static class a implements l9 {
        public p4 b;

        public a(p4 p4Var) {
            this.b = p4Var;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.b.equals(((a) obj).b);
        }

        public int hashCode() {
            return this.b.hashCode();
        }

        @Override // com.huawei.hms.network.embedded.l9
        public List<InetAddress> lookup(String str) throws UnknownHostException {
            return this.b.lookup(str);
        }
    }

    public m5(f3 f3Var) {
        int iStringToInteger;
        w9.c cVarA = j5.getInstance().getClient().t().a(f3Var.getHostnameVerifier()).a(new a(f3Var.getDns())).a(f3Var.getProxy());
        if (f3Var.getSslSocketFactory() != null && f3Var.getTrustManager() != null) {
            cVarA.a(f3Var.getSslSocketFactory(), f3Var.getTrustManager());
        }
        if (f3Var.getProxySelector() != null) {
            cVarA.a(f3Var.getProxySelector());
        }
        String value = f3Var.getPolicyExecutor().getValue("", PolicyNetworkService.ClientConstants.SUPPORT_PROTOCOLS);
        if (value != null && value.length() > 0) {
            String[] strArrSplit = value.replace("[", "").replace("]", "").split(",");
            if (strArrSplit.length == 1 && x9.HTTP_1_1.toString().equalsIgnoreCase(strArrSplit[0].trim())) {
                cVarA.b(la.a(x9.HTTP_1_1));
            }
        }
        String value2 = f3Var.getPolicyExecutor().getValue("", PolicyNetworkService.ClientConstants.FOLLOW_REDIRECTS);
        if (value2 != null && value2.length() > 0) {
            cVarA.a(StringUtils.stringToBoolean(value2, true));
        }
        String value3 = f3Var.getPolicyExecutor().getValue("", PolicyNetworkService.ClientConstants.FOLLOW_SSL_REDIRECTS);
        if (value3 != null && value3.length() > 0) {
            cVarA.b(StringUtils.stringToBoolean(value3, true));
        }
        String value4 = f3Var.getPolicyExecutor().getValue("", PolicyNetworkService.ClientConstants.TRAFFIC_CLASS);
        if (!TextUtils.isEmpty(value4) && (iStringToInteger = StringUtils.stringToInteger(value4, -1)) >= 0 && iStringToInteger <= 255) {
            cVarA.a(iStringToInteger);
        }
        this.a = cVarA.a();
    }

    @Override // com.huawei.hms.network.embedded.i3.a
    public String getChannel() {
        return c3.TYPE_OKHTTP;
    }

    @Override // com.huawei.hms.network.embedded.i3.a
    public i3 newTask() {
        return new l5(this.a);
    }
}

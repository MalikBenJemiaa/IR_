package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import android.util.LruCache;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.httpclient.Interceptor;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class i5 extends Interceptor {
    public static final String a = "MultiHostChange";
    public static final int b = 256;
    public static final LruCache<String, f5> c = new LruCache<>(256);
    public static final String d = "Multi-Cloud-Svc";
    public static final String e = "host";
    public static final String f = ";";
    public static final String g = "=";
    public static final String h = ":";
    public static final int i = -1;

    private String a(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        for (String str3 : str.split(";")) {
            String[] strArrSplit = str3.split("=");
            if (strArrSplit.length == 2 && str2.equals(strArrSplit[0].trim())) {
                return strArrSplit[1].trim();
            }
        }
        return "";
    }

    @Override // com.huawei.hms.network.httpclient.Interceptor
    public Response<ResponseBody> intercept(Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        String url = request.getUrl();
        URL url2 = new URL(url);
        String host = url2.getHost();
        int port = url2.getPort();
        LruCache<String, f5> lruCache = c;
        f5 f5Var = lruCache.get(host);
        boolean zIsHealthy = f5Var != null ? f5Var.isHealthy(!request.getMethod().equals("GET")) : false;
        Logger.v(a, "whether the connection is OK ? %s", Boolean.valueOf(zIsHealthy));
        Logger.v(a, "Before the MultiHostChange,the request is = %s", request);
        if (zIsHealthy) {
            String host2 = f5Var.getHost();
            if (host2 != null) {
                if (port != -1) {
                    host = host + ":" + port;
                }
                request = request.newBuilder().url(new e5(url.replaceFirst(host, host2)).getUrl()).build();
            }
        } else {
            lruCache.remove(host);
        }
        Logger.v(a, "after the MultiHost,the request is = %s", request);
        try {
            Response<ResponseBody> responseProceed = chain.proceed(request);
            if (responseProceed != null) {
                String str = Headers.of(responseProceed.getHeaders()).get(d);
                Logger.v(a, "the headers that you need is : %s", str);
                String strA = a(str, "host");
                if (!TextUtils.isEmpty(strA) && (chain instanceof m3.b)) {
                    i3 requestTask = ((m3.b) chain).getRequestTask();
                    if (requestTask != null) {
                        f5 connectionInfo = requestTask.getConnectionInfo();
                        if (connectionInfo != null) {
                            lruCache.put(strA, connectionInfo);
                        } else {
                            Logger.w(a, "cacheMapFailed,because the message is null!");
                        }
                    }
                    Logger.v(a, "the cache size is %d \n %s", Integer.valueOf(lruCache.size()), lruCache.snapshot());
                }
            }
            return responseProceed;
        } catch (Exception e2) {
            c.remove(host);
            throw e2;
        }
    }
}

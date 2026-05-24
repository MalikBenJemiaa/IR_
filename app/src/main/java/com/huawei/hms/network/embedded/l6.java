package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.NetworkKit;
import com.huawei.hms.network.httpclient.Callback;
import com.huawei.hms.network.httpclient.HttpClient;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.Submit;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class l6 {
    public static final String HTTPS_PRE = "https://";
    public static final String HTTP_METHOD_GET = "GET";
    public static final String c = "PreConnectManager";
    public static final long d = 180000;
    public static final long e = 10000;
    public volatile HttpClient a;
    public Map<String, Long[]> b;

    public static class b extends Callback {
        @Override // com.huawei.hms.network.httpclient.Callback
        public void onFailure(Submit submit, Throwable th) {
            if (submit.getRequestFinishedInfo() != null) {
                l6.getInstance().a("https://" + submit.getRequestFinishedInfo().getHost(), -1L);
            } else {
                Logger.w(l6.c, "RequestFinishedInfo is null");
            }
        }

        @Override // com.huawei.hms.network.httpclient.Callback
        public void onResponse(Submit submit, Response response) throws IOException {
            response.close();
            if (submit.getRequestFinishedInfo() != null) {
                l6.getInstance().a("https://" + submit.getRequestFinishedInfo().getHost(), 1L);
            } else {
                Logger.w(l6.c, "RequestFinishedInfo is null");
            }
        }
    }

    public static class c {
        public static final l6 a = new l6();
    }

    public l6() {
        this.b = new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Long l) {
        this.b.put(str, new Long[]{l, Long.valueOf(System.currentTimeMillis())});
    }

    private boolean a(String str) {
        String str2;
        if (!this.b.containsKey(str)) {
            return true;
        }
        Long[] lArr = this.b.get(str);
        if (lArr[0].longValue() == 1 && System.currentTimeMillis() - lArr[1].longValue() <= d) {
            str2 = "this still a live connect, no need to new preconnect";
        } else {
            if (lArr[0].longValue() == 1 || System.currentTimeMillis() - lArr[1].longValue() > 10000) {
                return true;
            }
            str2 = "has preconnect within 10 seconds, try so frequently";
        }
        Logger.d(c, str2);
        return false;
    }

    public static l6 getInstance() {
        return c.a;
    }

    public void clearInfo() {
        this.b.clear();
    }

    public void connect(HttpClient httpClient, String str, Callback callback) {
        if (callback == null) {
            Logger.w(c, "callback is null connect no effect");
            return;
        }
        if (!a(str)) {
            Logger.d(c, "return without do connect action");
            return;
        }
        a(str, 0L);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject().put("inner_connect_empty_body", true);
        } catch (JSONException e2) {
            Logger.w(c, "recordMap fail to put:", e2);
        }
        httpClient.newSubmit(httpClient.newRequest().url(str).method("GET").options(jSONObject.toString()).build()).enqueue(callback);
    }

    public void connect(String str, Callback callback) {
        connect(getHttpClient(), "https://" + str, callback);
    }

    public HttpClient getHttpClient() {
        if (this.a == null) {
            synchronized (l6.class) {
                if (this.a == null) {
                    NetworkKit.init(ContextHolder.getAppContext(), null);
                    this.a = new HttpClient.Builder().retryTimeOnConnectionFailure(0).build();
                }
            }
        }
        return this.a;
    }
}

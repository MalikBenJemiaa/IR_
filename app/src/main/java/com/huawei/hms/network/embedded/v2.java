package com.huawei.hms.network.embedded;

import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.Utils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.embedded.d2;
import com.huawei.hms.network.httpclient.HttpClient;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.Submit;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class v2 {
    public static final String d = "HttpDnsClient";
    public static final String e = ",";
    public static final String f = "Retry-After";
    public static final String g = "metrics_data";
    public static final String h = "type";
    public static final String i = "ttl";
    public static final String j = "values";
    public static final String k = "domain";
    public static final String l = "dns";
    public static final String m = "error_code";
    public static final int n = 1000;
    public static final int o = 5;
    public static final int p = 86400;
    public static final int q = 600;
    public static final int r = 60;
    public static final int s = 503;
    public final String a;
    public final HttpClient b = new HttpClient.Builder().retryTimeOnConnectionFailure(0).build();
    public a c;

    public static class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public boolean a() {
            return SystemClock.elapsedRealtime() - this.b <= this.a;
        }
    }

    public v2(String str) {
        this.a = str;
    }

    private r2 a(JSONObject jSONObject) {
        r2 r2Var = new r2();
        r2Var.b(3);
        if (TextUtils.isEmpty(jSONObject.optString("error_code"))) {
            int iOptInt = jSONObject.optInt("ttl");
            if (iOptInt > 86400) {
                iOptInt = 86400;
            } else if (iOptInt < 0) {
                iOptInt = 600;
            }
            r2Var.b(iOptInt * 1000);
            String strOptString = jSONObject.optString("type");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(j);
            r2Var.b(jSONObject.optString("domain"));
            r2Var.c(strOptString);
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                r2Var.a((String) jSONArrayOptJSONArray.opt(i2));
            }
        }
        return r2Var;
    }

    private ArrayList<r2> a(Response<ResponseBody> response) {
        ArrayList<r2> arrayList = new ArrayList<>();
        try {
            String strByte2Str = StringUtils.byte2Str(IoUtils.toByteArray(response.getBody().getInputStream()));
            Logger.v("HttpDnsClient", "BODY:" + strByte2Str);
            JSONArray jSONArray = new JSONObject(strByte2Str).getJSONArray("dns");
            arrayList.ensureCapacity(jSONArray.length());
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                arrayList.add(a(jSONArray.getJSONObject(i2)));
            }
        } catch (IOException e2) {
            Logger.w("HttpDnsClient", "IOException", e2);
        } catch (JSONException e3) {
            Logger.w("HttpDnsClient", "JSONException", e3.getClass().getSimpleName());
        }
        return arrayList;
    }

    private ArrayList<r2> a(List<String> list, u2 u2Var) {
        long code;
        if (TextUtils.isEmpty(this.a)) {
            Logger.e("HttpDnsClient", "HttpDns baseUrl is null,maybe accountId is null");
            return new ArrayList<>();
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (String str : list) {
            if (!TextUtils.isEmpty(str)) {
                int i3 = i2 + 1;
                if (i2 > 0) {
                    sb.append(",");
                }
                sb.append(str);
                i2 = i3;
            }
        }
        String str2 = this.a + sb.toString();
        Logger.v("HttpDnsClient", "send the request to server:" + str2);
        String string = UUID.randomUUID().toString();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(g, new JSONObject().put("trace_id", string));
        } catch (JSONException e2) {
            Logger.w("HttpDnsClient", "recordMap fail to put:", e2);
        }
        u2Var.put("trace_id", string);
        u2Var.put(d2.b.b, list.toString());
        u2Var.put("network_type", NetworkUtil.netWork(ContextHolder.getAppContext()));
        Request requestBuild = this.b.newRequest().options(jSONObject.toString()).url(str2).build();
        ArrayList<r2> arrayList = new ArrayList<>();
        Submit<ResponseBody> submitNewSubmit = this.b.newSubmit(requestBuild);
        try {
            Response<ResponseBody> responseExecute = submitNewSubmit.execute();
            if (responseExecute.isOK()) {
                arrayList = a(responseExecute);
                if (arrayList.isEmpty()) {
                    code = 10020001;
                    u2Var.put("error_code", code);
                } else {
                    u2Var.put("error_code", 10020000L);
                    Logger.v("HttpDnsClient", arrayList);
                }
            } else if (responseExecute.getCode() == 503) {
                u2Var.put("error_code", responseExecute.getCode());
                long jStringToLong = StringUtils.stringToLong(Headers.of(responseExecute.getHeaders()).get("Retry-After"), 60L) * 1000;
                a(new a(Utils.getCurrentTime(true), jStringToLong));
                Logger.i("HttpDnsClient", "retry-after:" + jStringToLong);
            } else {
                Logger.i("HttpDnsClient", "httpDns request error code:" + responseExecute.getCode());
                code = responseExecute.getCode();
                u2Var.put("error_code", code);
            }
            RequestFinishedInfo requestFinishedInfo = submitNewSubmit.getRequestFinishedInfo();
            if (requestFinishedInfo != null) {
                u2Var.put("dns_server_ips", Arrays.toString(requestFinishedInfo.getMetrics().getConnectIps().toArray()));
                u2Var.put(u2.n, requestFinishedInfo.getMetricsTime().getTotalTime());
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<r2> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                sb2.append(Arrays.toString(it2.next().d().toArray()));
            }
            u2Var.put(u2.l, sb2.toString());
            return arrayList;
        } catch (IOException e3) {
            Logger.w("HttpDnsClient", "IOException: ", e3);
            u2Var.put("error_code", e2.a((Exception) e3));
            return arrayList;
        }
    }

    public r2 a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        u2 u2Var = new u2();
        ArrayList<r2> arrayListA = a(arrayList, u2Var);
        u2.a();
        if (HianalyticsHelper.getInstance().isEnableReportNoSeed(ContextHolder.getAppContext())) {
            Logger.v("HttpDnsClient", "httpdns report data to aiops is: %s", new JSONObject(u2Var.get()));
            HianalyticsHelper.getInstance().executeReportHa(u2Var, d2.b.n);
        }
        Iterator<r2> it2 = arrayListA.iterator();
        return it2.hasNext() ? it2.next() : new r2();
    }

    public a a() {
        return this.c;
    }

    public ArrayList<r2> a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (String str : list) {
            if (i2 >= 5) {
                break;
            }
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
                i2++;
            }
        }
        u2 u2Var = new u2();
        u2Var.put("trigger_type", "dns_init");
        ArrayList<r2> arrayListA = a(arrayList, u2Var);
        u2.a();
        if (HianalyticsHelper.getInstance().isEnableReportNoSeed(ContextHolder.getAppContext())) {
            Logger.v("HttpDnsClient", "httpdns report data to aiops is: %s", new JSONObject(u2Var.get()));
            HianalyticsHelper.getInstance().executeReportHa(u2Var, d2.b.n);
        }
        return arrayListA;
    }

    public void a(a aVar) {
        this.c = aVar;
    }
}

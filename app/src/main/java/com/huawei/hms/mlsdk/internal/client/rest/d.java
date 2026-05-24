package com.huawei.hms.mlsdk.internal.client.rest;

import com.huawei.hms.mlsdk.common.MLApplication;
import com.huawei.hms.network.restclient.RestClient;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: RestClientManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static d a;
    private static Map<String, RestClient> b = new HashMap();

    private d() {
    }

    public static d a() {
        d dVar;
        synchronized (d.class) {
            if (a == null) {
                a = new d();
            }
            dVar = a;
        }
        return dVar;
    }

    public RestClient a(String str) {
        f fVar = new f(MLApplication.getInstance(), null);
        String str2 = f.class.getName() + "." + str;
        if (b.containsKey(str2)) {
            return b.get(str2);
        }
        try {
            RestClient restClientA = fVar.a(str);
            a(str2, restClientA);
            return restClientA;
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    private void a(String str, RestClient restClient) {
        synchronized (b) {
            b.remove(str);
            b.put(str, restClient);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.huawei.hms.network.httpclient.Response<java.lang.String> a(java.util.List<java.lang.String> r5, java.lang.Class<?> r6, java.lang.String r7, java.util.Map<java.lang.String, java.lang.String> r8, java.lang.String r9, java.lang.String r10) throws com.huawei.hms.mlsdk.common.MLException {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.mlsdk.internal.client.rest.d.a(java.util.List, java.lang.Class, java.lang.String, java.util.Map, java.lang.String, java.lang.String):com.huawei.hms.network.httpclient.Response");
    }
}

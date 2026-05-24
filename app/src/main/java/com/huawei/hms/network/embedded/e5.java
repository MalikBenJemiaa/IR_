package com.huawei.hms.network.embedded;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e5 {
    public String a;
    public URL b;
    public MalformedURLException c;
    public List<String> d = new ArrayList();

    public e5(String str) {
        a(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.huawei.hms.network.embedded.e5 a(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "url == null"
            com.huawei.hms.framework.common.CheckParamUtils.checkNotNull(r8, r0)
            r5 = 0
            r6 = 3
            r2 = 1
            r3 = 0
            java.lang.String r4 = "ws:"
            r1 = r8
            boolean r8 = r1.regionMatches(r2, r3, r4, r5, r6)
            r0 = r1
            if (r8 == 0) goto L28
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "http:"
            r8.<init>(r1)
            r1 = 3
        L1b:
            java.lang.String r0 = r0.substring(r1)
            java.lang.StringBuilder r8 = r8.append(r0)
            java.lang.String r8 = r8.toString()
            goto L3e
        L28:
            r4 = 0
            r5 = 4
            r1 = 1
            r2 = 0
            java.lang.String r3 = "wss:"
            boolean r8 = r0.regionMatches(r1, r2, r3, r4, r5)
            if (r8 == 0) goto L3d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "https:"
            r8.<init>(r1)
            r1 = 4
            goto L1b
        L3d:
            r8 = r0
        L3e:
            boolean r0 = com.huawei.hms.network.base.util.HttpUtils.isHttpOrGrsUrl(r8)
            if (r0 == 0) goto L59
            r7.a = r8
            boolean r0 = com.huawei.hms.network.base.util.HttpUtils.isHttpUrl(r8)
            if (r0 == 0) goto L58
            java.net.URL r0 = new java.net.URL     // Catch: java.net.MalformedURLException -> L54
            r0.<init>(r8)     // Catch: java.net.MalformedURLException -> L54
            r7.b = r0     // Catch: java.net.MalformedURLException -> L54
            return r7
        L54:
            r0 = move-exception
            r8 = r0
            r7.c = r8
        L58:
            return r7
        L59:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "url not valid must be http://;https://;grs://"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.e5.a(java.lang.String):com.huawei.hms.network.embedded.e5");
    }

    public e5 addIp(String str) {
        this.d.add(str);
        return this;
    }

    public String getHost() {
        URL url = this.b;
        return url == null ? "" : url.getHost();
    }

    public List<String> getIps() {
        return this.d;
    }

    public int getPort() {
        URL url = this.b;
        if (url == null) {
            return -1;
        }
        return url.getPort();
    }

    public URL getURL() throws MalformedURLException {
        URL url = this.b;
        if (url != null) {
            return url;
        }
        throw this.c;
    }

    public String getUrl() {
        return this.a;
    }

    public e5 setIps(List<String> list) {
        this.d = list;
        return this;
    }

    public String toString() {
        return super.toString();
    }
}

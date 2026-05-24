package com.huawei.hms.mlsdk.internal.client.rest;

import android.content.Context;
import com.huawei.hms.ml.common.utils.SmartLog;
import com.huawei.hms.mlsdk.common.MLApplication;
import com.huawei.hms.network.httpclient.HttpClient;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.secure.android.common.ssl.SecureX509TrustManager;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: AbstractRestClientProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements b {
    protected c a;

    public a(MLApplication mLApplication) {
        this.a = new c(mLApplication);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.huawei.hms.network.restclient.RestClient a(java.lang.String r3) {
        /*
            r2 = this;
            if (r3 == 0) goto Lf
            java.lang.String r0 = ""
            boolean r0 = r0.equals(r3)     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            if (r0 == 0) goto L2d
            goto Lf
        Lb:
            r3 = move-exception
            goto L43
        Ld:
            r3 = move-exception
            goto L4c
        Lf:
            com.huawei.hms.mlsdk.internal.client.rest.c r3 = r2.a     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            com.huawei.hms.mlsdk.common.MLApplicationSetting r3 = r3.b()     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            if (r3 == 0) goto L2b
            java.util.List r3 = r3.getMLServiceUrls()     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            if (r3 == 0) goto L2b
            boolean r0 = r3.isEmpty()     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            if (r0 != 0) goto L2b
            r0 = 0
            java.lang.Object r3 = r3.get(r0)     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            goto L2d
        L2b:
            java.lang.String r3 = "Unkonwn"
        L2d:
            com.huawei.hms.network.restclient.RestClient$Builder r0 = new com.huawei.hms.network.restclient.RestClient$Builder     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            r0.<init>()     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            com.huawei.hms.network.restclient.RestClient$Builder r3 = r0.baseUrl(r3)     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            com.huawei.hms.network.httpclient.HttpClient r0 = r2.a()     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            com.huawei.hms.network.restclient.RestClient$Builder r3 = r3.httpClient(r0)     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            com.huawei.hms.network.restclient.RestClient r3 = r3.build()     // Catch: java.lang.Exception -> Lb java.lang.RuntimeException -> Ld
            return r3
        L43:
            java.lang.String r0 = "AbstractRestClientProvider"
            java.lang.String r1 = "Failure to get rest client"
            com.huawei.hms.ml.common.utils.SmartLog.e(r0, r1, r3)
            r3 = 0
            return r3
        L4c:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.mlsdk.internal.client.rest.a.a(java.lang.String):com.huawei.hms.network.restclient.RestClient");
    }

    private HttpClient a() {
        Context contextA = this.a.a();
        HttpClient.Builder builder = new HttpClient.Builder();
        try {
            builder.sslSocketFactory((SSLSocketFactory) SecureSSLSocketFactory.getInstance(contextA), (X509TrustManager) new SecureX509TrustManager(contextA));
        } catch (IOException e) {
            SmartLog.e("AbstractRestClientProvider", e.getMessage());
        } catch (IllegalAccessException e2) {
            SmartLog.e("AbstractRestClientProvider", e2.getMessage());
        } catch (KeyManagementException e3) {
            SmartLog.e("AbstractRestClientProvider", e3.getMessage());
        } catch (KeyStoreException e4) {
            SmartLog.e("AbstractRestClientProvider", e4.getMessage());
        } catch (NoSuchAlgorithmException e5) {
            SmartLog.e("AbstractRestClientProvider", e5.getMessage());
        } catch (CertificateException e6) {
            SmartLog.e("AbstractRestClientProvider", e6.getMessage());
        }
        builder.hostnameVerifier((HostnameVerifier) SecureSSLSocketFactory.STRICT_HOSTNAME_VERIFIER).connectTimeout(20000).callTimeout(20000).readTimeout(20000);
        return builder.build();
    }
}

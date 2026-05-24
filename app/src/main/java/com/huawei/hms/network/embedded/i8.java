package com.huawei.hms.network.embedded;

import android.content.Context;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.hms.network.embedded.h8;
import com.huawei.secure.android.common.ssl.SSFCompatiableSystemCA;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import java.io.IOException;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public class i8 {
    public static final String a = "i8";
    public static SSLSocketFactory b;

    public static h7 a(Context context, String str, String str2) throws Throwable {
        HttpsURLConnection httpsURLConnection;
        try {
            b = SSFCompatiableSystemCA.getInstance(context);
        } catch (IOException | KeyManagementException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            Logger.w(a, "catch exception when create sslSocketFactory", e);
        }
        h7 h7Var = new h7();
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            try {
                httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                try {
                    httpsURLConnection.addRequestProperty(h8.a.a, context.getPackageName());
                    httpsURLConnection.addRequestProperty(h8.a.b, str2);
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setSSLSocketFactory(b);
                    httpsURLConnection.setHostnameVerifier(new StrictHostnameVerifier());
                    h7Var.a(httpsURLConnection.getResponseCode());
                } catch (IOException e2) {
                    e = e2;
                    httpsURLConnection2 = httpsURLConnection;
                    Logger.v(a, "connection query fail");
                    h7Var.a(ExceptionCode.getErrorCodeFromException(e));
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection = httpsURLConnection2;
                        httpsURLConnection.disconnect();
                    }
                } catch (Throwable th) {
                    th = th;
                    httpsURLConnection2 = httpsURLConnection;
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection2.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
        }
        if (httpsURLConnection != null) {
            httpsURLConnection.disconnect();
        }
        return h7Var;
    }

    public static String a(Context context) {
        String str = a;
        Logger.v(str, "entry to getDomainName function");
        Map<String, String> mapSynGetGrsUrls = new GrsClient(context, new GrsBaseInfo()).synGetGrsUrls(h8.n.j);
        if (mapSynGetGrsUrls == null || mapSynGetGrsUrls.isEmpty()) {
            return "";
        }
        String str2 = mapSynGetGrsUrls.get(new ArrayList(mapSynGetGrsUrls.keySet()).get(new SecureRandom().nextInt(mapSynGetGrsUrls.size())));
        Logger.v(str, "domain in random: " + str2);
        return str2;
    }
}

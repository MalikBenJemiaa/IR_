package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    private static final String b = "X509CertificateUtil";
    public static final String c = "hmsrootcas.bks";
    public static final String d = "";
    public static final String e = "bks";
    public static final String f = "052root";
    private static final String g = "hmsincas.bks";
    private static final String h = "huawei cbg application integration ca";
    private Context a;

    public h(Context context) {
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public X509Certificate a(String str, String str2) throws Throwable {
        InputStream inputStreamOpen;
        KeyStore keyStore;
        ?? r1 = 0;
        X509Certificate x509Certificate = null;
        try {
            try {
                keyStore = KeyStore.getInstance(e);
                inputStreamOpen = this.a.getAssets().open(str);
            } catch (IOException e2) {
                e = e2;
                inputStreamOpen = null;
                e.b(b, "loadBksCA: exception : " + e.getMessage());
                str = inputStreamOpen;
                d.a((InputStream) str);
                return x509Certificate;
            } catch (KeyStoreException e3) {
                e = e3;
                inputStreamOpen = null;
                e.b(b, "loadBksCA: exception : " + e.getMessage());
                str = inputStreamOpen;
                d.a((InputStream) str);
                return x509Certificate;
            } catch (NoSuchAlgorithmException e4) {
                e = e4;
                inputStreamOpen = null;
                e.b(b, "loadBksCA: exception : " + e.getMessage());
                str = inputStreamOpen;
                d.a((InputStream) str);
                return x509Certificate;
            } catch (CertificateException e5) {
                e = e5;
                inputStreamOpen = null;
                e.b(b, "loadBksCA: exception : " + e.getMessage());
                str = inputStreamOpen;
                d.a((InputStream) str);
                return x509Certificate;
            } catch (Throwable th) {
                th = th;
                d.a((InputStream) r1);
                throw th;
            }
            try {
                inputStreamOpen.reset();
                keyStore.load(inputStreamOpen, "".toCharArray());
                x509Certificate = (X509Certificate) keyStore.getCertificate(str2);
                str = inputStreamOpen;
            } catch (IOException e6) {
                e = e6;
                e.b(b, "loadBksCA: exception : " + e.getMessage());
                str = inputStreamOpen;
            } catch (KeyStoreException e7) {
                e = e7;
                e.b(b, "loadBksCA: exception : " + e.getMessage());
                str = inputStreamOpen;
            } catch (NoSuchAlgorithmException e8) {
                e = e8;
                e.b(b, "loadBksCA: exception : " + e.getMessage());
                str = inputStreamOpen;
            } catch (CertificateException e9) {
                e = e9;
                e.b(b, "loadBksCA: exception : " + e.getMessage());
                str = inputStreamOpen;
            }
            d.a((InputStream) str);
            return x509Certificate;
        } catch (Throwable th2) {
            th = th2;
            r1 = str;
            d.a((InputStream) r1);
            throw th;
        }
    }

    public X509Certificate b() {
        return a("hmsrootcas.bks", f);
    }

    public X509Certificate a() {
        return a(g, h);
    }
}

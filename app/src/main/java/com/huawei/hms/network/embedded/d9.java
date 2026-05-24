package com.huawei.hms.network.embedded;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.media3.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class d9 {
    public final String a;
    public static final Comparator<String> b = new Comparator() { // from class: com.huawei.hms.network.embedded.d9$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d9.a((String) obj, (String) obj2);
        }
    };
    public static final Map<String, d9> c = new LinkedHashMap();
    public static final d9 d = a("SSL_RSA_WITH_NULL_MD5", 1);
    public static final d9 e = a("SSL_RSA_WITH_NULL_SHA", 2);
    public static final d9 f = a("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
    public static final d9 g = a("SSL_RSA_WITH_RC4_128_MD5", 4);
    public static final d9 h = a("SSL_RSA_WITH_RC4_128_SHA", 5);
    public static final d9 i = a("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
    public static final d9 j = a("SSL_RSA_WITH_DES_CBC_SHA", 9);
    public static final d9 k = a("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
    public static final d9 l = a("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
    public static final d9 m = a("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
    public static final d9 n = a("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
    public static final d9 o = a("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
    public static final d9 p = a("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
    public static final d9 q = a("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
    public static final d9 r = a("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
    public static final d9 s = a("SSL_DH_anon_WITH_RC4_128_MD5", 24);
    public static final d9 t = a("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
    public static final d9 u = a("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
    public static final d9 v = a("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
    public static final d9 w = a("TLS_KRB5_WITH_DES_CBC_SHA", 30);
    public static final d9 x = a("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
    public static final d9 y = a("TLS_KRB5_WITH_RC4_128_SHA", 32);
    public static final d9 z = a("TLS_KRB5_WITH_DES_CBC_MD5", 34);
    public static final d9 A = a("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
    public static final d9 B = a("TLS_KRB5_WITH_RC4_128_MD5", 36);
    public static final d9 C = a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
    public static final d9 D = a("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
    public static final d9 E = a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
    public static final d9 F = a("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
    public static final d9 G = a("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
    public static final d9 H = a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
    public static final d9 I = a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
    public static final d9 J = a("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
    public static final d9 K = a("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
    public static final d9 L = a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
    public static final d9 M = a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
    public static final d9 N = a("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
    public static final d9 O = a("TLS_RSA_WITH_NULL_SHA256", 59);
    public static final d9 P = a("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
    public static final d9 Q = a("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
    public static final d9 R = a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
    public static final d9 S = a("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
    public static final d9 T = a("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
    public static final d9 U = a("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
    public static final d9 V = a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
    public static final d9 W = a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
    public static final d9 X = a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
    public static final d9 Y = a("TLS_DH_anon_WITH_AES_128_CBC_SHA256", AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
    public static final d9 Z = a("TLS_DH_anon_WITH_AES_256_CBC_SHA256", AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY);
    public static final d9 a0 = a("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
    public static final d9 b0 = a("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", TsExtractor.TS_STREAM_TYPE_E_AC3);
    public static final d9 c0 = a("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", TsExtractor.TS_STREAM_TYPE_DTS_HD);
    public static final d9 d0 = a("TLS_PSK_WITH_RC4_128_SHA", TsExtractor.TS_STREAM_TYPE_DTS);
    public static final d9 e0 = a("TLS_PSK_WITH_3DES_EDE_CBC_SHA", TsExtractor.TS_STREAM_TYPE_DTS_UHD);
    public static final d9 f0 = a("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
    public static final d9 g0 = a("TLS_PSK_WITH_AES_256_CBC_SHA", 141);
    public static final d9 h0 = a("TLS_RSA_WITH_SEED_CBC_SHA", c1.s);
    public static final d9 i0 = a("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
    public static final d9 j0 = a("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
    public static final d9 k0 = a("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
    public static final d9 l0 = a("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
    public static final d9 m0 = a("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);
    public static final d9 n0 = a("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);
    public static final d9 o0 = a("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);
    public static final d9 p0 = a("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);
    public static final d9 q0 = a("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
    public static final d9 r0 = a("TLS_FALLBACK_SCSV", 22016);
    public static final d9 s0 = a("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
    public static final d9 t0 = a("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
    public static final d9 u0 = a("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
    public static final d9 v0 = a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
    public static final d9 w0 = a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
    public static final d9 x0 = a("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
    public static final d9 y0 = a("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
    public static final d9 z0 = a("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
    public static final d9 A0 = a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
    public static final d9 B0 = a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
    public static final d9 C0 = a("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
    public static final d9 D0 = a("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
    public static final d9 E0 = a("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
    public static final d9 F0 = a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
    public static final d9 G0 = a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
    public static final d9 H0 = a("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
    public static final d9 I0 = a("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
    public static final d9 J0 = a("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
    public static final d9 K0 = a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
    public static final d9 L0 = a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
    public static final d9 M0 = a("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
    public static final d9 N0 = a("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
    public static final d9 O0 = a("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
    public static final d9 P0 = a("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
    public static final d9 Q0 = a("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
    public static final d9 R0 = a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
    public static final d9 S0 = a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
    public static final d9 T0 = a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
    public static final d9 U0 = a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
    public static final d9 V0 = a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
    public static final d9 W0 = a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
    public static final d9 X0 = a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
    public static final d9 Y0 = a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
    public static final d9 Z0 = a("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
    public static final d9 a1 = a("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
    public static final d9 b1 = a("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
    public static final d9 c1 = a("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
    public static final d9 d1 = a("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
    public static final d9 e1 = a("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
    public static final d9 f1 = a("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
    public static final d9 g1 = a("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
    public static final d9 h1 = a("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
    public static final d9 i1 = a("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
    public static final d9 j1 = a("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
    public static final d9 k1 = a("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
    public static final d9 l1 = a("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
    public static final d9 m1 = a("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
    public static final d9 n1 = a("TLS_AES_128_GCM_SHA256", 4865);
    public static final d9 o1 = a("TLS_AES_256_GCM_SHA384", 4866);
    public static final d9 p1 = a("TLS_CHACHA20_POLY1305_SHA256", 4867);
    public static final d9 q1 = a("TLS_AES_128_CCM_SHA256", 4868);
    public static final d9 r1 = a("TLS_AES_128_CCM_8_SHA256", 4869);

    public d9(String str) {
        str.getClass();
        this.a = str;
    }

    public static /* synthetic */ int a(String str, String str2) {
        int iMin = Math.min(str.length(), str2.length());
        for (int i2 = 4; i2 < iMin; i2++) {
            char cCharAt = str.charAt(i2);
            char cCharAt2 = str2.charAt(i2);
            if (cCharAt != cCharAt2) {
                return cCharAt < cCharAt2 ? -1 : 1;
            }
        }
        int length = str.length();
        int length2 = str2.length();
        if (length != length2) {
            return length < length2 ? -1 : 1;
        }
        return 0;
    }

    public static synchronized d9 a(String str) {
        d9 d9Var;
        Map<String, d9> map = c;
        d9Var = map.get(str);
        if (d9Var == null) {
            d9Var = map.get(b(str));
            if (d9Var == null) {
                d9Var = new d9(str);
            }
            map.put(str, d9Var);
        }
        return d9Var;
    }

    public static d9 a(String str, int i2) {
        d9 d9Var = new d9(str);
        c.put(str, d9Var);
        return d9Var;
    }

    public static List<d9> a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(a(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static String b(String str) {
        StringBuilder sbAppend;
        if (str.startsWith("TLS_")) {
            sbAppend = new StringBuilder("SSL_").append(str.substring(4));
        } else {
            if (!str.startsWith("SSL_")) {
                return str;
            }
            sbAppend = new StringBuilder("TLS_").append(str.substring(4));
        }
        return sbAppend.toString();
    }

    public String a() {
        return this.a;
    }

    public String toString() {
        return this.a;
    }
}

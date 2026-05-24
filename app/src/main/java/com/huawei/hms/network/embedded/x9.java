package com.huawei.hms.network.embedded;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public enum x9 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC(h4.QUIC);

    public final String a;

    x9(String str) {
        this.a = str;
    }

    public static x9 a(String str) throws IOException {
        x9 x9Var = HTTP_1_0;
        if (str.equals(x9Var.a)) {
            return x9Var;
        }
        x9 x9Var2 = HTTP_1_1;
        if (str.equals(x9Var2.a)) {
            return x9Var2;
        }
        x9 x9Var3 = H2_PRIOR_KNOWLEDGE;
        if (str.equals(x9Var3.a)) {
            return x9Var3;
        }
        x9 x9Var4 = HTTP_2;
        if (str.equals(x9Var4.a)) {
            return x9Var4;
        }
        x9 x9Var5 = SPDY_3;
        if (str.equals(x9Var5.a)) {
            return x9Var5;
        }
        x9 x9Var6 = QUIC;
        if (str.equals(x9Var6.a)) {
            return x9Var6;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}

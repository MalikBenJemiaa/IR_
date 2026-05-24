package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface i extends Serializable {

    public static class a {
        public static i a(String str) {
            if ("gbtree".equals(str)) {
                return new h();
            }
            if ("gblinear".equals(str)) {
                return new g();
            }
            if ("dart".equals(str)) {
                return new e();
            }
            throw new IllegalArgumentException(str + " is not supported model.");
        }
    }

    void a(d dVar, t tVar, boolean z) throws IOException;

    void b(int i);

    String[] b(q qVar, int i);

    void c(int i);

    int[] c(q qVar, int i);

    float[] d(q qVar, int i);

    float e(q qVar, int i);
}

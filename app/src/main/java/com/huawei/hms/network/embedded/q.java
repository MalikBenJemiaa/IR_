package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.r;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface q extends Serializable {

    public static class a {
        public static q a(Map<Integer, ? extends Number> map) {
            return new s(map);
        }

        public static q a(double[] dArr, boolean z) {
            return new r.a(dArr, z);
        }

        public static q a(float[] fArr, boolean z) {
            return new r.b(fArr, z);
        }
    }

    float a(int i);
}

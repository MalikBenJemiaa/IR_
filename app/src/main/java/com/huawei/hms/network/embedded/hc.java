package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface hc {
    public static final hc a = new a();

    public class a implements hc {
        @Override // com.huawei.hms.network.embedded.hc
        public void a(int i, xb xbVar) {
        }

        @Override // com.huawei.hms.network.embedded.hc
        public boolean a(int i, jd jdVar, int i2, boolean z) throws IOException {
            jdVar.skip(i2);
            return true;
        }

        @Override // com.huawei.hms.network.embedded.hc
        public boolean a(int i, List<yb> list) {
            return true;
        }

        @Override // com.huawei.hms.network.embedded.hc
        public boolean a(int i, List<yb> list, boolean z) {
            return true;
        }
    }

    void a(int i, xb xbVar);

    boolean a(int i, jd jdVar, int i2, boolean z) throws IOException;

    boolean a(int i, List<yb> list);

    boolean a(int i, List<yb> list, boolean z);
}

package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x2 {
    public static final x2 a = new a();

    public class a extends x2 {
    }

    public class b implements c {
        public b() {
        }

        @Override // com.huawei.hms.network.embedded.x2.c
        public x2 a(k2 k2Var) {
            return x2.this;
        }
    }

    public interface c {
        x2 a(k2 k2Var);
    }

    public static c a(x2 x2Var) {
        return x2Var.new b();
    }

    public void a() {
    }

    public void a(r2 r2Var) {
    }

    public void a(Exception exc) {
    }
}

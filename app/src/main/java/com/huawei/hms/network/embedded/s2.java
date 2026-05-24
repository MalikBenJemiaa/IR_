package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.embedded.v2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class s2 {
    public static final String d = "HttpDnsClient";
    public static final String e = "?domains=";
    public static final String f = "/v1/";
    public static final String g = "/batch-resolve";
    public String a;
    public final t2 b = new t2();
    public final v2 c = new v2(a());

    private r2 b(String str) {
        r2 r2VarA = f2.a(str);
        return d2.b(r2VarA) ? m2.b.lookup(str) : r2VarA;
    }

    public r2 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new r2();
        }
        v2.a aVarA = this.c.a();
        if (aVarA != null && aVarA.a()) {
            Logger.w("HttpDnsClient", "HttpDns server is retry-after");
            return new r2();
        }
        if (str.equals(this.b.b())) {
            return b(str);
        }
        r2 r2VarA = this.c.a(str);
        r2VarA.b(3);
        r2VarA.a(0);
        return r2VarA;
    }

    public final String a() {
        if (!TextUtils.isEmpty(this.a)) {
            return this.a;
        }
        String strC = this.b.c();
        String strA = this.b.a();
        this.a = (TextUtils.isEmpty(strC) || TextUtils.isEmpty(strA)) ? "" : strC + f + strA + "/batch-resolve?domains=";
        return this.a;
    }

    public ArrayList<r2> a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList<>();
        }
        list.remove(this.b.b());
        if (list.isEmpty()) {
            return new ArrayList<>();
        }
        v2.a aVarA = this.c.a();
        return (aVarA == null || !aVarA.a()) ? this.c.a(list) : new ArrayList<>();
    }

    public t2 b() {
        return this.b;
    }
}

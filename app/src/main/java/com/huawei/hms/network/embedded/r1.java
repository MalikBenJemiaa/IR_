package com.huawei.hms.network.embedded;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class r1 {
    public q1 a;
    public Map<String, Object> b;

    public r1() {
        this(null);
    }

    public r1(q1 q1Var) {
        this.a = q1Var;
        this.b = new ConcurrentHashMap();
    }

    public Object a(String str) {
        if (str == null) {
            return null;
        }
        return this.b.get(str);
    }

    public Map<String, Object> a() {
        return this.b;
    }

    public void a(q1 q1Var) {
        this.a = q1Var;
    }

    public void a(String str, Object obj) {
        if (str == null) {
            return;
        }
        this.b.put(str.toLowerCase(Locale.ENGLISH), obj);
    }

    public abstract v1 b();

    public q1 c() {
        return this.a;
    }

    public boolean d() {
        return this.b.isEmpty();
    }
}

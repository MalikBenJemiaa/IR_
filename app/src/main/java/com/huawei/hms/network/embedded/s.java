package com.huawei.hms.network.embedded;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class s implements q {
    public final Map<Integer, ? extends Number> a;

    public s(Map<Integer, ? extends Number> map) {
        this.a = map;
    }

    @Override // com.huawei.hms.network.embedded.q
    public float a(int i) {
        Number number = this.a.get(Integer.valueOf(i));
        if (number == null) {
            return Float.NaN;
        }
        return number.floatValue();
    }
}

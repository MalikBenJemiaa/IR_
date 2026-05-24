package com.huawei.hms.network.embedded;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class v5 {
    public static final int INTERVAL = 500;
    public static volatile v5 a;

    public static v5 getInstance() {
        if (a == null) {
            synchronized (v5.class) {
                if (a == null) {
                    a = new v5();
                }
            }
        }
        return a;
    }

    public int getChainInterval() {
        return 500;
    }

    public List<String> sortIP(List<String> list) {
        return list;
    }
}

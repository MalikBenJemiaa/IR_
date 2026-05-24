package com.huawei.hms.network;

/* JADX INFO: loaded from: classes4.dex */
public class DynamicLoaderHelper {
    private static final DynamicLoaderHelper b = new DynamicLoaderHelper();
    private boolean a = false;

    private DynamicLoaderHelper() {
    }

    public static DynamicLoaderHelper getInstance() {
        return b;
    }

    public synchronized boolean getDynamicStatus() {
        return this.a;
    }

    public synchronized void setDynamicStatus(boolean z) {
        this.a = z;
    }
}

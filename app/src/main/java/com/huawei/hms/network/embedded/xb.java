package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes4.dex */
public enum xb {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);

    public final int a;

    xb(int i) {
        this.a = i;
    }

    public static xb d(int i) {
        for (xb xbVar : values()) {
            if (xbVar.a == i) {
                return xbVar;
            }
        }
        return null;
    }
}

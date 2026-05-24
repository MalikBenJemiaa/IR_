package com.huawei.hms.network.embedded;

import com.huawei.hms.network.base.common.trans.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public class u3 {
    public static final int BUFFER_SIZE = 8192;
    public static final int MAX_SIZE = 16777216;

    public static String key(String str) {
        if (str == null) {
            return null;
        }
        return ByteString.encodeUtf8(str).sha256().hex();
    }
}

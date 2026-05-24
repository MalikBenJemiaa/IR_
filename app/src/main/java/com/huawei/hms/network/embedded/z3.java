package com.huawei.hms.network.embedded;

import com.huawei.secure.android.common.encrypt.keystore.aes.AesGcmKS;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* JADX INFO: loaded from: classes4.dex */
public class z3 {
    public static final String a = "KeyGen";
    public static final String b = "RestClient_6.0.7.300_apple";
    public static final int c = 16;

    public static String a(String str) {
        return AesGcmKS.decrypt(b, str);
    }

    public static byte[] a() {
        return EncryptUtil.generateSecureRandom(16);
    }

    public static String b(String str) {
        return AesGcmKS.encrypt(b, str);
    }
}

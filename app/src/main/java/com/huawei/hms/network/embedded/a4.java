package com.huawei.hms.network.embedded;

import com.huawei.secure.android.common.encrypt.aes.AesGcm;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class a4 {
    public static final String a = "Secure";

    public static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }

    public static class b extends IOException {
        public b(String str) {
            super(str);
        }
    }

    public static byte[] decryptBody(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            throw new a("Decrypt body is empty");
        }
        try {
            byte[] bArrDecrypt = AesGcm.decrypt(bArr, y3.a(false));
            if (bArrDecrypt == null || bArrDecrypt.length == 0) {
                throw new a("Decrypt body failed");
            }
            return bArrDecrypt;
        } catch (IndexOutOfBoundsException unused) {
            throw new a("The cached file is tampered, throw a indexOutOfBoundsException");
        }
    }

    public static byte[] encryptBody(byte[] bArr) throws IOException {
        byte[] bArrEncrypt = AesGcm.encrypt(bArr, y3.a(true));
        if (bArrEncrypt == null || bArrEncrypt.length == 0) {
            throw new a("Encrypt body failed");
        }
        return bArrEncrypt;
    }
}

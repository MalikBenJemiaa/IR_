package com.huawei.hms.feature.dynamic.f;

import android.util.Base64;
import com.huawei.hms.common.util.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final String a = "Base64";

    public static String a(byte[] bArr) {
        String strEncodeToString;
        if (bArr == null) {
            return "";
        }
        try {
            strEncodeToString = Base64.encodeToString(bArr, 2);
        } catch (AssertionError e) {
            Logger.e(a, "An exception occurred while encoding with Base64,AssertionError:", e);
        }
        return strEncodeToString != null ? strEncodeToString : "";
    }

    public static byte[] a(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            if (bArrDecode != null) {
                return bArrDecode;
            }
        } catch (IllegalArgumentException e) {
            Logger.e(a, "Decoding with Base64 IllegalArgumentException:", e);
        }
        return new byte[0];
    }
}

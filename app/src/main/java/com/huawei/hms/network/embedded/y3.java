package com.huawei.hms.network.embedded;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import com.huawei.hms.framework.common.SecurityBase64Utils;
import com.huawei.hms.network.embedded.a4;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class y3 {
    public static final String a = "EncryptKey";
    public static byte[] b = null;
    public static final String c = "fruit";
    public static final String d = "APPLE";

    public static byte[] a(PLSharedPreferences pLSharedPreferences, boolean z) throws IOException {
        byte[] bArrDecode;
        String string = pLSharedPreferences.getString(d, "");
        if (!TextUtils.isEmpty(string)) {
            bArrDecode = SecurityBase64Utils.decode(z3.a(string), 0);
        } else {
            if (!z) {
                throw new a4.b("The workKey does not exist");
            }
            bArrDecode = z3.a();
            String strB = z3.b(SecurityBase64Utils.encodeToString(bArrDecode, 0));
            SharedPreferences.Editor editorEdit = pLSharedPreferences.edit();
            editorEdit.putString(d, strB);
            editorEdit.apply();
            Logger.i(a, "generate work key success");
        }
        if (bArrDecode != null && bArrDecode.length != 0) {
            return bArrDecode;
        }
        if (!z) {
            throw new a4.b("WorkKey is invalid");
        }
        Logger.w(a, "WorkKey is Empty!");
        SharedPreferences.Editor editorEdit2 = pLSharedPreferences.edit();
        editorEdit2.putString(d, "");
        editorEdit2.apply();
        return a(pLSharedPreferences, true);
    }

    public static byte[] a(boolean z) throws IOException {
        byte[] bArr;
        synchronized (y3.class) {
            byte[] bArr2 = b;
            if (bArr2 == null || bArr2.length == 0) {
                b = a(new PLSharedPreferences(ContextHolder.getAppContext(), c), z);
            }
            bArr = b;
        }
        return bArr;
    }
}

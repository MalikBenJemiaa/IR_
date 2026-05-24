package com.huawei.hms.network.embedded;

import java.net.Proxy;

/* JADX INFO: loaded from: classes4.dex */
public final class sb {
    public static String a(s9 s9Var) {
        String strC = s9Var.c();
        String strE = s9Var.e();
        return strE != null ? strC + '?' + strE : strC;
    }

    public static String a(z9 z9Var, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(z9Var.h());
        sb.append(' ');
        boolean zB = b(z9Var, type);
        s9 s9VarK = z9Var.k();
        if (zB) {
            sb.append(s9VarK);
        } else {
            sb.append(a(s9VarK));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    public static boolean b(z9 z9Var, Proxy.Type type) {
        return !z9Var.g() && type == Proxy.Type.HTTP;
    }
}

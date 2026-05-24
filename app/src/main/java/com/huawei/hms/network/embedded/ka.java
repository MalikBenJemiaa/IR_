package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class ka extends Throwable {
    public static final int d = 8;
    public static final int e = 20;
    public static final long f = 7129050843360571879L;
    public String a;
    public Throwable b;
    public Throwable c;

    public ka(Throwable th) {
        this.c = th;
        StackTraceElement[] stackTrace = th.getStackTrace();
        int i = ((th instanceof IOException) || (th instanceof JSONException)) ? 8 : 20;
        if (stackTrace.length > i) {
            setStackTrace((StackTraceElement[]) Arrays.copyOf(stackTrace, i));
        } else {
            setStackTrace(stackTrace);
        }
        b(a(th.getMessage()));
    }

    public static Throwable a(Throwable th) {
        if (th == null) {
            return null;
        }
        ka kaVar = new ka(th);
        Throwable cause = th.getCause();
        ka kaVar2 = kaVar;
        while (cause != null) {
            ka kaVar3 = new ka(cause);
            kaVar2.b(kaVar3);
            cause = cause.getCause();
            kaVar2 = kaVar3;
        }
        return kaVar;
    }

    private void b(Throwable th) {
        this.b = th;
    }

    public String a(String str) {
        if (str == null || str.trim().isEmpty()) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (i % 2 != 0) {
                charArray[i] = '*';
            }
        }
        return new String(charArray);
    }

    public void b(String str) {
        this.a = str;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        Throwable th = this.b;
        if (th == this) {
            return null;
        }
        return th;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        Throwable th = this.c;
        if (th == null) {
            return "";
        }
        String name = th.getClass().getName();
        if (this.a == null) {
            return name;
        }
        String str = name + ": ";
        return this.a.startsWith(str) ? this.a : str + this.a;
    }
}

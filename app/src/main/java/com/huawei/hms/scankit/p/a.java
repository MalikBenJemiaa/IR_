package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: AIScanException.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends Exception {
    protected static final boolean a;
    protected static final StackTraceElement[] b;
    private static final a c;

    static {
        a = System.getProperty("surefire.test.class.path") != null;
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[0];
        b = stackTraceElementArr;
        a aVar = new a();
        c = aVar;
        aVar.setStackTrace(stackTraceElementArr);
    }

    private a() {
    }

    public static a a() {
        return a ? new a() : c;
    }

    private a(String str) {
        super(str);
    }

    public static a a(String str) {
        return new a(str);
    }
}

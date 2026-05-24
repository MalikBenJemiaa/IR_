package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes4.dex */
public final class b2 {
    public static final int a = 600000;
    public static final int b = 60000;
    public static final int c = 86400000;
    public static final int d = 128;
    public static final int e = 5;
    public static int f = 2;
    public static int g = 0;
    public static long h = 600000;
    public static final String i = "Default";
    public static final String j = "LocalDns";
    public static final String k = "DNKeeper";
    public static final String l = "HttpDns";

    public @interface a {
        public static final int k = -1;
        public static final int l = 0;
        public static final int m = 1;
    }

    public @interface b {
        public static final int n = 0;
        public static final int o = 1;
    }

    public @interface c {
        public static final int p = 0;
        public static final int q = 1;
        public static final int r = 2;
    }

    public static long a() {
        return h;
    }

    public static void a(int i2) {
        g = i2;
    }

    public static void a(long j2) {
        h = j2;
    }

    public static int b() {
        return g;
    }

    public static void b(int i2) {
        f = i2;
    }

    public static int c() {
        return f;
    }
}

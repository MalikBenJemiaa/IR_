package com.huawei.hms.scankit.p;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: EncoderContext.java */
/* JADX INFO: loaded from: classes4.dex */
final class p2 {
    private final String a;
    private l6 b;
    private c2 c;
    private c2 d;
    private final StringBuilder e;
    int f;
    private int g;
    private k6 h;
    private int i;

    p2(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c = (char) (bytes[i] & 255);
            if (c == '?' && str.charAt(i) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c);
        }
        this.a = sb.toString();
        this.b = l6.FORCE_NONE;
        this.e = new StringBuilder(str.length());
        this.g = -1;
    }

    private int h() {
        return this.a.length() - this.i;
    }

    public void a(l6 l6Var) {
        this.b = l6Var;
    }

    public StringBuilder b() {
        return this.e;
    }

    public char c() {
        return this.a.charAt(this.f);
    }

    public String d() {
        return this.a;
    }

    public int e() {
        return this.g;
    }

    public int f() {
        return h() - this.f;
    }

    public k6 g() {
        return this.h;
    }

    public boolean i() {
        return this.f < h();
    }

    public void j() {
        this.g = -1;
    }

    public void k() {
        this.h = null;
    }

    public void l() {
        c(a());
    }

    public void a(c2 c2Var, c2 c2Var2) {
        this.c = c2Var;
        this.d = c2Var2;
    }

    public void b(int i) {
        this.g = i;
    }

    public void c(int i) {
        k6 k6Var = this.h;
        if (k6Var == null || i > k6Var.a()) {
            this.h = k6.a(i, this.b, this.c, this.d, true);
        }
    }

    public void a(int i) {
        this.i = i;
    }

    public void a(String str) {
        this.e.append(str);
    }

    public void a(char c) {
        this.e.append(c);
    }

    public int a() {
        return this.e.length();
    }
}

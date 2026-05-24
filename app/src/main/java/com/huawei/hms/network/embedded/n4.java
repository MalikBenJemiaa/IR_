package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes4.dex */
public class n4 {
    public String a;
    public int b = h4.p;
    public int c = h4.p;
    public boolean d;

    public int getAlternatePort() {
        return this.c;
    }

    public boolean getEnableQuic() {
        return this.d;
    }

    public String getHost() {
        return this.a;
    }

    public int getPort() {
        return this.b;
    }

    public void setAlternatePort(int i) {
        this.c = i;
    }

    public void setEnableQuic(boolean z) {
        this.d = z;
    }

    public void setHost(String str) {
        this.a = str;
    }

    public void setPort(int i) {
        this.b = i;
    }

    public String toString() {
        return "Host:" + this.a + ", Port:" + this.b + ", AlternatePort:" + this.c + ", Enable:" + this.d;
    }
}

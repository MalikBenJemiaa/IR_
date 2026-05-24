package com.huawei.hms.scankit.p;

import java.security.SecureRandom;

/* JADX INFO: compiled from: RandomUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class u5 {
    private static final SecureRandom a = new SecureRandom();

    public static int a(int i) {
        return a.nextInt(i);
    }

    public static float a(float f) {
        return a.nextFloat() * f;
    }
}

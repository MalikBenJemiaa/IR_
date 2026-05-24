package com.huawei.hms.scankit.p;

import java.util.Stack;

/* JADX INFO: compiled from: GlobalVariable.java */
/* JADX INFO: loaded from: classes4.dex */
public class c3 {
    public static boolean a = true;
    public static boolean c = false;
    public static boolean d = false;
    public static boolean e = false;
    public static boolean f = true;
    public static boolean g = false;
    public static boolean h = false;
    public static float i = -1.0f;
    public static int j = 0;
    public static int k = 0;
    public static boolean l = false;
    public static boolean m = false;
    public static boolean n = false;
    public static boolean o = false;
    public static boolean p = false;
    public static boolean q = false;
    public static boolean r = false;
    public static boolean s = false;
    public static boolean t = false;
    public static boolean u = false;
    public static boolean[] v = new boolean[8];
    public static Stack<Integer> w = new Stack<>();
    public static boolean x = true;
    public static float[] y = new float[4];
    public static int z = 0;
    public static boolean A = false;
    public static boolean b = true;

    static {
        y3.d("BUILDING FLAG", "use lite sdk");
    }

    public static void a() {
        h = false;
        i = -1.0f;
        j = 0;
        p = false;
        q = false;
        r = false;
        t = false;
        m = false;
        n = false;
        o = false;
        s = false;
        v = new boolean[8];
        w = new Stack<>();
        x = true;
        e = false;
        d = false;
    }

    public static void a(int i2) {
        if (i2 % 2 == 1) {
            p = true;
        }
        if (i2 % 3 == 2) {
            q = true;
        }
        if (i2 % 5 == 4) {
            r = true;
        }
    }

    public static void a(e6 e6Var) {
        a();
        boolean z2 = e6Var.e;
        c = z2;
        x = e6Var.g;
        if (!z2) {
            a(e6Var.f);
        } else {
            a(1);
        }
    }
}

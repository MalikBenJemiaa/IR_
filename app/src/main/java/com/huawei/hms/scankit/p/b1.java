package com.huawei.hms.scankit.p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DataMask.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class b1 {
    public static final b1 a;
    public static final b1 b;
    public static final b1 c;
    public static final b1 d;
    public static final b1 e;
    public static final b1 f;
    public static final b1 g;
    public static final b1 h;
    private static final /* synthetic */ b1[] i;

    /* JADX INFO: compiled from: DataMask.java */
    enum a extends b1 {
        a(String str, int i) {
            super(str, i, null);
        }

        @Override // com.huawei.hms.scankit.p.b1
        boolean a(int i, int i2) {
            return ((i + i2) & 1) == 0;
        }
    }

    static {
        a aVar = new a("DATA_MASK_000", 0);
        a = aVar;
        b1 b1Var = new b1("DATA_MASK_001", 1) { // from class: com.huawei.hms.scankit.p.b1.b
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p.b1
            boolean a(int i2, int i3) {
                return (i2 & 1) == 0;
            }
        };
        b = b1Var;
        b1 b1Var2 = new b1("DATA_MASK_010", 2) { // from class: com.huawei.hms.scankit.p.b1.c
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p.b1
            boolean a(int i2, int i3) {
                return i3 % 3 == 0;
            }
        };
        c = b1Var2;
        b1 b1Var3 = new b1("DATA_MASK_011", 3) { // from class: com.huawei.hms.scankit.p.b1.d
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p.b1
            boolean a(int i2, int i3) {
                return (i2 + i3) % 3 == 0;
            }
        };
        d = b1Var3;
        b1 b1Var4 = new b1("DATA_MASK_100", 4) { // from class: com.huawei.hms.scankit.p.b1.e
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p.b1
            boolean a(int i2, int i3) {
                return (((i2 / 2) + (i3 / 3)) & 1) == 0;
            }
        };
        e = b1Var4;
        b1 b1Var5 = new b1("DATA_MASK_101", 5) { // from class: com.huawei.hms.scankit.p.b1.f
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p.b1
            boolean a(int i2, int i3) {
                return (i2 * i3) % 6 == 0;
            }
        };
        f = b1Var5;
        b1 b1Var6 = new b1("DATA_MASK_110", 6) { // from class: com.huawei.hms.scankit.p.b1.g
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p.b1
            boolean a(int i2, int i3) {
                return (i2 * i3) % 6 < 3;
            }
        };
        g = b1Var6;
        b1 b1Var7 = new b1("DATA_MASK_111", 7) { // from class: com.huawei.hms.scankit.p.b1.h
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p.b1
            boolean a(int i2, int i3) {
                return (((i2 + i3) + ((i2 * i3) % 3)) & 1) == 0;
            }
        };
        h = b1Var7;
        i = new b1[]{aVar, b1Var, b1Var2, b1Var3, b1Var4, b1Var5, b1Var6, b1Var7};
    }

    private b1(String str, int i2) {
    }

    public static b1 valueOf(String str) {
        return (b1) Enum.valueOf(b1.class, str);
    }

    public static b1[] values() {
        return (b1[]) i.clone();
    }

    final void a(s sVar, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                if (a(i3, i4)) {
                    sVar.a(i4, i3);
                }
            }
        }
    }

    abstract boolean a(int i2, int i3);

    /* synthetic */ b1(String str, int i2, a aVar) {
        this(str, i2);
    }
}

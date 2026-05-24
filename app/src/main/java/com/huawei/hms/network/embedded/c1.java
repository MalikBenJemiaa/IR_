package com.huawei.hms.network.embedded;

import androidx.camera.video.AudioStats;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.conf.api.ConfigAPI;
import com.huawei.hms.network.embedded.q;
import com.huawei.hms.network.inner.api.RequestContext;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c1 implements k0 {
    public static final int A = 30000;
    public static final int B = 960000;
    public static final String f = "WebSocketPingModel";
    public static final String g = "ping.model";
    public static final int h = -1;
    public static final int i = 30000;
    public static final int j = 6000;
    public static final float k = 5.0f;
    public static final int l = 3;
    public static final int m = 5;
    public static final int n = -127;
    public static final int o = Integer.MAX_VALUE;
    public static final int p = -95;
    public static final int q = -90;
    public static final int r = -80;
    public static final int s = 150;
    public static final int t = 300;
    public static final int u = 400;
    public static final int v = 500;
    public static final int w = 5;
    public static final int x = 6;
    public static final int y = 7;
    public static final int z = 8;
    public d1 a;
    public c b = null;
    public int c = 0;
    public int d = 0;
    public int e = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            c1.this.d();
            c1.this.a.b();
            c1.this.c = StringUtils.stringToInteger(String.valueOf(ConfigAPI.getValue("ai_ping_minthreshold")), 0);
            c1.this.d = StringUtils.stringToInteger(String.valueOf(ConfigAPI.getValue("ai_ping_nat")), c1.B);
            c1.this.e = r0.d - 30000;
        }
    }

    public c1(d1 d1Var) {
        this.a = d1Var;
    }

    private int a(int i2, a1 a1Var) {
        int iC = c(a1Var);
        if (i2 == 1) {
            int iA = a1Var.a();
            if (iC == 3) {
                return iA;
            }
            int iB = b(iA);
            return iC == 2 ? (iB + a1Var.a()) / 2 : iB;
        }
        if (a1Var.n() != 0) {
            return (iC == 3 || iC == 2) ? a(a1Var.l()) : a1Var.l();
        }
        if (iC == 3) {
            return e(a1Var);
        }
        int iA2 = a1Var.a();
        return iC == 2 ? (iA2 + e(a1Var)) / 2 : iA2;
    }

    private a1 a(Map<String, String> map) {
        a1 a1Var = new a1();
        a1Var.b(map.get("mnc"));
        a1Var.a(map.get("domain"));
        a1Var.a(Integer.parseInt(map.get("businessPing")));
        a1Var.j(Integer.parseInt(map.get("ping")));
        a1Var.k(Integer.parseInt(map.get("pingStatus")));
        a1Var.l(Integer.parseInt(map.get("wifi_signal_strength")));
        a1Var.g(Integer.parseInt(map.get("mobile_signal_strength")));
        a1Var.h(Integer.parseInt(map.get("networkChange")));
        a1Var.c(map.get("pingIntervalList"));
        a1Var.i(Integer.parseInt(map.get("networkType")));
        a1Var.b(Boolean.parseBoolean(map.get("isSuccess")));
        a1Var.a(Boolean.parseBoolean(map.get("isActive")));
        if (map.get("continuePing") != null) {
            a1Var.b(Integer.parseInt(map.get("continuePing")));
            a1Var.c(Integer.parseInt(map.get(d0.R)));
        }
        if (map.get("delayPing") != null) {
            a1Var.d(Integer.parseInt(map.get("delayPing")));
            a1Var.e(Integer.parseInt(map.get("delayTimes")));
        }
        if (map.get("firstNetworkType") == null) {
            a1Var.f(Integer.parseInt(map.get("firstNetworkType")));
        }
        this.a.a(a1Var);
        return a1Var;
    }

    private void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                Logger.e("WebSocketPingModel", "ping model inputStream close error, e:%s", e.getMessage());
            }
        }
    }

    private String[] a(String str) {
        return str.replace(" ", "").replace("[", "").replace("]", "").split(",");
    }

    private int b(int i2) {
        int i3 = this.c;
        return i3 != 0 ? i3 : i2 / 2;
    }

    private int b(String str) {
        return Integer.parseInt(a(str)[r2.length - 1]);
    }

    private Map<String, Integer> d(a1 a1Var) {
        if (!a1Var.q()) {
            return null;
        }
        HashMap map = new HashMap();
        if (a1Var.e() >= 3) {
            return this.a.a(a1Var.a(), a1Var.h(), a1Var.k(), a1Var.f());
        }
        map.put("ping", Integer.valueOf(a1Var.l()));
        map.put("pingStatus", Integer.valueOf(a1Var.n()));
        map.put("delayPing", Integer.valueOf(a1Var.d()));
        map.put("delayTimes", Integer.valueOf(a1Var.e() + 1));
        return map;
    }

    private int e(a1 a1Var) {
        int iA = this.a.a(a1Var.h(), a1Var.k(), a1Var.f());
        return iA != 0 ? iA : a1Var.a();
    }

    private int f(a1 a1Var) {
        int iB = b(a1Var.a());
        if (Float.compare(5.0f, this.a.b(a1Var)) != -1 && a1Var.j() != 1 && a1Var.k() != -1 && a1Var.k() != 0 && a1Var.k() != 2 && a1Var.k() != 3) {
            if (a1Var.k() == 1) {
                if (a1Var.o() >= -95 && a1Var.o() != -127) {
                    if (a1Var.o() < -80) {
                        return 6000;
                    }
                    if (b(a1Var.m()) <= 500) {
                        if (b(a1Var.m()) > 150) {
                            return 6000;
                        }
                        return a1Var.a();
                    }
                }
            } else if (a1Var.i() >= -90 && a1Var.i() != Integer.MAX_VALUE && b(a1Var.m()) <= 300) {
                return a1Var.a();
            }
        }
        return iB;
    }

    private Map<String, Integer> g(a1 a1Var) {
        int iN;
        HashMap map = new HashMap();
        if (a1Var.q()) {
            return i(a1Var);
        }
        if (a1Var.b() != 0) {
            map.put("ping", Integer.valueOf(a1Var.p() ? a(a1Var.l(), a1Var.a()) : a1Var.l()));
            iN = a1Var.n();
        } else {
            map.put("ping", Integer.valueOf(a(a1Var.l(), a1Var.a())));
            iN = 0;
        }
        map.put("pingStatus", Integer.valueOf(iN));
        this.a.a(a1Var.h(), a1Var.g(), a1Var.f(), ((Integer) map.get("ping")).intValue(), ((Integer) map.get("pingStatus")).intValue());
        return map;
    }

    private Map<String, Integer> h(a1 a1Var) {
        HashMap map = new HashMap();
        if (a1Var.q()) {
            return i(a1Var);
        }
        map.put("ping", Integer.valueOf(a1Var.a()));
        map.put("pingStatus", 1);
        if (a1Var.j() != 1 && a1Var.k() != -1 && a1Var.k() != 0) {
            this.a.a(a1Var.h(), a1Var.g(), a1Var.f(), ((Integer) map.get("ping")).intValue(), ((Integer) map.get("pingStatus")).intValue());
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.Map<java.lang.String, java.lang.Integer> i(com.huawei.hms.network.embedded.a1 r14) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.c1.i(com.huawei.hms.network.embedded.a1):java.util.Map");
    }

    private int j(a1 a1Var) {
        return a1Var.n() == 0 ? l(a1Var) : k(a1Var);
    }

    private int k(a1 a1Var) {
        if (Float.compare(5.0f, this.a.b(a1Var)) == -1 || a1Var.j() == 1 || a1Var.k() == -1 || a1Var.k() == 0) {
            return 6000;
        }
        if (a1Var.k() == 1) {
            if (a1Var.o() < -95 || a1Var.o() == -127 || b(a1Var.m()) > 150) {
                return 6000;
            }
            return a(a1Var.l());
        }
        if (a1Var.i() < -90 || a1Var.i() == Integer.MAX_VALUE) {
            return a1Var.l();
        }
        int iB = b(a1Var.m());
        int iL = a1Var.l();
        return iB > 400 ? iL : a(iL);
    }

    private int l(a1 a1Var) {
        if (Float.compare(5.0f, this.a.b(a1Var)) == -1 || a1Var.j() == 1 || a1Var.k() == -1 || a1Var.k() == 0) {
            return a1Var.a();
        }
        if (a1Var.k() != 1) {
            return (a1Var.i() < -90 || a1Var.i() == Integer.MAX_VALUE) ? a1Var.a() : b(a1Var.m()) > 400 ? a1Var.a() : e(a1Var);
        }
        if (a1Var.o() < -95 || a1Var.o() == -127) {
            return a1Var.a();
        }
        if (a1Var.o() < -80) {
            return 6000;
        }
        if (b(a1Var.m()) > 500) {
            return a1Var.a();
        }
        if (b(a1Var.m()) > 150) {
            return 6000;
        }
        return e(a1Var);
    }

    public int a(int i2) {
        int i3 = i2 + 30000;
        int i4 = this.e;
        return i3 >= i4 ? i4 : i3;
    }

    public int a(int i2, int i3) {
        int i4 = i2 - 30000;
        return i4 <= i3 ? i3 : i4;
    }

    public Map<String, Integer> a(int i2, Map<String, String> map) {
        if (this.b == null) {
            Logger.e("WebSocketPingModel", "predictor is null, check local file is exists");
            return null;
        }
        if (map == null) {
            return null;
        }
        a1 a1VarA = a(map);
        if (i2 == 1) {
            return a(a1VarA);
        }
        if (i2 == 2) {
            return b(a1VarA);
        }
        return null;
    }

    public Map<String, Integer> a(a1 a1Var) {
        if (!a1Var.q()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("pingStatus", Integer.valueOf(a1Var.n()));
        if (a1Var.a() <= this.c) {
            map.put("ping", Integer.valueOf(a1Var.a()));
            return map;
        }
        if (a1Var.b() != 0) {
            if (a1Var.c() >= 5) {
                map.put("ping", Integer.valueOf(a(1, a1Var)));
                return map;
            }
            map.put("ping", Integer.valueOf(a1Var.l()));
            map.put("continuePing", Integer.valueOf(a1Var.b()));
            map.put(d0.R, Integer.valueOf(a1Var.c() + 1));
            return map;
        }
        int iF = f(a1Var);
        if (iF != 6000) {
            map.put("ping", Integer.valueOf(iF));
            return map;
        }
        map.put("ping", Integer.valueOf(a1Var.l()));
        map.put("continuePing", Integer.valueOf(iF));
        map.put(d0.R, 1);
        return map;
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void a() {
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void a(n0 n0Var) {
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void a(RequestContext requestContext) {
    }

    public Map<String, Integer> b(a1 a1Var) {
        if (a1Var.a() <= this.e) {
            return a1Var.d() != 0 ? d(a1Var) : a1Var.n() == 0 ? h(a1Var) : g(a1Var);
        }
        HashMap map = new HashMap();
        map.put("ping", Integer.valueOf(this.e));
        map.put("pingStatus", Integer.valueOf(a1Var.n()));
        return map;
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void b() {
    }

    public int c(a1 a1Var) {
        float[] fArr = new float[9];
        String[] strArrA = a(a1Var.m());
        double dAbs = AudioStats.AUDIO_AMPLITUDE_NONE;
        float f2 = 0.0f;
        double d = 0.0d;
        for (int i2 = 0; i2 < 5; i2++) {
            fArr[i2] = Float.parseFloat(strArrA[i2]);
            d += (double) Float.parseFloat(strArrA[i2]);
            float f3 = fArr[i2];
            if (f3 > f2) {
                f2 = f3;
            }
        }
        double length = d / ((double) strArrA.length);
        fArr[5] = (float) length;
        double dPow = 0.0d;
        for (int i3 = 0; i3 < strArrA.length; i3++) {
            dPow += Math.pow(Double.parseDouble(strArrA[i3]) - length, 2.0d);
            dAbs += Math.abs(Double.parseDouble(strArrA[i3]) - length);
        }
        fArr[6] = (float) (dPow / ((double) (strArrA.length - 1)));
        fArr[7] = f2;
        fArr[8] = (float) (dAbs / ((double) strArrA.length));
        Logger.d("WebSocketPingModel", "featureArray:" + Arrays.toString(fArr));
        float[] fArrB = this.b.b(q.a.a(fArr, false));
        if (Float.compare(fArrB[0], 0.4f) == -1) {
            return 3;
        }
        return Float.compare(fArrB[0], 0.8f) == -1 ? 2 : 1;
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void c() {
        g0.a().b(new a());
    }

    public boolean d() throws Throwable {
        FileInputStream fileInputStream;
        Logger.i("WebSocketPingModel", "ping model initPredictor");
        boolean z2 = false;
        try {
            File file = new File(ContextHolder.getAppContext().getFilesDir().getCanonicalPath() + File.separator + c0.I + File.separator, "ping.model");
            if (!file.exists()) {
                Logger.w("WebSocketPingModel", "initPredictor fail because model file not exists");
                return false;
            }
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (FileNotFoundException e) {
                    e = e;
                } catch (IOException e2) {
                    e = e2;
                } catch (NoClassDefFoundError e3) {
                    e = e3;
                } catch (RuntimeException e4) {
                    e = e4;
                } catch (VerifyError e5) {
                    e = e5;
                }
                try {
                    this.b = new c(fileInputStream);
                    a(fileInputStream);
                    z2 = true;
                } catch (FileNotFoundException e6) {
                    e = e6;
                    fileInputStream2 = fileInputStream;
                    Logger.v("WebSocketPingModel", "ping model initPredictor meet model not find, e:%s", e.getMessage());
                    a(fileInputStream2);
                } catch (IOException e7) {
                    e = e7;
                    fileInputStream2 = fileInputStream;
                    Logger.w("WebSocketPingModel", "ping model initPredictor meet io exception, e:%s", e.getMessage());
                    a(fileInputStream2);
                } catch (NoClassDefFoundError e8) {
                    e = e8;
                    fileInputStream2 = fileInputStream;
                    Logger.w("WebSocketPingModel", "ping model initPredictor meet no class error, e:%s", e.getMessage());
                    a(fileInputStream2);
                } catch (RuntimeException e9) {
                    e = e9;
                    fileInputStream2 = fileInputStream;
                    Logger.w("WebSocketPingModel", "ping model initPredictor meet runtime exception, e:%s", e.getMessage());
                    a(fileInputStream2);
                } catch (VerifyError e10) {
                    e = e10;
                    fileInputStream2 = fileInputStream;
                    Logger.w("WebSocketPingModel", "ping model initPredictor meet verify error, e:%s", e.getMessage());
                    a(fileInputStream2);
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    a(fileInputStream2);
                    throw th;
                }
                Logger.i("WebSocketPingModel", "ping model initPredictor is success: " + z2);
                return z2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused) {
            Logger.v("WebSocketPingModel", "get mobile local path meet error");
            return false;
        }
    }
}

package com.huawei.hms.scankit;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.p.c6;
import com.huawei.hms.scankit.p.f1;
import com.huawei.hms.scankit.p.g1;
import com.huawei.hms.scankit.p.h0;
import com.huawei.hms.scankit.p.y3;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: DecodeThread.java */
/* JADX INFO: loaded from: classes4.dex */
final class d extends Thread {
    private Context a;
    private final h0 b;
    private final Map<g1, Object> c;
    private Handler d;
    private a e;
    private Rect g;
    private boolean h = true;
    private final CountDownLatch f = new CountDownLatch(1);

    d(Context context, h0 h0Var, a aVar, Collection<BarcodeFormat> collection, Map<g1, ?> map, String str, c6 c6Var) {
        this.a = context;
        this.e = aVar;
        this.b = h0Var;
        EnumMap enumMap = new EnumMap(g1.class);
        this.c = enumMap;
        if (map != null) {
            enumMap.putAll(map);
        }
        if (collection == null || collection.isEmpty()) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            collection = EnumSet.noneOf(BarcodeFormat.class);
            if (defaultSharedPreferences.getBoolean("preferences_decode_1D_product", true)) {
                collection.addAll(f1.a);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_1D_industrial", true)) {
                collection.addAll(f1.c);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_QR", true)) {
                collection.addAll(f1.d);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_Data_Matrix", true)) {
                collection.addAll(f1.f);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_Aztec", false)) {
                collection.addAll(f1.e);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_PDF417", false)) {
                collection.addAll(f1.g);
            }
        }
        enumMap.put(g1.POSSIBLE_FORMATS, collection);
        if (str != null) {
            enumMap.put(g1.CHARACTER_SET, str);
        }
        enumMap.put(g1.NEED_RESULT_POINT_CALLBACK, c6Var);
        y3.d("DecodeThread", "Hints: " + enumMap);
    }

    public void a(Rect rect) {
        this.g = rect;
    }

    public void b() {
        this.a = null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.d = new c(this.a, this.b, this.e, this.c, this.g, this.h);
        this.f.countDown();
        Looper.loop();
    }

    Handler a() {
        try {
            this.f.await();
        } catch (InterruptedException unused) {
            y3.b(Constants.EXCEPTION, "InterruptedException");
        }
        return this.d;
    }

    public void a(boolean z) {
        this.h = z;
    }
}

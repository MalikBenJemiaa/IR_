package com.huawei.hms.scankit;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.p.b6;
import com.huawei.hms.scankit.p.c6;
import com.huawei.hms.scankit.p.d5;
import com.huawei.hms.scankit.p.g1;
import com.huawei.hms.scankit.p.h0;
import com.huawei.hms.scankit.p.h7;
import com.huawei.hms.scankit.p.n4;
import com.huawei.hms.scankit.p.o4;
import com.huawei.hms.scankit.p.y3;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: CaptureHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends Handler implements c6 {
    private final o4 a;
    private d b;
    private final int c;
    private EnumC0066a d;
    private Context e;
    private final h0 f;
    private final ViewfinderView g;
    private boolean h;
    private boolean i;
    private boolean j;
    private n4 k;
    private boolean l;

    /* JADX INFO: renamed from: com.huawei.hms.scankit.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CaptureHandler.java */
    private enum EnumC0066a {
        PREVIEW,
        SUCCESS,
        DONE
    }

    a(Context context, ViewfinderView viewfinderView, o4 o4Var, Collection<BarcodeFormat> collection, Map<g1, ?> map, String str, h0 h0Var, Rect rect, int i, boolean z, boolean z2) {
        this.g = viewfinderView;
        this.a = o4Var;
        this.c = i;
        this.e = context;
        d dVar = new d(context, h0Var, this, collection, map, str, this);
        this.b = dVar;
        dVar.a(rect);
        this.b.a(z2);
        this.b.start();
        this.l = z;
        h0Var.a(new j(this.b));
        this.d = EnumC0066a.SUCCESS;
        this.f = h0Var;
        h0Var.p();
        y3.a("scan-time", "start preview time:" + System.currentTimeMillis());
        f();
        d5.a(null);
    }

    public void a(n4 n4Var) {
        this.k = n4Var;
    }

    public int b() {
        return this.c;
    }

    public void c(boolean z) {
        this.h = z;
    }

    public boolean d() {
        return this.j;
    }

    public void e() {
        this.d = EnumC0066a.DONE;
        this.f.q();
        Message.obtain(this.b.a(), R.id.scankit_quit).sendToTarget();
        try {
            this.b.b();
            this.b.join(50L);
        } catch (InterruptedException unused) {
            y3.e("CaptureHandler", "quitSynchronously   wait interrupt");
        }
        this.b = null;
        removeMessages(R.id.scankit_decode_succeeded);
        removeMessages(R.id.scankit_decode_failed);
    }

    public void f() {
        if (this.d == EnumC0066a.SUCCESS) {
            this.d = EnumC0066a.PREVIEW;
            this.f.o();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        HmsScan hmsScan;
        int i = message.what;
        if (i == R.id.scankit_restart_preview) {
            f();
            return;
        }
        if (i != R.id.scankit_decode_succeeded) {
            if (i == R.id.scankit_decode_failed) {
                this.d = EnumC0066a.PREVIEW;
                this.f.o();
                return;
            }
            return;
        }
        this.d = EnumC0066a.SUCCESS;
        Object obj = message.obj;
        if (obj instanceof HmsScan[]) {
            HmsScan[] hmsScanArr = (HmsScan[]) obj;
            if (hmsScanArr.length <= 0 || (hmsScan = hmsScanArr[0]) == null || TextUtils.isEmpty(hmsScan.originalValue)) {
                y3.d("CaptureHandler", "retrieve  HmsScan lenth is 0");
            } else {
                y3.d("CaptureHandler", "scan successful");
                Bitmap bitmapDecodeByteArray = null;
                float f = 0.0f;
                if (this.i) {
                    y3.d("CaptureHandler", "scan successful & return bitmap");
                    Bundle data = message.getData();
                    if (data != null) {
                        byte[] byteArray = data.getByteArray("barcode_bitmap");
                        f = data.getFloat("barcode_scaled_factor", 0.0f);
                        if (byteArray != null && byteArray.length > 0) {
                            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                        }
                    }
                    this.a.a(hmsScanArr, bitmapDecodeByteArray, f);
                } else {
                    this.a.a(hmsScanArr, null, 0.0f);
                }
                if (!this.l) {
                    return;
                }
            }
            f();
        }
    }

    private b6 b(b6 b6Var) {
        float fB;
        float fC;
        int iMax;
        Point pointB = h7.b(this.e);
        Point pointE = this.f.e();
        int i = pointB.x;
        int i2 = pointB.y;
        if (i < i2) {
            fB = (b6Var.b() * ((i * 1.0f) / pointE.y)) - (Math.max(pointB.x, pointE.y) / 2.0f);
            fC = b6Var.c() * ((i2 * 1.0f) / pointE.x);
            iMax = Math.min(pointB.y, pointE.x);
        } else {
            fB = (b6Var.b() * ((i * 1.0f) / pointE.x)) - (Math.min(pointB.y, pointE.y) / 2.0f);
            fC = b6Var.c() * ((i2 * 1.0f) / pointE.y);
            iMax = Math.max(pointB.x, pointE.x);
        }
        return new b6(fB, fC - (iMax / 2.0f));
    }

    public boolean a() {
        n4 n4Var = this.k;
        if (n4Var != null) {
            return n4Var.a();
        }
        return false;
    }

    public boolean c() {
        return this.i;
    }

    @Override // com.huawei.hms.scankit.p.c6
    public void a(b6 b6Var) {
        if (this.g != null) {
            this.g.a(b(b6Var));
        }
    }

    public void a(boolean z) {
        this.i = z;
    }

    public void b(boolean z) {
        this.j = z;
    }
}

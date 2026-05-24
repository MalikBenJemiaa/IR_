package com.huawei.hms.scankit;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderCreator;
import com.huawei.hms.hmsscankit.api.IRemoteFrameDecoderDelegate;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.network.embedded.c1;
import com.huawei.hms.scankit.p.e0;
import com.huawei.hms.scankit.p.f6;
import com.huawei.hms.scankit.p.g1;
import com.huawei.hms.scankit.p.h0;
import com.huawei.hms.scankit.p.h3;
import com.huawei.hms.scankit.p.i0;
import com.huawei.hms.scankit.p.k0;
import com.huawei.hms.scankit.p.r3;
import com.huawei.hms.scankit.p.y3;
import com.huawei.hms.scankit.p.z5;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodeHandler.java */
/* JADX INFO: loaded from: classes4.dex */
final class c extends Handler {
    private static a j;
    private static long k;
    private final Context a;
    private final h0 b;
    private final com.huawei.hms.scankit.a c;
    private boolean d = true;
    private int e = 50;
    private Rect f;
    private int g;
    private IRemoteFrameDecoderDelegate h;
    private boolean i;

    /* JADX INFO: compiled from: DecodeHandler.java */
    private static class a extends AsyncTask<Object, Object, Object> {
        private WeakReference<c> a;
        private List<i0.a> e;
        private List<i0.a> f;
        private boolean b = true;
        private boolean c = false;
        private int d = 0;
        private int g = 0;
        private int h = 0;

        public a(c cVar) {
            this.a = new WeakReference<>(cVar);
        }

        public void b(int i) {
            this.h = i;
            c cVar = this.a.get();
            if (cVar != null) {
                try {
                    cVar.a(this.h, this.f);
                    y3.d("DecodeHandler", "ScanCode handle global value" + this.h);
                } catch (RuntimeException e) {
                    y3.b("DecodeHandler", "RuntimeException: " + e.getMessage());
                } catch (Exception unused) {
                    y3.b("DecodeHandler", "Exception");
                }
            }
        }

        @Override // android.os.AsyncTask
        protected Object doInBackground(Object... objArr) {
            Log.i("ScankitDecode", "doInBackground: ");
            if (c.j.isCancelled()) {
                return null;
            }
            while (!this.c) {
                if (this.b) {
                    try {
                        Thread.sleep(400L);
                    } catch (InterruptedException unused) {
                        y3.d("ScankitDecode", "doInBackground  get InterruptedException  error!!!");
                    }
                    this.b = false;
                } else {
                    c cVar = this.a.get();
                    int i = this.g;
                    if (i == 0) {
                        this.b = true;
                    } else if (cVar != null) {
                        try {
                            cVar.a(this.d / i, this.e);
                            y3.d("DecodeHandler", "ScanCode handle auto value" + (this.d / this.g));
                            a();
                            this.b = true;
                        } catch (RuntimeException e) {
                            y3.b("DecodeHandler", "RuntimeException: " + e.getMessage());
                        } catch (Exception unused2) {
                            y3.b("DecodeHandler", "Exception");
                        }
                    }
                }
            }
            return null;
        }

        public void a(int i) {
            this.d += i;
            this.g++;
        }

        public void a(List<Rect> list, int i, int i2, boolean z) {
            if (list == null) {
                y3.a("ScankitDecode", "areas is null");
                return;
            }
            if (list.size() == 0) {
                this.f = Collections.singletonList(new i0.a(new Rect(-100, -100, 100, 100), 1000));
                return;
            }
            this.f = new ArrayList();
            for (Rect rect : list) {
                int iCenterX = ((rect.centerX() * 2000) / i) - 1000;
                int iCenterY = ((rect.centerY() * 2000) / i2) - 1000;
                int iWidth = ((rect.width() * 2000) / i) / 2;
                int iHeight = ((rect.height() * 2000) / i2) / 2;
                this.f.add(new i0.a(new Rect(iCenterX - (iWidth / 2), iCenterY - (iHeight / 2), iCenterX + iWidth, iCenterY + iHeight), 1000 / list.size()));
            }
            list.clear();
        }

        public void b(List<Rect> list, int i, int i2, boolean z) {
            if (list == null) {
                y3.a("ScankitDecode", "areas is null");
                return;
            }
            if (list.size() == 0) {
                this.e = Collections.singletonList(new i0.a(new Rect(-100, -100, 100, 100), 1000));
                return;
            }
            this.e = new ArrayList();
            if (z) {
                int i3 = (i2 > i ? i2 - i : i - i2) >> 1;
                for (Rect rect : list) {
                    int iCenterY = (((rect.centerY() + i3) * 2000) / i) - 1000;
                    int iCenterX = ((rect.centerX() * 2000) / i2) - 1000;
                    int iHeight = ((rect.height() * 2000) / i) / 2;
                    int iWidth = ((rect.width() * 2000) / i2) / 2;
                    this.e.add(new i0.a(new Rect(iCenterY - (iHeight / 2), iCenterX - (iWidth / 2), iCenterY + iHeight, iCenterX + iWidth), 1000 / list.size()));
                }
                return;
            }
            for (Rect rect2 : list) {
                int iCenterX2 = ((rect2.centerX() * 2000) / i) - 1000;
                int iCenterY2 = ((rect2.centerY() * 2000) / i2) - 1000;
                int iWidth2 = ((rect2.width() * 2000) / i) / 2;
                int iHeight2 = ((rect2.height() * 2000) / i2) / 2;
                this.e.add(new i0.a(new Rect(iCenterX2 - (iWidth2 / 2), iCenterY2 - (iHeight2 / 2), iCenterX2 + iWidth2, iCenterY2 + iHeight2), 1000 / list.size()));
            }
            list.clear();
        }

        private void a() {
            this.d = 0;
            this.g = 0;
        }
    }

    c(Context context, h0 h0Var, com.huawei.hms.scankit.a aVar, Map<g1, Object> map, Rect rect, boolean z) {
        this.i = false;
        this.a = context;
        this.b = h0Var;
        this.c = aVar;
        this.f = rect;
        if (j == null) {
            a aVar2 = new a(this);
            j = aVar2;
            aVar2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
        }
        this.g = 0;
        this.i = z;
        a(context);
    }

    private boolean d() {
        Context context = this.a;
        if (context == null) {
            return true;
        }
        Object systemService = context.getSystemService("window");
        if (!(systemService instanceof WindowManager)) {
            y3.d("ScankitDecode", "isScreenPortrait  getSystemService  WINDOW_SERVICE  error!!!");
            return true;
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.x < point.y;
    }

    public boolean b(float f) {
        boolean z;
        com.huawei.hms.scankit.a aVar = this.c;
        if (aVar != null && aVar.a()) {
            return false;
        }
        try {
            k0 k0VarG = this.b.g();
            if (k0VarG == null) {
                y3.d("ScankitDecode", "Zoom not supported,data is null");
                return false;
            }
            int iC = k0VarG.c();
            int iB = k0VarG.b();
            float fIntValue = ((r1.get(iB).intValue() * 1.0f) / 100.0f) * f;
            if (((int) (fIntValue * 100.0f)) > k0VarG.a().get(iC).intValue()) {
                fIntValue = (iC * 1.0f) / 100.0f;
            }
            if (!this.b.j()) {
                y3.d("ScankitDecode", "Zoom not supported");
                return false;
            }
            int iA = a(fIntValue);
            if (iA > iB) {
                this.b.d(iA);
                z = true;
            } else {
                this.b.d(iB);
                z = false;
            }
            this.b.a(Collections.singletonList(new i0.a(new Rect(-150, -150, c1.s, c1.s), 1000)));
            return z;
        } catch (RuntimeException unused) {
            y3.b("ScankitDecode", "Zoom not supported,RuntimeException happen");
            return false;
        } catch (Exception unused2) {
            y3.b("ScankitDecode", "Zoom not supported,Exception happen");
            return false;
        }
    }

    public float c() {
        if (b() == null) {
            return 1.0f;
        }
        return Math.round(r0.get(r0.size() - 1).intValue() / 100.0f);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message == null || !this.d) {
            return;
        }
        int i = message.what;
        if (i == R.id.scankit_decode) {
            int i2 = this.g;
            if (i2 <= 1) {
                this.g = i2 + 1;
                this.c.sendEmptyMessage(R.id.scankit_decode_failed);
                return;
            } else {
                Object obj = message.obj;
                if (obj instanceof byte[]) {
                    a((byte[]) obj, d());
                    return;
                }
                return;
            }
        }
        if (i != R.id.scankit_quit) {
            y3.d("ScankitDecode", "handleMessage  message.what:" + message.what);
            return;
        }
        this.d = false;
        a aVar = j;
        if (aVar != null) {
            aVar.c = true;
            j.cancel(true);
        }
        Looper.myLooper().quit();
    }

    private void a(Context context) {
        Object objNewInstance;
        try {
            if (this.i) {
                Log.d("ScankitDecode", "use local decoder");
                objNewInstance = DecoderCreator.class.newInstance();
            } else {
                Log.d("ScankitDecode", "use remote decoder");
                try {
                    context = com.huawei.hms.hmsscankit.g.e(context);
                } catch (NoSuchMethodException | InvocationTargetException unused) {
                }
                Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.hms.scankit.DecoderCreator");
                context.getClassLoader().loadClass("com.huawei.hms.scankit.aiscan.common.BarcodeFormat");
                objNewInstance = clsLoadClass.newInstance();
            }
        } catch (ClassNotFoundException unused2) {
            y3.a("ScankitDecode", "ClassNotFoundException");
            objNewInstance = null;
        } catch (IllegalAccessException unused3) {
            y3.a("ScankitDecode", "IllegalAccessException");
            objNewInstance = null;
        } catch (InstantiationException unused4) {
            y3.a("ScankitDecode", "InstantiationException");
            objNewInstance = null;
        }
        try {
            if (objNewInstance instanceof IBinder) {
                this.h = IRemoteDecoderCreator.Stub.asInterface((IBinder) objNewInstance).newRemoteFrameDecoderDelegate();
            } else if (this.h == null) {
                this.h = r3.a();
            }
        } catch (RemoteException unused5) {
            y3.a("ScankitDecode", "RemoteException");
        }
    }

    public List<Integer> b() {
        return this.b.g().a();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(byte[] r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.c.a(byte[], boolean):void");
    }

    private boolean a(float f, z5[] z5VarArr, h3.c cVar) {
        if (!b(f)) {
            return false;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = R.id.scankit_decode_succeeded;
        HmsScan[] hmsScanArrA = f6.a(z5VarArr);
        messageObtain.obj = hmsScanArrA;
        if (b.J != null) {
            b.J.a(hmsScanArrA, cVar);
        }
        this.c.sendMessage(messageObtain);
        return true;
    }

    private void a(z5[] z5VarArr, byte[] bArr, int i, int i2, h3.c cVar) {
        if (this.c != null) {
            Message messageObtain = Message.obtain(this.c, R.id.scankit_decode_succeeded, f6.a(z5VarArr));
            Log.d("ScankitDecode", "scankit decode succeed msg SCAN_MODE: LITESDK VERSION_CODE: 21200301 VERSION_NAME: 2.12.0.301");
            try {
                if (b.I != null) {
                    b.I.a(z5VarArr[0].e(), z5VarArr[0].b(), z5VarArr[0].m());
                }
            } catch (Exception unused) {
                Log.d("ScankitDecode", "ha is null");
            }
            if (this.c.c()) {
                Bundle bundle = new Bundle();
                a(bArr, i, i2, bundle);
                messageObtain.setData(bundle);
            }
            messageObtain.sendToTarget();
        }
    }

    private static void a(byte[] bArr, int i, int i2, Bundle bundle) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, i, i2), 100, byteArrayOutputStream);
        bundle.putByteArray("barcode_bitmap", byteArrayOutputStream.toByteArray());
        bundle.putFloat("barcode_scaled_factor", 1.0f);
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused) {
            Log.e("ScankitDecode", "RemoteException");
        }
    }

    public void a(Rect rect, boolean z) {
        com.huawei.hms.scankit.a aVar = this.c;
        if (aVar == null || !aVar.a()) {
            this.b.a(rect, z);
        }
    }

    public void a(int i, List<i0.a> list) {
        e0 e0VarB = this.b.b();
        int iB = e0VarB.b();
        int iC = e0VarB.c();
        int iA = e0VarB.a();
        if (i == 0) {
            return;
        }
        int i2 = iA + i;
        if (i2 <= iB) {
            iB = i2 < iC ? iC : i2;
        }
        this.b.c(iB);
        i0 i0VarC = this.b.c();
        Rect rectB = i0VarC.b();
        if (i0VarC.a() > 0) {
            if (i0VarC.a() == 1) {
                int iCenterX = rectB.centerX();
                int iCenterY = rectB.centerY();
                if (Math.sqrt(((iCenterX - list.get(0).a.centerX()) * (iCenterX - list.get(0).a.centerX())) + (iCenterY - list.get(0).a.centerY()) + (iCenterY - list.get(0).a.centerY())) > this.e) {
                    list.set(0, new i0.a(list.get(0).a, 1000));
                    this.b.a(list.subList(0, 1));
                    return;
                }
                return;
            }
            this.b.a(list);
        }
    }

    public int a(float f) {
        List<Integer> listB = b();
        if (listB == null) {
            return -3;
        }
        if (listB.size() <= 0) {
            return -4;
        }
        if (Math.abs(f - 1.0f) < 1.0E-6f) {
            return 0;
        }
        if (f == c()) {
            return listB.size() - 1;
        }
        for (int i = 1; i < listB.size(); i++) {
            float f2 = 100.0f * f;
            if (listB.get(i).intValue() >= f2 && listB.get(i - 1).intValue() <= f2) {
                return i;
            }
        }
        return -1;
    }
}

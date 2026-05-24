package com.huawei.hms.scankit;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.c3;
import com.huawei.hms.scankit.p.c7;
import com.huawei.hms.scankit.p.h3;
import com.huawei.hms.scankit.p.j3;
import com.huawei.hms.scankit.p.y3;
import com.huawei.hms.scankit.p.y5;
import com.huawei.hms.scankit.util.OpencvJNI;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: IRemoteHmsDecoderDelegateImpl.java */
/* JADX INFO: loaded from: classes4.dex */
public class g extends IRemoteHmsDecoderDelegate.Stub {
    private static volatile g b = new g();
    private volatile h3 a = null;

    static g a() {
        return b;
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate
    public HmsScan[] decodeInBitmap(DetailRect detailRect, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        boolean z;
        boolean z2;
        if (!c3.A) {
            OpencvJNI.init();
        }
        y3.d("Scankit", "start decodeInBitmap");
        Bundle bundleA = a(iObjectWrapper2);
        String string = "";
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z = false;
            z2 = false;
        } else {
            string = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getString(DetailRect.CP_PACKAGE, "");
            z = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.USE_APK, false);
            z2 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.SUPPORT_ROLLBACK, false);
        }
        if (z2 && !c3.a && z) {
            return new HmsScan[]{y5.b()};
        }
        if (this.a == null && j3.a(string, j3.a())) {
            try {
                this.a = new h3(bundleA, "MultiProcessor");
            } catch (RuntimeException unused) {
                y3.b("IRemoteDecoderDelegateImpl", "Ha error");
            } catch (Exception unused2) {
                y3.b("IRemoteDecoderDelegateImpl", "Ha error");
            }
        }
        y3.d("scankit mul", "end decodeInBitmap");
        return a(iObjectWrapper, iObjectWrapper2);
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate
    public HmsScan[] detectWithByteBuffer(DetailRect detailRect, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        boolean z;
        boolean z2;
        if (!c3.A) {
            OpencvJNI.init();
        }
        Bundle bundleA = a(iObjectWrapper2);
        String string = "";
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z = false;
            z2 = false;
        } else {
            string = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getString(DetailRect.CP_PACKAGE, "");
            z = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.USE_APK, false);
            z2 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.SUPPORT_ROLLBACK, false);
        }
        if (z2 && !c3.a && z) {
            return new HmsScan[]{y5.b()};
        }
        if (this.a == null && j3.a(string, j3.a())) {
            try {
                this.a = new h3(bundleA, "MultiProcessor");
            } catch (RuntimeException unused) {
                y3.b("IRemoteDecoderDelegateImpl", "Ha error");
            } catch (Exception unused2) {
                y3.b("IRemoteDecoderDelegateImpl", "Ha error");
            }
        }
        return a(detailRect, iObjectWrapper, iObjectWrapper2);
    }

    private Bundle a(IObjectWrapper iObjectWrapper) {
        return (iObjectWrapper == null || !(ObjectWrapper.unwrap(iObjectWrapper) instanceof Bundle)) ? new Bundle() : (Bundle) ObjectWrapper.unwrap(iObjectWrapper);
    }

    private HmsScan[] a(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        boolean z;
        boolean z2;
        int iB;
        boolean z3;
        y3.d("Scankit", "start getHmsMLVisionScanResultByBitmap");
        if (iObjectWrapper == null) {
            y3.b("ScankitRemote", "bitmap is null");
            return new HmsScan[0];
        }
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z = false;
            z2 = false;
            iB = 0;
            z3 = false;
        } else {
            z2 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PHOTO_MODE, false);
            c3.c = z2;
            iB = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.FORMAT_FLAG);
            boolean z4 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PARSE_RESULT, true);
            z3 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PARSE_RESULT, false);
            int i = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.TYPE_TRANS, 0);
            DetailRect.HMSSCAN_SDK_VALUE = i;
            z = i >= 2;
            if (z) {
                iB = c7.b(iB);
            }
            z = z;
            z = z4;
        }
        c3.f = z;
        c3.g = z3;
        if (objUnwrap instanceof Bitmap) {
            y3.d("Scankit", "end getHmsMLVisionScanResultByBitmap");
            HmsScan[] hmsScanArrA = y5.a().a((Bitmap) objUnwrap, iB, z2, this.a);
            return !z ? c7.a(hmsScanArrA) : hmsScanArrA;
        }
        return new HmsScan[0];
    }

    private HmsScan[] a(DetailRect detailRect, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        if (iObjectWrapper == null) {
            y3.b("ScankitRemoteS", "bytebuffer is null");
            return new HmsScan[0];
        }
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z = false;
            z2 = false;
            i = 0;
            z3 = false;
        } else {
            int iB = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.FORMAT_FLAG);
            boolean z4 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PHOTO_MODE, false);
            int i2 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.TYPE_TRANS, 0);
            DetailRect.HMSSCAN_SDK_VALUE = i2;
            boolean z5 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PARSE_RESULT, true);
            z = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.NEW_VERSION, false);
            z = i2 >= 2;
            if (z) {
                iB = c7.b(iB);
            }
            i = iB;
            z3 = z4;
            z2 = z;
            z = z5;
        }
        c3.f = z;
        c3.g = z;
        if (objUnwrap instanceof ByteBuffer) {
            HmsScan[] hmsScanArrA = y5.a().a((ByteBuffer) objUnwrap, detailRect == null ? 1000 : detailRect.width, detailRect != null ? detailRect.height : 1000, i, z3, this.a);
            return !z2 ? c7.a(hmsScanArrA) : hmsScanArrA;
        }
        return new HmsScan[0];
    }
}

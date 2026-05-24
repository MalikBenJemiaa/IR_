package com.huawei.hms.scankit.p;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.ml.scan.HmsScanResult;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.p.h3;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: RemoteDecoderWork.java */
/* JADX INFO: loaded from: classes4.dex */
public class y5 {
    private static volatile y5 a;

    public static y5 a() {
        if (a == null) {
            synchronized (y5.class) {
                if (a == null) {
                    a = new y5();
                }
            }
        }
        return a;
    }

    public static z5 c() {
        return new z5("", null, new b6[]{new b6(-2.0f, -2.0f), new b6(-2.0f, -2.0f), new b6(-2.0f, -2.0f), new b6(-2.0f, -2.0f)}, BarcodeFormat.NONE);
    }

    public HmsScan[] b(Bitmap bitmap, int i, boolean z, h3 h3Var) {
        h3.c cVarA;
        if (h3Var != null) {
            h3Var.a("single");
            cVarA = h3Var.a(z, bitmap.getHeight() * bitmap.getWidth());
            if (bitmap.getHeight() < 30 || bitmap.getWidth() < 30) {
                cVarA.a(-1005);
            }
        } else {
            cVarA = null;
        }
        z5[] z5VarArrB = h1.b(bitmap, new e6(i, z));
        y3.d("Scankit", "start totalParseResult");
        HmsScan[] hmsScanArrA = f6.a(z5VarArrB);
        if (h3Var != null) {
            h3Var.a(hmsScanArrA, cVarA);
        }
        return hmsScanArrA;
    }

    public HmsScanResult a(byte[] bArr, int i, int i2, int i3, boolean z, boolean z2, h3 h3Var) {
        h3.c cVarA;
        if (h3Var != null) {
            h3Var.a("single");
            cVarA = h3Var.a(z, i2 * i);
            if (i2 < 30 || i < 30) {
                cVarA.a(-1005);
            }
        } else {
            cVarA = null;
        }
        h3.c cVar = cVarA;
        y3.d("Scankit", "start decodeSingleCode");
        z5[] z5VarArrC = h1.c(bArr, new e6(i, i2, i3, true, z));
        y3.d("Scankit", "start totalParseResult");
        HmsScan[] hmsScanArrA = f6.a(z5VarArrC);
        y3.d("Scankit", "end totalParseResult");
        if (h3Var != null) {
            h3Var.a(hmsScanArrA, cVar);
        }
        if (!z2) {
            y3.d("Scankit", "start hmsResultTrans");
            hmsScanArrA = c7.a(hmsScanArrA);
            y3.d("Scankit", "end hmsResultTrans");
        }
        int i4 = i3 == 0 ? HmsScanBase.ALL_SCAN_TYPE : i3;
        if (c3.d) {
            return new HmsScanResult(4099, hmsScanArrA);
        }
        if (c3.e) {
            return new HmsScanResult(4100, hmsScanArrA);
        }
        if (c3.h && hmsScanArrA.length == 0) {
            int i5 = HmsScanBase.QRCODE_SCAN_TYPE;
            if ((i4 & i5) == i5) {
                return new HmsScanResult(4097, hmsScanArrA);
            }
        }
        if (hmsScanArrA.length == 0) {
            return new HmsScanResult(4096, hmsScanArrA);
        }
        if (hmsScanArrA.length > 0 && !TextUtils.isEmpty(hmsScanArrA[0].getOriginalValue())) {
            return new HmsScanResult(0, hmsScanArrA);
        }
        if (hmsScanArrA.length > 0 && hmsScanArrA[0].getZoomValue() > 1.0d) {
            return new HmsScanResult(4098, hmsScanArrA);
        }
        return new HmsScanResult(4096, new HmsScan[0]);
    }

    public static HmsScan b() {
        return new HmsScan("", HmsScanBase.FORMAT_UNKNOWN, "", HmsScan.PURE_TEXT_FORM, null, new Point[]{new Point(-2, -2), new Point(-2, -2), new Point(-2, -2), new Point(-2, -2)}, null, null).setZoomValue(1.0d);
    }

    public HmsScan[] a(Bitmap bitmap, int i, boolean z, h3 h3Var) {
        h3.c cVarA;
        y3.d("Scankit", "start decodeWithBitmapWorkMulti");
        if (h3Var != null) {
            h3Var.a("multi");
            cVarA = h3Var.a(z, bitmap.getHeight() * bitmap.getWidth());
            if (bitmap.getHeight() < 30 || bitmap.getWidth() < 30) {
                cVarA.a(-1005);
            }
        } else {
            cVarA = null;
        }
        y3.d("Scankit", "end decodeWithBitmapWorkMulti");
        z5[] z5VarArrA = h1.a(bitmap, new e6(i, z));
        y3.d("Scankit", "start totalParseResult");
        HmsScan[] hmsScanArrA = f6.a(z5VarArrA);
        y3.d("Scankit", "end totalParseResult");
        if (h3Var != null) {
            h3Var.a(hmsScanArrA, cVarA);
        }
        return hmsScanArrA;
    }

    public HmsScan[] a(ByteBuffer byteBuffer, int i, int i2, int i3, boolean z, h3 h3Var) {
        h3.c cVarA;
        if (h3Var != null) {
            h3Var.a("multi");
            int i4 = i2 * i;
            cVarA = h3Var.a(z, i4);
            if (i >= 30 && i2 >= 30) {
                if (byteBuffer.array().length < i4) {
                    cVarA.a(-1008);
                }
            } else {
                cVarA.a(-1007);
            }
        } else {
            cVarA = null;
        }
        HmsScan[] hmsScanArrA = f6.a(h1.a(byteBuffer, new e6(i, i2, i3, true, z)));
        if (h3Var != null) {
            h3Var.a(hmsScanArrA, cVarA);
        }
        return hmsScanArrA;
    }
}

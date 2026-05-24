package com.huawei.hms.hmsscankit;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderCreator;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate;
import com.huawei.hms.hmsscankit.api.IRemoteFrameDecoderDelegate;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.ml.scan.HmsScanFrame;
import com.huawei.hms.ml.scan.HmsScanResult;
import com.huawei.hms.scankit.p.b6;
import com.huawei.hms.scankit.p.c7;
import com.huawei.hms.scankit.p.f6;
import com.huawei.hms.scankit.p.h3;
import com.huawei.hms.scankit.p.i3;
import com.huawei.hms.scankit.p.y3;
import com.huawei.hms.scankit.p.z5;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: compiled from: RemoteDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {
    private static volatile i3 a;
    private static volatile IRemoteDecoderDelegate b;
    private static volatile h3 c;
    private static volatile IRemoteFrameDecoderDelegate d;

    /* JADX INFO: compiled from: RemoteDecoder.java */
    class a extends SimpleDateFormat {
        a(String str) {
            super(str);
            setTimeZone(TimeZone.getTimeZone("UTC"));
        }
    }

    static HmsScan[] a(Context context, Bitmap bitmap, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        return a(context, bitmap, hmsScanAnalyzerOptions, hmsScanAnalyzerOptions.mode);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0020 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.huawei.hms.ml.scan.HmsScan[] a(android.content.Context r5, android.graphics.Bitmap r6, com.huawei.hms.ml.scan.HmsScanAnalyzerOptions r7, int r8) {
        /*
            r0 = 0
            com.huawei.hms.ml.scan.HmsScan[] r0 = new com.huawei.hms.ml.scan.HmsScan[r0]
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r1 = com.huawei.hms.hmsscankit.f.b
            java.lang.String r2 = "RemoteException"
            java.lang.String r3 = "ScankitRemoteDecoder"
            if (r1 != 0) goto L1c
            com.huawei.hms.hmsscankit.api.IRemoteCreator r1 = com.huawei.hms.hmsscankit.g.c(r5)
            if (r1 != 0) goto L12
            goto L80
        L12:
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r1 = r1.newRemoteDecoderDelegate()     // Catch: android.os.RemoteException -> L19
            com.huawei.hms.hmsscankit.f.b = r1     // Catch: android.os.RemoteException -> L19
            goto L1c
        L19:
            com.huawei.hms.scankit.p.y3.b(r3, r2)
        L1c:
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r1 = com.huawei.hms.hmsscankit.f.b
            if (r1 == 0) goto La0
            android.os.Bundle r1 = new android.os.Bundle     // Catch: android.os.RemoteException -> L9d
            r1.<init>()     // Catch: android.os.RemoteException -> L9d
            if (r7 == 0) goto L3a
            java.lang.String r4 = "FormatValue"
            r1.putInt(r4, r8)     // Catch: android.os.RemoteException -> L9d
            java.lang.String r8 = "PhotoMode"
            boolean r4 = r7.photoMode     // Catch: android.os.RemoteException -> L9d
            r1.putBoolean(r8, r4)     // Catch: android.os.RemoteException -> L9d
            java.lang.String r8 = "ParseResult"
            boolean r7 = r7.parseResult     // Catch: android.os.RemoteException -> L9d
            r1.putBoolean(r8, r7)     // Catch: android.os.RemoteException -> L9d
        L3a:
            java.lang.String r7 = "TransType"
            r8 = 3
            r1.putInt(r7, r8)     // Catch: android.os.RemoteException -> L9d
            java.lang.String r7 = "PackageName"
            java.lang.String r8 = com.huawei.hms.scankit.p.j3.b(r5)     // Catch: android.os.RemoteException -> L9d
            r1.putString(r7, r8)     // Catch: android.os.RemoteException -> L9d
            java.lang.String r7 = "ROLLBACK"
            boolean r8 = com.huawei.hms.hmsscankit.g.c     // Catch: android.os.RemoteException -> L9d
            r1.putBoolean(r7, r8)     // Catch: android.os.RemoteException -> L9d
            java.lang.String r7 = "USEAPK"
            boolean r8 = com.huawei.hms.hmsscankit.g.a     // Catch: android.os.RemoteException -> L9d
            r1.putBoolean(r7, r8)     // Catch: android.os.RemoteException -> L9d
            android.os.Bundle r7 = com.huawei.hms.scankit.p.j3.a(r5)     // Catch: android.os.RemoteException -> L9d
            r1.putAll(r7)     // Catch: android.os.RemoteException -> L9d
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r7 = com.huawei.hms.hmsscankit.f.b     // Catch: android.os.RemoteException -> L9d
            com.huawei.hms.feature.dynamic.IObjectWrapper r8 = com.huawei.hms.feature.dynamic.ObjectWrapper.wrap(r6)     // Catch: android.os.RemoteException -> L9d
            com.huawei.hms.feature.dynamic.IObjectWrapper r4 = com.huawei.hms.feature.dynamic.ObjectWrapper.wrap(r1)     // Catch: android.os.RemoteException -> L9d
            com.huawei.hms.ml.scan.HmsScan[] r7 = r7.decodeWithBitmap(r8, r4)     // Catch: android.os.RemoteException -> L9d
            a(r7)     // Catch: android.os.RemoteException -> L9d
            boolean r8 = com.huawei.hms.hmsscankit.g.a()     // Catch: android.os.RemoteException -> L9d
            if (r8 == 0) goto L99
            java.lang.String r7 = "iRemoteDecoderDelegate decodeWithBitmap rollback"
            com.huawei.hms.scankit.p.y3.d(r3, r7)     // Catch: android.os.RemoteException -> L9d
            com.huawei.hms.hmsscankit.api.IRemoteCreator r5 = com.huawei.hms.hmsscankit.g.c(r5)     // Catch: android.os.RemoteException -> L9d
            if (r5 != 0) goto L81
        L80:
            return r0
        L81:
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r5 = r5.newRemoteDecoderDelegate()     // Catch: android.os.RemoteException -> L88
            com.huawei.hms.hmsscankit.f.b = r5     // Catch: android.os.RemoteException -> L88
            goto L8b
        L88:
            com.huawei.hms.scankit.p.y3.b(r3, r2)     // Catch: android.os.RemoteException -> L9d
        L8b:
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r5 = com.huawei.hms.hmsscankit.f.b     // Catch: android.os.RemoteException -> L9d
            com.huawei.hms.feature.dynamic.IObjectWrapper r6 = com.huawei.hms.feature.dynamic.ObjectWrapper.wrap(r6)     // Catch: android.os.RemoteException -> L9d
            com.huawei.hms.feature.dynamic.IObjectWrapper r7 = com.huawei.hms.feature.dynamic.ObjectWrapper.wrap(r1)     // Catch: android.os.RemoteException -> L9d
            com.huawei.hms.ml.scan.HmsScan[] r7 = r5.decodeWithBitmap(r6, r7)     // Catch: android.os.RemoteException -> L9d
        L99:
            if (r7 == 0) goto La0
            r0 = r7
            goto La0
        L9d:
            com.huawei.hms.scankit.p.y3.b(r3, r2)
        La0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.hmsscankit.f.a(android.content.Context, android.graphics.Bitmap, com.huawei.hms.ml.scan.HmsScanAnalyzerOptions, int):com.huawei.hms.ml.scan.HmsScan[]");
    }

    public static void a(HmsScan[] hmsScanArr) {
        if (hmsScanArr.length == 1 && a(hmsScanArr[0].getCornerPoints())) {
            g.b = true;
        } else {
            g.b = false;
        }
    }

    public static void a(z5[] z5VarArr) {
        if (z5VarArr.length == 1 && a(z5VarArr[0].j())) {
            g.b = true;
        } else {
            g.b = false;
        }
    }

    private static boolean a(Point[] pointArr) {
        if (pointArr == null || pointArr.length == 0) {
            return false;
        }
        for (Point point : pointArr) {
            if (point.x != -2 && point.y != -2) {
                return false;
            }
        }
        return true;
    }

    private static boolean a(b6[] b6VarArr) {
        if (b6VarArr == null || b6VarArr.length == 0) {
            return false;
        }
        for (b6 b6Var : b6VarArr) {
            if (b6Var.b() - (-2.0f) > 1.0E-4d && b6Var.c() - (-2.0f) > 1.0E-4d) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.huawei.hms.ml.scan.HmsScanResult a(android.content.Context r6, byte[] r7, int r8, int r9, com.huawei.hms.ml.scan.HmsScanAnalyzerOptions r10) {
        /*
            com.huawei.hms.ml.scan.HmsScanResult r0 = new com.huawei.hms.ml.scan.HmsScanResult
            r1 = 0
            com.huawei.hms.ml.scan.HmsScan[] r1 = new com.huawei.hms.ml.scan.HmsScan[r1]
            r2 = 4096(0x1000, float:5.74E-42)
            r0.<init>(r2, r1)
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r1 = com.huawei.hms.hmsscankit.f.b
            java.lang.String r2 = "RemoteException"
            java.lang.String r3 = "ScankitRemoteDecoder"
            if (r1 != 0) goto L24
            com.huawei.hms.hmsscankit.api.IRemoteCreator r1 = com.huawei.hms.hmsscankit.g.c(r6)
            if (r1 != 0) goto L1a
            goto L92
        L1a:
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r1 = r1.newRemoteDecoderDelegate()     // Catch: android.os.RemoteException -> L21
            com.huawei.hms.hmsscankit.f.b = r1     // Catch: android.os.RemoteException -> L21
            goto L24
        L21:
            com.huawei.hms.scankit.p.y3.b(r3, r2)
        L24:
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r1 = com.huawei.hms.hmsscankit.f.b
            if (r1 == 0) goto Lae
            android.os.Bundle r1 = new android.os.Bundle     // Catch: android.os.RemoteException -> Lab
            r1.<init>()     // Catch: android.os.RemoteException -> Lab
            if (r10 == 0) goto L44
            java.lang.String r4 = "FormatValue"
            int r5 = r10.mode     // Catch: android.os.RemoteException -> Lab
            r1.putInt(r4, r5)     // Catch: android.os.RemoteException -> Lab
            java.lang.String r4 = "PhotoMode"
            boolean r5 = r10.photoMode     // Catch: android.os.RemoteException -> Lab
            r1.putBoolean(r4, r5)     // Catch: android.os.RemoteException -> Lab
            java.lang.String r4 = "ParseResult"
            boolean r10 = r10.parseResult     // Catch: android.os.RemoteException -> Lab
            r1.putBoolean(r4, r10)     // Catch: android.os.RemoteException -> Lab
        L44:
            java.lang.String r10 = "ROLLBACK"
            boolean r4 = com.huawei.hms.hmsscankit.g.c     // Catch: android.os.RemoteException -> Lab
            r1.putBoolean(r10, r4)     // Catch: android.os.RemoteException -> Lab
            java.lang.String r10 = "USEAPK"
            boolean r4 = com.huawei.hms.hmsscankit.g.a     // Catch: android.os.RemoteException -> Lab
            r1.putBoolean(r10, r4)     // Catch: android.os.RemoteException -> Lab
            java.lang.String r10 = "TransType"
            r4 = 3
            r1.putInt(r10, r4)     // Catch: android.os.RemoteException -> Lab
            java.lang.String r10 = "PackageName"
            java.lang.String r4 = com.huawei.hms.scankit.p.j3.b(r6)     // Catch: android.os.RemoteException -> Lab
            r1.putString(r10, r4)     // Catch: android.os.RemoteException -> Lab
            android.os.Bundle r10 = com.huawei.hms.scankit.p.j3.a(r6)     // Catch: android.os.RemoteException -> Lab
            r1.putAll(r10)     // Catch: android.os.RemoteException -> Lab
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r10 = com.huawei.hms.hmsscankit.f.b     // Catch: android.os.RemoteException -> Lab
            com.huawei.hms.feature.dynamic.IObjectWrapper r4 = com.huawei.hms.feature.dynamic.ObjectWrapper.wrap(r1)     // Catch: android.os.RemoteException -> Lab
            com.huawei.hms.ml.scan.HmsScanResult r10 = r10.decodeWithBuffer(r7, r8, r9, r4)     // Catch: android.os.RemoteException -> Lab
            if (r10 == 0) goto La7
            com.huawei.hms.ml.scan.HmsScan[] r4 = r10.getHmsScans()     // Catch: android.os.RemoteException -> Lab
            if (r4 == 0) goto La7
            com.huawei.hms.ml.scan.HmsScan[] r4 = r10.getHmsScans()     // Catch: android.os.RemoteException -> Lab
            a(r4)     // Catch: android.os.RemoteException -> Lab
            boolean r4 = com.huawei.hms.hmsscankit.g.a()     // Catch: android.os.RemoteException -> Lab
            if (r4 == 0) goto La7
            java.lang.String r10 = "iRemoteDecoderDelegate decodeWithBuffer rollback"
            com.huawei.hms.scankit.p.y3.d(r3, r10)     // Catch: android.os.RemoteException -> Lab
            com.huawei.hms.hmsscankit.api.IRemoteCreator r6 = com.huawei.hms.hmsscankit.g.c(r6)     // Catch: android.os.RemoteException -> Lab
            if (r6 != 0) goto L93
        L92:
            return r0
        L93:
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r6 = r6.newRemoteDecoderDelegate()     // Catch: android.os.RemoteException -> L9a
            com.huawei.hms.hmsscankit.f.b = r6     // Catch: android.os.RemoteException -> L9a
            goto L9d
        L9a:
            com.huawei.hms.scankit.p.y3.b(r3, r2)     // Catch: android.os.RemoteException -> Lab
        L9d:
            com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate r6 = com.huawei.hms.hmsscankit.f.b     // Catch: android.os.RemoteException -> Lab
            com.huawei.hms.feature.dynamic.IObjectWrapper r10 = com.huawei.hms.feature.dynamic.ObjectWrapper.wrap(r1)     // Catch: android.os.RemoteException -> Lab
            com.huawei.hms.ml.scan.HmsScanResult r10 = r6.decodeWithBuffer(r7, r8, r9, r10)     // Catch: android.os.RemoteException -> Lab
        La7:
            if (r10 == 0) goto Lae
            r0 = r10
            goto Lae
        Lab:
            com.huawei.hms.scankit.p.y3.b(r3, r2)
        Lae:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.hmsscankit.f.a(android.content.Context, byte[], int, int, com.huawei.hms.ml.scan.HmsScanAnalyzerOptions):com.huawei.hms.ml.scan.HmsScanResult");
    }

    static HmsScanResult a(Context context, HmsScanFrame hmsScanFrame, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        h3.c cVarA;
        HmsScan hmsScan;
        new HmsScanResult(4096, new HmsScan[0]);
        Log.d("Scankit", "use decodeCompatibility");
        if (d == null) {
            Log.d("ScankitRemoteDecoder", "use remote decoder");
            a(context);
        }
        if (d != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putParcelable("Screen", new Point(hmsScanFrame.getWidth(), hmsScanFrame.getHeight()));
                bundle.putParcelable("Rect", new Rect(0, 0, hmsScanFrame.getWidth(), hmsScanFrame.getHeight()));
                bundle.putBoolean(DetailRect.SUPPORT_ROLLBACK, g.c);
                bundle.putBoolean(DetailRect.USE_APK, g.a);
                if (c == null) {
                    try {
                        c = new h3(bundle, DetailRect.PHOTO_MODE);
                        c.a("single");
                        cVarA = c.a(false, hmsScanFrame.getHeight() * hmsScanFrame.getWidth());
                    } catch (RuntimeException unused) {
                        y3.b("ScankitRemoteDecoder", "RuntimeException");
                        cVarA = null;
                    } catch (Exception unused2) {
                        y3.b("ScankitRemoteDecoder", "Exception");
                        cVarA = null;
                    }
                } else {
                    cVarA = null;
                }
                int iB = hmsScanAnalyzerOptions != null ? c7.b(hmsScanAnalyzerOptions.mode) : HmsScanBase.ALL_SCAN_TYPE;
                z5[] z5VarArrDecode = d.decode(hmsScanFrame.getYuvImage().getYuvData(), hmsScanFrame.getWidth(), hmsScanFrame.getHeight(), 0, iB, ObjectWrapper.wrap(bundle));
                a(z5VarArrDecode);
                if (g.a()) {
                    y3.b("ScankitRemoteDecoder", "iRemoteFrameDecoderDelegate decode rollback");
                    a(context);
                    z5VarArrDecode = d.decode(hmsScanFrame.getYuvImage().getYuvData(), hmsScanFrame.getWidth(), hmsScanFrame.getHeight(), 0, iB, ObjectWrapper.wrap(bundle));
                }
                HmsScan[] hmsScanArrA = f6.a(z5VarArrDecode);
                if (c != null) {
                    c.a(hmsScanArrA, cVarA);
                }
                if (hmsScanArrA.length != 0 && (hmsScan = hmsScanArrA[0]) != null && hmsScan.getOriginalValue() != null && hmsScanArrA[0].getOriginalValue().length() != 0) {
                    return new HmsScanResult(0, hmsScanArrA);
                }
                return new HmsScanResult(4096, hmsScanArrA);
            } catch (RemoteException unused3) {
                Log.e("Scankit", "RemoteException");
            }
        }
        return new HmsScanResult(4096, new HmsScan[0]);
    }

    private static void a(Bundle bundle) {
        if (DynamicModuleInitializer.getContext() == null) {
            try {
                g.b(AGConnectInstance.getInstance().getContext());
            } catch (ClassNotFoundException unused) {
                y3.b("ScankitRemoteDecoder", "buildBitmapLog ClassNotFoundException");
            } catch (IllegalAccessException unused2) {
                y3.b("ScankitRemoteDecoder", "buildBitmapLog IllegalAccessException");
            } catch (NoClassDefFoundError unused3) {
                y3.b("ScankitRemoteDecoder", "buildBitmapLog NoClassDefFoundError");
                return;
            } catch (NoSuchMethodException unused4) {
                y3.b("ScankitRemoteDecoder", "buildBitmapLog NoSuchMethodException");
            } catch (InvocationTargetException unused5) {
                y3.b("ScankitRemoteDecoder", "buildBitmapLog InvocationTargetException");
            } catch (Exception unused6) {
                y3.b("ScankitRemoteDecoder", "buildBitmapLog Exception");
            }
        }
        if (a == null) {
            try {
                a = new i3();
                a.c(bundle);
            } catch (RuntimeException unused7) {
                y3.b("ScankitRemoteDecoder", "buildBitmapLog RuntimeException");
            } catch (Exception unused8) {
                y3.b("ScankitRemoteDecoder", "buildBitmapLog Exception");
            }
        }
    }

    public static Bundle a(String str, int i, int i2, int i3, HmsBuildBitmapOption hmsBuildBitmapOption) {
        Bundle bundle = new Bundle();
        bundle.putInt("contentLength", str == null ? -1 : str.length());
        bundle.putInt("scanType", i);
        bundle.putInt("reqWidth", i2);
        bundle.putInt("reqHeight", i3);
        bundle.putString("buildBitmapOption", hmsBuildBitmapOption == null ? "null" : hmsBuildBitmapOption.toString());
        bundle.putString("apiName", "BuildBitmap");
        bundle.putLong("callTime", System.currentTimeMillis());
        bundle.putString(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, UUID.randomUUID().toString());
        return bundle;
    }

    public static void a(int i, Bitmap bitmap, Bundle bundle) {
        if (bundle != null) {
            bundle.putInt("result", i);
            bundle.putInt("outputWidth", bitmap == null ? -1 : bitmap.getWidth());
            bundle.putInt("outputHeight", bitmap != null ? bitmap.getHeight() : -1);
            long j = bundle.getLong("callTime");
            bundle.putLong(WiseOpenHianalyticsData.UNION_COSTTIME, System.currentTimeMillis() - j);
            bundle.putString("callTime", new a("yyyyMMddHHmmss.SSS").format(Long.valueOf(j)));
            a(bundle);
        }
    }

    static void a(Context context) {
        Object objNewInstance;
        try {
            try {
                context = g.e(context);
            } catch (ClassNotFoundException unused) {
                y3.a("ScankitRemoteDecoder", "ClassNotFoundException");
                objNewInstance = null;
            } catch (IllegalAccessException unused2) {
                y3.a("ScankitRemoteDecoder", "IllegalAccessException");
                objNewInstance = null;
            } catch (InstantiationException unused3) {
                y3.a("ScankitRemoteDecoder", "InstantiationException");
                objNewInstance = null;
            }
        } catch (NoSuchMethodException | InvocationTargetException unused4) {
        }
        Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.hms.scankit.DecoderCreator");
        context.getClassLoader().loadClass("com.huawei.hms.scankit.aiscan.common.BarcodeFormat");
        objNewInstance = clsLoadClass.newInstance();
        if (objNewInstance instanceof IBinder) {
            try {
                d = IRemoteDecoderCreator.Stub.asInterface((IBinder) objNewInstance).newRemoteFrameDecoderDelegate();
            } catch (Exception unused5) {
                y3.a("ScankitRemoteDecoder", "remoteception");
            }
        }
    }
}

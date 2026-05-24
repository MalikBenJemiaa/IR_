package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.feature.dynamic.DynamicModule;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.ml.scan.HmsScanFrame;
import com.huawei.hms.ml.scan.HmsScanFrameOptions;
import com.huawei.hms.ml.scan.HmsScanResult;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.network.embedded.r4;
import com.huawei.hms.scankit.p.c7;
import com.huawei.hms.scankit.p.l4;
import com.huawei.hms.scankit.p.y3;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class ScanUtil {
    public static final int CAMERA_INIT_ERROR = -1000;
    static final String CONTEXT_METHOD = "initializeModule";
    static final String CONTEXT_PATH = "com.huawei.hms.feature.DynamicModuleInitializer";
    static final String CREATOR_PATH = "com.huawei.hms.scankit.Creator";
    public static final int ERROR_ABNORMAL_RESTART = 3;
    public static final int ERROR_INVALID_PARAM = 4;
    public static final int ERROR_NO_CAMERA_PERMISSION = 1;
    public static final int ERROR_NO_READ_PERMISSION = 2;
    private static final int LITE_VERSION = 10320300;
    private static final int MAX_BITMAP_SIZE = 52428800;
    static final String MODULE_SCANKIT = "huawei_module_scankit";
    static final String MODULE_SCANKIT_LOCAL = "huawei_module_scankit_local";
    private static final int NEW_VERSION = 21002300;
    public static final String RESULT = "SCAN_RESULT";
    public static final String RESULT_CODE = "SCAN_RESULT_CODE";
    public static final int SCAN_NO_DETECTED = 4096;
    public static final int SUCCESS = 0;
    private static final int WR_VERSION = 201000300;

    public static Bitmap buildBitmap(String str, int i, int i2, int i3, HmsBuildBitmapOption hmsBuildBitmapOption) throws WriterException {
        return new l4().a(str, i, i2, i3, hmsBuildBitmapOption);
    }

    private static HmsScanResult checkHmsScan(HmsScan[] hmsScanArr, HmsScanFrameOptions hmsScanFrameOptions) {
        return hmsScanArr.length == 0 ? new HmsScanResult(4096, null) : (hmsScanArr[0].getOriginalValue() != "" || hmsScanArr[0].getZoomValue() <= 1.0d) ? hmsScanArr[0].getOriginalValue() != "" ? new HmsScanResult(0, hmsScanArr) : new HmsScanResult(4096, hmsScanArr) : new HmsScanResult(4098, hmsScanArr);
    }

    private static boolean checkVersion(int i, int i2) {
        if (i == LITE_VERSION && (i2 < NEW_VERSION || i2 == WR_VERSION)) {
            return true;
        }
        if (i != LITE_VERSION) {
            return i < NEW_VERSION || i2 == WR_VERSION || i2 < NEW_VERSION;
        }
        return false;
    }

    public static Bitmap compressBitmap(Context context, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        dealBitmapFactoryOption(context, options);
        return BitmapFactory.decodeFile(str, options);
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0092: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:32:0x0091 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005e A[Catch: Exception -> 0x007b, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x007b, blocks: (B:14:0x005e, B:21:0x006b, B:26:0x0077), top: B:42:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c A[Catch: Exception -> 0x0066, NullPointerException -> 0x0070, all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:5:0x0022, B:7:0x0028, B:9:0x003c, B:11:0x0047, B:19:0x0066, B:24:0x0070), top: B:40:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap compressBitmapForAndroid29(android.content.Context r11, java.lang.String r12) {
        /*
            java.lang.String r0 = "_id"
            java.lang.String r1 = "Exception"
            java.lang.String r2 = "exception"
            r3 = 1
            r4 = 0
            android.content.ContentResolver r5 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L65 java.lang.NullPointerException -> L6f
            android.net.Uri r6 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L65 java.lang.NullPointerException -> L6f
            java.lang.String[] r7 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L65 java.lang.NullPointerException -> L6f
            r8 = 0
            r7[r8] = r0     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L65 java.lang.NullPointerException -> L6f
            r9 = r8
            java.lang.String r8 = "_data=?"
            r10 = r9
            java.lang.String[] r9 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L65 java.lang.NullPointerException -> L6f
            r9[r10] = r12     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L65 java.lang.NullPointerException -> L6f
            r10 = 0
            android.database.Cursor r5 = r5.query(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L65 java.lang.NullPointerException -> L6f
            if (r5 == 0) goto L3c
            boolean r6 = r5.moveToFirst()     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            if (r6 == 0) goto L3c
            int r12 = r5.getColumnIndex(r0)     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            int r12 = r5.getInt(r12)     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            android.net.Uri r0 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            android.net.Uri r12 = android.net.Uri.withAppendedPath(r0, r12)     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
        L3a:
            r4 = r12
            goto L5c
        L3c:
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            r0.<init>(r12)     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            boolean r0 = r0.exists()     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            if (r0 == 0) goto L5c
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            r0.<init>()     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            java.lang.String r6 = "_data"
            r0.put(r6, r12)     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            android.content.ContentResolver r12 = r11.getContentResolver()     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            android.net.Uri r6 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            android.net.Uri r12 = r12.insert(r6, r0)     // Catch: java.lang.Exception -> L66 java.lang.NullPointerException -> L70 java.lang.Throwable -> L90
            goto L3a
        L5c:
            if (r5 == 0) goto L7e
            r5.close()     // Catch: java.lang.Exception -> L7b
            goto L7e
        L62:
            r0 = move-exception
            r11 = r0
            goto L93
        L65:
            r5 = r4
        L66:
            com.huawei.hms.scankit.p.y3.b(r2, r1)     // Catch: java.lang.Throwable -> L90
            if (r5 == 0) goto L7e
            r5.close()     // Catch: java.lang.Exception -> L7b
            goto L7e
        L6f:
            r5 = r4
        L70:
            java.lang.String r12 = "NullPointerException"
            com.huawei.hms.scankit.p.y3.b(r2, r12)     // Catch: java.lang.Throwable -> L90
            if (r5 == 0) goto L7e
            r5.close()     // Catch: java.lang.Exception -> L7b
            goto L7e
        L7b:
            com.huawei.hms.scankit.p.y3.b(r2, r1)
        L7e:
            android.graphics.BitmapFactory$Options r12 = new android.graphics.BitmapFactory$Options
            r12.<init>()
            r12.inJustDecodeBounds = r3
            getBitmapFromUri(r11, r4, r12)
            dealBitmapFactoryOption(r11, r12)
            android.graphics.Bitmap r11 = getBitmapFromUri(r11, r4, r12)
            return r11
        L90:
            r0 = move-exception
            r11 = r0
            r4 = r5
        L93:
            if (r4 == 0) goto L9c
            r4.close()     // Catch: java.lang.Exception -> L99
            goto L9c
        L99:
            com.huawei.hms.scankit.p.y3.b(r2, r1)
        L9c:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.hmsscankit.ScanUtil.compressBitmapForAndroid29(android.content.Context, java.lang.String):android.graphics.Bitmap");
    }

    private static void dealBitmapFactoryOption(Context context, BitmapFactory.Options options) {
        ActivityManager.MemoryInfo memoryInfo;
        int i = options.outWidth;
        int i2 = options.outHeight;
        if (i == 0 || i2 == 0) {
            return;
        }
        if (i > i2) {
            i = i2;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(r4.b);
            memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
        } catch (NullPointerException unused) {
            y3.b(Constants.EXCEPTION, "NullPointerException");
        } catch (Exception unused2) {
            y3.b(Constants.EXCEPTION, "Exception");
        }
        boolean z = ((double) memoryInfo.totalMem) / Math.pow(1024.0d, 3.0d) < 5.5d;
        int i3 = z ? 1200 : 3000;
        options.inSampleSize = i > i3 ? Math.round(i / i3) : 1;
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options.inPurgeable = true;
        options.inInputShareable = true;
    }

    public static HmsScanResult decode(Context context, HmsScanFrame hmsScanFrame, HmsScanFrameOptions hmsScanFrameOptions) {
        if (hmsScanFrame == null || (hmsScanFrame.getYuvImage() == null && hmsScanFrame.getBitmap() == null)) {
            return new HmsScanResult(4, new HmsScan[0]);
        }
        y3.d("Scankit", "frame height " + hmsScanFrame.getHeight() + " width " + hmsScanFrame.getWidth());
        if (hmsScanFrame.getHeight() * hmsScanFrame.getHeight() > 52428800 || hmsScanFrame.getHeight() * hmsScanFrame.getHeight() == 0) {
            y3.e("ScanUtil", "input image is invalid:" + hmsScanFrame.getWidth() + " " + hmsScanFrame.getHeight());
            return new HmsScanResult(4, new HmsScan[0]);
        }
        try {
            if (g.d == Integer.MIN_VALUE) {
                g.d = g.a(context);
            }
            if (g.e == Integer.MIN_VALUE) {
                g.e = DynamicModule.getRemoteVersion(context.getApplicationContext(), MODULE_SCANKIT);
            }
        } catch (Exception unused) {
            y3.b("Scankit", "get remote version failed");
        }
        if (hmsScanFrameOptions != null && hmsScanFrameOptions.isMultiMode()) {
            HmsScan[] hmsScanArrA = b.a(context, hmsScanFrame, new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(hmsScanFrameOptions.getType(), new int[0]).setPhotoMode(hmsScanFrameOptions.isPhotoMode()).setParseResult(hmsScanFrameOptions.isParseResult()).create());
            return hmsScanArrA.length == 0 ? new HmsScanResult(4096, hmsScanArrA) : (hmsScanArrA.length == 1 && hmsScanArrA[0].getZoomValue() > 1.0d && TextUtils.isEmpty(hmsScanArrA[0].getOriginalValue())) ? new HmsScanResult(4098, hmsScanArrA) : (hmsScanArrA.length < 1 || TextUtils.isEmpty(hmsScanArrA[0].getOriginalValue())) ? new HmsScanResult(4096, hmsScanArrA) : new HmsScanResult(0, hmsScanArrA);
        }
        HmsScanAnalyzerOptions hmsScanAnalyzerOptionsCreate = hmsScanFrameOptions == null ? new HmsScanAnalyzerOptions.Creator().create() : new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(hmsScanFrameOptions.getType(), new int[0]).setPhotoMode(hmsScanFrameOptions.isPhotoMode()).setParseResult(hmsScanFrameOptions.isParseResult()).create();
        if (hmsScanFrame.getBitmap() != null) {
            return checkHmsScan(f.a(context, hmsScanFrame.getBitmap(), hmsScanAnalyzerOptionsCreate), hmsScanFrameOptions);
        }
        if (hmsScanFrame.getYuvImage() == null) {
            return new HmsScanResult(4, new HmsScan[0]);
        }
        Log.i("scankit", "local version " + g.d + " remote version" + g.e);
        return checkVersion(g.d, g.e) ? f.a(context, hmsScanFrame, hmsScanAnalyzerOptionsCreate) : f.a(context, hmsScanFrame.getYuvImage().getYuvData(), hmsScanFrame.getYuvImage().getWidth(), hmsScanFrame.getYuvImage().getHeight(), hmsScanAnalyzerOptionsCreate);
    }

    public static HmsScan[] decodeWithBitmap(Context context, Bitmap bitmap, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        if (bitmap != null && bitmap.getWidth() * bitmap.getHeight() <= 52428800) {
            return f.a(context, bitmap, hmsScanAnalyzerOptions);
        }
        if (bitmap != null) {
            y3.e("ScanUtil", "input image is too large:" + bitmap.getWidth());
        }
        return new HmsScan[0];
    }

    public static HmsScan[] detectForHmsDector(Context context, MLFrame mLFrame, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        return b.a(context, mLFrame, hmsScanAnalyzerOptions);
    }

    private static Bitmap getBitmapFromUri(Context context, Uri uri, BitmapFactory.Options options) {
        if (uri == null) {
            y3.a("ScanBitmap", "uri == null");
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
            parcelFileDescriptorOpenFileDescriptor.close();
            return bitmapDecodeFileDescriptor;
        } catch (FileNotFoundException unused) {
            y3.b(Constants.EXCEPTION, "FileNotFoundException");
            return null;
        } catch (IOException unused2) {
            y3.b(Constants.EXCEPTION, "IOException");
            return null;
        } catch (Exception unused3) {
            y3.b(Constants.EXCEPTION, "Exception");
            return null;
        }
    }

    public static boolean isScanAvailable(Context context) {
        return true;
    }

    public static int startScan(Activity activity, int i, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        int i2;
        y3.d("ScanUtil", "startScan before");
        try {
            i2 = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 16384).applicationInfo.targetSdkVersion;
        } catch (PackageManager.NameNotFoundException unused) {
            y3.b(Constants.EXCEPTION, "NameNotFoundException");
            i2 = 28;
        } catch (RuntimeException unused2) {
            y3.b(Constants.EXCEPTION, "RuntimeException");
            i2 = 28;
        }
        boolean zSelfPermissionGranted = selfPermissionGranted(activity, i2, "android.permission.CAMERA");
        if (!c7.c) {
            y3.d("ScanUtil", "startScan failed");
            return 3;
        }
        if (!zSelfPermissionGranted && (hmsScanAnalyzerOptions == null || !hmsScanAnalyzerOptions.showGuide)) {
            return 1;
        }
        Intent intent = new Intent(activity, (Class<?>) ScanKitActivity.class);
        if (hmsScanAnalyzerOptions != null) {
            intent.putExtra(HmsScanBase.SCAN_FORMAT_FLAG, hmsScanAnalyzerOptions.mode);
            intent.putExtra(HmsScanBase.SCAN_VIEW_FLAG, hmsScanAnalyzerOptions.viewType);
            intent.putExtra(HmsScanBase.SCAN_ERROR_CHECK_FLAG, hmsScanAnalyzerOptions.errorCheck);
            intent.putExtra(HmsScanBase.SCAN_GUIDE_FLAG, hmsScanAnalyzerOptions.showGuide);
        }
        y3.d("ScanUtil", "startScan success");
        c7.c = false;
        activity.startActivityForResult(intent, i);
        return 0;
    }

    public static boolean selfPermissionGranted(Context context, int i, String str) {
        if (i >= 23) {
            if (c7.a(str) != null && context.checkSelfPermission(str) != 0) {
                return false;
            }
        } else if (c7.a(context, str) != 0) {
            return false;
        }
        return true;
    }
}

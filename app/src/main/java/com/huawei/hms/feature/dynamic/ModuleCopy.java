package com.huawei.hms.feature.dynamic;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.common.util.Logger;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class ModuleCopy {
    public static final String a = "ModuleCopy";
    public static final int b = 2048;
    public static final int c = 0;
    public static final int d = 1;
    public static final String e = "module_uri_path";
    public static final String f = "loader_uri_path";
    public static final String g = "dynamic_modules";
    public static final String h = ".apk";

    public static class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ModuleCopy.c(this.a);
            } catch (SecurityException unused) {
                Logger.w(ModuleCopy.a, "Delete file failed: SecurityException.");
            }
        }
    }

    public static class b implements Runnable {
        public final /* synthetic */ String[] a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;

        public b(String[] strArr, int i, String str) {
            this.a = strArr;
            this.b = i;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (String str : this.a) {
                if (Integer.parseInt(str) < this.b) {
                    Logger.i(ModuleCopy.a, "Delete low version:" + this.b + " in modulePath.");
                    ModuleCopy.c(this.c + File.separator + str);
                }
            }
        }
    }

    public static int a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            Logger.i(a, "No version dirs in module path, need mkdir.");
            return 0;
        }
        int iMax = 0;
        for (String str : strArr) {
            iMax = Math.max(Integer.parseInt(str), iMax);
        }
        return iMax;
    }

    public static String a(Context context, Bundle bundle, int i, Uri uri) {
        String str;
        String string;
        String strValueOf;
        StringBuilder sb;
        String[] list;
        int iA;
        if (i == 0) {
            str = com.huawei.hms.feature.dynamic.b.j;
            string = bundle.getString(com.huawei.hms.feature.dynamic.b.j);
            strValueOf = String.valueOf(bundle.getInt(com.huawei.hms.feature.dynamic.b.k));
            sb = new StringBuilder();
        } else {
            str = com.huawei.hms.feature.dynamic.b.p;
            string = bundle.getString(com.huawei.hms.feature.dynamic.b.p);
            strValueOf = String.valueOf(bundle.getInt(com.huawei.hms.feature.dynamic.b.q));
            sb = new StringBuilder();
        }
        String string2 = sb.append(bundle.getString(str)).append(".apk").toString();
        try {
            String str2 = getProtectedPath(context) + File.separator + "dynamic_modules" + File.separator + string;
            String str3 = str2 + File.separator + strValueOf;
            String str4 = str3 + File.separator + string2;
            if (new File(str2).exists() && (iA = a((list = new File(str2).list()))) >= Integer.parseInt(strValueOf)) {
                clearLowVersionModule(iA, str2, list, a);
                return str2 + File.separator + iA + File.separator + string2;
            }
            return a(context, str3, uri, str4);
        } catch (IOException e2) {
            Logger.w(a, "request modulePath error: " + e2.getMessage());
            return null;
        }
    }

    public static String a(Context context, String str, Uri uri, String str2) throws Throwable {
        if (!makeDirectory(str)) {
            Logger.e(a, "makeDirectory return false");
            return null;
        }
        a(context, uri, str2);
        if (com.huawei.hms.feature.dynamic.f.d.b(context, str2)) {
            return str2;
        }
        Logger.w(a, "The coped module apk is invalid.");
        b(str2);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static void a(Context context, Uri uri, String str) throws Throwable {
        IOException e2;
        FileNotFoundException e3;
        StringBuilder sbAppend;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                context = context.getContentResolver().openInputStream(uri);
                try {
                    if (context == 0) {
                        Logger.w(a, "Get input stream failed: null.");
                        closeQuietly(context);
                        closeQuietly(null);
                        return;
                    }
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(str));
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int i = context.read(bArr);
                            if (i == -1) {
                                closeQuietly(context);
                                closeQuietly(bufferedOutputStream2);
                                return;
                            }
                            bufferedOutputStream2.write(bArr, 0, i);
                        }
                    } catch (FileNotFoundException e4) {
                        bufferedOutputStream = bufferedOutputStream2;
                        e3 = e4;
                        sbAppend = new StringBuilder().append("FileNotFoundException:").append(e3.getMessage());
                        context = context;
                        Logger.e(a, sbAppend.toString());
                        closeQuietly(context);
                        closeQuietly(bufferedOutputStream);
                    } catch (IOException e5) {
                        bufferedOutputStream = bufferedOutputStream2;
                        e2 = e5;
                        sbAppend = new StringBuilder().append("IOException ").append(e2.getMessage());
                        context = context;
                        Logger.e(a, sbAppend.toString());
                        closeQuietly(context);
                        closeQuietly(bufferedOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        closeQuietly(context);
                        closeQuietly(bufferedOutputStream);
                        throw th;
                    }
                } catch (FileNotFoundException e6) {
                    e3 = e6;
                } catch (IOException e7) {
                    e2 = e7;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    closeQuietly(context);
                    closeQuietly(bufferedOutputStream);
                    throw th;
                }
            } catch (FileNotFoundException e8) {
                e3 = e8;
                context = 0;
            } catch (IOException e9) {
                e2 = e9;
                context = 0;
            } catch (Throwable th3) {
                th = th3;
                context = 0;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static void a(Context context, Bundle bundle, int i) {
        String string = bundle.getString(i == 0 ? e : f);
        Logger.i(a, "path:" + string);
        String strA = a(context, bundle, i, Uri.parse(string));
        if (TextUtils.isEmpty(strA)) {
            Logger.w(a, "checkModulePath failed: null.");
        } else if (i == 0) {
            bundle.putString(com.huawei.hms.feature.dynamic.b.n, strA);
        } else {
            bundle.putString(com.huawei.hms.feature.dynamic.b.r, strA);
        }
    }

    public static boolean a(Bundle bundle) {
        return TextUtils.equals(bundle.getString(com.huawei.hms.feature.dynamic.b.n), bundle.getString(com.huawei.hms.feature.dynamic.b.r));
    }

    public static void b(String str) {
        c.a(1, "DeleteFile").execute(new a(str));
    }

    public static boolean c(String str) {
        boolean z;
        File file = new File(str);
        if (!file.isDirectory() || file.list() == null) {
            z = true;
        } else {
            z = true;
            for (String str2 : file.list()) {
                z = z && c(new StringBuilder().append(str).append(File.separator).append(str2).toString());
            }
        }
        return z && file.delete();
    }

    public static void clearLowVersionModule(int i, String str, String[] strArr, String str2) {
        c.a(1, str2).execute(new b(strArr, i, str));
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                Logger.e(a, "An exception occurred while closing the 'Closeable' object.");
            }
        }
    }

    public static void copyModule(Context context, Bundle bundle) {
        if (context == null || bundle == null) {
            Logger.e(a, "The context or module info bundle is null.");
            return;
        }
        boolean zA = a(bundle);
        a(context, bundle, 0);
        if (zA) {
            bundle.putString(com.huawei.hms.feature.dynamic.b.r, bundle.getString(com.huawei.hms.feature.dynamic.b.n));
        } else {
            a(context, bundle, 1);
        }
    }

    public static String getProtectedPath(Context context) throws IOException {
        return context.createDeviceProtectedStorageContext().getDataDir().getCanonicalPath();
    }

    public static boolean isLocalModuleFile(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.w(a, "context or filePath is null.");
            return false;
        }
        try {
            return new File(str).getCanonicalPath().startsWith(getProtectedPath(context) + File.separator + "dynamic_modules");
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean makeDirectory(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return true;
            }
            return file.mkdirs();
        } catch (Exception e2) {
            Logger.e(a, "makeDirectory Exception: " + e2.getMessage());
            return false;
        }
    }

    public static String trimLastSection(String str) {
        int iLastIndexOf = str.lastIndexOf(File.separator);
        return iLastIndexOf <= 0 ? str : str.substring(0, iLastIndexOf);
    }
}

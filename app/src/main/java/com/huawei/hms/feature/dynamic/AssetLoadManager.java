package com.huawei.hms.feature.dynamic;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.common.util.ExtractNativeUtils;
import com.huawei.hms.common.util.Logger;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class AssetLoadManager {
    public static final String a = "AssetLoadManager";
    public static final String b = "dynamic_modules";
    public static final String c = ".apk";
    public static final String d = "com.huawei.hms.feature.dynamic.descriptors.";
    public static final String e = ".AssetModuleDescriptor";

    public static int a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.e(a, "Invalid context or moduleName.");
            return 0;
        }
        try {
            return context.getClassLoader().loadClass(d + str + e).getDeclaredField("MODULE_VERSION").getInt(null);
        } catch (ClassNotFoundException unused) {
            Logger.w(a, "Cannot get the class of module descriptor for " + str);
            return 0;
        } catch (Exception e2) {
            Logger.w(a, "Get local asset module info failed.", e2);
            return 0;
        }
    }

    public static Bundle a(Context context, File file, String str) {
        String[] list = file.list();
        if (list == null || list.length == 0) {
            Logger.w(a, "No version in module path.");
            return new Bundle();
        }
        int iMax = 0;
        for (String str2 : list) {
            iMax = Math.max(Integer.parseInt(str2), iMax);
        }
        if (iMax == 0) {
            Logger.w(a, "Cannot get module version path.");
            return new Bundle();
        }
        try {
            String canonicalPath = file.getCanonicalPath();
            ModuleCopy.clearLowVersionModule(iMax, canonicalPath, list, a);
            if (a(context, str) > iMax) {
                Logger.i(a, "There is a higher loader version in assets.");
                return new Bundle();
            }
            String str3 = canonicalPath + File.separator + iMax + File.separator + str + ".apk";
            if (!new File(str3).exists()) {
                Logger.w(a, "Cannot find module apk in asset decompressed path.");
                return new Bundle();
            }
            Bundle bundle = new Bundle();
            bundle.putString(b.j, str);
            bundle.putString(b.n, str3);
            bundle.putInt(b.m, iMax);
            Logger.i(a, "Get module info from decompressed asset path success: ModuleName:" + str + ", ModuleVersion:" + iMax + ", ModulePath:" + str3);
            return bundle;
        } catch (IOException e2) {
            Logger.w(a, "request modulePath error: " + e2.getMessage());
            return new Bundle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [int] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static String a(Context context, String str, int i, String str2) throws Throwable {
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        ?? r11;
        String str3;
        ?? r2 = 0;
        r2 = 0;
        try {
            try {
                str2 = context.getAssets().open("dynamic_modules" + File.separator + str + File.separator + ((String) str2));
            } catch (Exception e2) {
                e = e2;
                str2 = 0;
            } catch (Throwable th) {
                th = th;
                str2 = 0;
            }
            try {
                bufferedInputStream = new BufferedInputStream(str2);
            } catch (Exception e3) {
                e = e3;
                fileOutputStream = null;
                bufferedInputStream = null;
                Logger.w(a, "Cannot find module:" + str + " in assets.", e);
                ModuleCopy.closeQuietly(bufferedInputStream);
                ModuleCopy.closeQuietly(fileOutputStream);
                r11 = str2;
                ModuleCopy.closeQuietly(r11);
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
                ModuleCopy.closeQuietly(bufferedInputStream);
                ModuleCopy.closeQuietly(r2);
                ModuleCopy.closeQuietly(str2);
                throw th;
            }
            try {
                str3 = ModuleCopy.getProtectedPath(context) + File.separator + "dynamic_modules" + File.separator + str + File.separator + ((int) i);
            } catch (Exception e4) {
                e = e4;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                ModuleCopy.closeQuietly(bufferedInputStream);
                ModuleCopy.closeQuietly(r2);
                ModuleCopy.closeQuietly(str2);
                throw th;
            }
            if (!new File(str3).exists() && !new File(str3).mkdirs()) {
                Logger.w(a, "mkdirs local loaderPath failed.");
                ModuleCopy.closeQuietly(bufferedInputStream);
                ModuleCopy.closeQuietly(null);
                r11 = str2;
                ModuleCopy.closeQuietly(r11);
                return null;
            }
            String str4 = str3 + File.separator + str + ".apk";
            fileOutputStream = new FileOutputStream(str4);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i2 = bufferedInputStream.read(bArr, 0, 4096);
                    if (i2 == -1) {
                        Logger.i(a, "Decompress module:" + str + " from assets success.");
                        ModuleCopy.closeQuietly(bufferedInputStream);
                        ModuleCopy.closeQuietly(fileOutputStream);
                        ModuleCopy.closeQuietly(str2);
                        return str4;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                }
            } catch (Exception e5) {
                e = e5;
                Logger.w(a, "Cannot find module:" + str + " in assets.", e);
                ModuleCopy.closeQuietly(bufferedInputStream);
                ModuleCopy.closeQuietly(fileOutputStream);
                r11 = str2;
                ModuleCopy.closeQuietly(r11);
                return null;
            }
        } catch (Throwable th4) {
            th = th4;
            r2 = i;
        }
    }

    public static Bundle b(Context context, String str) throws Throwable {
        try {
            String[] list = context.getAssets().list("dynamic_modules" + File.separator + str);
            if (list != null && list.length != 0) {
                String str2 = list[0];
                int iA = a(context, str);
                String strA = a(context, str, iA, str2);
                if (!TextUtils.isEmpty(strA) && new File(strA).exists()) {
                    if (ExtractNativeUtils.a(context, strA) && ExtractNativeUtils.a(new File(strA), ModuleCopy.trimLastSection(strA)) != 0) {
                        Logger.w(a, "Extract native to current dir failed.");
                        return new Bundle();
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString(b.j, str);
                    bundle.putString(b.n, strA);
                    bundle.putInt(b.m, iA);
                    Logger.i(a, "Get dynamic module info from asset success: ModuleName:" + str + ", ModuleVersion:" + iA + ", ModulePath:" + strA);
                    return bundle;
                }
                Logger.w(a, "Decompress module from assets failed.");
                return new Bundle();
            }
            Logger.w(a, "No module apk in asset path.");
            return new Bundle();
        } catch (Exception e2) {
            Logger.i(a, "getModuleFromAsset failed.", e2);
            return new Bundle();
        }
    }

    public static Bundle getAssetModuleInfo(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.w(a, "The context or moduleName is null.");
            return new Bundle();
        }
        try {
            File file = new File(ModuleCopy.getProtectedPath(context) + File.separator + "dynamic_modules" + File.separator + str);
            if (file.exists()) {
                Bundle bundleA = a(context, file, str);
                if (bundleA.getInt(b.m) > 0) {
                    Logger.i(a, "Successfully get module info from decompressed asset path.");
                    return bundleA;
                }
            }
            Bundle bundleB = b(context, str);
            if (bundleB.getInt(b.m) > 0) {
                Logger.i(a, "Successfully get module info from asset.");
                return bundleB;
            }
        } catch (Exception e2) {
            Logger.i(a, "getDataModuleInfo failed.", e2);
        }
        return new Bundle();
    }
}

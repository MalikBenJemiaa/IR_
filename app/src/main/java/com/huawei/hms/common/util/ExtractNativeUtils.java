package com.huawei.hms.common.util;

import android.content.Context;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes3.dex */
public class ExtractNativeUtils {
    public static final String a = "ExtractNativeUtils";
    public static final int b = 0;
    public static final int c = -1;
    public static final int d = 50;
    public static final int e = 52428800;
    public static final Pattern f = Pattern.compile("lib/([^/]+)/(.*\\.so)$");

    public static class b {
        public String a;
        public ZipEntry b;
        public String c;

        public b(ZipEntry zipEntry, String str, String str2) {
            this.b = zipEntry;
            this.a = str;
            this.c = str2;
        }
    }

    public static int a(File file, String str) throws Throwable {
        Logger.i(a, "begin extractNativeLibrary");
        int i = 0;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(file);
                try {
                    try {
                        Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                        HashMap map = new HashMap();
                        int iA = a(enumerationEntries, (HashMap<String, HashSet<b>>) map, 0);
                        if (iA == -1) {
                            Logger.e(a, "Unsafe zip name!");
                            try {
                                zipFile2.close();
                                return -1;
                            } catch (IOException e2) {
                                Logger.e(a, "IOException:", e2);
                                return -1;
                            }
                        }
                        if (iA > 50) {
                            Logger.e(a, "the total number is larger than the max");
                            try {
                                zipFile2.close();
                                return -1;
                            } catch (IOException e3) {
                                Logger.e(a, "IOException:", e3);
                                return -1;
                            }
                        }
                        Iterator it2 = map.keySet().iterator();
                        int iA2 = 0;
                        while (it2.hasNext()) {
                            try {
                                Set<b> set = (Set) map.get((String) it2.next());
                                if (set == null) {
                                    Logger.e(a, "Get nativeZipEntries failed.");
                                    try {
                                        zipFile2.close();
                                        return -1;
                                    } catch (IOException e4) {
                                        Logger.e(a, "IOException:", e4);
                                        return -1;
                                    }
                                }
                                for (b bVar : set) {
                                    String str2 = str + File.separator + bVar.c;
                                    ModuleCopy.makeDirectory(str2);
                                    new File(str2).setExecutable(true, false);
                                    iA2 = a(zipFile2, bVar, str2);
                                    if (iA2 != 0) {
                                        try {
                                            zipFile2.close();
                                            return iA2;
                                        } catch (IOException e5) {
                                            Logger.e(a, "IOException:", e5);
                                            return iA2;
                                        }
                                    }
                                    new File(str2, bVar.a).setReadable(true, false);
                                }
                            } catch (IOException e6) {
                                e = e6;
                                i = iA2;
                                zipFile = zipFile2;
                                Logger.e(a, "catch IOException ", e);
                                if (zipFile == null) {
                                    return i;
                                }
                                try {
                                    zipFile.close();
                                    return i;
                                } catch (IOException e7) {
                                    e = e7;
                                    iA2 = i;
                                }
                            }
                            Logger.e(a, "IOException:", e);
                            return iA2;
                        }
                        try {
                            zipFile2.close();
                            return iA2;
                        } catch (IOException e8) {
                            e = e8;
                        }
                    } catch (Throwable th) {
                        th = th;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException e9) {
                                Logger.e(a, "IOException:", e9);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e10) {
                    e = e10;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e11) {
            e = e11;
        }
    }

    public static int a(Enumeration enumeration, HashMap<String, HashSet<b>> map, int i) {
        while (enumeration.hasMoreElements()) {
            Object objNextElement = enumeration.nextElement();
            if (objNextElement != null && (objNextElement instanceof ZipEntry)) {
                ZipEntry zipEntry = (ZipEntry) objNextElement;
                String name = zipEntry.getName();
                if (name.contains("../")) {
                    Logger.e(a, "Unsafe zip name!");
                    return -1;
                }
                Matcher matcher = f.matcher(name);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    HashSet<b> hashSet = map.get(strGroup);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        map.put(strGroup, hashSet);
                    }
                    hashSet.add(new b(zipEntry, strGroup2, strGroup));
                    i++;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:69|3|84|4|5|(3:86|6|(6:8|(1:89)(1:11)|75|40|68|53)(2:88|13))|77|14|75|40|68|53) */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        com.huawei.hms.common.util.Logger.e(com.huawei.hms.common.util.ExtractNativeUtils.a, "so file too big , " + r10.c + " , " + r10.a);
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        com.huawei.hms.common.util.Logger.e(com.huawei.hms.common.util.ExtractNativeUtils.a, "IOException", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a2, code lost:
    
        r9 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a3, code lost:
    
        com.huawei.hms.common.util.Logger.e(com.huawei.hms.common.util.ExtractNativeUtils.a, "IOException", (java.lang.Throwable) r9);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(java.util.zip.ZipFile r9, com.huawei.hms.common.util.ExtractNativeUtils.b r10, java.lang.String r11) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "IOException"
            java.lang.String r1 = "ExtractNativeUtils"
            r2 = 4096(0x1000, float:5.74E-42)
            r3 = -1
            r4 = 0
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L79 java.io.FileNotFoundException -> L8f
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L79 java.io.FileNotFoundException -> L8f
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L79 java.io.FileNotFoundException -> L8f
            java.lang.String r7 = com.huawei.hms.common.util.ExtractNativeUtils.b.b(r10)     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L79 java.io.FileNotFoundException -> L8f
            r6.<init>(r11, r7)     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L79 java.io.FileNotFoundException -> L8f
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L79 java.io.FileNotFoundException -> L8f
            java.util.zip.ZipEntry r11 = com.huawei.hms.common.util.ExtractNativeUtils.b.c(r10)     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6f java.io.FileNotFoundException -> L73
            java.io.InputStream r9 = r9.getInputStream(r11)     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6f java.io.FileNotFoundException -> L73
            r11 = 0
            r4 = r11
        L22:
            int r6 = r9.read(r2)     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            if (r6 <= 0) goto L5a
            int r4 = r4 + r6
            r7 = 52428800(0x3200000, float:4.7019774E-37)
            if (r4 <= r7) goto L56
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            r11.<init>()     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            java.lang.String r2 = "so file too big , "
            java.lang.StringBuilder r11 = r11.append(r2)     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            java.lang.String r2 = com.huawei.hms.common.util.ExtractNativeUtils.b.a(r10)     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            java.lang.StringBuilder r11 = r11.append(r2)     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            java.lang.String r2 = " , "
            java.lang.StringBuilder r11 = r11.append(r2)     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            java.lang.String r10 = com.huawei.hms.common.util.ExtractNativeUtils.b.b(r10)     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            java.lang.StringBuilder r10 = r11.append(r10)     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            com.huawei.hms.common.util.Logger.e(r1, r10)     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            goto L5b
        L56:
            r5.write(r2, r11, r6)     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66 java.io.FileNotFoundException -> L69
            goto L22
        L5a:
            r3 = r11
        L5b:
            r5.close()     // Catch: java.io.IOException -> L5f
            goto L8b
        L5f:
            r10 = move-exception
            com.huawei.hms.common.util.Logger.e(r1, r0, r10)
            goto L8b
        L64:
            r10 = move-exception
            goto L6d
        L66:
            r10 = move-exception
            r4 = r9
            goto L70
        L69:
            r4 = r9
            goto L73
        L6b:
            r10 = move-exception
            r9 = r4
        L6d:
            r4 = r5
            goto La8
        L6f:
            r10 = move-exception
        L70:
            r9 = r4
            r4 = r5
            goto L7c
        L73:
            r9 = r4
            r4 = r5
            goto L90
        L76:
            r9 = move-exception
            r10 = r4
            goto Lab
        L79:
            r9 = move-exception
            r10 = r9
            r9 = r4
        L7c:
            com.huawei.hms.common.util.Logger.e(r1, r0, r10)     // Catch: java.lang.Throwable -> La7
            if (r4 == 0) goto L89
            r4.close()     // Catch: java.io.IOException -> L85
            goto L89
        L85:
            r10 = move-exception
            com.huawei.hms.common.util.Logger.e(r1, r0, r10)
        L89:
            if (r9 == 0) goto La6
        L8b:
            r9.close()     // Catch: java.io.IOException -> La2
            goto La6
        L8f:
            r9 = r4
        L90:
            java.lang.String r10 = "FileNotFoundException"
            com.huawei.hms.common.util.Logger.e(r1, r10)     // Catch: java.lang.Throwable -> La7
            if (r4 == 0) goto L9f
            r4.close()     // Catch: java.io.IOException -> L9b
            goto L9f
        L9b:
            r10 = move-exception
            com.huawei.hms.common.util.Logger.e(r1, r0, r10)
        L9f:
            if (r9 == 0) goto La6
            goto L8b
        La2:
            r9 = move-exception
            com.huawei.hms.common.util.Logger.e(r1, r0, r9)
        La6:
            return r3
        La7:
            r10 = move-exception
        La8:
            r8 = r10
            r10 = r9
            r9 = r8
        Lab:
            if (r4 == 0) goto Lb5
            r4.close()     // Catch: java.io.IOException -> Lb1
            goto Lb5
        Lb1:
            r11 = move-exception
            com.huawei.hms.common.util.Logger.e(r1, r0, r11)
        Lb5:
            if (r10 == 0) goto Lbf
            r10.close()     // Catch: java.io.IOException -> Lbb
            goto Lbf
        Lbb:
            r10 = move-exception
            com.huawei.hms.common.util.Logger.e(r1, r0, r10)
        Lbf:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.common.util.ExtractNativeUtils.a(java.util.zip.ZipFile, com.huawei.hms.common.util.ExtractNativeUtils$b, java.lang.String):int");
    }

    public static boolean a(Context context, String str) {
        try {
            if ((context.getPackageManager().getPackageArchiveInfo(str, 128).applicationInfo.flags & 268435456) == 268435456) {
                Logger.i(a, "The extract-native-flag has set, need to extract.");
                return true;
            }
            Logger.i(a, "The extract-native-flag has not set, No need to extract.");
            return false;
        } catch (Exception unused) {
            Logger.w(a, "Get package name failed: name not found.");
            return true;
        }
    }
}

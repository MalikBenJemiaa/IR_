package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class x4 {
    public static final String b = "FileRecordManager";
    public static final String e = "line.separator";
    public ExecutorService a;
    public static final x4 c = new x4();
    public static final String d = "data.txt";
    public static final String f = ContextHolder.getAppContext().getExternalCacheDir() + File.separator + d;

    public class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0051 A[Catch: IOException -> 0x005d, PHI: r2
  0x0051: PHI (r2v4 java.io.RandomAccessFile) = (r2v3 java.io.RandomAccessFile), (r2v5 java.io.RandomAccessFile) binds: [B:10:0x004f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x005d, blocks: (B:5:0x0044, B:11:0x0051), top: B:28:0x0005 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r6 = this;
                java.lang.String r0 = "the randomAccessFile isn't colsed successfully!"
                java.lang.String r1 = "FileRecordManager"
                r2 = 0
                java.lang.String r3 = com.huawei.hms.network.embedded.x4.a()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                java.lang.String r4 = "rwd"
                java.io.RandomAccessFile r2 = com.huawei.hms.framework.common.CreateFileUtil.newRandomAccessFile(r3, r4)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                long r3 = r2.length()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                r2.seek(r3)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                com.huawei.hms.network.embedded.x4 r3 = com.huawei.hms.network.embedded.x4.this     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                java.lang.String r3 = r3.getDate()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                java.lang.String r4 = "line.separator"
                java.lang.String r4 = java.lang.System.getProperty(r4)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                r5.<init>()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                java.lang.StringBuilder r3 = r5.append(r3)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                java.lang.String r5 = r6.a     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                java.lang.StringBuilder r3 = r3.append(r5)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                java.lang.String r4 = "UTF-8"
                byte[] r3 = r3.getBytes(r4)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                r2.write(r3)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L55
                if (r2 == 0) goto L60
                r2.close()     // Catch: java.io.IOException -> L5d
                return
            L48:
                r3 = move-exception
                goto L61
            L4a:
                java.lang.String r3 = "the file write fail!"
                com.huawei.hms.framework.common.Logger.w(r1, r3)     // Catch: java.lang.Throwable -> L48
                if (r2 == 0) goto L60
            L51:
                r2.close()     // Catch: java.io.IOException -> L5d
                goto L60
            L55:
                java.lang.String r3 = "the file is not found"
                com.huawei.hms.framework.common.Logger.w(r1, r3)     // Catch: java.lang.Throwable -> L48
                if (r2 == 0) goto L60
                goto L51
            L5d:
                com.huawei.hms.framework.common.Logger.w(r1, r0)
            L60:
                return
            L61:
                if (r2 == 0) goto L6a
                r2.close()     // Catch: java.io.IOException -> L67
                goto L6a
            L67:
                com.huawei.hms.framework.common.Logger.w(r1, r0)
            L6a:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.x4.a.run():void");
        }
    }

    public x4() {
        this.a = null;
        this.a = Executors.newSingleThreadExecutor();
    }

    public static x4 getInstance() {
        return c;
    }

    public String getDate() {
        String str = new SimpleDateFormat("yyyy-MM-dd&&HH:mm:ss:SSSS", Locale.ENGLISH).format(new Date());
        Logger.v(b, "the time is : %s", str);
        return str;
    }

    public void saveToLocalFile(String str) {
        Logger.v(b, "come into the savaToLocalFile! %s", f);
        this.a.execute(new a(str));
    }
}

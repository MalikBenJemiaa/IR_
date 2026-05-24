package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.CreateFileUtil;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.embedded.k3;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.embedded.t3;
import com.huawei.hms.network.embedded.u;
import com.huawei.hms.network.embedded.z2;
import com.huawei.hms.network.httpclient.Request;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class p3 implements x3 {
    public static final int ENTRY_METADATA = 0;
    public static final String b = "Cache";
    public static final String c = "\n";
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 60007300;
    public u a;

    public final class b implements q3 {
        public static final String f = "CacheBodyImpl";
        public boolean a;
        public u.c b;
        public OutputStream c;
        public OutputStream d;

        public class a extends C0065b {
            public final /* synthetic */ p3 c;
            public final /* synthetic */ u.c d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OutputStream outputStream, p3 p3Var, u.c cVar) {
                super(outputStream);
                this.c = p3Var;
                this.d = cVar;
            }

            @Override // com.huawei.hms.network.embedded.p3.b.C0065b, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                synchronized (p3.this) {
                    if (b.this.a) {
                        return;
                    }
                    b.this.a = true;
                    super.close();
                    this.d.c();
                }
            }
        }

        /* JADX INFO: renamed from: com.huawei.hms.network.embedded.p3$b$b, reason: collision with other inner class name */
        public class C0065b extends OutputStream {
            public final OutputStream a;

            public C0065b(OutputStream outputStream) {
                if (outputStream == null) {
                    throw new IllegalArgumentException("outputStream == null");
                }
                this.a = outputStream;
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.a.close();
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                this.a.flush();
            }

            @Override // java.io.OutputStream
            public void write(int i) throws IOException {
                this.a.write(i);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr) throws IOException {
                this.a.write(bArr);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                this.a.write(bArr, i, i2);
            }
        }

        public b(u.c cVar) {
            this.b = cVar;
            try {
                this.c = new FileOutputStream(cVar.a(1));
                this.d = new a(this.c, p3.this, cVar);
            } catch (IOException unused) {
                Logger.w(f, "An exception occurred during the commit.");
                try {
                    cVar.a();
                } catch (IOException unused2) {
                    Logger.w(f, "An exception occurred during the commit, Terminating the cached file failed !");
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.q3
        public void abort() {
            synchronized (p3.this) {
                if (this.a) {
                    return;
                }
                this.a = true;
                IoUtils.closeSecure(this.c);
                try {
                    this.b.a();
                } catch (IOException unused) {
                    Logger.w(f, "Terminating the cached file failed !");
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.q3
        public void close() throws IOException {
            OutputStream outputStream = this.d;
            if (outputStream != null) {
                outputStream.close();
            }
        }

        @Override // com.huawei.hms.network.embedded.q3
        public void write(byte[] bArr) throws IOException {
            OutputStream outputStream = this.d;
            if (outputStream != null) {
                outputStream.write(bArr);
            }
        }
    }

    public static final class c {
        public final String a;
        public final int b;
        public final String c;
        public final Headers d;
        public final long e;
        public final long f;
        public final String g;

        public c(t3.c cVar) {
            this.a = u3.key(cVar.c().getUrl());
            this.b = cVar.d().getCode();
            this.c = cVar.d().getMessage();
            this.d = Headers.of(cVar.d().getHeaders());
            this.e = cVar.f();
            this.f = cVar.a();
            this.g = cVar.d().getUrl();
        }

        public c(File file) throws Throwable {
            Throwable th;
            InputStreamReader inputStreamReader;
            BufferedReader bufferedReader;
            if (file == null) {
                throw new IOException("Cached file is empty");
            }
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream2, Charset.forName("UTF-8"));
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                    } catch (Throwable th2) {
                        bufferedReader = null;
                        fileInputStream = fileInputStream2;
                        th = th2;
                    }
                    try {
                        this.a = bufferedReader.readLine();
                        this.b = w3.stringToInteger(bufferedReader.readLine(), -1);
                        this.c = bufferedReader.readLine();
                        this.e = w3.stringToLong(bufferedReader.readLine(), -1L);
                        this.f = w3.stringToLong(bufferedReader.readLine(), -1L);
                        this.g = bufferedReader.readLine();
                        Headers.Builder builder = new Headers.Builder();
                        int iStringToInteger = w3.stringToInteger(bufferedReader.readLine(), -1);
                        for (int i = 0; i < iStringToInteger; i++) {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                builder.addLenient(line);
                            }
                        }
                        this.d = builder.build();
                        IoUtils.closeSecure((Reader) bufferedReader);
                        IoUtils.closeSecure((Reader) inputStreamReader);
                        IoUtils.closeSecure((InputStream) fileInputStream2);
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = fileInputStream2;
                        IoUtils.closeSecure((Reader) bufferedReader);
                        IoUtils.closeSecure((Reader) inputStreamReader);
                        IoUtils.closeSecure((InputStream) fileInputStream);
                        throw th;
                    }
                } catch (Throwable th4) {
                    bufferedReader = null;
                    fileInputStream = fileInputStream2;
                    th = th4;
                    inputStreamReader = null;
                }
            } catch (Throwable th5) {
                th = th5;
                inputStreamReader = null;
                bufferedReader = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(u.c cVar) throws Throwable {
            BufferedWriter bufferedWriter;
            int i;
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(cVar.a(0)), Charset.forName("UTF-8")));
            } catch (Throwable th) {
                th = th;
                bufferedWriter = null;
            }
            try {
                bufferedWriter.write(this.a + '\n');
                bufferedWriter.write(this.b + "\n");
                bufferedWriter.write(this.c + '\n');
                bufferedWriter.write(this.e + "\n");
                bufferedWriter.write(this.f + "\n");
                bufferedWriter.write(this.g + "\n");
                int size = this.d.size();
                bufferedWriter.write(size + "\n");
                for (i = 0; i < size; i++) {
                    bufferedWriter.write(this.d.name(i) + ":" + this.d.value(i) + '\n');
                }
                bufferedWriter.flush();
                IoUtils.closeSecure((Writer) bufferedWriter);
            } catch (Throwable th2) {
                th = th2;
                IoUtils.closeSecure((Writer) bufferedWriter);
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(Request request) {
            return this.a.equals(u3.key(request.getUrl()));
        }

        public t3.c response(Request request, u uVar, u.e eVar) throws IOException {
            String str = this.d.get("Content-Type");
            long jStringToLong = w3.stringToLong(this.d.get("Content-Length"), -1L);
            return new t3.c(this.e, this.f, request, new z2.b().url(this.g).code(this.b).message(this.c).headers(this.d.toMultimap()).body(new m3.g(new k3.b().contentLength(jStringToLong).contentType(str).inputStream(new v3(uVar, this.a, new FileInputStream(eVar.a(1)))).build())).build());
        }
    }

    public p3(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File fileNewFile = CreateFileUtil.newFile(ContextHolder.getAppContext().getCacheDir().getPath() + File.separator + str);
        try {
            this.a = u.a(fileNewFile.getCanonicalFile(), 60007300, 2, j);
        } catch (IOException unused) {
            CreateFileUtil.deleteSecure(fileNewFile);
            Logger.w(b, "DiskLruCache failed to create.");
            this.a = null;
        }
    }

    private void a(u.c cVar) {
        if (cVar != null) {
            try {
                cVar.a();
            } catch (IOException unused) {
                Logger.w(b, "Terminating the cached file failed !");
            }
        }
    }

    @Override // com.huawei.hms.network.embedded.x3
    public t3.c get(Request request) throws Throwable {
        String strKey = u3.key(request.getUrl());
        if (TextUtils.isEmpty(strKey)) {
            return null;
        }
        try {
            u.e eVarC = this.a.c(strKey);
            if (eVarC == null) {
                return null;
            }
            c cVar = new c(eVarC.a(0));
            t3.c cVarResponse = cVar.response(request, this.a, eVarC);
            if (cVar.a(request)) {
                return cVarResponse;
            }
            IoUtils.closeSecure(cVarResponse.d().getBody());
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    public boolean isInvalid() {
        return this.a == null;
    }

    @Override // com.huawei.hms.network.embedded.x3
    public q3 put(t3.c cVar) throws Throwable {
        u.c cVarB;
        String strKey = u3.key(cVar.c().getUrl());
        if (TextUtils.isEmpty(strKey)) {
            return null;
        }
        c cVar2 = new c(cVar);
        try {
            cVarB = this.a.b(strKey);
            if (cVarB == null) {
                return null;
            }
            try {
                cVar2.a(cVarB);
                return new b(cVarB);
            } catch (IOException unused) {
                a(cVarB);
                return null;
            }
        } catch (IOException unused2) {
            cVarB = null;
        }
    }

    @Override // com.huawei.hms.network.embedded.x3
    public void remove(h3 h3Var) {
        if (h3Var == null) {
            return;
        }
        String strKey = u3.key(h3Var.getUrl());
        if (TextUtils.isEmpty(strKey)) {
            return;
        }
        try {
            this.a.d(strKey);
        } catch (IOException unused) {
            Logger.e(b, "remove cached files of the request failed.");
        }
    }

    @Override // com.huawei.hms.network.embedded.x3
    public void update(t3.c cVar) throws Throwable {
        u.c cVarA;
        c cVar2 = new c(cVar);
        try {
            u.e eVarC = this.a.c(u3.key(cVar.c().getUrl()));
            if (eVarC == null) {
                return;
            }
            try {
                cVarA = eVarC.a();
                if (cVarA != null) {
                    try {
                        cVar2.a(cVarA);
                        cVarA.c();
                    } catch (IOException unused) {
                        a(cVarA);
                    }
                }
            } catch (IOException unused2) {
                cVarA = null;
            }
        } catch (IOException unused3) {
        }
    }
}

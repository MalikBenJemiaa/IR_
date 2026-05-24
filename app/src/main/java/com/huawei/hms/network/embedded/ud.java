package com.huawei.hms.network.embedded;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ud {
    public static final Logger a = Logger.getLogger(ud.class.getName());

    public class a implements ee {
        public final /* synthetic */ ge a;
        public final /* synthetic */ OutputStream b;

        public a(ge geVar, OutputStream outputStream) {
            this.a = geVar;
            this.b = outputStream;
        }

        @Override // com.huawei.hms.network.embedded.ee
        public void b(hd hdVar, long j) throws IOException {
            ie.a(hdVar.b, 0L, j);
            while (j > 0) {
                this.a.e();
                be beVar = hdVar.a;
                int iMin = (int) Math.min(j, beVar.c - beVar.b);
                this.b.write(beVar.a, beVar.b, iMin);
                beVar.b += iMin;
                long j2 = iMin;
                j -= j2;
                hdVar.b -= j2;
                if (beVar.b == beVar.c) {
                    hdVar.a = beVar.b();
                    ce.a(beVar);
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.b.close();
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Flushable
        public void flush() throws IOException {
            this.b.flush();
        }

        @Override // com.huawei.hms.network.embedded.ee
        public ge timeout() {
            return this.a;
        }

        public String toString() {
            return "sink(" + this.b + ")";
        }
    }

    public class b implements fe {
        public final /* synthetic */ ge a;
        public final /* synthetic */ InputStream b;

        public b(ge geVar, InputStream inputStream) {
            this.a = geVar;
            this.b = inputStream;
        }

        @Override // com.huawei.hms.network.embedded.fe
        public long c(hd hdVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.a.e();
                be beVarE = hdVar.e(1);
                int i = this.b.read(beVarE.a, beVarE.c, (int) Math.min(j, 8192 - beVarE.c));
                if (i != -1) {
                    beVarE.c += i;
                    long j2 = i;
                    hdVar.b += j2;
                    return j2;
                }
                if (beVarE.b != beVarE.c) {
                    return -1L;
                }
                hdVar.a = beVarE.b();
                ce.a(beVarE);
                return -1L;
            } catch (AssertionError e) {
                if (ud.a(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override // com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            this.b.close();
        }

        @Override // com.huawei.hms.network.embedded.fe
        public ge timeout() {
            return this.a;
        }

        public String toString() {
            return "source(" + this.b + ")";
        }
    }

    public class c implements ee {
        @Override // com.huawei.hms.network.embedded.ee
        public void b(hd hdVar, long j) throws IOException {
            hdVar.skip(j);
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Flushable
        public void flush() throws IOException {
        }

        @Override // com.huawei.hms.network.embedded.ee
        public ge timeout() {
            return ge.d;
        }
    }

    public class d extends fd {
        public final /* synthetic */ Socket l;

        public d(Socket socket) {
            this.l = socket;
        }

        @Override // com.huawei.hms.network.embedded.fd
        public IOException b(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // com.huawei.hms.network.embedded.fd
        public void i() {
            Level level;
            StringBuilder sb;
            Logger logger;
            Throwable th;
            try {
                this.l.close();
            } catch (AssertionError e) {
                if (!ud.a(e)) {
                    throw e;
                }
                Logger logger2 = ud.a;
                level = Level.WARNING;
                sb = new StringBuilder("Failed to close timed out socket ");
                th = e;
                logger = logger2;
                logger.log(level, sb.append(this.l).toString(), th);
            } catch (Exception e2) {
                Logger logger3 = ud.a;
                level = Level.WARNING;
                sb = new StringBuilder("Failed to close timed out socket ");
                th = e2;
                logger = logger3;
                logger.log(level, sb.append(this.l).toString(), th);
            }
        }
    }

    public static ee a() {
        return new c();
    }

    public static ee a(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static ee a(OutputStream outputStream) {
        return a(outputStream, new ge());
    }

    public static ee a(OutputStream outputStream, ge geVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (geVar != null) {
            return new a(geVar, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static ee a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        fd fdVarC = c(socket);
        return fdVarC.a(a(socket.getOutputStream(), fdVarC));
    }

    public static ee a(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return a(Files.newOutputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static fe a(InputStream inputStream) {
        return a(inputStream, new ge());
    }

    public static fe a(InputStream inputStream, ge geVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (geVar != null) {
            return new b(geVar, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static id a(ee eeVar) {
        return new zd(eeVar);
    }

    public static jd a(fe feVar) {
        return new ae(feVar);
    }

    public static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static ee b(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static fe b(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        fd fdVarC = c(socket);
        return fdVarC.a(a(socket.getInputStream(), fdVarC));
    }

    public static fe b(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return a(Files.newInputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static fd c(Socket socket) {
        return new d(socket);
    }

    public static fe c(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }
}

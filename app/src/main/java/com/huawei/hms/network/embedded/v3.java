package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.embedded.a4;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class v3 extends InputStream {
    public static final String h = "DecryptInputStream";
    public static final int i = 28;
    public static final int j = 8220;
    public InputStream a;
    public u b;
    public String c;
    public int d;
    public int e;
    public byte[] f = new byte[8192];
    public byte[] g = new byte[j];

    public v3(u uVar, String str, InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalArgumentException("delegrate == null");
        }
        this.a = inputStream;
        this.b = uVar;
        this.c = str;
    }

    private IOException a(IOException iOException) {
        if (iOException == null) {
            return new IOException("DecryptInputStream Exception");
        }
        IOException iOException2 = new IOException(iOException.getMessage());
        iOException2.initCause(iOException);
        return iOException2;
    }

    private void a(int i2, byte[] bArr) throws IOException {
        if (i2 != 8220) {
            bArr = Arrays.copyOfRange(bArr, 0, i2);
        }
        try {
            this.f = a4.decryptBody(bArr);
        } catch (a4.a e) {
            Logger.w(h, "Decrypt body failed, the requested cache files are deleted");
            this.b.d(this.c);
            close();
            throw a(e);
        } catch (a4.b e2) {
            Logger.w(h, "WorkKey is invalid, all requested cache files are deleted");
            this.b.s();
            close();
            throw a(e2);
        }
    }

    private void s() throws IOException {
        int i2 = this.a.read(this.g);
        if (i2 == -1) {
            this.d = 0;
        } else {
            a(i2, this.g);
            this.d = this.f.length;
        }
        this.e = 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public boolean isDecryptable() {
        try {
            s();
            return true;
        } catch (IOException unused) {
            Logger.w(h, "Decrypt failed");
            return false;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int length = this.d - this.e;
        if (length <= 0) {
            s();
            if (bArr.length > 8192) {
                byte[] bArr2 = this.f;
                System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
                return this.f.length;
            }
            length = this.d - this.e;
            if (length <= 0) {
                return -1;
            }
        }
        if (length >= bArr.length) {
            length = bArr.length;
        }
        System.arraycopy(this.f, this.e, bArr, 0, length);
        this.e += length;
        return length;
    }
}

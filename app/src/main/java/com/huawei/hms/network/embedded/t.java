package com.huawei.hms.network.embedded;

import com.google.common.base.Ascii;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UTFDataFormatException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import okio.Utf8;

/* JADX INFO: loaded from: classes4.dex */
public class t implements Closeable {
    public final InputStream a;
    public byte[] b;

    public t(InputStream inputStream) {
        this.a = inputStream;
    }

    @Deprecated
    public t(String str) throws IOException {
        this(new FileInputStream(str));
    }

    private int a(ByteOrder byteOrder) throws IOException {
        int iJ = j(4);
        if (iJ >= 4) {
            return ByteBuffer.wrap(this.b).order(byteOrder).getInt();
        }
        throw new EOFException("Cannot read int value (shortage): " + iJ);
    }

    private int j(int i) throws IOException {
        byte[] bArr = this.b;
        if (bArr == null || bArr.length < i) {
            this.b = new byte[i];
        }
        int i2 = 0;
        while (i2 < i) {
            int i3 = this.a.read(this.b, i2, i - i2);
            if (i3 < 0) {
                break;
            }
            i2 += i3;
        }
        return i2;
    }

    public float a(byte[] bArr) {
        return ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getFloat();
    }

    public int b(byte[] bArr) throws IOException {
        int i = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getInt();
        if (i >= 0) {
            return i;
        }
        throw new IOException("Cannot treat as unsigned int (overflow): " + i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public byte[] d(int i) throws IOException {
        int iJ = j(i);
        if (iJ < i) {
            throw new EOFException(String.format("Cannot read byte array (shortage): expected = %d, actual = %d", Integer.valueOf(i), Integer.valueOf(iJ)));
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.b, 0, bArr, 0, i);
        return bArr;
    }

    public double[] e(int i) throws IOException {
        int i2 = i * 8;
        int iJ = j(i2);
        if (iJ < i2) {
            throw new EOFException(String.format("Cannot read double array (shortage): expected = %d, actual = %d", Integer.valueOf(i2), Integer.valueOf(iJ)));
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(this.b).order(ByteOrder.BIG_ENDIAN);
        double[] dArr = new double[i];
        for (int i3 = 0; i3 < i; i3++) {
            dArr[i3] = byteBufferOrder.getDouble();
        }
        return dArr;
    }

    public float[] f(int i) throws IOException {
        int i2 = i * 4;
        int iJ = j(i2);
        if (iJ < i2) {
            throw new EOFException(String.format("Cannot read float array (shortage): expected = %d, actual = %d", Integer.valueOf(i2), Integer.valueOf(iJ)));
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(this.b).order(ByteOrder.LITTLE_ENDIAN);
        float[] fArr = new float[i];
        for (int i3 = 0; i3 < i; i3++) {
            fArr[i3] = byteBufferOrder.getFloat();
        }
        return fArr;
    }

    public int[] g(int i) throws IOException {
        int i2 = i * 4;
        int iJ = j(i2);
        if (iJ < i2) {
            throw new EOFException(String.format("Cannot read int array (shortage): expected = %d, actual = %d", Integer.valueOf(i2), Integer.valueOf(iJ)));
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(this.b).order(ByteOrder.LITTLE_ENDIAN);
        int[] iArr = new int[i];
        for (int i3 = 0; i3 < i; i3++) {
            iArr[i3] = byteBufferOrder.getInt();
        }
        return iArr;
    }

    public String h(int i) throws IOException {
        int iJ = j(i);
        if (iJ >= i) {
            return new String(this.b, 0, i, Charset.forName("UTF-8"));
        }
        throw new IOException(String.format("Cannot read string(%d) (shortage): %d", Integer.valueOf(i), Integer.valueOf(iJ)));
    }

    public String i(int i) throws IOException {
        int i2;
        int iJ = j(i);
        if (iJ < i) {
            throw new EOFException(String.format("Cannot read UTF string bytes: expected = %d, actual = %d", Integer.valueOf(i), Integer.valueOf(iJ)));
        }
        char[] cArr = new char[i];
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = this.b[i3] & 255;
            if (i5 > 127) {
                break;
            }
            i3++;
            cArr[i4] = (char) i5;
            i4++;
        }
        while (i3 < i) {
            byte[] bArr = this.b;
            byte b = bArr[i3];
            int i6 = b & 255;
            switch (i6 >> 4) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    i3++;
                    cArr[i4] = (char) i6;
                    i4++;
                    continue;
                case 8:
                case 9:
                case 10:
                case 11:
                default:
                    throw new UTFDataFormatException("malformed input around byte " + i3);
                case 12:
                case 13:
                    i2 = i3 + 2;
                    if (i2 > i) {
                        throw new UTFDataFormatException("malformed input: partial character at end");
                    }
                    byte b2 = bArr[i3 + 1];
                    if ((b2 & 192) != 128) {
                        throw new UTFDataFormatException("malformed input around byte " + i2);
                    }
                    cArr[i4] = (char) ((b2 & Utf8.REPLACEMENT_BYTE) | ((b & Ascii.US) << 6));
                    i4++;
                    break;
                    break;
                case 14:
                    i2 = i3 + 3;
                    if (i2 > i) {
                        throw new UTFDataFormatException("malformed input: partial character at end");
                    }
                    byte b3 = bArr[i3 + 1];
                    int i7 = i3 + 2;
                    byte b4 = bArr[i7];
                    if ((b3 & 192) != 128 || (b4 & 192) != 128) {
                        throw new UTFDataFormatException("malformed input around byte " + i7);
                    }
                    cArr[i4] = (char) ((b4 & Utf8.REPLACEMENT_BYTE) | ((b & Ascii.SI) << 12) | ((b3 & Utf8.REPLACEMENT_BYTE) << 6));
                    i4++;
                    break;
                    break;
            }
            i3 = i2;
        }
        return new String(cArr, 0, i4);
    }

    public int readInt() throws IOException {
        return a(ByteOrder.LITTLE_ENDIAN);
    }

    public long readLong() throws IOException {
        int iJ = j(8);
        if (iJ >= 8) {
            return ByteBuffer.wrap(this.b).order(ByteOrder.LITTLE_ENDIAN).getLong();
        }
        throw new IOException("Cannot read long value (shortage): " + iJ);
    }

    public int s() throws IOException {
        return this.a.read();
    }

    public void skip(long j) throws IOException {
        long jSkip = this.a.skip(j);
        if (jSkip < j) {
            throw new IOException("Cannot skip bytes: " + jSkip);
        }
    }

    public float t() throws IOException {
        int iJ = j(4);
        if (iJ >= 4) {
            return ByteBuffer.wrap(this.b).order(ByteOrder.LITTLE_ENDIAN).getFloat();
        }
        throw new IOException("Cannot read float value (shortage): " + iJ);
    }

    public int u() throws IOException {
        return a(ByteOrder.BIG_ENDIAN);
    }

    public String v() throws IOException {
        long j = readLong();
        if (j <= 2147483647L) {
            return h((int) j);
        }
        throw new IOException("Too long string: " + j);
    }

    public String w() throws IOException {
        return i((short) ((s() << 8) | s()));
    }

    public int x() throws IOException {
        int i = readInt();
        if (i >= 0) {
            return i;
        }
        throw new IOException("Cannot read unsigned int (overflow): " + i);
    }
}

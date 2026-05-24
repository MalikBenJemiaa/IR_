package com.huawei.hms.network.embedded;

import com.google.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class kd implements Serializable, Comparable<kd> {
    public static final long e = 1;
    public final byte[] a;
    public transient int b;
    public transient String c;
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final kd f = e(new byte[0]);

    public kd(byte[] bArr) {
        this.a = bArr;
    }

    public static int a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            throw new IllegalArgumentException("Unexpected hex digit: " + c);
        }
        return c - '7';
    }

    public static int a(String str, int i) {
        int length = str.length();
        int iCharCount = 0;
        int i2 = 0;
        while (iCharCount < length) {
            if (i2 == i) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i2++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }

    public static kd a(InputStream inputStream, int i) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + i);
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        return new kd(bArr);
    }

    @Nullable
    public static kd a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("base64 == null");
        }
        byte[] bArrA = gd.a(str);
        if (bArrA != null) {
            return new kd(bArrA);
        }
        return null;
    }

    private kd a(String str, kd kdVar) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(kdVar.n(), str));
            return e(mac.doFinal(this.a));
        } catch (InvalidKeyException e2) {
            throw new IllegalArgumentException(e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new AssertionError(e3);
        }
    }

    public static kd a(String str, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        if (charset != null) {
            return new kd(str.getBytes(charset));
        }
        throw new IllegalArgumentException("charset == null");
    }

    public static kd a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("data == null");
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return new kd(bArr);
    }

    public static kd a(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("data == null");
        }
        ie.a(bArr.length, i, i2);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new kd(bArr2);
    }

    private void a(ObjectInputStream objectInputStream) throws IOException {
        kd kdVarA = a(objectInputStream, objectInputStream.readInt());
        try {
            Field declaredField = kd.class.getDeclaredField("a");
            declaredField.setAccessible(true);
            declaredField.set(this, kdVarA.a);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.a.length);
        objectOutputStream.write(this.a);
    }

    public static kd b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: " + str);
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((a(str.charAt(i2)) << 4) + a(str.charAt(i2 + 1)));
        }
        return e(bArr);
    }

    private kd c(String str) {
        try {
            return e(MessageDigest.getInstance(str).digest(this.a));
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public static kd d(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        kd kdVar = new kd(str.getBytes(ie.a));
        kdVar.c = str;
        return kdVar;
    }

    public static kd e(byte... bArr) {
        if (bArr != null) {
            return new kd((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(kd kdVar) {
        int iK = k();
        int iK2 = kdVar.k();
        int iMin = Math.min(iK, iK2);
        for (int i = 0; i < iMin; i++) {
            int iD = d(i) & 255;
            int iD2 = kdVar.d(i) & 255;
            if (iD != iD2) {
                return iD < iD2 ? -1 : 1;
            }
        }
        if (iK == iK2) {
            return 0;
        }
        return iK < iK2 ? -1 : 1;
    }

    public final int a(kd kdVar, int i) {
        return a(kdVar.f(), i);
    }

    public int a(byte[] bArr, int i) {
        int length = this.a.length - bArr.length;
        for (int iMax = Math.max(i, 0); iMax <= length; iMax++) {
            if (ie.a(this.a, iMax, bArr, 0, bArr.length)) {
                return iMax;
            }
        }
        return -1;
    }

    public kd a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.a;
        if (i2 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.a.length + ")");
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i == 0 && i2 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i, bArr2, 0, i3);
        return new kd(bArr2);
    }

    public String a(Charset charset) {
        if (charset != null) {
            return new String(this.a, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    public void a(hd hdVar) {
        byte[] bArr = this.a;
        hdVar.write(bArr, 0, bArr.length);
    }

    public void a(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        outputStream.write(this.a);
    }

    public boolean a(int i, kd kdVar, int i2, int i3) {
        return kdVar.a(i2, this.a, i, i3);
    }

    public boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.a;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && ie.a(bArr2, i, bArr, i2, i3);
    }

    public final boolean a(byte[] bArr) {
        return a(k() - bArr.length, bArr, 0, bArr.length);
    }

    public final int b(kd kdVar, int i) {
        return b(kdVar.f(), i);
    }

    public final int b(byte[] bArr) {
        return a(bArr, 0);
    }

    public int b(byte[] bArr, int i) {
        for (int iMin = Math.min(i, this.a.length - bArr.length); iMin >= 0; iMin--) {
            if (ie.a(this.a, iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public ByteBuffer b() {
        return ByteBuffer.wrap(this.a).asReadOnlyBuffer();
    }

    public final boolean b(kd kdVar) {
        return a(k() - kdVar.k(), kdVar, 0, kdVar.k());
    }

    public final int c(byte[] bArr) {
        return b(bArr, k());
    }

    public kd c(kd kdVar) {
        return a("HmacSHA1", kdVar);
    }

    public String c() {
        return gd.a(this.a);
    }

    public byte d(int i) {
        return this.a[i];
    }

    public kd d(kd kdVar) {
        return a("HmacSHA256", kdVar);
    }

    public String d() {
        return gd.b(this.a);
    }

    public final boolean d(byte[] bArr) {
        return a(0, bArr, 0, bArr.length);
    }

    public kd e(int i) {
        return a(i, this.a.length);
    }

    public kd e(kd kdVar) {
        return a("HmacSHA512", kdVar);
    }

    public String e() {
        byte[] bArr = this.a;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = d;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & Ascii.SI];
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kd) {
            kd kdVar = (kd) obj;
            int iK = kdVar.k();
            byte[] bArr = this.a;
            if (iK == bArr.length && kdVar.a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public final int f(kd kdVar) {
        return a(kdVar.f(), 0);
    }

    public byte[] f() {
        return this.a;
    }

    public final int g(kd kdVar) {
        return b(kdVar.f(), k());
    }

    public kd g() {
        return c("MD5");
    }

    public kd h() {
        return c("SHA-1");
    }

    public final boolean h(kd kdVar) {
        return a(0, kdVar, 0, kdVar.k());
    }

    public int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.a);
        this.b = iHashCode;
        return iHashCode;
    }

    public kd i() {
        return c("SHA-256");
    }

    public kd j() {
        return c("SHA-512");
    }

    public int k() {
        return this.a.length;
    }

    public kd l() {
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new kd(bArr2);
            }
            i++;
        }
    }

    public kd m() {
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 97 && b <= 122) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b - 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 97 && b2 <= 122) {
                        bArr2[i2] = (byte) (b2 - 32);
                    }
                }
                return new kd(bArr2);
            }
            i++;
        }
    }

    public byte[] n() {
        return (byte[]) this.a.clone();
    }

    public String o() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.a, ie.a);
        this.c = str2;
        return str2;
    }

    public String toString() {
        String strReplace;
        StringBuilder sb;
        StringBuilder sbAppend;
        StringBuilder sbAppend2;
        if (this.a.length == 0) {
            return "[size=0]";
        }
        String strO = o();
        int iA = a(strO, 64);
        if (iA != -1) {
            strReplace = strO.substring(0, iA).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (iA < strO.length()) {
                sbAppend = new StringBuilder("[size=").append(this.a.length).append(" text=");
                sbAppend2 = sbAppend.append(strReplace).append("…]");
            } else {
                sb = new StringBuilder("[text=");
                sbAppend2 = sb.append(strReplace).append("]");
            }
        } else if (this.a.length <= 64) {
            sb = new StringBuilder("[hex=");
            strReplace = e();
            sbAppend2 = sb.append(strReplace).append("]");
        } else {
            sbAppend = new StringBuilder("[size=").append(this.a.length).append(" hex=");
            strReplace = a(0, 64).e();
            sbAppend2 = sbAppend.append(strReplace).append("…]");
        }
        return sbAppend2.toString();
    }
}

package com.huawei.hms.network.embedded;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import io.flutter.embedding.android.KeyboardMap;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.text.Typography;
import okio.Utf8;

/* JADX INFO: loaded from: classes4.dex */
public final class hd implements jd, id, Cloneable, ByteChannel {
    public static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public static final int d = 65533;

    @Nullable
    public be a;
    public long b;

    public class a extends OutputStream {
        public a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return hd.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            hd.this.writeByte((int) ((byte) i));
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            hd.this.write(bArr, i, i2);
        }
    }

    public class b extends InputStream {
        public b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(hd.this.b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            hd hdVar = hd.this;
            if (hdVar.b > 0) {
                return hdVar.readByte() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return hd.this.read(bArr, i, i2);
        }

        public String toString() {
            return hd.this + ".inputStream()";
        }
    }

    public static final class c implements Closeable {
        public hd a;
        public boolean b;
        public be c;
        public byte[] e;
        public long d = -1;
        public int f = -1;
        public int g = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.a = null;
            this.c = null;
            this.d = -1L;
            this.e = null;
            this.f = -1;
            this.g = -1;
        }

        public final long d(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: " + i);
            }
            if (i > 8192) {
                throw new IllegalArgumentException("minByteCount > Segment.SIZE: " + i);
            }
            hd hdVar = this.a;
            if (hdVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.b) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long j = hdVar.b;
            be beVarE = hdVar.e(i);
            int i2 = 8192 - beVarE.c;
            beVarE.c = 8192;
            long j2 = i2;
            this.a.b = j + j2;
            this.c = beVarE;
            this.d = j;
            this.e = beVarE.a;
            this.f = 8192 - i2;
            this.g = 8192;
            return j2;
        }

        public final long j(long j) {
            hd hdVar = this.a;
            if (hdVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.b) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long j2 = hdVar.b;
            if (j <= j2) {
                if (j < 0) {
                    throw new IllegalArgumentException("newSize < 0: " + j);
                }
                long j3 = j2 - j;
                while (true) {
                    if (j3 <= 0) {
                        break;
                    }
                    hd hdVar2 = this.a;
                    be beVar = hdVar2.a.g;
                    int i = beVar.c;
                    long j4 = i - beVar.b;
                    if (j4 > j3) {
                        beVar.c = (int) (((long) i) - j3);
                        break;
                    }
                    hdVar2.a = beVar.b();
                    ce.a(beVar);
                    j3 -= j4;
                }
                this.c = null;
                this.d = j;
                this.e = null;
                this.f = -1;
                this.g = -1;
            } else if (j > j2) {
                long j5 = j - j2;
                boolean z = true;
                while (j5 > 0) {
                    be beVarE = this.a.e(1);
                    int iMin = (int) Math.min(j5, 8192 - beVarE.c);
                    beVarE.c += iMin;
                    j5 -= (long) iMin;
                    if (z) {
                        this.c = beVarE;
                        this.d = j2;
                        this.e = beVarE.a;
                        int i2 = beVarE.c;
                        this.f = i2 - iMin;
                        this.g = i2;
                        z = false;
                    }
                }
            }
            this.a.b = j;
            return j2;
        }

        public final int k(long j) {
            if (j >= -1) {
                hd hdVar = this.a;
                long j2 = hdVar.b;
                if (j <= j2) {
                    if (j == -1 || j == j2) {
                        this.c = null;
                        this.d = j;
                        this.e = null;
                        this.f = -1;
                        this.g = -1;
                        return -1;
                    }
                    be beVar = hdVar.a;
                    be beVarA = this.c;
                    long j3 = 0;
                    if (beVarA != null) {
                        long j4 = this.d - ((long) (this.f - beVarA.b));
                        if (j4 > j) {
                            beVarA = beVar;
                            beVar = beVarA;
                            j2 = j4;
                        } else {
                            j3 = j4;
                        }
                    } else {
                        beVarA = beVar;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            long j5 = ((long) (beVarA.c - beVarA.b)) + j3;
                            if (j < j5) {
                                break;
                            }
                            beVarA = beVarA.f;
                            j3 = j5;
                        }
                    } else {
                        while (j2 > j) {
                            beVar = beVar.g;
                            j2 -= (long) (beVar.c - beVar.b);
                        }
                        beVarA = beVar;
                        j3 = j2;
                    }
                    if (this.b && beVarA.d) {
                        be beVarD = beVarA.d();
                        hd hdVar2 = this.a;
                        if (hdVar2.a == beVarA) {
                            hdVar2.a = beVarD;
                        }
                        beVarA = beVarA.a(beVarD);
                        beVarA.g.b();
                    }
                    this.c = beVarA;
                    this.d = j;
                    this.e = beVarA.a;
                    this.f = beVarA.b + ((int) (j - j3));
                    int i = beVarA.c;
                    this.g = i;
                    return i - this.f;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.a.b)));
        }

        public final int s() {
            long j = this.d;
            if (j != this.a.b) {
                return k(j == -1 ? 0L : j + ((long) (this.g - this.f)));
            }
            throw new IllegalStateException();
        }
    }

    private kd a(String str, kd kdVar) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(kdVar.n(), str));
            be beVar = this.a;
            if (beVar != null) {
                mac.update(beVar.a, this.a.b, this.a.c - this.a.b);
                be beVar2 = this.a;
                while (true) {
                    beVar2 = beVar2.f;
                    if (beVar2 == this.a) {
                        break;
                    }
                    mac.update(beVar2.a, beVar2.b, beVar2.c - beVar2.b);
                }
            }
            return kd.e(mac.doFinal());
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private void a(InputStream inputStream, long j, boolean z) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            be beVarE = e(1);
            int i = inputStream.read(beVarE.a, beVarE.c, (int) Math.min(j, 8192 - beVarE.c));
            if (i == -1) {
                if (beVarE.b == beVarE.c) {
                    this.a = beVarE.b();
                    ce.a(beVarE);
                }
                if (!z) {
                    throw new EOFException();
                }
                return;
            }
            beVarE.c += i;
            long j2 = i;
            this.b += j2;
            j -= j2;
        }
    }

    private boolean a(be beVar, int i, kd kdVar, int i2, int i3) {
        int i4 = beVar.c;
        byte[] bArr = beVar.a;
        while (i2 < i3) {
            if (i == i4) {
                beVar = beVar.f;
                byte[] bArr2 = beVar.a;
                bArr = bArr2;
                i = beVar.b;
                i4 = beVar.c;
            }
            if (bArr[i] != kdVar.d(i2)) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    private kd b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            be beVar = this.a;
            if (beVar != null) {
                messageDigest.update(beVar.a, this.a.b, this.a.c - this.a.b);
                be beVar2 = this.a;
                while (true) {
                    beVar2 = beVar2.f;
                    if (beVar2 == this.a) {
                        break;
                    }
                    messageDigest.update(beVar2.a, beVar2.b, beVar2.c - beVar2.b);
                }
            }
            return kd.e(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public final kd A() {
        return b("SHA-512");
    }

    public final long B() {
        return this.b;
    }

    public final kd C() {
        long j = this.b;
        if (j <= 2147483647L) {
            return d((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int a(vd vdVar) {
        int iA = a(vdVar, false);
        if (iA == -1) {
            return -1;
        }
        try {
            skip(vdVar.a[iA].k());
            return iA;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r19 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007b, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(com.huawei.hms.network.embedded.vd r18, boolean r19) {
        /*
            r17 = this;
            r0 = r18
            r1 = r17
            com.huawei.hms.network.embedded.be r2 = r1.a
            r3 = -2
            if (r2 != 0) goto L13
            if (r19 == 0) goto Lc
            return r3
        Lc:
            com.huawei.hms.network.embedded.kd r2 = com.huawei.hms.network.embedded.kd.f
            int r0 = r0.indexOf(r2)
            return r0
        L13:
            byte[] r4 = r2.a
            int r5 = r2.b
            int r6 = r2.c
            int[] r0 = r0.b
            r7 = 0
            r8 = -1
            r11 = r2
            r9 = r7
            r10 = r8
        L20:
            int r12 = r9 + 1
            r13 = r0[r9]
            int r9 = r9 + 2
            r12 = r0[r12]
            if (r12 == r8) goto L2b
            r10 = r12
        L2b:
            if (r11 != 0) goto L2e
            goto L55
        L2e:
            r12 = 0
            if (r13 >= 0) goto L71
            int r13 = r13 * (-1)
            int r14 = r9 + r13
        L35:
            int r13 = r5 + 1
            r5 = r4[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r15 = r9 + 1
            r9 = r0[r9]
            if (r5 == r9) goto L42
            goto L7b
        L42:
            if (r15 != r14) goto L46
            r5 = 1
            goto L47
        L46:
            r5 = r7
        L47:
            if (r13 != r6) goto L61
            com.huawei.hms.network.embedded.be r4 = r11.f
            int r6 = r4.b
            byte[] r9 = r4.a
            int r11 = r4.c
            if (r4 != r2) goto L5b
            if (r5 != 0) goto L58
        L55:
            if (r19 == 0) goto L7b
            return r3
        L58:
            r4 = r9
            r9 = r12
            goto L64
        L5b:
            r16 = r9
            r9 = r4
            r4 = r16
            goto L64
        L61:
            r9 = r11
            r11 = r6
            r6 = r13
        L64:
            if (r5 == 0) goto L6c
            r5 = r0[r15]
            r3 = r6
            r6 = r11
            r11 = r9
            goto L92
        L6c:
            r5 = r6
            r6 = r11
            r11 = r9
            r9 = r15
            goto L35
        L71:
            int r14 = r5 + 1
            r5 = r4[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r15 = r9 + r13
        L79:
            if (r9 != r15) goto L7c
        L7b:
            return r10
        L7c:
            r3 = r0[r9]
            if (r5 != r3) goto L99
            int r9 = r9 + r13
            r5 = r0[r9]
            if (r14 != r6) goto L91
            com.huawei.hms.network.embedded.be r11 = r11.f
            int r3 = r11.b
            byte[] r4 = r11.a
            int r6 = r11.c
            if (r11 != r2) goto L92
            r11 = r12
            goto L92
        L91:
            r3 = r14
        L92:
            if (r5 < 0) goto L95
            return r5
        L95:
            int r9 = -r5
            r5 = r3
            r3 = -2
            goto L20
        L99:
            int r9 = r9 + 1
            r3 = -2
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.hd.a(com.huawei.hms.network.embedded.vd, boolean):int");
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(byte b2) {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(byte b2, long j) {
        return a(b2, j, Long.MAX_VALUE);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(byte b2, long j, long j2) {
        be beVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.b), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.b;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (beVar = this.a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                beVar = beVar.g;
                j4 -= (long) (beVar.c - beVar.b);
            }
        } else {
            while (true) {
                long j6 = ((long) (beVar.c - beVar.b)) + j3;
                if (j6 >= j) {
                    break;
                }
                beVar = beVar.f;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = beVar.a;
            int iMin = (int) Math.min(beVar.c, (((long) beVar.b) + j5) - j4);
            for (int i = (int) ((((long) beVar.b) + j7) - j4); i < iMin; i++) {
                if (bArr[i] == b2) {
                    return ((long) (i - beVar.b)) + j4;
                }
            }
            j4 += (long) (beVar.c - beVar.b);
            beVar = beVar.f;
            j7 = j4;
        }
        return -1L;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(ee eeVar) throws IOException {
        long j = this.b;
        if (j > 0) {
            eeVar.b(this, j);
        }
        return j;
    }

    @Override // com.huawei.hms.network.embedded.id
    public long a(fe feVar) throws IOException {
        if (feVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jC = feVar.c(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jC == -1) {
                return j;
            }
            j += jC;
        }
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(kd kdVar) throws IOException {
        return a(kdVar, 0L);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(kd kdVar, long j) throws IOException {
        hd hdVar = this;
        if (kdVar.k() == 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        be beVar = hdVar.a;
        long j3 = -1;
        if (beVar == null) {
            return -1L;
        }
        long j4 = hdVar.b;
        if (j4 - j < j) {
            while (j4 > j) {
                beVar = beVar.g;
                j4 -= (long) (beVar.c - beVar.b);
            }
        } else {
            while (true) {
                long j5 = ((long) (beVar.c - beVar.b)) + j2;
                if (j5 >= j) {
                    break;
                }
                beVar = beVar.f;
                j2 = j5;
            }
            j4 = j2;
        }
        byte bD = kdVar.d(0);
        long j6 = j4;
        int iK = kdVar.k();
        long j7 = (hdVar.b - ((long) iK)) + 1;
        be beVar2 = beVar;
        long j8 = j;
        while (j6 < j7) {
            byte[] bArr = beVar2.a;
            long j9 = j3;
            int iMin = (int) Math.min(beVar2.c, (((long) beVar2.b) + j7) - j6);
            int i = (int) ((((long) beVar2.b) + j8) - j6);
            while (i < iMin) {
                if (bArr[i] == bD && hdVar.a(beVar2, i + 1, kdVar, 1, iK)) {
                    return ((long) (i - beVar2.b)) + j6;
                }
                i++;
                hdVar = this;
            }
            j6 += (long) (beVar2.c - beVar2.b);
            beVar2 = beVar2.f;
            hdVar = this;
            j8 = j6;
            j3 = j9;
        }
        return j3;
    }

    public final c a(c cVar) {
        if (cVar.a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        cVar.a = this;
        cVar.b = true;
        return cVar;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public hd a() {
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd a(int i) {
        return writeInt(ie.a(i));
    }

    public final hd a(hd hdVar, long j, long j2) {
        if (hdVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        long j3 = j;
        ie.a(this.b, j3, j2);
        if (j2 != 0) {
            hdVar.b += j2;
            be beVar = this.a;
            while (true) {
                long j4 = beVar.c - beVar.b;
                if (j3 < j4) {
                    break;
                }
                j3 -= j4;
                beVar = beVar.f;
            }
            be beVar2 = beVar;
            long j5 = j2;
            while (j5 > 0) {
                be beVarC = beVar2.c();
                beVarC.b = (int) (((long) beVarC.b) + j3);
                beVarC.c = Math.min(beVarC.b + ((int) j5), beVarC.c);
                be beVar3 = hdVar.a;
                if (beVar3 == null) {
                    beVarC.g = beVarC;
                    beVarC.f = beVarC;
                    hdVar.a = beVarC;
                } else {
                    beVar3.g.a(beVarC);
                }
                j5 -= (long) (beVarC.c - beVarC.b);
                beVar2 = beVar2.f;
                j3 = 0;
            }
        }
        return this;
    }

    public final hd a(InputStream inputStream) throws IOException {
        a(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    public final hd a(InputStream inputStream, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        a(inputStream, j, false);
        return this;
    }

    public final hd a(OutputStream outputStream) throws IOException {
        return a(outputStream, 0L, this.b);
    }

    public final hd a(OutputStream outputStream, long j) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        ie.a(this.b, 0L, j);
        be beVar = this.a;
        long j2 = j;
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, beVar.c - beVar.b);
            outputStream.write(beVar.a, beVar.b, iMin);
            beVar.b += iMin;
            long j3 = iMin;
            this.b -= j3;
            j2 -= j3;
            if (beVar.b == beVar.c) {
                be beVarB = beVar.b();
                this.a = beVarB;
                ce.a(beVar);
                beVar = beVarB;
            }
        }
        return this;
    }

    public final hd a(OutputStream outputStream, long j, long j2) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        long j3 = j;
        ie.a(this.b, j3, j2);
        if (j2 != 0) {
            be beVar = this.a;
            while (true) {
                long j4 = beVar.c - beVar.b;
                if (j3 < j4) {
                    break;
                }
                j3 -= j4;
                beVar = beVar.f;
            }
            be beVar2 = beVar;
            long j5 = j2;
            while (j5 > 0) {
                int i = (int) (((long) beVar2.b) + j3);
                int iMin = (int) Math.min(beVar2.c - i, j5);
                outputStream.write(beVar2.a, i, iMin);
                j5 -= (long) iMin;
                beVar2 = beVar2.f;
                j3 = 0;
            }
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd a(String str) {
        return a(str, 0, str.length());
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd a(String str, int i, int i2) {
        char cCharAt;
        int i3;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                be beVarE = e(1);
                byte[] bArr = beVarE.a;
                int i4 = beVarE.c - i;
                int iMin = Math.min(i2, 8192 - i4);
                int i5 = i + 1;
                bArr[i + i4] = (byte) cCharAt2;
                while (true) {
                    i = i5;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i5 = i + 1;
                    bArr[i + i4] = (byte) cCharAt;
                }
                int i6 = beVarE.c;
                int i7 = (i4 + i) - i6;
                beVarE.c = i6 + i7;
                this.b += (long) i7;
            } else {
                if (cCharAt2 < 2048) {
                    i3 = (cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    writeByte((cCharAt2 >> '\f') | 224);
                    i3 = ((cCharAt2 >> 6) & 63) | 128;
                } else {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        writeByte(63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        writeByte((i9 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        writeByte(((i9 >> 12) & 63) | 128);
                        writeByte(((i9 >> 6) & 63) | 128);
                        writeByte((i9 & 63) | 128);
                        i += 2;
                    }
                }
                writeByte(i3);
                writeByte((cCharAt2 & '?') | 128);
                i++;
            }
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd a(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(ie.a)) {
            return a(str, i, i2);
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        return write(bytes, 0, bytes.length);
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd a(String str, Charset charset) {
        return a(str, 0, str.length(), charset);
    }

    @Override // com.huawei.hms.network.embedded.id
    public id a(fe feVar, long j) throws IOException {
        while (j > 0) {
            long jC = feVar.c(this, j);
            if (jC == -1) {
                throw new EOFException();
            }
            j -= jC;
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public kd a(long j) throws EOFException {
        return new kd(f(j));
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String a(long j, Charset charset) throws EOFException {
        ie.a(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        be beVar = this.a;
        int i = beVar.b;
        if (((long) i) + j > beVar.c) {
            return new String(f(j), charset);
        }
        String str = new String(beVar.a, i, (int) j, charset);
        beVar.b = (int) (((long) beVar.b) + j);
        this.b -= j;
        if (beVar.b == beVar.c) {
            this.a = beVar.b();
            ce.a(beVar);
        }
        return str;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String a(Charset charset) {
        try {
            return a(this.b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.huawei.hms.network.embedded.jd
    public void a(hd hdVar, long j) throws EOFException {
        long j2 = this.b;
        if (j2 >= j) {
            hdVar.b(this, j);
        } else {
            hdVar.b(this, j2);
            throw new EOFException();
        }
    }

    @Override // com.huawei.hms.network.embedded.jd
    public boolean a(long j, kd kdVar) {
        return a(j, kdVar, 0, kdVar.k());
    }

    @Override // com.huawei.hms.network.embedded.jd
    public boolean a(long j, kd kdVar, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.b - j < i2 || kdVar.k() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (j(((long) i3) + j) != kdVar.d(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int b() {
        return ie.a(readInt());
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long b(kd kdVar, long j) {
        int i;
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        be beVar = this.a;
        if (beVar == null) {
            return -1L;
        }
        long j3 = this.b;
        if (j3 - j < j) {
            while (j3 > j) {
                beVar = beVar.g;
                j3 -= (long) (beVar.c - beVar.b);
            }
        } else {
            while (true) {
                long j4 = ((long) (beVar.c - beVar.b)) + j2;
                if (j4 >= j) {
                    break;
                }
                beVar = beVar.f;
                j2 = j4;
            }
            j3 = j2;
        }
        if (kdVar.k() == 2) {
            byte bD = kdVar.d(0);
            byte bD2 = kdVar.d(1);
            while (j3 < this.b) {
                byte[] bArr = beVar.a;
                i = (int) ((((long) beVar.b) + j) - j3);
                int i2 = beVar.c;
                while (i < i2) {
                    byte b2 = bArr[i];
                    if (b2 == bD || b2 == bD2) {
                        return ((long) (i - beVar.b)) + j3;
                    }
                    i++;
                }
                j3 += (long) (beVar.c - beVar.b);
                beVar = beVar.f;
                j = j3;
            }
            return -1L;
        }
        byte[] bArrF = kdVar.f();
        while (j3 < this.b) {
            byte[] bArr2 = beVar.a;
            i = (int) ((((long) beVar.b) + j) - j3);
            int i3 = beVar.c;
            while (i < i3) {
                byte b3 = bArr2[i];
                for (byte b4 : bArrF) {
                    if (b3 == b4) {
                        return ((long) (i - beVar.b)) + j3;
                    }
                }
                i++;
            }
            j3 += (long) (beVar.c - beVar.b);
            beVar = beVar.f;
            j = j3;
        }
        return -1L;
    }

    public final c b(c cVar) {
        if (cVar.a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        cVar.a = this;
        cVar.b = false;
        return cVar;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd b(int i) {
        return writeShort((int) ie.a((short) i));
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd b(long j) {
        boolean z;
        if (j == 0) {
            return writeByte(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return a("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j >= 100000000) {
            i = j < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < 1000000 ? j < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        be beVarE = e(i);
        byte[] bArr = beVarE.a;
        int i2 = beVarE.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        beVarE.c += i;
        this.b += (long) i;
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd b(kd kdVar) {
        if (kdVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        kdVar.a(this);
        return this;
    }

    public final hd b(OutputStream outputStream) throws IOException {
        return a(outputStream, this.b);
    }

    @Override // com.huawei.hms.network.embedded.ee
    public void b(hd hdVar, long j) {
        if (hdVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (hdVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        ie.a(hdVar.b, 0L, j);
        while (j > 0) {
            be beVar = hdVar.a;
            if (j < beVar.c - beVar.b) {
                be beVar2 = this.a;
                be beVar3 = beVar2 != null ? beVar2.g : null;
                if (beVar3 != null && beVar3.e) {
                    if ((((long) beVar3.c) + j) - ((long) (beVar3.d ? 0 : beVar3.b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        hdVar.a.a(beVar3, (int) j);
                        hdVar.b -= j;
                        this.b += j;
                        return;
                    }
                }
                hdVar.a = hdVar.a.a((int) j);
            }
            be beVar4 = hdVar.a;
            long j2 = beVar4.c - beVar4.b;
            hdVar.a = beVar4.b();
            be beVar5 = this.a;
            if (beVar5 == null) {
                this.a = beVar4;
                beVar4.g = beVar4;
                beVar4.f = beVar4;
            } else {
                beVar5.g.a(beVar4).a();
            }
            hdVar.b -= j2;
            this.b += j2;
            j -= j2;
        }
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long c() {
        return ie.a(readLong());
    }

    @Override // com.huawei.hms.network.embedded.fe
    public long c(hd hdVar, long j) {
        if (hdVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        hdVar.b(this, j);
        return j;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long c(kd kdVar) {
        return b(kdVar, 0L);
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd c(int i) {
        int i2;
        int i3;
        if (i < 128) {
            writeByte(i);
            return this;
        }
        if (i < 2048) {
            i3 = (i >> 6) | PsExtractor.AUDIO_STREAM;
        } else {
            if (i < 65536) {
                if (i >= 55296 && i <= 57343) {
                    writeByte(63);
                    return this;
                }
                i2 = (i >> 12) | 224;
            } else {
                if (i > 1114111) {
                    throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
                }
                writeByte((i >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                i2 = ((i >> 12) & 63) | 128;
            }
            writeByte(i2);
            i3 = ((i >> 6) & 63) | 128;
        }
        writeByte(i3);
        writeByte((i & 63) | 128);
        return this;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String c(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return k(jA);
        }
        if (j2 < B() && j(j2 - 1) == 13 && j(j2) == 10) {
            return k(j2);
        }
        hd hdVar = new hd();
        a(hdVar, 0L, Math.min(32L, B()));
        throw new EOFException("\\n not found: limit=" + Math.min(B(), j) + " content=" + hdVar.r().e() + Typography.ellipsis);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public hd m859clone() {
        hd hdVar = new hd();
        if (this.b == 0) {
            return hdVar;
        }
        be beVarC = this.a.c();
        hdVar.a = beVarC;
        beVarC.g = beVarC;
        beVarC.f = beVarC;
        be beVar = this.a;
        while (true) {
            beVar = beVar.f;
            if (beVar == this.a) {
                hdVar.b = this.b;
                return hdVar;
            }
            hdVar.a.g.a(beVar.c());
        }
    }

    @Override // com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    @Override // com.huawei.hms.network.embedded.jd
    public hd d() {
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd d(long j) {
        return writeLong(ie.a(j));
    }

    public final kd d(int i) {
        return i == 0 ? kd.f : new de(this, i);
    }

    public final kd d(kd kdVar) {
        return a("HmacSHA1", kdVar);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int e() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.b == 0) {
            throw new EOFException();
        }
        byte bJ = j(0L);
        if ((bJ & 128) == 0) {
            i = bJ & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bJ & 224) == 192) {
            i = bJ & Ascii.US;
            i2 = 2;
            i3 = 128;
        } else if ((bJ & 240) == 224) {
            i = bJ & Ascii.SI;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bJ & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i = bJ & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.b < j) {
            throw new EOFException("size < " + i2 + ": " + this.b + " (to read code point prefixed 0x" + Integer.toHexString(bJ) + ")");
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bJ2 = j(j2);
            if ((bJ2 & 192) != 128) {
                skip(j2);
                return 65533;
            }
            i = (i << 6) | (bJ2 & Utf8.REPLACEMENT_BYTE);
        }
        skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((i < 55296 || i > 57343) && i >= i3) {
            return i;
        }
        return 65533;
    }

    public be e(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        be beVar = this.a;
        if (beVar != null) {
            be beVar2 = beVar.g;
            return (beVar2.c + i > 8192 || !beVar2.e) ? beVar2.a(ce.a()) : beVar2;
        }
        be beVarA = ce.a();
        this.a = beVarA;
        beVarA.g = beVarA;
        beVarA.f = beVarA;
        return beVarA;
    }

    public final kd e(kd kdVar) {
        return a("HmacSHA256", kdVar);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String e(long j) throws EOFException {
        return a(j, ie.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hd)) {
            return false;
        }
        hd hdVar = (hd) obj;
        long j = this.b;
        if (j != hdVar.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        be beVar = this.a;
        be beVar2 = hdVar.a;
        int i = beVar.b;
        int i2 = beVar2.b;
        while (j2 < this.b) {
            long jMin = Math.min(beVar.c - i, beVar2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (beVar.a[i] != beVar2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == beVar.c) {
                beVar = beVar.f;
                i = beVar.b;
            }
            if (i2 == beVar2.c) {
                beVar2 = beVar2.f;
                i2 = beVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public final kd f(kd kdVar) {
        return a("HmacSHA512", kdVar);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public boolean f() {
        return this.b == 0;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public byte[] f(long j) throws EOFException {
        ie.a(this.b, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // com.huawei.hms.network.embedded.id, com.huawei.hms.network.embedded.ee, java.io.Flushable
    public void flush() {
    }

    @Override // com.huawei.hms.network.embedded.id
    public OutputStream g() {
        return new a();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public boolean g(long j) {
        return this.b >= j;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd h(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        be beVarE = e(iNumberOfTrailingZeros);
        byte[] bArr = beVarE.a;
        int i = beVarE.c;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & j)];
            j >>>= 4;
        }
        beVarE.c += iNumberOfTrailingZeros;
        this.b += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public id h() {
        return this;
    }

    public int hashCode() {
        be beVar = this.a;
        if (beVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = beVar.c;
            for (int i3 = beVar.b; i3 < i2; i3++) {
                i = (i * 31) + beVar.a[i3];
            }
            beVar = beVar.f;
        } while (beVar != this.a);
        return i;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public short i() {
        return ie.a(readShort());
    }

    @Override // com.huawei.hms.network.embedded.jd
    public void i(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final byte j(long j) {
        int i;
        ie.a(this.b, j, 1L);
        long j2 = this.b;
        if (j2 - j <= j) {
            long j3 = j - j2;
            be beVar = this.a;
            do {
                beVar = beVar.g;
                int i2 = beVar.c;
                i = beVar.b;
                j3 += (long) (i2 - i);
            } while (j3 < 0);
            return beVar.a[i + ((int) j3)];
        }
        be beVar2 = this.a;
        long j4 = j;
        while (true) {
            int i3 = beVar2.c;
            int i4 = beVar2.b;
            long j5 = i3 - i4;
            if (j4 < j5) {
                return beVar2.a[i4 + ((int) j4)];
            }
            j4 -= j5;
            beVar2 = beVar2.f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e A[EDGE_INSN: B:43:0x009e->B:37:0x009e BREAK  A[LOOP:0: B:5:0x000b->B:45:?], SYNTHETIC] */
    @Override // com.huawei.hms.network.embedded.jd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long j() {
        /*
            r14 = this;
            long r0 = r14.b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La5
            r0 = 0
            r1 = r0
            r4 = r2
        Lb:
            com.huawei.hms.network.embedded.be r6 = r14.a
            byte[] r7 = r6.a
            int r8 = r6.b
            int r9 = r6.c
        L13:
            if (r8 >= r9) goto L8a
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L37
        L22:
            r11 = 97
            if (r10 < r11) goto L2d
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2d
            int r11 = r10 + (-87)
            goto L37
        L2d:
            r11 = 65
            if (r10 < r11) goto L6d
            r11 = 70
            if (r10 > r11) goto L6d
            int r11 = r10 + (-55)
        L37:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L47
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L47:
            com.huawei.hms.network.embedded.hd r0 = new com.huawei.hms.network.embedded.hd
            r0.<init>()
            com.huawei.hms.network.embedded.hd r0 = r0.h(r4)
            com.huawei.hms.network.embedded.hd r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Number too large: "
            r2.<init>(r3)
            java.lang.String r0 = r0.o()
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L6d:
            if (r0 == 0) goto L71
            r1 = 1
            goto L8a
        L71:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.<init>(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L8a:
            if (r8 != r9) goto L96
            com.huawei.hms.network.embedded.be r7 = r6.b()
            r14.a = r7
            com.huawei.hms.network.embedded.ce.a(r6)
            goto L98
        L96:
            r6.b = r8
        L98:
            if (r1 != 0) goto L9e
            com.huawei.hms.network.embedded.be r6 = r14.a
            if (r6 != 0) goto Lb
        L9e:
            long r1 = r14.b
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.b = r1
            return r4
        La5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.hd.j():long");
    }

    @Override // com.huawei.hms.network.embedded.jd
    @Nullable
    public String k() throws EOFException {
        long jA = a((byte) 10);
        if (jA != -1) {
            return k(jA);
        }
        long j = this.b;
        if (j != 0) {
            return e(j);
        }
        return null;
    }

    public String k(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (j(j2) == 13) {
                String strE = e(j2);
                skip(2L);
                return strE;
            }
        }
        String strE2 = e(j);
        skip(1L);
        return strE2;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public InputStream l() {
        return new b();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String m() throws EOFException {
        return c(Long.MAX_VALUE);
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd n() {
        return this;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String o() {
        try {
            return a(this.b, ie.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8 A[EDGE_INSN: B:48:0x00a8->B:38:0x00a8 BREAK  A[LOOP:0: B:5:0x000f->B:50:?], SYNTHETIC] */
    @Override // com.huawei.hms.network.embedded.jd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long p() {
        /*
            r15 = this;
            long r0 = r15.b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb3
            r0 = 0
            r4 = -7
            r1 = r0
            r5 = r4
            r3 = r2
            r2 = r1
        Lf:
            com.huawei.hms.network.embedded.be r7 = r15.a
            byte[] r8 = r7.a
            int r9 = r7.b
            int r10 = r7.c
        L17:
            if (r9 >= r10) goto L94
            r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L67
            r12 = 57
            if (r11 > r12) goto L67
            int r12 = 48 - r11
            r13 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r13 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r13 < 0) goto L3c
            if (r13 != 0) goto L36
            long r13 = (long) r12
            int r13 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r13 >= 0) goto L36
            goto L3c
        L36:
            r13 = 10
            long r3 = r3 * r13
            long r11 = (long) r12
            long r3 = r3 + r11
            goto L72
        L3c:
            com.huawei.hms.network.embedded.hd r0 = new com.huawei.hms.network.embedded.hd
            r0.<init>()
            com.huawei.hms.network.embedded.hd r0 = r0.b(r3)
            com.huawei.hms.network.embedded.hd r0 = r0.writeByte(r11)
            if (r1 != 0) goto L4e
            r0.readByte()
        L4e:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Number too large: "
            r2.<init>(r3)
            java.lang.String r0 = r0.o()
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L67:
            r12 = 45
            r13 = 1
            if (r11 != r12) goto L77
            if (r0 != 0) goto L77
            r11 = 1
            long r5 = r5 - r11
            r1 = r13
        L72:
            int r9 = r9 + 1
            int r0 = r0 + 1
            goto L17
        L77:
            if (r0 == 0) goto L7b
            r2 = r13
            goto L94
        L7b:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected leading [0-9] or '-' character but was 0x"
            r1.<init>(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r11)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L94:
            if (r9 != r10) goto La0
            com.huawei.hms.network.embedded.be r8 = r7.b()
            r15.a = r8
            com.huawei.hms.network.embedded.ce.a(r7)
            goto La2
        La0:
            r7.b = r9
        La2:
            if (r2 != 0) goto La8
            com.huawei.hms.network.embedded.be r7 = r15.a
            if (r7 != 0) goto Lf
        La8:
            long r5 = r15.b
            long r7 = (long) r0
            long r5 = r5 - r7
            r15.b = r5
            if (r1 == 0) goto Lb1
            return r3
        Lb1:
            long r0 = -r3
            return r0
        Lb3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.hd.p():long");
    }

    @Override // com.huawei.hms.network.embedded.jd
    public jd peek() {
        return ud.a(new wd(this));
    }

    @Override // com.huawei.hms.network.embedded.jd
    public byte[] q() {
        try {
            return f(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.huawei.hms.network.embedded.jd
    public kd r() {
        return new kd(q());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        be beVar = this.a;
        if (beVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), beVar.c - beVar.b);
        byteBuffer.put(beVar.a, beVar.b, iMin);
        beVar.b += iMin;
        this.b -= (long) iMin;
        if (beVar.b == beVar.c) {
            this.a = beVar.b();
            ce.a(beVar);
        }
        return iMin;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int read(byte[] bArr, int i, int i2) {
        ie.a(bArr.length, i, i2);
        be beVar = this.a;
        if (beVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, beVar.c - beVar.b);
        System.arraycopy(beVar.a, beVar.b, bArr, i, iMin);
        beVar.b += iMin;
        this.b -= (long) iMin;
        if (beVar.b == beVar.c) {
            this.a = beVar.b();
            ce.a(beVar);
        }
        return iMin;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public byte readByte() {
        long j = this.b;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        be beVar = this.a;
        int i = beVar.b;
        int i2 = beVar.c;
        int i3 = i + 1;
        byte b2 = beVar.a[i];
        this.b = j - 1;
        if (i3 != i2) {
            beVar.b = i3;
            return b2;
        }
        this.a = beVar.b();
        ce.a(beVar);
        return b2;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int readInt() {
        long j = this.b;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        be beVar = this.a;
        int i = beVar.b;
        int i2 = beVar.c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = beVar.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.b = j - 4;
        if (i5 != i2) {
            beVar.b = i5;
            return i6;
        }
        this.a = beVar.b();
        ce.a(beVar);
        return i6;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long readLong() {
        long j = this.b;
        if (j < 8) {
            throw new IllegalStateException("size < 8: " + this.b);
        }
        be beVar = this.a;
        int i = beVar.b;
        int i2 = beVar.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & KeyboardMap.kValueMask) << 32) | (KeyboardMap.kValueMask & ((long) readInt()));
        }
        byte[] bArr = beVar.a;
        int i3 = i + 7;
        long j2 = ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j3 = j2 | (((long) bArr[i3]) & 255);
        this.b = j - 8;
        if (i4 != i2) {
            beVar.b = i4;
            return j3;
        }
        this.a = beVar.b();
        ce.a(beVar);
        return j3;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public short readShort() {
        long j = this.b;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.b);
        }
        be beVar = this.a;
        int i = beVar.b;
        int i2 = beVar.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = beVar.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.b = j - 2;
        if (i5 == i2) {
            this.a = beVar.b();
            ce.a(beVar);
        } else {
            beVar.b = i5;
        }
        return (short) i6;
    }

    public final void s() {
        try {
            skip(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.huawei.hms.network.embedded.jd
    public void skip(long j) throws EOFException {
        while (j > 0) {
            if (this.a == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, r0.c - r0.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            be beVar = this.a;
            beVar.b += iMin;
            if (beVar.b == beVar.c) {
                this.a = beVar.b();
                ce.a(beVar);
            }
        }
    }

    public final long t() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        be beVar = this.a.g;
        int i = beVar.c;
        return (i >= 8192 || !beVar.e) ? j : j - ((long) (i - beVar.b));
    }

    @Override // com.huawei.hms.network.embedded.fe
    public ge timeout() {
        return ge.d;
    }

    public String toString() {
        return C().toString();
    }

    public final kd u() {
        return b("MD5");
    }

    public final c v() {
        return a(new c());
    }

    public final c w() {
        return b(new c());
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            be beVarE = e(1);
            int iMin = Math.min(i, 8192 - beVarE.c);
            byteBuffer.get(beVarE.a, beVarE.c, iMin);
            i -= iMin;
            beVarE.c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd write(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        ie.a(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            be beVarE = e(1);
            int iMin = Math.min(i3 - i, 8192 - beVarE.c);
            System.arraycopy(bArr, i, beVarE.a, beVarE.c, iMin);
            i += iMin;
            beVarE.c += iMin;
        }
        this.b += j;
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd writeByte(int i) {
        be beVarE = e(1);
        byte[] bArr = beVarE.a;
        int i2 = beVarE.c;
        beVarE.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd writeInt(int i) {
        be beVarE = e(4);
        byte[] bArr = beVarE.a;
        int i2 = beVarE.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        beVarE.c = i2 + 4;
        this.b += 4;
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd writeLong(long j) {
        be beVarE = e(8);
        byte[] bArr = beVarE.a;
        int i = beVarE.c;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        beVarE.c = i + 8;
        this.b += 8;
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd writeShort(int i) {
        be beVarE = e(2);
        byte[] bArr = beVarE.a;
        int i2 = beVarE.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        beVarE.c = i2 + 2;
        this.b += 2;
        return this;
    }

    public List<Integer> x() {
        if (this.a == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        be beVar = this.a;
        arrayList.add(Integer.valueOf(beVar.c - beVar.b));
        be beVar2 = this.a;
        while (true) {
            beVar2 = beVar2.f;
            if (beVar2 == this.a) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(beVar2.c - beVar2.b));
        }
    }

    public final kd y() {
        return b("SHA-1");
    }

    public final kd z() {
        return b("SHA-256");
    }
}

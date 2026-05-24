package com.huawei.hms.network.embedded;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.webkit.ProxyConfig;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.messaging.Constants;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zb {
    public static final int a = 15;
    public static final int b = 31;
    public static final int c = 63;
    public static final int d = 127;
    public static final yb[] e = {new yb(yb.n, ""), new yb(yb.k, "GET"), new yb(yb.k, "POST"), new yb(yb.l, RemoteSettings.FORWARD_SLASH_STRING), new yb(yb.l, "/index.html"), new yb(yb.m, ProxyConfig.MATCH_HTTP), new yb(yb.m, ProxyConfig.MATCH_HTTPS), new yb(yb.j, "200"), new yb(yb.j, "204"), new yb(yb.j, "206"), new yb(yb.j, "304"), new yb(yb.j, "400"), new yb(yb.j, "404"), new yb(yb.j, "500"), new yb("accept-charset", ""), new yb("accept-encoding", "gzip, deflate"), new yb("accept-language", ""), new yb("accept-ranges", ""), new yb("accept", ""), new yb("access-control-allow-origin", ""), new yb("age", ""), new yb("allow", ""), new yb("authorization", ""), new yb("cache-control", ""), new yb("content-disposition", ""), new yb("content-encoding", ""), new yb("content-language", ""), new yb("content-length", ""), new yb("content-location", ""), new yb("content-range", ""), new yb("content-type", ""), new yb("cookie", ""), new yb("date", ""), new yb("etag", ""), new yb("expect", ""), new yb("expires", ""), new yb(Constants.MessagePayloadKeys.FROM, ""), new yb("host", ""), new yb("if-match", ""), new yb("if-modified-since", ""), new yb("if-none-match", ""), new yb("if-range", ""), new yb("if-unmodified-since", ""), new yb("last-modified", ""), new yb("link", ""), new yb("location", ""), new yb("max-forwards", ""), new yb("proxy-authenticate", ""), new yb("proxy-authorization", ""), new yb(SessionDescription.ATTR_RANGE, ""), new yb("referer", ""), new yb("refresh", ""), new yb("retry-after", ""), new yb("server", ""), new yb("set-cookie", ""), new yb("strict-transport-security", ""), new yb(cc.l, ""), new yb("user-agent", ""), new yb("vary", ""), new yb("via", ""), new yb("www-authenticate", "")};
    public static final Map<kd, Integer> f = a();

    public static final class a {
        public final List<yb> a;
        public final jd b;
        public final int c;
        public int d;
        public yb[] e;
        public int f;
        public int g;
        public int h;

        public a(int i, int i2, fe feVar) {
            this.a = new ArrayList();
            this.e = new yb[8];
            this.f = r0.length - 1;
            this.g = 0;
            this.h = 0;
            this.c = i;
            this.d = i2;
            this.b = ud.a(feVar);
        }

        public a(int i, fe feVar) {
            this(i, i, feVar);
        }

        private int a(int i) {
            return this.f + 1 + i;
        }

        private void a(int i, yb ybVar) {
            this.a.add(ybVar);
            int i2 = ybVar.c;
            if (i != -1) {
                i2 -= this.e[a(i)].c;
            }
            int i3 = this.d;
            if (i2 > i3) {
                f();
                return;
            }
            int iB = b((this.h + i2) - i3);
            if (i == -1) {
                int i4 = this.g + 1;
                yb[] ybVarArr = this.e;
                if (i4 > ybVarArr.length) {
                    yb[] ybVarArr2 = new yb[ybVarArr.length * 2];
                    System.arraycopy(ybVarArr, 0, ybVarArr2, ybVarArr.length, ybVarArr.length);
                    this.f = this.e.length - 1;
                    this.e = ybVarArr2;
                }
                int i5 = this.f;
                this.f = i5 - 1;
                this.e[i5] = ybVar;
                this.g++;
            } else {
                this.e[i + a(i) + iB] = ybVar;
            }
            this.h += i2;
        }

        private int b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i2 = this.f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    yb[] ybVarArr = this.e;
                    i -= ybVarArr[length].c;
                    this.h -= ybVarArr[length].c;
                    this.g--;
                    i3++;
                }
                yb[] ybVarArr2 = this.e;
                int i4 = i2 + 1;
                System.arraycopy(ybVarArr2, i4, ybVarArr2, i4 + i3, this.g);
                this.f += i3;
            }
            return i3;
        }

        private kd c(int i) throws IOException {
            yb ybVar;
            if (!d(i)) {
                int iA = a(i - zb.e.length);
                if (iA >= 0) {
                    yb[] ybVarArr = this.e;
                    if (iA < ybVarArr.length) {
                        ybVar = ybVarArr[iA];
                    }
                }
                throw new IOException("Header index too large " + (i + 1));
            }
            ybVar = zb.e[i];
            return ybVar.a;
        }

        private boolean d(int i) {
            return i >= 0 && i <= zb.e.length - 1;
        }

        private void e() {
            int i = this.d;
            int i2 = this.h;
            if (i < i2) {
                if (i == 0) {
                    f();
                } else {
                    b(i2 - i);
                }
            }
        }

        private void e(int i) throws IOException {
            if (d(i)) {
                this.a.add(zb.e[i]);
                return;
            }
            int iA = a(i - zb.e.length);
            if (iA >= 0) {
                yb[] ybVarArr = this.e;
                if (iA < ybVarArr.length) {
                    this.a.add(ybVarArr[iA]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void f() {
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        private void f(int i) throws IOException {
            a(-1, new yb(c(i), c()));
        }

        private int g() throws IOException {
            return this.b.readByte() & 255;
        }

        private void g(int i) throws IOException {
            this.a.add(new yb(c(i), c()));
        }

        private void h() throws IOException {
            a(-1, new yb(zb.a(c()), c()));
        }

        private void i() throws IOException {
            this.a.add(new yb(zb.a(c()), c()));
        }

        public int a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iG = g();
                if ((iG & 128) == 0) {
                    return i2 + (iG << i4);
                }
                i2 += (iG & 127) << i4;
                i4 += 7;
            }
        }

        public List<yb> a() {
            ArrayList arrayList = new ArrayList(this.a);
            this.a.clear();
            return arrayList;
        }

        public int b() {
            return this.d;
        }

        public kd c() throws IOException {
            int iG = g();
            boolean z = (iG & 128) == 128;
            int iA = a(iG, 127);
            return z ? kd.e(gc.b().a(this.b.f(iA))) : this.b.a(iA);
        }

        public void d() throws IOException {
            while (!this.b.f()) {
                byte b = this.b.readByte();
                int i = b & 255;
                if (i == 128) {
                    throw new IOException("index == 0");
                }
                if ((b & 128) == 128) {
                    e(a(i, 127) - 1);
                } else if (i == 64) {
                    h();
                } else if ((b & SignedBytes.MAX_POWER_OF_TWO) == 64) {
                    f(a(i, 63) - 1);
                } else if ((b & 32) == 32) {
                    int iA = a(i, 31);
                    this.d = iA;
                    if (iA < 0 || iA > this.c) {
                        throw new IOException("Invalid dynamic table size update " + this.d);
                    }
                    e();
                } else if (i == 16 || i == 0) {
                    i();
                } else {
                    g(a(i, 15) - 1);
                }
            }
        }
    }

    public static final class b {
        public static final int k = 4096;
        public static final int l = 16384;
        public final hd a;
        public final boolean b;
        public int c;
        public boolean d;
        public int e;
        public int f;
        public yb[] g;
        public int h;
        public int i;
        public int j;

        public b(int i, boolean z, hd hdVar) {
            this.c = Integer.MAX_VALUE;
            this.g = new yb[8];
            this.h = r0.length - 1;
            this.i = 0;
            this.j = 0;
            this.e = i;
            this.f = i;
            this.b = z;
            this.a = hdVar;
        }

        public b(hd hdVar) {
            this(4096, true, hdVar);
        }

        private void a() {
            int i = this.f;
            int i2 = this.j;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    b(i2 - i);
                }
            }
        }

        private void a(yb ybVar) {
            int i = ybVar.c;
            int i2 = this.f;
            if (i > i2) {
                b();
                return;
            }
            b((this.j + i) - i2);
            int i3 = this.i + 1;
            yb[] ybVarArr = this.g;
            if (i3 > ybVarArr.length) {
                yb[] ybVarArr2 = new yb[ybVarArr.length * 2];
                System.arraycopy(ybVarArr, 0, ybVarArr2, ybVarArr.length, ybVarArr.length);
                this.h = this.g.length - 1;
                this.g = ybVarArr2;
            }
            int i4 = this.h;
            this.h = i4 - 1;
            this.g[i4] = ybVar;
            this.i++;
            this.j += i;
        }

        private int b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.g.length;
                while (true) {
                    length--;
                    i2 = this.h;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    yb[] ybVarArr = this.g;
                    i -= ybVarArr[length].c;
                    this.j -= ybVarArr[length].c;
                    this.i--;
                    i3++;
                }
                yb[] ybVarArr2 = this.g;
                int i4 = i2 + 1;
                System.arraycopy(ybVarArr2, i4, ybVarArr2, i4 + i3, this.i);
                yb[] ybVarArr3 = this.g;
                int i5 = this.h + 1;
                Arrays.fill(ybVarArr3, i5, i5 + i3, (Object) null);
                this.h += i3;
            }
            return i3;
        }

        private void b() {
            Arrays.fill(this.g, (Object) null);
            this.h = this.g.length - 1;
            this.i = 0;
            this.j = 0;
        }

        public void a(int i) {
            this.e = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.f;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.c = Math.min(this.c, iMin);
            }
            this.d = true;
            this.f = iMin;
            a();
        }

        public void a(int i, int i2, int i3) {
            int i4;
            hd hdVar;
            if (i < i2) {
                hdVar = this.a;
                i4 = i | i3;
            } else {
                this.a.writeByte(i3 | i2);
                i4 = i - i2;
                while (i4 >= 128) {
                    this.a.writeByte(128 | (i4 & 127));
                    i4 >>>= 7;
                }
                hdVar = this.a;
            }
            hdVar.writeByte(i4);
        }

        public void a(kd kdVar) throws IOException {
            int iK;
            int i;
            if (!this.b || gc.b().a(kdVar) >= kdVar.k()) {
                iK = kdVar.k();
                i = 0;
            } else {
                hd hdVar = new hd();
                gc.b().a(kdVar, hdVar);
                kdVar = hdVar.r();
                iK = kdVar.k();
                i = 128;
            }
            a(iK, 127, i);
            this.a.b(kdVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(java.util.List<com.huawei.hms.network.embedded.yb> r14) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 233
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.zb.b.a(java.util.List):void");
        }
    }

    public static kd a(kd kdVar) throws IOException {
        int iK = kdVar.k();
        for (int i = 0; i < iK; i++) {
            byte bD = kdVar.d(i);
            if (bD >= 65 && bD <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + kdVar.o());
            }
        }
        return kdVar;
    }

    public static Map<kd, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(e.length);
        int i = 0;
        while (true) {
            yb[] ybVarArr = e;
            if (i >= ybVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(ybVarArr[i].a)) {
                linkedHashMap.put(ybVarArr[i].a, Integer.valueOf(i));
            }
            i++;
        }
    }
}

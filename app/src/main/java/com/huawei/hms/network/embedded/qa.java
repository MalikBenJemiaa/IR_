package com.huawei.hms.network.embedded;

import com.google.common.net.HttpHeaders;
import com.huawei.hms.network.embedded.ba;
import com.huawei.hms.network.embedded.p9;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class qa {

    @Nullable
    public final z9 a;

    @Nullable
    public final ba b;

    public static class a {
        public final long a;
        public final z9 b;
        public final ba c;
        public Date d;
        public String e;
        public Date f;
        public String g;
        public Date h;
        public long i;
        public long j;
        public String k;
        public int l;

        public a(long j, z9 z9Var, ba baVar) {
            this.l = -1;
            this.a = j;
            this.b = z9Var;
            this.c = baVar;
            if (baVar != null) {
                this.i = baVar.I();
                this.j = baVar.G();
                p9 p9VarY = baVar.y();
                int iD = p9VarY.d();
                for (int i = 0; i < iD; i++) {
                    String strA = p9VarY.a(i);
                    String strB = p9VarY.b(i);
                    if ("Date".equalsIgnoreCase(strA)) {
                        this.d = nb.a(strB);
                        this.e = strB;
                    } else if ("Expires".equalsIgnoreCase(strA)) {
                        this.h = nb.a(strB);
                    } else if (HttpHeaders.LAST_MODIFIED.equalsIgnoreCase(strA)) {
                        this.f = nb.a(strB);
                        this.g = strB;
                    } else if (HttpHeaders.ETAG.equalsIgnoreCase(strA)) {
                        this.k = strB;
                    } else if (HttpHeaders.AGE.equalsIgnoreCase(strA)) {
                        this.l = ob.a(strB, -1);
                    }
                }
            }
        }

        public static boolean a(z9 z9Var) {
            return (z9Var.a("If-Modified-Since") == null && z9Var.a("If-None-Match") == null) ? false : true;
        }

        private long b() {
            Date date = this.d;
            long jMax = date != null ? Math.max(0L, this.j - date.getTime()) : 0L;
            int i = this.l;
            if (i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.j;
            return jMax + (j - this.i) + (this.a - j);
        }

        private long c() {
            if (this.c.t().d() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.d());
            }
            if (this.h != null) {
                Date date = this.d;
                long time = this.h.getTime() - (date != null ? date.getTime() : this.j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f != null && this.c.H().k().o() == null) {
                Date date2 = this.d;
                long time2 = (date2 != null ? date2.getTime() : this.i) - this.f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
            }
            return 0L;
        }

        private qa d() {
            String str;
            if (this.c == null) {
                return new qa(this.b, null);
            }
            if ((!this.b.g() || this.c.x() != null) && qa.a(this.c, this.b)) {
                y8 y8VarC = this.b.c();
                if (y8VarC.h() || a(this.b)) {
                    return new qa(this.b, null);
                }
                y8 y8VarT = this.c.t();
                long jB = b();
                long jC = c();
                if (y8VarC.d() != -1) {
                    jC = Math.min(jC, TimeUnit.SECONDS.toMillis(y8VarC.d()));
                }
                long millis = 0;
                long millis2 = y8VarC.f() != -1 ? TimeUnit.SECONDS.toMillis(y8VarC.f()) : 0L;
                if (!y8VarT.g() && y8VarC.e() != -1) {
                    millis = TimeUnit.SECONDS.toMillis(y8VarC.e());
                }
                if (!y8VarT.h()) {
                    long j = millis2 + jB;
                    if (j < millis + jC) {
                        ba.a aVarD = this.c.D();
                        if (j >= jC) {
                            aVarD.a(HttpHeaders.WARNING, "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (jB > r2.j && e()) {
                            aVarD.a(HttpHeaders.WARNING, "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new qa(null, aVarD.a());
                    }
                }
                String str2 = this.k;
                if (str2 != null) {
                    str = "If-None-Match";
                } else {
                    if (this.f != null) {
                        str2 = this.g;
                    } else {
                        if (this.d == null) {
                            return new qa(this.b, null);
                        }
                        str2 = this.e;
                    }
                    str = "If-Modified-Since";
                }
                p9.a aVarC = this.b.e().c();
                ia.a.a(aVarC, str, str2);
                return new qa(this.b.i().a(aVarC.a()).a(), this.c);
            }
            return new qa(this.b, null);
        }

        private boolean e() {
            return this.c.t().d() == -1 && this.h == null;
        }

        public qa a() {
            qa qaVarD = d();
            return (qaVarD.a == null || !this.b.c().k()) ? qaVarD : new qa(null, null);
        }
    }

    public qa(z9 z9Var, ba baVar) {
        this.a = z9Var;
        this.b = baVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.t().b() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(com.huawei.hms.network.embedded.ba r3, com.huawei.hms.network.embedded.z9 r4) {
        /*
            int r0 = r3.w()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5a
            switch(r0) {
                case 300: goto L5a;
                case 301: goto L5a;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L59
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.b(r0)
            if (r0 != 0) goto L5a
            com.huawei.hms.network.embedded.y8 r0 = r3.t()
            int r0 = r0.d()
            r1 = -1
            if (r0 != r1) goto L5a
            com.huawei.hms.network.embedded.y8 r0 = r3.t()
            boolean r0 = r0.c()
            if (r0 != 0) goto L5a
            com.huawei.hms.network.embedded.y8 r0 = r3.t()
            boolean r0 = r0.b()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            com.huawei.hms.network.embedded.y8 r3 = r3.t()
            boolean r3 = r3.i()
            if (r3 != 0) goto L70
            com.huawei.hms.network.embedded.y8 r3 = r4.c()
            boolean r3 = r3.i()
            if (r3 != 0) goto L70
            r3 = 1
            return r3
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.qa.a(com.huawei.hms.network.embedded.ba, com.huawei.hms.network.embedded.z9):boolean");
    }
}

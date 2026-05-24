package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.ba;
import com.huawei.hms.network.embedded.p9;
import com.huawei.hms.network.embedded.ra;
import com.huawei.hms.network.embedded.z9;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class x8 implements Closeable, Flushable {
    public static final int h = 201105;
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    public final ta a;
    public final ra b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public class a implements ta {
        public a() {
        }

        @Override // com.huawei.hms.network.embedded.ta
        @Nullable
        public ba a(z9 z9Var) throws IOException {
            return x8.this.a(z9Var);
        }

        @Override // com.huawei.hms.network.embedded.ta
        @Nullable
        public pa a(ba baVar) throws IOException {
            return x8.this.a(baVar);
        }

        @Override // com.huawei.hms.network.embedded.ta
        public void a() {
            x8.this.C();
        }

        @Override // com.huawei.hms.network.embedded.ta
        public void a(ba baVar, ba baVar2) {
            x8.this.a(baVar, baVar2);
        }

        @Override // com.huawei.hms.network.embedded.ta
        public void a(qa qaVar) {
            x8.this.a(qaVar);
        }

        @Override // com.huawei.hms.network.embedded.ta
        public void b(z9 z9Var) throws IOException {
            x8.this.b(z9Var);
        }
    }

    public class b implements Iterator<String> {
        public final Iterator<ra.f> a;

        @Nullable
        public String b;
        public boolean c;

        public b() throws IOException {
            this.a = x8.this.b.B();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b != null) {
                return true;
            }
            this.c = false;
            while (this.a.hasNext()) {
                try {
                    ra.f next = this.a.next();
                    try {
                        continue;
                        this.b = ud.a(next.e(0)).m();
                        if (next != null) {
                            next.close();
                        }
                        return true;
                    } finally {
                    }
                } catch (IOException unused) {
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.b;
            this.b = null;
            this.c = true;
            return str;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.c) {
                throw new IllegalStateException("remove() before next()");
            }
            this.a.remove();
        }
    }

    public final class c implements pa {
        public final ra.d a;
        public ee b;
        public ee c;
        public boolean d;

        public class a extends md {
            public final /* synthetic */ x8 b;
            public final /* synthetic */ ra.d c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ee eeVar, x8 x8Var, ra.d dVar) {
                super(eeVar);
                this.b = x8Var;
                this.c = dVar;
            }

            @Override // com.huawei.hms.network.embedded.md, com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                synchronized (x8.this) {
                    if (c.this.d) {
                        return;
                    }
                    c.this.d = true;
                    x8.this.c++;
                    super.close();
                    this.c.c();
                }
            }
        }

        public c(ra.d dVar) {
            this.a = dVar;
            this.b = dVar.a(1);
            this.c = new a(this.b, x8.this, dVar);
        }

        @Override // com.huawei.hms.network.embedded.pa
        public ee a() {
            return this.c;
        }

        @Override // com.huawei.hms.network.embedded.pa
        public void abort() {
            synchronized (x8.this) {
                if (this.d) {
                    return;
                }
                this.d = true;
                x8.this.d++;
                la.a(this.b);
                try {
                    this.a.a();
                } catch (IOException unused) {
                }
            }
        }
    }

    public static class d extends ca {
        public final ra.f b;
        public final jd c;

        @Nullable
        public final String d;

        @Nullable
        public final String e;

        public class a extends nd {
            public final /* synthetic */ ra.f b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(fe feVar, ra.f fVar) {
                super(feVar);
                this.b = fVar;
            }

            @Override // com.huawei.hms.network.embedded.nd, com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
            public void close() throws IOException {
                this.b.close();
                super.close();
            }
        }

        public d(ra.f fVar, String str, String str2) {
            this.b = fVar;
            this.d = str;
            this.e = str2;
            this.c = ud.a(new a(fVar.e(1), fVar));
        }

        @Override // com.huawei.hms.network.embedded.ca
        public long v() {
            try {
                String str = this.e;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // com.huawei.hms.network.embedded.ca
        public u9 w() {
            String str = this.d;
            if (str != null) {
                return u9.b(str);
            }
            return null;
        }

        @Override // com.huawei.hms.network.embedded.ca
        public jd x() {
            return this.c;
        }
    }

    public static final class e {
        public static final String k = sc.f().a() + "-Sent-Millis";
        public static final String l = sc.f().a() + "-Received-Millis";
        public final String a;
        public final p9 b;
        public final String c;
        public final x9 d;
        public final int e;
        public final String f;
        public final p9 g;

        @Nullable
        public final o9 h;
        public final long i;
        public final long j;

        public e(ba baVar) {
            this.a = baVar.H().k().toString();
            this.b = ob.e(baVar);
            this.c = baVar.H().h();
            this.d = baVar.F();
            this.e = baVar.w();
            this.f = baVar.B();
            this.g = baVar.y();
            this.h = baVar.x();
            this.i = baVar.I();
            this.j = baVar.G();
        }

        public e(fe feVar) throws IOException {
            try {
                jd jdVarA = ud.a(feVar);
                this.a = jdVarA.m();
                this.c = jdVarA.m();
                p9.a aVar = new p9.a();
                int iA = x8.a(jdVarA);
                for (int i = 0; i < iA; i++) {
                    aVar.b(jdVarA.m());
                }
                this.b = aVar.a();
                ub ubVarA = ub.a(jdVarA.m());
                this.d = ubVarA.a;
                this.e = ubVarA.b;
                this.f = ubVarA.c;
                p9.a aVar2 = new p9.a();
                int iA2 = x8.a(jdVarA);
                for (int i2 = 0; i2 < iA2; i2++) {
                    aVar2.b(jdVarA.m());
                }
                String str = k;
                String strC = aVar2.c(str);
                String str2 = l;
                String strC2 = aVar2.c(str2);
                aVar2.d(str);
                aVar2.d(str2);
                this.i = strC != null ? Long.parseLong(strC) : 0L;
                this.j = strC2 != null ? Long.parseLong(strC2) : 0L;
                this.g = aVar2.a();
                if (a()) {
                    String strM = jdVarA.m();
                    if (strM.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strM + "\"");
                    }
                    this.h = o9.a(!jdVarA.f() ? ea.a(jdVarA.m()) : ea.SSL_3_0, d9.a(jdVarA.m()), a(jdVarA), a(jdVarA));
                } else {
                    this.h = null;
                }
            } finally {
                feVar.close();
            }
        }

        private List<Certificate> a(jd jdVar) throws IOException {
            int iA = x8.a(jdVar);
            if (iA == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance(com.huawei.hms.feature.dynamic.f.e.b);
                ArrayList arrayList = new ArrayList(iA);
                for (int i = 0; i < iA; i++) {
                    String strM = jdVar.m();
                    hd hdVar = new hd();
                    hdVar.b(kd.a(strM));
                    arrayList.add(certificateFactory.generateCertificate(hdVar.l()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        private void a(id idVar, List<Certificate> list) throws IOException {
            try {
                idVar.b(list.size()).writeByte(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    idVar.a(kd.e(list.get(i).getEncoded()).c()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        private boolean a() {
            return this.a.startsWith("https://");
        }

        public ba a(ra.f fVar) {
            String strA = this.g.a("Content-Type");
            String strA2 = this.g.a("Content-Length");
            return new ba.a().a(new z9.a().c(this.a).a(this.c, (aa) null).a(this.b).a()).a(this.d).a(this.e).a(this.f).a(this.g).a(new d(fVar, strA, strA2)).a(this.h).b(this.i).a(this.j).a();
        }

        public void a(ra.d dVar) throws IOException {
            id idVarA = ud.a(dVar.a(0));
            idVarA.a(this.a).writeByte(10);
            idVarA.a(this.c).writeByte(10);
            idVarA.b(this.b.d()).writeByte(10);
            int iD = this.b.d();
            for (int i = 0; i < iD; i++) {
                idVarA.a(this.b.a(i)).a(": ").a(this.b.b(i)).writeByte(10);
            }
            idVarA.a(new ub(this.d, this.e, this.f).toString()).writeByte(10);
            idVarA.b(this.g.d() + 2).writeByte(10);
            int iD2 = this.g.d();
            for (int i2 = 0; i2 < iD2; i2++) {
                idVarA.a(this.g.a(i2)).a(": ").a(this.g.b(i2)).writeByte(10);
            }
            idVarA.a(k).a(": ").b(this.i).writeByte(10);
            idVarA.a(l).a(": ").b(this.j).writeByte(10);
            if (a()) {
                idVarA.writeByte(10);
                idVarA.a(this.h.a().a()).writeByte(10);
                a(idVarA, this.h.d());
                a(idVarA, this.h.b());
                idVarA.a(this.h.f().b()).writeByte(10);
            }
            idVarA.close();
        }

        public boolean a(z9 z9Var, ba baVar) {
            return this.a.equals(z9Var.k().toString()) && this.c.equals(z9Var.h()) && ob.a(baVar, this.b, z9Var);
        }
    }

    public x8(File file, long j2) {
        this(file, j2, kc.a);
    }

    public x8(File file, long j2, kc kcVar) {
        this.a = new a();
        this.b = ra.a(kcVar, file, h, 2, j2);
    }

    public static int a(jd jdVar) throws IOException {
        try {
            long jP = jdVar.p();
            String strM = jdVar.m();
            if (jP < 0 || jP > 2147483647L || !strM.isEmpty()) {
                throw new IOException("expected an int but was \"" + jP + strM + "\"");
            }
            return (int) jP;
        } catch (NumberFormatException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public static String a(s9 s9Var) {
        return kd.d(s9Var.toString()).g().e();
    }

    private void a(@Nullable ra.d dVar) {
        if (dVar != null) {
            try {
                dVar.a();
            } catch (IOException unused) {
            }
        }
    }

    public synchronized int A() {
        return this.g;
    }

    public long B() throws IOException {
        return this.b.A();
    }

    public synchronized void C() {
        this.f++;
    }

    public Iterator<String> D() throws IOException {
        return new b();
    }

    public synchronized int E() {
        return this.d;
    }

    public synchronized int F() {
        return this.c;
    }

    @Nullable
    public ba a(z9 z9Var) {
        try {
            ra.f fVarC = this.b.c(a(z9Var.k()));
            if (fVarC == null) {
                return null;
            }
            try {
                e eVar = new e(fVarC.e(0));
                ba baVarA = eVar.a(fVarC);
                if (eVar.a(z9Var, baVarA)) {
                    return baVarA;
                }
                la.a(baVarA.s());
                return null;
            } catch (IOException unused) {
                la.a(fVarC);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Nullable
    public pa a(ba baVar) {
        ra.d dVarB;
        String strH = baVar.H().h();
        if (pb.a(baVar.H().h())) {
            try {
                b(baVar.H());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!strH.equals("GET") || ob.c(baVar)) {
            return null;
        }
        e eVar = new e(baVar);
        try {
            dVarB = this.b.b(a(baVar.H().k()));
            if (dVarB == null) {
                return null;
            }
            try {
                eVar.a(dVarB);
                return new c(dVarB);
            } catch (IOException unused2) {
                a(dVarB);
                return null;
            }
        } catch (IOException unused3) {
            dVarB = null;
        }
    }

    public void a(ba baVar, ba baVar2) {
        ra.d dVarS;
        e eVar = new e(baVar2);
        try {
            dVarS = ((d) baVar.s()).b.s();
            if (dVarS != null) {
                try {
                    eVar.a(dVarS);
                    dVarS.c();
                } catch (IOException unused) {
                    a(dVarS);
                }
            }
        } catch (IOException unused2) {
            dVarS = null;
        }
    }

    public synchronized void a(qa qaVar) {
        this.g++;
        if (qaVar.a != null) {
            this.e++;
        } else if (qaVar.b != null) {
            this.f++;
        }
    }

    public void b(z9 z9Var) throws IOException {
        this.b.d(a(z9Var.k()));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.b.flush();
    }

    public void s() throws IOException {
        this.b.s();
    }

    public File t() {
        return this.b.u();
    }

    public void u() throws IOException {
        this.b.t();
    }

    public synchronized int v() {
        return this.f;
    }

    public void w() throws IOException {
        this.b.w();
    }

    public boolean x() {
        return this.b.x();
    }

    public long y() {
        return this.b.v();
    }

    public synchronized int z() {
        return this.e;
    }
}

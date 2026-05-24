package com.huawei.hms.network.embedded;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import com.huawei.hms.framework.common.Utils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.network.embedded.d2;
import com.huawei.hms.network.embedded.x2;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public class y1 {
    public static final String A = "airoute_conf";
    public static final String B = "launch_used_domain";
    public static final long C = 300000;
    public static final long D = 120000;
    public static volatile y1 E = null;
    public static final int F = 0;
    public static final int G = 1;
    public static final int H = 4;
    public static final int I = 16;
    public static final String w = "DNManager";
    public static final String x = "DNS_DNManager";
    public static final int y = 5;
    public static final int z = 3;
    public String[] b;
    public x2.c i;
    public Context j;
    public q2 k;
    public s2 l;
    public final LinkedHashSet<String> a = new LinkedHashSet<>(5);
    public final PLSharedPreferences c = new PLSharedPreferences(ContextHolder.getAppContext(), A);
    public volatile boolean d = false;
    public boolean e = false;
    public volatile boolean f = false;
    public final Object g = new Object();
    public final Object h = new Object();
    public t2 m = new t2();
    public boolean n = true;
    public boolean o = false;
    public long p = 1300;
    public final ConcurrentHashMap<String, c2> q = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, g> r = new ConcurrentHashMap<>();
    public final ExecutorService s = ExecutorsUtils.newSingleThreadExecutor(x);
    public final ThreadLocal<Integer> t = new a();
    public final ThreadLocal<Long> u = new b();
    public final ThreadLocal<Integer> v = new c();

    public class a extends ThreadLocal<Integer> {
        public a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Integer initialValue() {
            return -1;
        }
    }

    public class b extends ThreadLocal<Long> {
        public b() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Long initialValue() {
            return Long.valueOf(Utils.getCurrentTime(true));
        }
    }

    public class c extends ThreadLocal<Integer> {
        public c() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Integer initialValue() {
            return 0;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (r2 r2Var : y1.this.l.a(new ArrayList(Arrays.asList(y1.this.l())))) {
                if (!TextUtils.isEmpty(r2Var.c())) {
                    f2.a(r2Var.c(), r2Var);
                }
            }
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ List b;

        public e(String str, List list) {
            this.a = str;
            this.b = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            try {
                if (y1.this.l(this.a)) {
                    return;
                }
                r2 r2VarA = f2.a(this.a);
                if (r2VarA == null) {
                    str = "the domainResult is empty from cache,and return";
                } else {
                    List<InetAddress> listA = d2.a(r2VarA.d());
                    if (listA.size() == 0 || this.b.size() == 0) {
                        str = "the address or list is empty,and return";
                    } else {
                        if (!this.b.contains(listA.get(0))) {
                            int iA = o0.a(listA.get(0), (InetAddress) this.b.get(0));
                            c2 c2Var = (c2) y1.this.q.get(this.a);
                            if (iA == 1) {
                                c2Var.a(2);
                                Logger.i(y1.w, "after checking the threshold, the dns_type: %d need to change, and the host is %s", Integer.valueOf(c2Var.d()), this.a);
                                return;
                            } else {
                                c2Var.a(Utils.getCurrentTime(true));
                                Logger.i(y1.w, "after checking the threshold, the dns_type: %d will use the origin status,the host is %s", Integer.valueOf(c2Var.d()), this.a);
                                return;
                            }
                        }
                        str = "the ip from local and the ip from dnkeeper is same,and return";
                    }
                }
                Logger.v(y1.w, str);
            } catch (ConcurrentModificationException unused) {
                Logger.i(y1.w, "dns and dnkeeper has exception with racing,and you need not care it");
            } catch (Throwable unused2) {
                Logger.v(y1.w, "dns and dnkeeper has throwable with racing,and you need not care it");
            }
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            s7 s7VarA;
            if (y1.this.l(this.a)) {
                return;
            }
            try {
                s6 s6VarF = s6.f();
                String str = this.a;
                s7VarA = s6VarF.a(str, d2.a(str, b2.j));
            } catch (UnknownHostException e) {
                Logger.w(y1.w, "Connect detect with UnknownHostException ", e);
                s7VarA = null;
            } catch (Throwable unused) {
                Logger.w(y1.w, "Connect detect with error ");
                s7VarA = null;
            }
            if (s7VarA != null && s7VarA.h() && s7VarA.b() < y1.this.p && y1.this.g() == 1) {
                y1.this.j(this.a);
            }
            HianalyticsBaseData hianalyticsBaseDataA = d2.a(s7VarA, y1.this.p);
            if (hianalyticsBaseDataA != null) {
                HianalyticsHelper.getInstance().executeReportHa(hianalyticsBaseDataA, d2.b.n);
            }
        }
    }

    public static class g {
        public String a;
        public int b = 0;

        public int a() {
            return this.b;
        }

        public void a(int i) {
            this.b = i;
        }

        public void a(String str) {
            this.a = str;
        }

        public String b() {
            return this.a;
        }
    }

    public class h implements Runnable {
        public h(Context context) {
        }

        @Override // java.lang.Runnable
        public void run() {
            o6.b().a(new z1());
            if (b2.b() == 0) {
                f2.d();
            }
            for (String str : y1.this.l()) {
                Logger.v(y1.w, "init dnsLazyUpdate domain: " + str);
                l2.a(str, "dns_init", 2);
            }
        }
    }

    public @interface i {
        public static final String a = "dns_init";
        public static final String b = "dns_prefecth";
        public static final String c = "dns_lazy_update";
        public static final String d = "dns_sync_query";
        public static final String e = "dns_network_change";
        public static final String f = "dns_file_load";
    }

    public @interface j {
        public static final int g = 0;
        public static final int h = 1;
        public static final int i = 2;
        public static final int j = 3;
    }

    private List<InetAddress> a(List<InetAddress> list) {
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            InetAddress inetAddress = list.get(i2);
            if (inetAddress.getAddress().length == 16) {
                arrayList3.add(inetAddress);
            } else if (inetAddress.getAddress().length == 4) {
                arrayList2.add(inetAddress);
            } else {
                Logger.w(w, "checkIpList is not IPv6 or IPv4");
            }
        }
        if (arrayList2.size() != 0 || arrayList3.size() != 0) {
            return b(arrayList2, arrayList3);
        }
        Logger.w(w, "checkIpList IPv6 and IPv4 are not available");
        return list;
    }

    private List<InetAddress> a(List<InetAddress> list, List<InetAddress> list2) {
        int iMax = Math.max(list.size(), list2.size());
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < iMax; i2++) {
            if (i2 < list.size()) {
                arrayList.add(list.get(i2));
            }
            if (i2 < list2.size()) {
                arrayList.add(list2.get(i2));
            }
        }
        return arrayList;
    }

    private void a(List<String> list, String str) {
        if (list == null || list.size() <= 0) {
            return;
        }
        g gVar = new g();
        gVar.a(list.get(0));
        a(str, gVar);
    }

    private List<InetAddress> b(List<InetAddress> list, List<InetAddress> list2) {
        List<InetAddress> list3;
        List<InetAddress> list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(list);
        arrayList.add(list2);
        List<List<InetAddress>> listA = o0.a(arrayList);
        if (this.n) {
            list3 = listA.get(1);
            list4 = listA.get(0);
        } else {
            list3 = listA.get(0);
            list4 = listA.get(1);
        }
        return a(list3, list4);
    }

    private void h(String str) {
        c2 c2Var = this.q.get(str);
        if (c2Var == null || c2Var.d() != 2) {
            return;
        }
        c2Var.a();
    }

    public static void i(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.w(w, "dnsPrefetch, domain is empty");
        } else {
            l2.a(str, i.b, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(java.lang.String r7) {
        /*
            r6 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L7
            return
        L7:
            com.huawei.hms.network.embedded.c2 r0 = r6.e(r7)
            if (r0 != 0) goto L12
            com.huawei.hms.network.embedded.c2 r0 = new com.huawei.hms.network.embedded.c2
            r0.<init>()
        L12:
            int r1 = r6.g()
            r2 = 3
            r3 = 1
            r4 = 2
            if (r1 == r3) goto L41
            if (r1 == r4) goto L38
            if (r1 == r2) goto L20
            goto L48
        L20:
            com.huawei.hms.network.embedded.s2 r2 = r6.e()
            if (r2 == 0) goto L48
            com.huawei.hms.network.embedded.s2 r2 = r6.e()
            com.huawei.hms.network.embedded.t2 r2 = r2.b()
            java.lang.String r2 = r2.b()
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L48
        L38:
            long r4 = com.huawei.hms.framework.common.Utils.getCurrentTime(r3)
            r0.a(r4)
            r2 = r3
            goto L49
        L41:
            boolean r3 = r6.i()
            if (r3 == 0) goto L48
            goto L49
        L48:
            r2 = r4
        L49:
            r6.e(r2)
            r0.a(r2)
            r6.a(r7, r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r7 = r2.append(r7)
            java.lang.String r2 = " switch resolve source, from: %s, to: %s"
            java.lang.StringBuilder r7 = r7.append(r2)
            java.lang.String r7 = r7.toString()
            java.lang.String r1 = r6.a(r1)
            int r0 = r0.d()
            java.lang.String r0 = r6.a(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}
            java.lang.String r1 = "DNManager"
            com.huawei.hms.framework.common.Logger.i(r1, r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.y1.j(java.lang.String):void");
    }

    public static y1 k() {
        if (E == null) {
            synchronized (y1.class) {
                if (E == null) {
                    E = new y1();
                }
            }
        }
        return E;
    }

    private void k(String str) {
        try {
            w2.a().a(new f(str));
        } catch (RejectedExecutionException e2) {
            Logger.w(w, "Execute connectTast reject ", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(String str) {
        String str2;
        c2 c2Var = this.q.get(str);
        if (c2Var == null) {
            str2 = "the dnsInfo is empty from map,and return";
        } else {
            if (Math.abs(Utils.getCurrentTime(true) - c2Var.b()) >= 300000) {
                Logger.v(w, "the dns change time is not in hibit period");
                return false;
            }
            str2 = "the dns change time is less than 5 min, and return";
        }
        Logger.w(w, str2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] l() {
        if (this.b == null) {
            this.b = this.c.getString(B, "").split(ContainerUtils.FIELD_DELIMITER);
        }
        String[] strArr = this.b;
        return (strArr.length == 1 && TextUtils.isEmpty(strArr[0])) ? new String[0] : (String[]) this.b.clone();
    }

    private void m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.h) {
            if (this.a.size() < 5 && !this.m.b().equalsIgnoreCase(str)) {
                this.a.add(str);
                this.c.edit().putString(B, ContainerUtils.toString(new LinkedList(this.a))).apply();
            }
        }
    }

    private boolean n(String str) {
        c2 c2Var = this.q.get(str);
        if (c2Var == null) {
            return false;
        }
        long jE = c2Var.e();
        long jAbs = Math.abs(Utils.getCurrentTime(true) - c2Var.c());
        if (jE > 3 && jAbs > 120000) {
            return true;
        }
        Logger.v(w, "domain = %s ,times = %d, and failure interval = %d", str, Long.valueOf(jE), Long.valueOf(jAbs));
        return false;
    }

    public String a(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? "Default" : b2.l : b2.j : b2.k;
    }

    public void a() {
        Logger.v(w, "Clear the related datas");
        SharedPreferences.Editor editorEdit = this.c.edit();
        if (editorEdit != null) {
            editorEdit.clear().commit();
            this.b = null;
            f2.b();
            Logger.v(w, "Clear the related datas successfully");
        }
    }

    public void a(long j2) {
        if (j2 > 0) {
            this.p = j2;
        }
    }

    public void a(Context context, q2 q2Var) {
        if (context == null) {
            Logger.e(w, "invalid parameter");
            return;
        }
        this.j = context.getApplicationContext();
        if (q2Var != null) {
            Logger.v(w, "enter DnsUtil.doRespone" + q2Var);
            this.k = q2Var;
        }
        if (this.d) {
            return;
        }
        synchronized (y1.class) {
            if (!this.d) {
                this.d = true;
                this.s.execute(new h(context));
            }
        }
    }

    public void a(x2.c cVar) {
        if (cVar == null) {
            return;
        }
        this.i = cVar;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.r.remove(str);
        h(str);
    }

    public void a(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c2 c2Var = this.q.get(str);
        if (c2Var == null) {
            c2Var = new c2();
        }
        c2Var.a(i2);
        this.q.put(str, c2Var);
    }

    public void a(String str, c2 c2Var) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.q.put(str, c2Var);
    }

    public void a(String str, g gVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.r.put(str, gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void a(String str, T t) {
        Logger.v(w, "enter DnsUtil.doResponse");
        if (TextUtils.isEmpty(str) || t == 0) {
            Logger.w(w, "invalid parameter");
            return;
        }
        int iA = t instanceof IOException ? e2.a((IOException) t) : t instanceof Integer ? e2.a(((Integer) t).intValue()) : 0;
        int iG = g();
        if (c() != null && iA != 0) {
            long currentTime = Utils.getCurrentTime(true);
            if (iG == 2 && s6.f().b(this.u.get().longValue(), currentTime) && !n(str)) {
                this.u.set(Long.valueOf(currentTime));
                Logger.i(w, "network has changed,and dns_type needn't change");
            } else {
                j(str);
            }
        }
        if (iA == 0) {
            a(str);
            return;
        }
        if (c() != null) {
            if (iG == 1) {
                c().a(str);
            }
            g gVarB = b(str);
            if (gVarB != null) {
                gVarB.a(iA);
            }
        }
    }

    public void a(boolean z2) {
        if (!z2) {
            this.e = false;
            return;
        }
        if (!this.d) {
            Logger.w(w, "RestClient or DNManager must init first");
            return;
        }
        if (!this.f) {
            synchronized (this.g) {
                if (!this.f) {
                    this.f = true;
                    if (this.l == null) {
                        this.l = new s2();
                    }
                    if (TextUtils.isEmpty(this.l.a())) {
                        Logger.w(w, "HttpDns baseUrl is null");
                        return;
                    }
                    this.s.execute(new d());
                }
            }
        }
        this.e = true;
    }

    public Context b() {
        return this.j;
    }

    public g b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.r.get(str);
    }

    public void b(int i2) {
        int i3 = i2 * 1000;
        if (i3 < 60000 || i3 >= 86400000) {
            Logger.w(w, "the ttl parameter invalid, set to default:600000");
            i3 = 600000;
        }
        b2.a(i3);
    }

    public void b(boolean z2) {
        this.n = z2;
    }

    public q2 c() {
        return this.k;
    }

    public List<InetAddress> c(String str) throws UnknownHostException {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        int iG = g();
        if (iG == 0) {
            iG = f(str);
        }
        Logger.i(w, str + " dns resolve source is %s first", a(iG));
        r2 r2VarA = iG != 1 ? f2.a(str) : null;
        if (d2.b(r2VarA)) {
            Logger.v(w, "cache is empty, sync query host: " + str);
            r2VarA = l2.a(str, iG);
        } else {
            Logger.i(w, str + " from cache result is: " + r2VarA);
        }
        if (!d2.b(r2VarA)) {
            List<String> listD = r2VarA.d();
            Logger.v(w, "Compound ips of %s:" + listD, str);
            a(listD, str);
            List<InetAddress> listA = d2.a(listD);
            if (!listA.isEmpty()) {
                d(r2VarA.a());
                e(r2VarA.e());
                if (iG == 1 && !i()) {
                    ArrayList arrayList = new ArrayList(listA);
                    if (this.o) {
                        Logger.v(w, "Begin do siteConnect");
                        k(str);
                    } else {
                        w2.a().a(new e(str, arrayList));
                    }
                }
                try {
                    return a(listA);
                } catch (ConcurrentModificationException e2) {
                    e = e2;
                    Logger.w(w, "the ai module has exception: %s ,and skip it", e.getClass().getName());
                    HianalyticsHelper.getInstance().reportException(e, "crash");
                    return listA;
                } catch (Throwable th) {
                    e = th;
                    Logger.w(w, "the ai module has throwable: %s ,and skip it", e.getClass().getName());
                    HianalyticsHelper.getInstance().reportException(e, "crash");
                    return listA;
                }
            }
        }
        return d2.b(str);
    }

    public void c(int i2) {
        q2 q2Var = this.k;
        if (q2Var != null) {
            q2Var.a(i2);
        }
    }

    public void c(boolean z2) {
        this.o = z2;
    }

    public x2.c d() {
        if (this.i == null) {
            this.i = x2.a(x2.a);
        }
        return this.i;
    }

    public String d(String str) {
        return a(f(str));
    }

    public void d(int i2) {
        this.t.set(Integer.valueOf(i2));
    }

    public c2 e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        c2 c2Var = this.q.get(str);
        if (c2Var == null) {
            c2Var = new c2();
            c2Var.a(i() ? 3 : 2);
            c2 c2VarPutIfAbsent = this.q.putIfAbsent(str, c2Var);
            if (c2VarPutIfAbsent != null) {
                return c2VarPutIfAbsent;
            }
        }
        return c2Var;
    }

    public s2 e() {
        return this.l;
    }

    public void e(int i2) {
        this.v.set(Integer.valueOf(i2));
    }

    public int f() {
        return this.t.get().intValue();
    }

    public int f(String str) {
        c2 c2VarE = e(str);
        if (c2VarE == null) {
            return 2;
        }
        return c2VarE.d();
    }

    public int g() {
        return this.v.get().intValue();
    }

    public void g(String str) {
        j();
        e(f(str));
        m(str);
    }

    public ThreadLocal<Long> h() {
        return this.u;
    }

    public boolean i() {
        return this.e;
    }

    public void j() {
        this.u.set(Long.valueOf(Utils.getCurrentTime(true)));
    }
}

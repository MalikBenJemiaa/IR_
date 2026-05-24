package com.huawei.hms.network.embedded;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.check.ProviderCheckUtil;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.common.hianalytics.InitReport;
import com.huawei.hms.network.embedded.p1;
import com.huawei.hms.network.inner.api.NetworkService;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import com.huawei.hms.network.inner.utils.CheckConfigUtils;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class o1 {
    public static final String i = "ConfigManager";
    public static final String j = "content://com.huawei.hms.contentprovider/com.huawei.hms.networkkit/remoteconfig";
    public static final String k = "retCode";
    public static final String l = "retDesc";
    public static final int m = 100301;
    public static final String n = "getConfig";
    public static final int o = 5000;
    public static final int p = 10000;
    public static final int q = 500;
    public static final String u = "_";
    public static final String x = "share_pre_config";
    public Map<String, r1> a;
    public Map<String, Object> b;
    public Map<String, Object> c;
    public String d;
    public String e;
    public ExecutorService f;
    public PLSharedPreferences g;
    public volatile CountDownLatch h;
    public static final String s = "profile_base";
    public static final String r = "profile_restful";
    public static final String t = "profile_filemanager";
    public static final List<String> v = Arrays.asList(s, r, t);
    public static final HashSet<String> w = new HashSet<>(Arrays.asList("core_switch_ai", "core_switch_dns", NetworkService.Constants.AI_IPSORT_SWITCH, "core_switch_netdiag", PolicyNetworkService.GlobalConstants.ENABLE_HTTPDNS, "core_enable_ipv6_preferred", "core_enable_site_detect", PolicyNetworkService.GlobalConstants.SITE_DETECT_THRESHOLD, PolicyNetworkService.GlobalConstants.ENABLE_DETECT_WITH_HTTP, PolicyNetworkService.GlobalConstants.HA_TAG, PolicyNetworkService.GlobalConstants.ENABLE_PRIVACY_POLICY, PolicyNetworkService.GlobalConstants.CONNECT_POOL_SIZE, PolicyNetworkService.GlobalConstants.CONNECT_KEEP_ALIVE_DURATION, PolicyNetworkService.ClientConstants.ENABLE_PLAINTEXT_URL_PATH, PolicyNetworkService.RequestConstants.CONNECT_TIMEOUT, p1.g.a, p1.g.b, p1.g.c, p1.d, NetworkService.Constants.AI_CONNECTTIMEOUT_SWITCH, NetworkService.Constants.AI_CONNECTTIMEOUT_THRESHOLD, "ai_ping_enable", "ai_ping_minthreshold", "ai_ping_nat", PolicyNetworkService.QuicConstants.QUICHINT, PolicyNetworkService.QuicConstants.MODULE_NAME, PolicyNetworkService.GlobalConstants.ENABLE_ALLLINK_DELAY_ANALYSIS));

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v1.values().length];
            a = iArr;
            try {
                iArr[v1.RESTFUL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[v1.FILE_MANAGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class b implements Runnable {
        public final n1 a;

        public b(n1 n1Var) {
            this.a = n1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            Logger.v(o1.i, "remote config sdk report data to aiops is: %s", new JSONObject(this.a.get()));
            HianalyticsHelper.getInstance().onEvent(this.a.get(), n1.b);
        }
    }

    public static class c {
        public static o1 a = new o1(null);
    }

    public class d implements Runnable {
        public Context a;

        public d(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    o1.this.b(this.a);
                } catch (Exception unused) {
                    Logger.e(o1.i, "updateConfigs has an exception");
                }
            } finally {
                o1.this.h.countDown();
            }
        }
    }

    public o1() {
        this.f = ExecutorsUtils.newSingleThreadExecutor(i);
        this.c = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.a = concurrentHashMap;
        concurrentHashMap.put(s, new s1(q1.REMOTE_AGC));
        this.a.put(r, new u1(q1.REMOTE_AGC));
        this.a.put(t, new t1(q1.REMOTE_AGC));
    }

    public /* synthetic */ o1(a aVar) {
        this();
    }

    private Object a(String str, v1 v1Var) {
        int i2 = a.a[v1Var.ordinal()];
        if (i2 == 1) {
            return this.a.get(r).d() ? p1.b().a(str) : this.a.get(r).a(str);
        }
        if (i2 != 2) {
            return null;
        }
        return this.a.get(t).d() ? p1.b().a(str) : this.a.get(t).a(str);
    }

    private void a() {
        Object obj = this.b.get(PolicyNetworkService.RequestConstants.CONNECT_TIMEOUT);
        Object obj2 = this.b.get(PolicyNetworkService.RequestConstants.CONCURRENT_CONNECT_DELAY);
        if (obj == null || obj2 == null) {
            return;
        }
        int i2 = 10000;
        int iStringToInteger = StringUtils.stringToInteger(String.valueOf(obj), 10000);
        int i3 = 500;
        int iStringToInteger2 = StringUtils.stringToInteger(String.valueOf(obj2), 500);
        if (iStringToInteger2 >= iStringToInteger) {
            Logger.d(i, "concurrent_connect_delay :" + iStringToInteger2 + ",is not less than connect_timeout: " + iStringToInteger + ",reset the two values to the default values");
        } else {
            i2 = iStringToInteger;
            i3 = iStringToInteger2;
        }
        this.b.put(PolicyNetworkService.RequestConstants.CONNECT_TIMEOUT, Integer.valueOf(i2));
        this.b.put(PolicyNetworkService.RequestConstants.CONCURRENT_CONNECT_DELAY, Integer.valueOf(i3));
    }

    private void a(Bundle bundle) {
        n1 n1Var = new n1();
        n1Var.put("error_code", bundle.getInt(k));
        n1Var.put("error_message", bundle.getString(l));
        n1Var.put("config_version", bundle.getString("core_configversion"));
        InitReport.reportWhenInit(new b(n1Var));
        Logger.d(i, "add to init report ConfigHianalyticsData：" + n1Var.toString());
    }

    private void a(Bundle bundle, String str) {
        Logger.d(i, "updateConfigs profileName: %s", str);
        r1 r1Var = this.a.get(str);
        Object obj = bundle.get(str);
        if (obj instanceof String) {
            a(r1Var, (String) obj);
        } else {
            Logger.w(i, "obj is not String");
        }
    }

    private void a(r1 r1Var, String str) {
        Object obj;
        Logger.d(i, "parseJsonStr: %s", str);
        JSONObject jSONObjectD = d(str);
        if (jSONObjectD != null) {
            Iterator<String> itKeys = jSONObjectD.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    obj = jSONObjectD.get(next);
                } catch (JSONException e) {
                    Logger.e(i, "JSONException: %s", e.getMessage());
                    obj = null;
                }
                if (next.startsWith(p1.a)) {
                    next = next.substring(11);
                }
                if (CheckConfigUtils.checkIsCorrect(next, obj)) {
                    r1Var.a(next, obj);
                    Logger.d(i, "put key: %s, value: %s", next, obj);
                }
            }
        }
    }

    private Object b(String str) {
        Map<String, Object> map = this.c;
        if (map != null && map.size() > 0 && this.c.containsKey(str)) {
            return this.c.get(str);
        }
        Logger.d(i, str + ", use the default value");
        return p1.b().a(str);
    }

    private Object b(String str, v1 v1Var) {
        Object objA = a(str, v1Var);
        return objA == null ? p1.b().a(str) : objA;
    }

    private void b() {
        for (String str : v) {
            r1 r1Var = this.a.get(str);
            Map<String, Object> mapA = r1Var.a();
            Object obj = mapA.get(PolicyNetworkService.RequestConstants.CONNECT_TIMEOUT);
            Object obj2 = mapA.get(PolicyNetworkService.RequestConstants.CONCURRENT_CONNECT_DELAY);
            if (obj != null && obj2 != null) {
                int i2 = 10000;
                int iStringToInteger = StringUtils.stringToInteger(String.valueOf(obj), 10000);
                int i3 = 500;
                int iStringToInteger2 = StringUtils.stringToInteger(String.valueOf(obj2), 500);
                if (iStringToInteger2 >= iStringToInteger) {
                    Logger.d(i, "concurrent_connect_delay :" + iStringToInteger2 + ",is not less than connect_timeout: " + iStringToInteger + ",reset the two values to the default values");
                } else {
                    i3 = iStringToInteger2;
                    i2 = iStringToInteger;
                }
                r1Var.a(PolicyNetworkService.RequestConstants.CONNECT_TIMEOUT, Integer.valueOf(i2));
                r1Var.a(PolicyNetworkService.RequestConstants.CONCURRENT_CONNECT_DELAY, Integer.valueOf(i3));
            }
            this.a.put(str, r1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context) {
        Bundle bundle;
        Bundle bundle2;
        Bundle bundleA = a(context, n, this.d, null);
        if (bundleA == null || bundleA.size() == 0) {
            Logger.i(i, "remoteConfigs is null");
            this.h.countDown();
            return;
        }
        for (String str : p1.b().a()) {
            Object obj = bundleA.get(str);
            if (obj != null && CheckConfigUtils.checkIsCorrect(str, obj)) {
                this.b.put(str, obj);
                Logger.d(i, "put independentConfigs key: %s, value: %s", str, obj);
            }
        }
        if (!e()) {
            Map<String, Object> map = this.b;
            if (map == null || map.size() == 0) {
                this.h.countDown();
                a(bundleA);
                return;
            }
            a();
            try {
                this.g.clear();
                for (String str2 : w) {
                    if (this.b.containsKey(str2)) {
                        this.g.putString(str2, String.valueOf(this.b.get(str2)));
                    }
                }
            } catch (RuntimeException unused) {
                Logger.e(i, "sharedPreferences put failed");
                bundle2 = new Bundle();
                bundle2.putInt(k, n1.h);
                bundle2.putString(l, "sharedPreferences put failed");
                a(bundle2);
            } catch (Exception unused2) {
                Logger.e(i, "sharedPreferences put failed");
                bundle2 = new Bundle();
                bundle2.putInt(k, n1.h);
                bundle2.putString(l, "sharedPreferences put failed");
                a(bundle2);
            }
            this.h.countDown();
            a(bundleA);
            return;
        }
        Iterator<String> it2 = v.iterator();
        while (it2.hasNext()) {
            a(bundleA, it2.next());
        }
        this.h.countDown();
        Map<String, r1> map2 = this.a;
        if (map2 != null && map2.size() > 0) {
            b();
            Map<String, Object> mapA = this.a.get(s).a();
            if (mapA != null && mapA.size() > 0) {
                try {
                    this.g.clear();
                    for (Map.Entry<String, Object> entry : mapA.entrySet()) {
                        this.g.putString(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                } catch (RuntimeException unused3) {
                    Logger.e(i, "sharedPreferences put failed");
                    bundle = new Bundle();
                    bundle.putInt(k, n1.h);
                    bundle.putString(l, "sharedPreferences put failed");
                    a(bundle);
                } catch (Exception unused4) {
                    Logger.e(i, "sharedPreferences put failed");
                    bundle = new Bundle();
                    bundle.putInt(k, n1.h);
                    bundle.putString(l, "sharedPreferences put failed");
                    a(bundle);
                }
            }
        }
        a(bundleA);
    }

    private int c() {
        String str = (String) this.b.get("core_configversion");
        if (str == null) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrSplit) {
            sb.append(str2);
        }
        return Integer.parseInt(sb.toString());
    }

    private Object c(String str) {
        Object obj = this.b.get(str);
        return obj != null ? obj : p1.b().a(str);
    }

    private Object c(String str, v1 v1Var) {
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        try {
            return d(lowerCase, v1Var);
        } catch (Exception unused) {
            Logger.e(i, "search configs occurs error, return default config");
            return p1.b().a(lowerCase);
        }
    }

    public static o1 d() {
        return c.a;
    }

    private Object d(String str, v1 v1Var) {
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        if (!v1.DEFAULT.name().equals(v1Var.name()) && this.h.getCount() > 0) {
            try {
                try {
                    if (!this.h.await(1L, TimeUnit.SECONDS)) {
                        Logger.w(i, "Wait timeout!");
                    }
                } catch (InterruptedException unused) {
                    Logger.e(i, "InterruptedException,countDownLatch await error !");
                }
            } finally {
                this.h.countDown();
            }
        }
        if (!TextUtils.equals("core_configversion", lowerCase) && e() && c() >= 100301) {
            return b(lowerCase, v1Var);
        }
        return c(lowerCase);
    }

    private JSONObject d(String str) {
        try {
            return TextUtils.isEmpty(str) ? new JSONObject() : new JSONObject(str);
        } catch (JSONException unused) {
            Logger.e(i, "call method stringToJson occur JSONException");
            return null;
        }
    }

    private boolean e() {
        Object objC = c(p1.e);
        if (objC instanceof String) {
            return Boolean.parseBoolean((String) objC);
        }
        if (objC instanceof Boolean) {
            return ((Boolean) objC).booleanValue();
        }
        return false;
    }

    public Bundle a(Context context, String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Uri uri = Uri.parse(j);
        if (!ProviderCheckUtil.isValid(uri)) {
            Logger.w(i, "package name is invalid");
            return null;
        }
        bundle.putString("hms_cp_bundle_key", "content://com.huawei.hms.networkkit");
        bundle.putString("appversion", this.e);
        try {
            return context.getContentResolver().call(uri, str, str2, bundle);
        } catch (RuntimeException unused) {
            Logger.e(i, "remote config base service kit not exist ");
            Bundle bundle2 = new Bundle();
            bundle2.putInt(k, n1.f);
            bundle2.putString(l, "cross process call failed");
            return bundle2;
        }
    }

    public Object a(String str) {
        v1 v1Var;
        if (str == null || str.length() == 0) {
            return null;
        }
        Logger.d(i, "getValue:" + str);
        if (str.contains("|")) {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length != 2) {
                return null;
            }
            if (TextUtils.equals(strArrSplit[0], PolicyNetworkService.ProfileConstants.RESTFUL)) {
                str = strArrSplit[1];
                v1Var = v1.RESTFUL;
            } else if (TextUtils.equals(strArrSplit[0], PolicyNetworkService.ProfileConstants.FILE_MANAGER)) {
                str = strArrSplit[1];
                v1Var = v1.FILE_MANAGER;
            } else {
                if (w.contains(str)) {
                    return b(str);
                }
                str = strArrSplit[1];
            }
            return c(str, v1Var);
        }
        if (w.contains(str)) {
            return b(str);
        }
        v1Var = v1.DEFAULT;
        return c(str, v1Var);
    }

    public void a(Context context) {
        String str;
        Bundle bundle;
        Map<String, ?> all;
        Context appContext = ContextHolder.getAppContext();
        String str2 = this.d;
        if (str2 == null || str2.length() == 0) {
            this.d = appContext != null ? appContext.getPackageName() : context.getPackageName();
        }
        Logger.i(i, "init :" + this.d);
        try {
            if (this.d != null && appContext != null) {
                this.e = appContext.getPackageManager().getPackageInfo(this.d, 0).versionName.replace(".", "_") + "_";
            }
        } catch (PackageManager.NameNotFoundException unused) {
            str = "get app version failed for NameNotFoundException";
            Logger.e(i, str);
        } catch (Exception unused2) {
            str = "get app version failed!";
            Logger.e(i, str);
        }
        p1.b();
        if (this.g == null) {
            this.g = new PLSharedPreferences(context, x);
        }
        try {
            all = this.g.getAll();
        } catch (RuntimeException unused3) {
            Logger.e(i, "sharedPreferences get failed");
            bundle = new Bundle();
            bundle.putInt(k, n1.g);
            bundle.putString(l, "sharedPreferences get failed");
            a(bundle);
            all = null;
        } catch (Exception unused4) {
            Logger.e(i, "sharedPreferences get failed");
            bundle = new Bundle();
            bundle.putInt(k, n1.g);
            bundle.putString(l, "sharedPreferences get failed");
            a(bundle);
            all = null;
        }
        if (all != null) {
            this.c.putAll(all);
        } else {
            Logger.i(i, "spMap is null");
        }
        if (this.h == null || this.h.getCount() == 0) {
            this.h = new CountDownLatch(1);
            this.f.execute(new d(context));
        }
    }
}

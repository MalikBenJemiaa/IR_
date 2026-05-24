package com.huawei.hms.network.embedded;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.ReflectionUtils;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.Utils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.hquic.HQUICException;
import com.huawei.hms.hquic.HQUICManager;
import com.huawei.hms.hquic.HQUICProvider;
import com.huawei.hms.network.base.util.HttpUtils;
import com.huawei.hms.network.embedded.p1;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.NetworkService;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.net.NetworkException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class h4 {
    public static final String H3 = "h3";
    public static final String QUIC = "quic";
    public static final String e = "CronetNegotiateManager";
    public static final String f = "";
    public static final String g = "org.chromium.net.CronetEngine";
    public static final String h = "com.huawei.hms.hquic.HQUICManager";
    public static final String i = "hquic_load";
    public static final int j = 0;
    public static final int k = 1;
    public static final int l = 2;
    public static final int m = 3;
    public static final int n = 5242880;
    public static final int o = 8192;
    public static final int p = 443;
    public static final int q = 10000910;
    public static final int r = 10000911;
    public static volatile h4 s = null;
    public static final int t = 1;
    public static final int u = 0;
    public volatile c c;
    public ConcurrentHashMap<String, n4> a = new ConcurrentHashMap<>();
    public int b = 0;
    public String d = null;

    public class a implements HQUICManager.HQUICInitCallback {
        public HQUICProvider a = new HQUICProvider(ContextHolder.getResourceContext());

        public a() {
        }

        private void a(int i) {
            h4.this.c.setLoadEndTime(Utils.getCurrentTime(false));
            if (a.class.getClassLoader() != null) {
                h4.this.c.setLoadSdkName(a.class.getClassLoader().getClass().getCanonicalName());
            } else {
                h4.this.c.setLoadSdkName(this.a.getName());
            }
            h4.this.c.setErrorCode(i);
            h4.this.c.setLoadSdkVersion(this.a.getVersion());
        }

        public void onFail(Exception exc) {
            StringBuilder sb;
            Logger.v(h4.e, "Init Quic Fail");
            h4.this.b = 3;
            if (!(exc instanceof HQUICException)) {
                if (exc instanceof IllegalArgumentException) {
                    sb = new StringBuilder("invalid argument, reason:");
                }
                h4.this.c.setLoadError(exc);
                a(h4.r);
                h4 h4Var = h4.this;
                h4Var.a(h4Var.c);
            }
            sb = new StringBuilder("Init Hms Quic Loader failed, reason:");
            Logger.i(h4.e, sb.append(exc.getMessage()).toString());
            h4.this.c.setLoadError(exc);
            a(h4.r);
            h4 h4Var2 = h4.this;
            h4Var2.a(h4Var2.c);
        }

        public void onSuccess() {
            Logger.v(h4.e, "Init Quic Success");
            h4.this.b = 2;
            a(h4.q);
            h4 h4Var = h4.this;
            h4Var.a(h4Var.c);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h4 h4Var = h4.this;
            h4Var.a(h4Var.c);
        }
    }

    public static final class c {
        public LinkedHashMap<String, String> a;
        public long b;
        public long c;
        public Exception d;
        public int e;
        public String f;
        public String g;

        public c() {
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
            this.a = linkedHashMap;
            linkedHashMap.put(HianalyticsBaseData.SDK_NAME, c0.I);
            this.a.put(HianalyticsBaseData.SDK_TYPE, "UxPP");
            this.a.put("sdk_version", "6.0.7.300");
        }

        public LinkedHashMap<String, String> finiInfo2HaMap() {
            this.a.put("error_code", String.valueOf(this.e));
            this.a.put("total_time", String.valueOf(getLoadTime()));
            this.a.put("req_start_time", String.valueOf(this.b));
            this.a.put("kit_provider", this.g);
            this.a.put("kit_version", this.f);
            Exception exc = this.d;
            if (exc != null) {
                this.a.put("exception_name", exc.getClass().getSimpleName());
                this.a.put("message", StringUtils.anonymizeMessage(this.d.getMessage()));
            }
            return this.a;
        }

        public long getLoadTime() {
            long j = this.c - this.b;
            if (j > 0) {
                return j;
            }
            return 0L;
        }

        public void setErrorCode(int i) {
            this.e = i;
        }

        public void setLoadEndTime(long j) {
            this.c = j;
        }

        public void setLoadError(Exception exc) {
            this.d = exc;
        }

        public void setLoadSdkName(String str) {
            this.g = str;
        }

        public void setLoadSdkVersion(String str) {
            this.f = str;
        }

        public void setLoadStartTime(long j) {
            this.b = j;
        }
    }

    private void a() {
        PolicyNetworkService policyNetworkService = NetworkKitInnerImpl.getInstance().getPolicyNetworkService(NetworkService.Constants.CONFIG_SERVICE);
        if (policyNetworkService == null) {
            return;
        }
        String string = policyNetworkService.getString("", PolicyNetworkService.QuicConstants.MODULE_NAME);
        this.d = string;
        Logger.i(e, "module name is %s", string);
        a aVar = new a();
        if (isHquicProviderSupportSelectQuic()) {
            HQUICManager.asyncInit(ContextHolder.getResourceContext(), this.d, aVar);
        } else {
            Logger.i(e, "not support select quic");
            HQUICManager.asyncInit(ContextHolder.getResourceContext(), aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c cVar) {
        if (HianalyticsHelper.getInstance().isEnableReportNoSeed(ContextHolder.getAppContext())) {
            HianalyticsHelper.getInstance().onEvent(cVar.finiInfo2HaMap(), i);
        } else {
            Logger.i(e, "HianalyticsHelper report disable");
        }
    }

    private void a(String str) {
        Logger.v(e, "the configInfo is %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("services");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject.getString(next);
                if (TextUtils.isEmpty(next) || TextUtils.isEmpty(string)) {
                    Logger.e(e, "config file has been broken.");
                } else {
                    int iStringToInteger = StringUtils.stringToInteger(string, -1);
                    if (iStringToInteger == 0) {
                        a(next, false, true);
                    } else if (iStringToInteger == 1) {
                        a(next, true, true);
                    }
                }
            }
            Logger.v(e, "loadConfigToCache is execute,and the map size is:%s---%s", Integer.valueOf(this.a.size()), this.a.keySet().toString());
        } catch (JSONException e2) {
            Logger.w(e, "parse JSON occur error.", e2);
        }
    }

    private void a(String str, boolean z, boolean z2) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "invalid argument";
        } else {
            try {
                URL url = new URL(!HttpUtils.isHttpUrl(str) ? "https://" + str : str);
                n4 n4Var = this.a.get(url.getHost());
                int port = url.getPort() == -1 ? p : url.getPort();
                if (n4Var == null || z2 || port != n4Var.getPort()) {
                    n4Var = new n4();
                    n4Var.setHost(url.getHost());
                    n4Var.setPort(port);
                    n4Var.setAlternatePort(port);
                    n4Var.setEnableQuic(z);
                    Logger.w(e, "QuicHit:" + n4Var);
                }
                this.a.put(n4Var.getHost(), n4Var);
                return;
            } catch (MalformedURLException unused) {
                str2 = "add QuicHit failed，please check domian format:" + str;
            }
        }
        Logger.e(e, str2);
    }

    public static h4 getInstance() {
        if (s == null) {
            synchronized (h4.class) {
                if (s == null) {
                    s = new h4();
                }
            }
        }
        return s;
    }

    public void addQuicHint(String str, boolean z) {
        a(str, z, false);
    }

    public void addQuicHint(List<String> list, boolean z) {
        if (list == null) {
            Logger.e(e, "invalid argument");
            return;
        }
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            addQuicHint(it2.next(), z);
        }
    }

    public String getAltSvcType() {
        return p1.b.a.equals(this.d) ? H3 : QUIC;
    }

    public ConcurrentHashMap<String, n4> getQuicHints() {
        return this.a;
    }

    public boolean isAvailable() {
        Logger.i(e, "initHmsQuicProviderState code is: " + this.b);
        return this.b == 2;
    }

    public Boolean isEnableQuic(String str, int i2) {
        boolean z;
        Logger.v(e, "isEnableQuic is execute,and the map is: %s", this.a.keySet().toString());
        n4 n4Var = this.a.get(str);
        if (n4Var != null && n4Var.getEnableQuic() && (i2 == -1 || i2 == n4Var.getPort())) {
            Logger.v(e, "use cronet and request");
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean isHquicProviderSupportSelectQuic() {
        return ReflectionUtils.checkCompatible(h, "asyncInit", Context.class, String.class, HQUICManager.HQUICInitCallback.class);
    }

    public boolean isSupportCronet() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            Logger.w(e, "the android version is lower[API%d] than API%d, disable quic", Integer.valueOf(i2), 26);
            return false;
        }
        try {
            Class.forName(g);
            return true;
        } catch (ClassNotFoundException e2) {
            Logger.w(e, "load network-quic CronetEngine class failed, exception:%s", e2.getClass().getSimpleName());
            return false;
        }
    }

    public void lazyInitHmsQuicLoader() {
        synchronized (this) {
            this.c = new c();
            this.c.setLoadStartTime(Utils.getCurrentTime(false));
            if (this.b != 0) {
                Logger.i(e, "run lazyInitHmsQuicLoader before");
            } else {
                try {
                    Class.forName(h);
                    this.b = 1;
                    a();
                } catch (ClassNotFoundException e2) {
                    Logger.w(e, "load com.huawei.hms.hquic.HQUICManagerclass failed, exception:%s", e2.getClass().getSimpleName());
                    this.b = 3;
                    this.c.setLoadEndTime(Utils.getCurrentTime(false));
                    this.c.setLoadError(e2);
                    this.c.setErrorCode(r);
                    HianalyticsHelper.getInstance().getReportExecutor().execute(new b());
                }
            }
        }
    }

    public void loadQuicConf() {
        PolicyNetworkService policyNetworkService = NetworkKitInnerImpl.getInstance().getPolicyNetworkService(NetworkService.Constants.CONFIG_SERVICE);
        if (policyNetworkService == null) {
            return;
        }
        String string = policyNetworkService.getString("", PolicyNetworkService.QuicConstants.QUICHINT);
        Logger.v(e, "quichint is %s", string);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        a(string);
    }

    public int mappingCronetErrorCode(Exception exc) {
        if (exc == null || !isAvailable() || !(exc instanceof NetworkException)) {
            return ExceptionCode.NETWORK_IO_EXCEPTION;
        }
        switch (((NetworkException) exc).getErrorCode()) {
            case 1:
                return ExceptionCode.UNABLE_TO_RESOLVE_HOST;
            case 2:
                return ExceptionCode.NETWORK_UNREACHABLE;
            case 3:
                return ExceptionCode.NETWORK_CHANGED;
            case 4:
                return ExceptionCode.SOCKET_READ_TIMEOUT;
            case 5:
                return ExceptionCode.SOCKET_CLOSE;
            case 6:
                return ExceptionCode.SOCKET_CONNECT_TIMEOUT;
            case 7:
                return ExceptionCode.CONNECTION_REFUSED;
            case 8:
                return ExceptionCode.CONNECTION_RESET;
            case 9:
                return ExceptionCode.ROUTE_FAILED;
            case 10:
                return ExceptionCode.PROTOCOL_ERROR;
            default:
                return ExceptionCode.UNEXPECTED_EOF;
        }
    }

    public void updateQuicHints(String str, int i2, boolean z) {
        if (str != null && !z) {
            this.a.remove(str);
        }
        if (str == null) {
            Logger.v(e, "host == null");
            return;
        }
        n4 n4Var = this.a.get(str);
        if (n4Var == null || !(i2 == -1 || i2 == n4Var.getPort())) {
            Logger.v(e, "server negotiate port is %d, but there is not compatible config or historical success record", Integer.valueOf(i2));
        } else {
            Logger.v(e, "the host:%s will use cronet next time", str);
            n4Var.setEnableQuic(z);
        }
        Logger.v(e, "updateQuicHints is execute,and the map is: %s", this.a.keySet().toString());
    }
}

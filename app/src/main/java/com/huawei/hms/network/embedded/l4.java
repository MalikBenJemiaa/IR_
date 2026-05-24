package com.huawei.hms.network.embedded;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.CreateFileUtil;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.embedded.i3;
import com.huawei.hms.network.embedded.p1;
import com.huawei.hms.network.httpclient.excutor.PolicyExecutor;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Executor;
import org.chromium.net.CronetEngine;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.impl.ImplVersion;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class l4 implements i3.a {
    public static final String f = "CronetRequestTaskFactory";
    public static final String g = "Cronet_RequestListener";
    public static final String h = "core_textTransmission";
    public static final String i = "core_smallPkt-fec";
    public static final String j = "NQPL";
    public static final String k = "SCC";
    public static final String l = "HW01,AKDU";
    public static final String m = "RACK,ARC3";
    public static final String n = "HW01,HW02,IFW9,PTOS,PVS1,PCCH,GA01,SPAS,SCC0";
    public static final int o = 0;
    public static final int p = 5;
    public static final String q = "STMP";
    public static final int r = 16;
    public static final int s = 300;
    public static final int t = 1000;
    public static final String u = ",";
    public static volatile l4 v;
    public String a = "";
    public f3 b;
    public CronetEngine c;
    public f4 d;
    public Executor e;

    public l4(Context context, PolicyExecutor policyExecutor) {
        if (context == null) {
            Logger.w(f, "the context is null,and the CronetRequestTaskFactory cann't been Initialized!");
        } else {
            a(context, policyExecutor);
        }
    }

    private void a(Context context, PolicyExecutor policyExecutor) {
        int iStringToInteger;
        try {
            ExperimentalCronetEngine.Builder builderEnableNetworkQualityEstimator = new ExperimentalCronetEngine.Builder(context).enableQuic(true).enableHttp2(true).enableNetworkQualityEstimator(true);
            if (ImplVersion.getApiLevel() >= 16) {
                builderEnableNetworkQualityEstimator.enableTextTransmission(Boolean.parseBoolean(policyExecutor.getValue("", h)));
            }
            for (Map.Entry<String, n4> entry : h4.getInstance().getQuicHints().entrySet()) {
                Logger.i(f, "the host of using quic is %s", entry.getKey());
                builderEnableNetworkQualityEstimator.addQuicHint(entry.getKey(), entry.getValue().getPort(), entry.getValue().getAlternatePort());
            }
            if (policyExecutor.getUserConfigValue(i).isEmpty() ? policyExecutor.getBoolean("", PolicyNetworkService.ClientConstants.SMALLPKT_FEC) : StringUtils.stringToBoolean(policyExecutor.getUserConfigValue(i), false)) {
                this.a = ",HW01,AKDU";
                long j2 = policyExecutor.getLong("", PolicyNetworkService.ClientConstants.SMALLPKT_FEC_INITIALLEVEL, 0L);
                StringBuilder sbAppend = new StringBuilder().append(this.a).append(",SCC");
                if (j2 < 0 || j2 > 5) {
                    j2 = 0;
                }
                this.a = sbAppend.append(j2).toString();
            }
            if (policyExecutor.getBoolean("", PolicyNetworkService.ClientConstants.ENABLE_PCC)) {
                this.a += ",HW01,HW02,IFW9,PTOS,PVS1,PCCH,GA01,SPAS,SCC0";
            }
            if (policyExecutor.getBoolean("", PolicyNetworkService.ClientConstants.REDUNDANT_ACK)) {
                this.a += ",RACK,ARC3";
            }
            String str = (p1.b.a.equals(policyExecutor.getString("", PolicyNetworkService.QuicConstants.MODULE_NAME)) && h4.getInstance().isHquicProviderSupportSelectQuic()) ? h4.H3 : "QUIC_VERSION_43";
            try {
                JSONObject jSONObjectPut = new JSONObject().put("connection_options", q + this.a).put("idle_connection_timeout_seconds", 300).put("migrate_sessions_on_network_change_v2", true).put("migrate_sessions_early_v2", true).put("quic_disable_tls_0rtt", true ^ policyExecutor.getBoolean("", PolicyNetworkService.ClientConstants.TLS_ZERO_RTT));
                jSONObjectPut.put("quic_version", str);
                JSONObject jSONObjectPut2 = new JSONObject().put("QUIC", jSONObjectPut);
                String value = policyExecutor.getValue("", PolicyNetworkService.ClientConstants.TRAFFIC_CLASS);
                if (!TextUtils.isEmpty(value) && (iStringToInteger = StringUtils.stringToInteger(value, -1)) >= 0 && iStringToInteger <= 255) {
                    jSONObjectPut2.put(y4.TRAFFIC_CLASS, iStringToInteger);
                }
                String string = policyExecutor.getString("", PolicyNetworkService.ClientConstants.STORAGE_PATH);
                if (a(string)) {
                    File file = new File(CreateFileUtil.getCanonicalPath(string) + "/cronet_cache");
                    if (file.exists() || file.mkdirs()) {
                        builderEnableNetworkQualityEstimator.setStoragePath(file.getCanonicalPath());
                        long j3 = policyExecutor.getLong("", PolicyNetworkService.ClientConstants.MAX_SERVER_CONFIGS_STORED_PROPERTIES, 0L);
                        if (j3 > 0 && j3 <= 1000) {
                            jSONObjectPut.put("max_server_configs_stored_in_properties", policyExecutor.getLong("", PolicyNetworkService.ClientConstants.MAX_SERVER_CONFIGS_STORED_PROPERTIES, 0L));
                        }
                    }
                } else {
                    Logger.i(f, "Storage file path is invalid.");
                }
                Logger.i(f, "QUIC options:" + jSONObjectPut2.toString());
                builderEnableNetworkQualityEstimator.setExperimentalOptions(jSONObjectPut2.toString());
            } catch (JSONException e) {
                Logger.e(f, "set QUIC options failed, exception:", e.getClass().getSimpleName());
            }
            this.c = builderEnableNetworkQualityEstimator.build();
            this.e = ExecutorsUtils.newSingleThreadExecutor(g);
            f4 f4Var = new f4(this.e);
            this.d = f4Var;
            ExperimentalCronetEngine experimentalCronetEngine = this.c;
            if (experimentalCronetEngine instanceof ExperimentalCronetEngine) {
                experimentalCronetEngine.addRequestFinishedListener(f4Var);
            }
        } catch (Throwable th) {
            this.c = null;
            Logger.i(f, "build CronetEngine failed, the reason:" + StringUtils.anonymizeMessage(th.getMessage()));
        }
    }

    private boolean a(String str) {
        File fileNewFile = CreateFileUtil.newFile(str);
        return fileNewFile != null && fileNewFile.exists() && fileNewFile.canWrite();
    }

    public static l4 getInstance(Context context, PolicyExecutor policyExecutor) {
        if (v == null) {
            synchronized (l4.class) {
                if (v == null) {
                    v = new l4(context, policyExecutor);
                }
            }
        }
        return v;
    }

    @Override // com.huawei.hms.network.embedded.i3.a
    public String getChannel() {
        return c3.TYPE_CRONET;
    }

    public f4 getCronetEventListener() {
        return this.d;
    }

    public boolean isAvailable() {
        return this.c != null;
    }

    @Override // com.huawei.hms.network.embedded.i3.a
    public i3 newTask() {
        return new k4(this.c, this);
    }
}

package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.hquic.HQUICProvider;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes4.dex */
public class o4 {
    public static final String a = "QuicStats";
    public static final Set<String> b = new HashSet(Arrays.asList(CmcdConfiguration.KEY_CONTENT_ID, "bytes_sent", "packets_sent", "packets_discarded", "bytes_received", "packets_received", "packets_processed", "bytes_retransmitted", "packets_retransmitted", "bytes_spuriously_retransmitted", "packets_spuriously_retransmitted", "packets_lost", "srtt_us", "estimated_bandwidth_bps", "is_fec_enabled", "current_fec_policy", "packet_loss_rate", "is_text_transmission_used", "tlp_count", "rto_count", "pto_count", "zero_rtt_mode", "attempted_zero_rtt", "zero_rtt_success", "zero_rtt_early_data_reason", "is_rack_enabled", "rack_count", "is_pcch_enabled"));
    public static final Set<String> c = new HashSet(Arrays.asList("fec_restored", "fec_actual_bytes_sent", "fec_actual_packets_sent", "fec_actual_bytes_received", "fec_actual_packets_received", "fec_bytes_sent", "fec_packets_send", "fec_packet_lost", "fec_frames_received", "fec_protected_packets_sent"));
    public static final String d = ",";
    public static final String e = ":";

    public static void collectQuicStats(y4 y4Var, k4 k4Var) {
        String str;
        String str2;
        UrlResponseInfo responseInfo = k4Var.getResponseInfo();
        if (responseInfo == null || TextUtils.isEmpty(responseInfo.getQuicStats())) {
            return;
        }
        String quicStats = responseInfo.getQuicStats();
        Logger.v(a, "Cronet urlResponseInfo.getQuicStats(): " + quicStats);
        y4Var.put("hquic_version", new HQUICProvider(ContextHolder.getResourceContext()).getVersion());
        boolean z = false;
        for (String str3 : quicStats.split(",")) {
            String[] strArrSplit = str3.split(":");
            if (strArrSplit.length == 2) {
                if (b.contains(strArrSplit[0])) {
                    if (strArrSplit[0].equals("is_fec_enabled") && strArrSplit[1].equals("1")) {
                        z = true;
                    }
                    str = strArrSplit[0];
                    str2 = strArrSplit[1];
                } else if (z && c.contains(strArrSplit[0])) {
                    str = strArrSplit[0];
                    str2 = strArrSplit[1];
                }
                y4Var.put(str, str2);
            }
        }
    }
}

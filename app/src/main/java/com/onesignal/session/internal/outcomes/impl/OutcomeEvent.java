package com.onesignal.session.internal.outcomes.impl;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.onesignal.notifications.internal.bundle.impl.NotificationBundleProcessor;
import com.onesignal.session.internal.influence.InfluenceType;
import com.onesignal.session.internal.outcomes.IOutcomeEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OutcomeEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020\u0007H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\n\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006#"}, d2 = {"Lcom/onesignal/session/internal/outcomes/impl/OutcomeEvent;", "Lcom/onesignal/session/internal/outcomes/IOutcomeEvent;", "session", "Lcom/onesignal/session/internal/influence/InfluenceType;", "notificationIds", "Lorg/json/JSONArray;", "name", "", "timestamp", "", "sessionTime", "weight", "", "(Lcom/onesignal/session/internal/influence/InfluenceType;Lorg/json/JSONArray;Ljava/lang/String;JJF)V", "getName", "()Ljava/lang/String;", "getNotificationIds", "()Lorg/json/JSONArray;", "getSession", "()Lcom/onesignal/session/internal/influence/InfluenceType;", "getSessionTime", "()J", "getTimestamp", "getWeight", "()F", "equals", "", NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST, "", "hashCode", "", "toJSONObject", "Lorg/json/JSONObject;", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "com.onesignal.core"}, k = 1, mv = {1, 7, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class OutcomeEvent implements IOutcomeEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String NOTIFICATION_IDS = "notification_ids";
    private static final String OUTCOME_ID = "id";
    private static final String SESSION = "session";
    private static final String SESSION_TIME = "session_time";
    private static final String TIMESTAMP = "timestamp";
    private static final String WEIGHT = "weight";
    private final String name;
    private final JSONArray notificationIds;
    private final InfluenceType session;
    private final long sessionTime;
    private final long timestamp;
    private final float weight;

    public OutcomeEvent(InfluenceType session, JSONArray jSONArray, String name, long j, long j2, float f) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(name, "name");
        this.session = session;
        this.notificationIds = jSONArray;
        this.name = name;
        this.timestamp = j;
        this.sessionTime = j2;
        this.weight = f;
    }

    @Override // com.onesignal.session.internal.outcomes.IOutcomeEvent
    public InfluenceType getSession() {
        return this.session;
    }

    @Override // com.onesignal.session.internal.outcomes.IOutcomeEvent
    public JSONArray getNotificationIds() {
        return this.notificationIds;
    }

    @Override // com.onesignal.session.internal.outcomes.IOutcomeEvent
    public String getName() {
        return this.name;
    }

    @Override // com.onesignal.session.internal.outcomes.IOutcomeEvent
    public long getTimestamp() {
        return this.timestamp;
    }

    @Override // com.onesignal.session.internal.outcomes.IOutcomeEvent
    public long getSessionTime() {
        return this.sessionTime;
    }

    @Override // com.onesignal.session.internal.outcomes.IOutcomeEvent
    public float getWeight() {
        return this.weight;
    }

    public final JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("session", getSession());
        jSONObject.put("notification_ids", getNotificationIds());
        jSONObject.put("id", getName());
        jSONObject.put("timestamp", getTimestamp());
        jSONObject.put("session_time", getSessionTime());
        jSONObject.put("weight", Float.valueOf(getWeight()));
        return jSONObject;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o != null && Intrinsics.areEqual(getClass(), o.getClass())) {
            OutcomeEvent outcomeEvent = (OutcomeEvent) o;
            if (getSession() == outcomeEvent.getSession() && Intrinsics.areEqual(getNotificationIds(), outcomeEvent.getNotificationIds()) && Intrinsics.areEqual(getName(), outcomeEvent.getName()) && getTimestamp() == outcomeEvent.getTimestamp() && getSessionTime() == outcomeEvent.getSessionTime() && getWeight() == outcomeEvent.getWeight()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Object[] objArr = {getSession(), getNotificationIds(), getName(), Long.valueOf(getTimestamp()), Long.valueOf(getSessionTime()), Float.valueOf(getWeight())};
        int iHashCode = 1;
        for (int i = 0; i < 6; i++) {
            Object obj = objArr[i];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public String toString() {
        return "OutcomeEvent{session=" + getSession() + ", notificationIds=" + getNotificationIds() + ", name='" + getName() + "', timestamp=" + getTimestamp() + ", sessionTime=" + getSessionTime() + ", weight=" + getWeight() + '}';
    }

    /* JADX INFO: compiled from: OutcomeEvent.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/onesignal/session/internal/outcomes/impl/OutcomeEvent$Companion;", "", "()V", "NOTIFICATION_IDS", "", "OUTCOME_ID", "SESSION", "SESSION_TIME", "TIMESTAMP", "WEIGHT", "fromOutcomeEventParamstoOutcomeEvent", "Lcom/onesignal/session/internal/outcomes/impl/OutcomeEvent;", "outcomeEventParams", "Lcom/onesignal/session/internal/outcomes/impl/OutcomeEventParams;", "com.onesignal.core"}, k = 1, mv = {1, 7, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.onesignal.session.internal.outcomes.impl.OutcomeEvent fromOutcomeEventParamstoOutcomeEvent(com.onesignal.session.internal.outcomes.impl.OutcomeEventParams r12) {
            /*
                r11 = this;
                java.lang.String r0 = "outcomeEventParams"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                com.onesignal.session.internal.influence.InfluenceType r0 = com.onesignal.session.internal.influence.InfluenceType.UNATTRIBUTED
                com.onesignal.session.internal.outcomes.impl.OutcomeSource r1 = r12.getOutcomeSource()
                if (r1 == 0) goto L7b
                com.onesignal.session.internal.outcomes.impl.OutcomeSource r1 = r12.getOutcomeSource()
                com.onesignal.session.internal.outcomes.impl.OutcomeSourceBody r2 = r1.getDirectBody()
                if (r2 == 0) goto L46
                com.onesignal.session.internal.outcomes.impl.OutcomeSourceBody r2 = r1.getDirectBody()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                org.json.JSONArray r2 = r2.getNotificationIds()
                if (r2 == 0) goto L46
                com.onesignal.session.internal.outcomes.impl.OutcomeSourceBody r2 = r1.getDirectBody()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                org.json.JSONArray r2 = r2.getNotificationIds()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                int r2 = r2.length()
                if (r2 <= 0) goto L46
                com.onesignal.session.internal.influence.InfluenceType r0 = com.onesignal.session.internal.influence.InfluenceType.DIRECT
                com.onesignal.session.internal.outcomes.impl.OutcomeSourceBody r1 = r1.getDirectBody()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                org.json.JSONArray r1 = r1.getNotificationIds()
                goto L7c
            L46:
                com.onesignal.session.internal.outcomes.impl.OutcomeSourceBody r2 = r1.getIndirectBody()
                if (r2 == 0) goto L7b
                com.onesignal.session.internal.outcomes.impl.OutcomeSourceBody r2 = r1.getIndirectBody()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                org.json.JSONArray r2 = r2.getNotificationIds()
                if (r2 == 0) goto L7b
                com.onesignal.session.internal.outcomes.impl.OutcomeSourceBody r2 = r1.getIndirectBody()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                org.json.JSONArray r2 = r2.getNotificationIds()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                int r2 = r2.length()
                if (r2 <= 0) goto L7b
                com.onesignal.session.internal.influence.InfluenceType r0 = com.onesignal.session.internal.influence.InfluenceType.INDIRECT
                com.onesignal.session.internal.outcomes.impl.OutcomeSourceBody r1 = r1.getIndirectBody()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                org.json.JSONArray r1 = r1.getNotificationIds()
                goto L7c
            L7b:
                r1 = 0
            L7c:
                r3 = r0
                r4 = r1
                com.onesignal.session.internal.outcomes.impl.OutcomeEvent r2 = new com.onesignal.session.internal.outcomes.impl.OutcomeEvent
                java.lang.String r5 = r12.getOutcomeId()
                long r6 = r12.getTimestamp()
                long r8 = r12.getSessionTime()
                float r10 = r12.getWeight()
                r2.<init>(r3, r4, r5, r6, r8, r10)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.session.internal.outcomes.impl.OutcomeEvent.Companion.fromOutcomeEventParamstoOutcomeEvent(com.onesignal.session.internal.outcomes.impl.OutcomeEventParams):com.onesignal.session.internal.outcomes.impl.OutcomeEvent");
        }
    }
}

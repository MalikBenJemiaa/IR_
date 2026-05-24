package com.onesignal.inAppMessages.internal.triggers.impl;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.onesignal.common.events.EventProducer;
import com.onesignal.common.events.IEventNotifier;
import com.onesignal.core.internal.time.ITime;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.inAppMessages.internal.Trigger;
import com.onesignal.inAppMessages.internal.state.InAppStateService;
import com.onesignal.inAppMessages.internal.triggers.ITriggerHandler;
import com.onesignal.session.internal.session.ISessionService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicTriggerController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017J \u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001aH\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0002H\u0016J\u0010\u0010$\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/onesignal/inAppMessages/internal/triggers/impl/DynamicTriggerController;", "Lcom/onesignal/common/events/IEventNotifier;", "Lcom/onesignal/inAppMessages/internal/triggers/ITriggerHandler;", "_state", "Lcom/onesignal/inAppMessages/internal/state/InAppStateService;", "_session", "Lcom/onesignal/session/internal/session/ISessionService;", "_time", "Lcom/onesignal/core/internal/time/ITime;", "(Lcom/onesignal/inAppMessages/internal/state/InAppStateService;Lcom/onesignal/session/internal/session/ISessionService;Lcom/onesignal/core/internal/time/ITime;)V", "events", "Lcom/onesignal/common/events/EventProducer;", "getEvents", "()Lcom/onesignal/common/events/EventProducer;", "hasSubscribers", "", "getHasSubscribers", "()Z", "scheduledMessages", "", "", "dynamicTriggerShouldFire", "trigger", "Lcom/onesignal/inAppMessages/internal/Trigger;", "evaluateTimeIntervalWithOperator", "timeInterval", "", "currentTimeInterval", "operator", "Lcom/onesignal/inAppMessages/internal/Trigger$OSTriggerOperator;", "roughlyEqual", "left", TtmlNode.RIGHT, "subscribe", "", "handler", "unsubscribe", "Companion", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 7, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class DynamicTriggerController implements IEventNotifier<ITriggerHandler> {
    private static final long DEFAULT_LAST_IN_APP_TIME_AGO = 999999;
    private static final double REQUIRED_ACCURACY = 0.3d;
    private final ISessionService _session;
    private final InAppStateService _state;
    private final ITime _time;
    private final EventProducer<ITriggerHandler> events;
    private final List<String> scheduledMessages;

    /* JADX INFO: compiled from: DynamicTriggerController.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Trigger.OSTriggerKind.values().length];
            iArr[Trigger.OSTriggerKind.SESSION_TIME.ordinal()] = 1;
            iArr[Trigger.OSTriggerKind.TIME_SINCE_LAST_IN_APP.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Trigger.OSTriggerOperator.values().length];
            iArr2[Trigger.OSTriggerOperator.LESS_THAN.ordinal()] = 1;
            iArr2[Trigger.OSTriggerOperator.LESS_THAN_OR_EQUAL_TO.ordinal()] = 2;
            iArr2[Trigger.OSTriggerOperator.GREATER_THAN.ordinal()] = 3;
            iArr2[Trigger.OSTriggerOperator.GREATER_THAN_OR_EQUAL_TO.ordinal()] = 4;
            iArr2[Trigger.OSTriggerOperator.EQUAL_TO.ordinal()] = 5;
            iArr2[Trigger.OSTriggerOperator.NOT_EQUAL_TO.ordinal()] = 6;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public DynamicTriggerController(InAppStateService _state, ISessionService _session, ITime _time) {
        Intrinsics.checkNotNullParameter(_state, "_state");
        Intrinsics.checkNotNullParameter(_session, "_session");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this._state = _state;
        this._session = _session;
        this._time = _time;
        this.events = new EventProducer<>();
        this.scheduledMessages = new ArrayList();
    }

    public final EventProducer<ITriggerHandler> getEvents() {
        return this.events;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085 A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x0014, B:11:0x001e, B:27:0x0063, B:29:0x0085, B:36:0x009a, B:40:0x00a4, B:16:0x0034, B:20:0x003e, B:23:0x004a, B:25:0x0061, B:24:0x0055), top: B:46:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dynamicTriggerShouldFire(com.onesignal.inAppMessages.internal.Trigger r17) {
        /*
            r16 = this;
            r1 = r16
            java.lang.String r0 = "trigger"
            r2 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.Object r0 = r2.getValue()
            r7 = 0
            if (r0 != 0) goto L11
            return r7
        L11:
            java.util.List<java.lang.String> r8 = r1.scheduledMessages
            monitor-enter(r8)
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> Lb7
            boolean r0 = r0 instanceof java.lang.Number     // Catch: java.lang.Throwable -> Lb7
            if (r0 != 0) goto L1e
            monitor-exit(r8)
            return r7
        L1e:
            com.onesignal.inAppMessages.internal.Trigger$OSTriggerKind r0 = r2.getKind()     // Catch: java.lang.Throwable -> Lb7
            int[] r3 = com.onesignal.inAppMessages.internal.triggers.impl.DynamicTriggerController.WhenMappings.$EnumSwitchMapping$0     // Catch: java.lang.Throwable -> Lb7
            int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> Lb7
            r0 = r3[r0]     // Catch: java.lang.Throwable -> Lb7
            r9 = 1
            r10 = 0
            if (r0 == r9) goto L55
            r3 = 2
            if (r0 == r3) goto L34
            r12 = r10
            goto L63
        L34:
            com.onesignal.inAppMessages.internal.state.InAppStateService r0 = r1._state     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = r0.getInAppMessageIdShowing()     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto L3e
            monitor-exit(r8)
            return r7
        L3e:
            com.onesignal.inAppMessages.internal.state.InAppStateService r0 = r1._state     // Catch: java.lang.Throwable -> Lb7
            java.lang.Long r0 = r0.getLastTimeInAppDismissed()     // Catch: java.lang.Throwable -> Lb7
            if (r0 != 0) goto L4a
            r3 = 999999(0xf423f, double:4.94065E-318)
            goto L62
        L4a:
            com.onesignal.core.internal.time.ITime r3 = r1._time     // Catch: java.lang.Throwable -> Lb7
            long r3 = r3.getCurrentTimeMillis()     // Catch: java.lang.Throwable -> Lb7
            long r5 = r0.longValue()     // Catch: java.lang.Throwable -> Lb7
            goto L61
        L55:
            com.onesignal.core.internal.time.ITime r0 = r1._time     // Catch: java.lang.Throwable -> Lb7
            long r3 = r0.getCurrentTimeMillis()     // Catch: java.lang.Throwable -> Lb7
            com.onesignal.session.internal.session.ISessionService r0 = r1._session     // Catch: java.lang.Throwable -> Lb7
            long r5 = r0.getStartTime()     // Catch: java.lang.Throwable -> Lb7
        L61:
            long r3 = r3 - r5
        L62:
            r12 = r3
        L63:
            java.lang.String r0 = r2.getTriggerId()     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r3 = r2.getValue()     // Catch: java.lang.Throwable -> Lb7
            java.lang.Number r3 = (java.lang.Number) r3     // Catch: java.lang.Throwable -> Lb7
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Throwable -> Lb7
            double r3 = r3.doubleValue()     // Catch: java.lang.Throwable -> Lb7
            r5 = 1000(0x3e8, float:1.401E-42)
            double r5 = (double) r5     // Catch: java.lang.Throwable -> Lb7
            double r3 = r3 * r5
            long r14 = (long) r3     // Catch: java.lang.Throwable -> Lb7
            double r2 = (double) r14     // Catch: java.lang.Throwable -> Lb7
            double r4 = (double) r12     // Catch: java.lang.Throwable -> Lb7
            com.onesignal.inAppMessages.internal.Trigger$OSTriggerOperator r6 = r17.getOperatorType()     // Catch: java.lang.Throwable -> Lb7
            boolean r2 = r1.evaluateTimeIntervalWithOperator(r2, r4, r6)     // Catch: java.lang.Throwable -> Lb7
            if (r2 == 0) goto L93
            com.onesignal.common.events.EventProducer<com.onesignal.inAppMessages.internal.triggers.ITriggerHandler> r2 = r1.events     // Catch: java.lang.Throwable -> Lb7
            com.onesignal.inAppMessages.internal.triggers.impl.DynamicTriggerController$dynamicTriggerShouldFire$1$1 r3 = new com.onesignal.inAppMessages.internal.triggers.impl.DynamicTriggerController$dynamicTriggerShouldFire$1$1     // Catch: java.lang.Throwable -> Lb7
            r3.<init>()     // Catch: java.lang.Throwable -> Lb7
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3     // Catch: java.lang.Throwable -> Lb7
            r2.fire(r3)     // Catch: java.lang.Throwable -> Lb7
            monitor-exit(r8)
            return r9
        L93:
            long r14 = r14 - r12
            int r2 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r2 > 0) goto L9a
            monitor-exit(r8)
            return r7
        L9a:
            java.util.List<java.lang.String> r2 = r1.scheduledMessages     // Catch: java.lang.Throwable -> Lb7
            boolean r2 = r2.contains(r0)     // Catch: java.lang.Throwable -> Lb7
            if (r2 == 0) goto La4
            monitor-exit(r8)
            return r7
        La4:
            com.onesignal.inAppMessages.internal.triggers.impl.DynamicTriggerTimer r2 = com.onesignal.inAppMessages.internal.triggers.impl.DynamicTriggerTimer.INSTANCE     // Catch: java.lang.Throwable -> Lb7
            com.onesignal.inAppMessages.internal.triggers.impl.DynamicTriggerController$dynamicTriggerShouldFire$1$2 r3 = new com.onesignal.inAppMessages.internal.triggers.impl.DynamicTriggerController$dynamicTriggerShouldFire$1$2     // Catch: java.lang.Throwable -> Lb7
            r3.<init>()     // Catch: java.lang.Throwable -> Lb7
            java.util.TimerTask r3 = (java.util.TimerTask) r3     // Catch: java.lang.Throwable -> Lb7
            r2.scheduleTrigger(r3, r0, r14)     // Catch: java.lang.Throwable -> Lb7
            java.util.List<java.lang.String> r2 = r1.scheduledMessages     // Catch: java.lang.Throwable -> Lb7
            r2.add(r0)     // Catch: java.lang.Throwable -> Lb7
            monitor-exit(r8)
            return r7
        Lb7:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.triggers.impl.DynamicTriggerController.dynamicTriggerShouldFire(com.onesignal.inAppMessages.internal.Trigger):boolean");
    }

    private final boolean evaluateTimeIntervalWithOperator(double timeInterval, double currentTimeInterval, Trigger.OSTriggerOperator operator) {
        switch (WhenMappings.$EnumSwitchMapping$1[operator.ordinal()]) {
            case 1:
                return currentTimeInterval < timeInterval;
            case 2:
                return currentTimeInterval <= timeInterval || roughlyEqual(timeInterval, currentTimeInterval);
            case 3:
                return currentTimeInterval >= timeInterval;
            case 4:
                return currentTimeInterval >= timeInterval || roughlyEqual(timeInterval, currentTimeInterval);
            case 5:
                return roughlyEqual(timeInterval, currentTimeInterval);
            case 6:
                return !roughlyEqual(timeInterval, currentTimeInterval);
            default:
                Logging.error$default("Attempted to apply an invalid operator on a time-based in-app-message trigger: " + operator, null, 2, null);
                return false;
        }
    }

    private final boolean roughlyEqual(double left, double right) {
        return Math.abs(left - right) < REQUIRED_ACCURACY;
    }

    @Override // com.onesignal.common.events.IEventNotifier
    public void subscribe(ITriggerHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.events.subscribe(handler);
    }

    @Override // com.onesignal.common.events.IEventNotifier
    public void unsubscribe(ITriggerHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.events.unsubscribe(handler);
    }

    @Override // com.onesignal.common.events.IEventNotifier
    public boolean getHasSubscribers() {
        return this.events.getHasSubscribers();
    }
}

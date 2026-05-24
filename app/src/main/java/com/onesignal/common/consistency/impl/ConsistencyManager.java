package com.onesignal.common.consistency.impl;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.onesignal.common.consistency.RywData;
import com.onesignal.common.consistency.models.ICondition;
import com.onesignal.common.consistency.models.IConsistencyKeyEnum;
import com.onesignal.common.consistency.models.IConsistencyManager;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ConsistencyManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J!\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0012\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J)\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001aR(\u0010\u0003\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/onesignal/common/consistency/impl/ConsistencyManager;", "Lcom/onesignal/common/consistency/models/IConsistencyManager;", "()V", "conditions", "", "Lkotlin/Pair;", "Lcom/onesignal/common/consistency/models/ICondition;", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/onesignal/common/consistency/RywData;", "indexedTokens", "", "", "Lcom/onesignal/common/consistency/models/IConsistencyKeyEnum;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "checkConditionsAndComplete", "", "getRywDataFromAwaitableCondition", "condition", "(Lcom/onesignal/common/consistency/models/ICondition;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveConditionsWithID", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setRywData", Constants.KEY, "value", "(Ljava/lang/String;Lcom/onesignal/common/consistency/models/IConsistencyKeyEnum;Lcom/onesignal/common/consistency/RywData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "com.onesignal.core"}, k = 1, mv = {1, 7, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class ConsistencyManager implements IConsistencyManager {
    private final Mutex mutex = MutexKt.Mutex$default(false, 1, null);
    private final Map<String, Map<IConsistencyKeyEnum, RywData>> indexedTokens = new LinkedHashMap();
    private final List<Pair<ICondition, CompletableDeferred<RywData>>> conditions = new ArrayList();

    /* JADX INFO: renamed from: com.onesignal.common.consistency.impl.ConsistencyManager$getRywDataFromAwaitableCondition$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConsistencyManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.onesignal.common.consistency.impl.ConsistencyManager", f = "ConsistencyManager.kt", i = {0, 0, 0}, l = {100}, m = "getRywDataFromAwaitableCondition", n = {"this", "condition", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConsistencyManager.this.getRywDataFromAwaitableCondition(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.common.consistency.impl.ConsistencyManager$setRywData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConsistencyManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.onesignal.common.consistency.impl.ConsistencyManager", f = "ConsistencyManager.kt", i = {0, 0, 0, 0, 0}, l = {100}, m = "setRywData", n = {"this", "id", Constants.KEY, "value", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C01471 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C01471(Continuation<? super C01471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConsistencyManager.this.setRywData(null, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // com.onesignal.common.consistency.models.IConsistencyManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object setRywData(java.lang.String r6, com.onesignal.common.consistency.models.IConsistencyKeyEnum r7, com.onesignal.common.consistency.RywData r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.onesignal.common.consistency.impl.ConsistencyManager.C01471
            if (r0 == 0) goto L14
            r0 = r9
            com.onesignal.common.consistency.impl.ConsistencyManager$setRywData$1 r0 = (com.onesignal.common.consistency.impl.ConsistencyManager.C01471) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.onesignal.common.consistency.impl.ConsistencyManager$setRywData$1 r0 = new com.onesignal.common.consistency.impl.ConsistencyManager$setRywData$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 != r4) goto L42
            java.lang.Object r6 = r0.L$4
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r7 = r0.L$3
            r8 = r7
            com.onesignal.common.consistency.RywData r8 = (com.onesignal.common.consistency.RywData) r8
            java.lang.Object r7 = r0.L$2
            com.onesignal.common.consistency.models.IConsistencyKeyEnum r7 = (com.onesignal.common.consistency.models.IConsistencyKeyEnum) r7
            java.lang.Object r1 = r0.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.L$0
            com.onesignal.common.consistency.impl.ConsistencyManager r0 = (com.onesignal.common.consistency.impl.ConsistencyManager) r0
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r6
            r6 = r1
            goto L63
        L42:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L4a:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.sync.Mutex r9 = r5.mutex
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.L$3 = r8
            r0.L$4 = r9
            r0.label = r4
            java.lang.Object r0 = r9.lock(r3, r0)
            if (r0 != r1) goto L62
            return r1
        L62:
            r0 = r5
        L63:
            java.util.Map<java.lang.String, java.util.Map<com.onesignal.common.consistency.models.IConsistencyKeyEnum, com.onesignal.common.consistency.RywData>> r1 = r0.indexedTokens     // Catch: java.lang.Throwable -> L85
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L85
            if (r2 != 0) goto L75
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L85
            r2.<init>()     // Catch: java.lang.Throwable -> L85
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L85
            r1.put(r6, r2)     // Catch: java.lang.Throwable -> L85
        L75:
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L85
            r2.put(r7, r8)     // Catch: java.lang.Throwable -> L85
            r0.checkConditionsAndComplete()     // Catch: java.lang.Throwable -> L85
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L85
            r9.unlock(r3)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L85:
            r6 = move-exception
            r9.unlock(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.common.consistency.impl.ConsistencyManager.setRywData(java.lang.String, com.onesignal.common.consistency.models.IConsistencyKeyEnum, com.onesignal.common.consistency.RywData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // com.onesignal.common.consistency.models.IConsistencyManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getRywDataFromAwaitableCondition(com.onesignal.common.consistency.models.ICondition r6, kotlin.coroutines.Continuation<? super kotlinx.coroutines.CompletableDeferred<com.onesignal.common.consistency.RywData>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.onesignal.common.consistency.impl.ConsistencyManager.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            com.onesignal.common.consistency.impl.ConsistencyManager$getRywDataFromAwaitableCondition$1 r0 = (com.onesignal.common.consistency.impl.ConsistencyManager.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.onesignal.common.consistency.impl.ConsistencyManager$getRywDataFromAwaitableCondition$1 r0 = new com.onesignal.common.consistency.impl.ConsistencyManager$getRywDataFromAwaitableCondition$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r6 = r0.L$2
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r1 = r0.L$1
            com.onesignal.common.consistency.models.ICondition r1 = (com.onesignal.common.consistency.models.ICondition) r1
            java.lang.Object r0 = r0.L$0
            com.onesignal.common.consistency.impl.ConsistencyManager r0 = (com.onesignal.common.consistency.impl.ConsistencyManager) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r1
            goto L56
        L39:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.Mutex r7 = r5.mutex
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r0 = r7.lock(r4, r0)
            if (r0 != r1) goto L55
            return r1
        L55:
            r0 = r5
        L56:
            kotlinx.coroutines.CompletableDeferred r1 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(r4, r3, r4)     // Catch: java.lang.Throwable -> L6b
            kotlin.Pair r2 = new kotlin.Pair     // Catch: java.lang.Throwable -> L6b
            r2.<init>(r6, r1)     // Catch: java.lang.Throwable -> L6b
            java.util.List<kotlin.Pair<com.onesignal.common.consistency.models.ICondition, kotlinx.coroutines.CompletableDeferred<com.onesignal.common.consistency.RywData>>> r6 = r0.conditions     // Catch: java.lang.Throwable -> L6b
            r6.add(r2)     // Catch: java.lang.Throwable -> L6b
            r0.checkConditionsAndComplete()     // Catch: java.lang.Throwable -> L6b
            r7.unlock(r4)
            return r1
        L6b:
            r6 = move-exception
            r7.unlock(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.common.consistency.impl.ConsistencyManager.getRywDataFromAwaitableCondition(com.onesignal.common.consistency.models.ICondition, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.onesignal.common.consistency.models.IConsistencyManager
    public Object resolveConditionsWithID(String str, Continuation<? super Unit> continuation) {
        ArrayList arrayList = new ArrayList();
        for (Pair<ICondition, CompletableDeferred<RywData>> pair : this.conditions) {
            ICondition iConditionComponent1 = pair.component1();
            CompletableDeferred<RywData> completableDeferredComponent2 = pair.component2();
            if (Intrinsics.areEqual(iConditionComponent1.getId(), str) && !completableDeferredComponent2.isCompleted()) {
                completableDeferredComponent2.complete(null);
            }
            arrayList.add(new Pair(iConditionComponent1, completableDeferredComponent2));
        }
        this.conditions.removeAll(arrayList);
        return Unit.INSTANCE;
    }

    private final void checkConditionsAndComplete() {
        ArrayList arrayList = new ArrayList();
        for (Pair<ICondition, CompletableDeferred<RywData>> pair : this.conditions) {
            ICondition iConditionComponent1 = pair.component1();
            CompletableDeferred<RywData> completableDeferredComponent2 = pair.component2();
            if (iConditionComponent1.isMet(this.indexedTokens)) {
                RywData rywData = iConditionComponent1.getRywData(this.indexedTokens);
                if (!completableDeferredComponent2.isCompleted()) {
                    completableDeferredComponent2.complete(rywData);
                }
                arrayList.add(new Pair(iConditionComponent1, completableDeferredComponent2));
            }
        }
        this.conditions.removeAll(arrayList);
    }
}

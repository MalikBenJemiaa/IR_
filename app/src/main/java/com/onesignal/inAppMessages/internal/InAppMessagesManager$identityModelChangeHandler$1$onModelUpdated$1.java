package com.onesignal.inAppMessages.internal;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 7, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$identityModelChangeHandler$1$onModelUpdated$1", f = "InAppMessagesManager.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_DTS_UHD, 140, 142}, m = "invokeSuspend", n = {}, s = {})
final class InAppMessagesManager$identityModelChangeHandler$1$onModelUpdated$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $newOneSignalId;
    int label;
    final /* synthetic */ InAppMessagesManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InAppMessagesManager$identityModelChangeHandler$1$onModelUpdated$1(InAppMessagesManager inAppMessagesManager, String str, Continuation<? super InAppMessagesManager$identityModelChangeHandler$1$onModelUpdated$1> continuation) {
        super(1, continuation);
        this.this$0 = inAppMessagesManager;
        this.$newOneSignalId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InAppMessagesManager$identityModelChangeHandler$1$onModelUpdated$1(this.this$0, this.$newOneSignalId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((InAppMessagesManager$identityModelChangeHandler$1$onModelUpdated$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        if (r6.this$0.fetchMessages(r7, r6) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r7)
            goto L63
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L21:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L43
        L25:
            kotlin.ResultKt.throwOnFailure(r7)
            com.onesignal.inAppMessages.internal.InAppMessagesManager r7 = r6.this$0
            com.onesignal.common.consistency.models.IConsistencyManager r7 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$get_consistencyManager$p(r7)
            com.onesignal.common.consistency.IamFetchReadyCondition r1 = new com.onesignal.common.consistency.IamFetchReadyCondition
            java.lang.String r5 = r6.$newOneSignalId
            r1.<init>(r5)
            com.onesignal.common.consistency.models.ICondition r1 = (com.onesignal.common.consistency.models.ICondition) r1
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.label = r4
            java.lang.Object r7 = r7.getRywDataFromAwaitableCondition(r1, r5)
            if (r7 != r0) goto L43
            goto L62
        L43:
            kotlinx.coroutines.CompletableDeferred r7 = (kotlinx.coroutines.CompletableDeferred) r7
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r3
            java.lang.Object r7 = r7.await(r1)
            if (r7 != r0) goto L51
            goto L62
        L51:
            com.onesignal.common.consistency.RywData r7 = (com.onesignal.common.consistency.RywData) r7
            if (r7 == 0) goto L63
            com.onesignal.inAppMessages.internal.InAppMessagesManager r1 = r6.this$0
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.label = r2
            java.lang.Object r7 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$fetchMessages(r1, r7, r3)
            if (r7 != r0) goto L63
        L62:
            return r0
        L63:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.InAppMessagesManager$identityModelChangeHandler$1$onModelUpdated$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package com.onesignal.core.internal.config.impl;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.onesignal.common.modeling.ISingletonModelStoreChangeHandler;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.common.modeling.ModelChangedArgs;
import com.onesignal.common.threading.ThreadUtilsKt;
import com.onesignal.core.internal.backend.IParamsBackendService;
import com.onesignal.core.internal.config.ConfigModel;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.startup.IStartableService;
import com.onesignal.user.internal.subscriptions.ISubscriptionManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigModelStoreListener.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0015B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/onesignal/core/internal/config/impl/ConfigModelStoreListener;", "Lcom/onesignal/core/internal/startup/IStartableService;", "Lcom/onesignal/common/modeling/ISingletonModelStoreChangeHandler;", "Lcom/onesignal/core/internal/config/ConfigModel;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_paramsBackendService", "Lcom/onesignal/core/internal/backend/IParamsBackendService;", "_subscriptionManager", "Lcom/onesignal/user/internal/subscriptions/ISubscriptionManager;", "(Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/core/internal/backend/IParamsBackendService;Lcom/onesignal/user/internal/subscriptions/ISubscriptionManager;)V", "fetchParams", "", "onModelReplaced", "model", ViewHierarchyConstants.TAG_KEY, "", "onModelUpdated", "args", "Lcom/onesignal/common/modeling/ModelChangedArgs;", TtmlNode.START, "Companion", "com.onesignal.core"}, k = 1, mv = {1, 7, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class ConfigModelStoreListener implements IStartableService, ISingletonModelStoreChangeHandler<ConfigModel> {
    private static final int INCREASE_BETWEEN_RETRIES = 10000;
    private static final int MAX_WAIT_BETWEEN_RETRIES = 90000;
    private static final int MIN_WAIT_BETWEEN_RETRIES = 30000;
    private final ConfigModelStore _configModelStore;
    private final IParamsBackendService _paramsBackendService;
    private final ISubscriptionManager _subscriptionManager;

    public ConfigModelStoreListener(ConfigModelStore _configModelStore, IParamsBackendService _paramsBackendService, ISubscriptionManager _subscriptionManager) {
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_paramsBackendService, "_paramsBackendService");
        Intrinsics.checkNotNullParameter(_subscriptionManager, "_subscriptionManager");
        this._configModelStore = _configModelStore;
        this._paramsBackendService = _paramsBackendService;
        this._subscriptionManager = _subscriptionManager;
    }

    @Override // com.onesignal.core.internal.startup.IStartableService
    public void start() {
        this._configModelStore.subscribe((ISingletonModelStoreChangeHandler) this);
        fetchParams();
    }

    @Override // com.onesignal.common.modeling.ISingletonModelStoreChangeHandler
    public void onModelUpdated(ModelChangedArgs args, String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(args.getProperty(), "appId")) {
            fetchParams();
        }
    }

    @Override // com.onesignal.common.modeling.ISingletonModelStoreChangeHandler
    public void onModelReplaced(ConfigModel model, String tag) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, ModelChangeTags.NORMAL)) {
            fetchParams();
        }
    }

    private final void fetchParams() {
        String appId = this._configModelStore.getModel().getAppId();
        if (appId.length() == 0) {
            return;
        }
        ThreadUtilsKt.suspendifyOnThread$default(0, new AnonymousClass1(appId, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.config.impl.ConfigModelStoreListener$fetchParams$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigModelStoreListener.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 7, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.onesignal.core.internal.config.impl.ConfigModelStoreListener$fetchParams$1", f = "ConfigModelStoreListener.kt", i = {0, 0, 1, 1}, l = {70, 120}, m = "invokeSuspend", n = {"androidParamsRetries", "success", "androidParamsRetries", "success"}, s = {"I$0", "I$1", "I$0", "I$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $appId;
        int I$0;
        int I$1;
        int label;
        final /* synthetic */ ConfigModelStoreListener this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, ConfigModelStoreListener configModelStoreListener, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$appId = str;
            this.this$0 = configModelStoreListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$appId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:6|90|(2:92|93)|94|15|(1:17)|18|(45:21|22|(1:24)|25|(1:27)|28|(1:30)|31|(1:33)|34|(1:36)|37|(1:39)|40|(1:42)|43|(1:45)|46|(1:48)|49|(1:51)|52|(1:54)|55|(1:57)|58|(1:60)|61|(1:63)|64|(1:66)|67|(1:69)|70|(1:72)|73|(1:75)|76|77|(0)|94|15|(0)|18|(0))|89) */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0213, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0214, code lost:
        
            r1 = r11;
            r11 = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x021f, code lost:
        
            com.onesignal.debug.internal.logging.Logging.fatal$default("403 error getting OneSignal params, omitting further retries!", null, 2, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x0226, code lost:
        
            return kotlin.Unit.INSTANCE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0227, code lost:
        
            r11 = (r4 * 10000) + 30000;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x022e, code lost:
        
            if (r11 > com.onesignal.core.internal.config.impl.ConfigModelStoreListener.MAX_WAIT_BETWEEN_RETRIES) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0230, code lost:
        
            r11 = com.onesignal.core.internal.config.impl.ConfigModelStoreListener.MAX_WAIT_BETWEEN_RETRIES;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x0231, code lost:
        
            com.onesignal.debug.internal.logging.Logging.info$default("Failed to get Android parameters, trying again in " + (r11 / 1000) + " seconds.", null, 2, null);
            r10.I$0 = r4;
            r10.I$1 = r1;
            r10.label = 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0259, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(r11, r10) == r0) goto L89;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00da A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00e7 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00f4 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0101 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x010e A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x011b A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0128 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0135 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0142 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x014f A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0160 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0173 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:60:0x018a A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x01a1 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x01b8 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x01cf A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:72:0x01e4 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:75:0x01f9 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007d, B:24:0x00da, B:25:0x00e1, B:27:0x00e7, B:28:0x00ee, B:30:0x00f4, B:31:0x00fb, B:33:0x0101, B:34:0x0108, B:36:0x010e, B:37:0x0115, B:39:0x011b, B:40:0x0122, B:42:0x0128, B:43:0x012f, B:45:0x0135, B:46:0x013c, B:48:0x0142, B:49:0x0149, B:51:0x014f, B:52:0x015a, B:54:0x0160, B:55:0x0169, B:57:0x0173, B:58:0x0180, B:60:0x018a, B:61:0x0197, B:63:0x01a1, B:64:0x01ae, B:66:0x01b8, B:67:0x01c5, B:69:0x01cf, B:70:0x01da, B:72:0x01e4, B:73:0x01ef, B:75:0x01f9, B:76:0x0204, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x021f  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0227  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0260  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0211 -> B:91:0x025e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0259 -> B:90:0x025c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 611
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.config.impl.ConfigModelStoreListener.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}

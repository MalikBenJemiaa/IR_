package xyz.luan.audioplayers;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ReleaseMode.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lxyz/luan/audioplayers/ReleaseMode;", "", "<init>", "(Ljava/lang/String;I)V", "RELEASE", "LOOP", "STOP", "audioplayers_android_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class ReleaseMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReleaseMode[] $VALUES;
    public static final ReleaseMode RELEASE = new ReleaseMode("RELEASE", 0);
    public static final ReleaseMode LOOP = new ReleaseMode("LOOP", 1);
    public static final ReleaseMode STOP = new ReleaseMode("STOP", 2);

    private static final /* synthetic */ ReleaseMode[] $values() {
        return new ReleaseMode[]{RELEASE, LOOP, STOP};
    }

    public static EnumEntries<ReleaseMode> getEntries() {
        return $ENTRIES;
    }

    private ReleaseMode(String str, int i) {
    }

    static {
        ReleaseMode[] releaseModeArr$values = $values();
        $VALUES = releaseModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(releaseModeArr$values);
    }

    public static ReleaseMode valueOf(String str) {
        return (ReleaseMode) Enum.valueOf(ReleaseMode.class, str);
    }

    public static ReleaseMode[] values() {
        return (ReleaseMode[]) $VALUES.clone();
    }
}

package xyz.luan.audioplayers;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PlayerMode.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lxyz/luan/audioplayers/PlayerMode;", "", "<init>", "(Ljava/lang/String;I)V", "MEDIA_PLAYER", "LOW_LATENCY", "audioplayers_android_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class PlayerMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayerMode[] $VALUES;
    public static final PlayerMode MEDIA_PLAYER = new PlayerMode("MEDIA_PLAYER", 0);
    public static final PlayerMode LOW_LATENCY = new PlayerMode("LOW_LATENCY", 1);

    private static final /* synthetic */ PlayerMode[] $values() {
        return new PlayerMode[]{MEDIA_PLAYER, LOW_LATENCY};
    }

    public static EnumEntries<PlayerMode> getEntries() {
        return $ENTRIES;
    }

    private PlayerMode(String str, int i) {
    }

    static {
        PlayerMode[] playerModeArr$values = $values();
        $VALUES = playerModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(playerModeArr$values);
    }

    public static PlayerMode valueOf(String str) {
        return (PlayerMode) Enum.valueOf(PlayerMode.class, str);
    }

    public static PlayerMode[] values() {
        return (PlayerMode[]) $VALUES.clone();
    }
}

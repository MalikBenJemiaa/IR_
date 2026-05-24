package xyz.luan.audioplayers.player;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import xyz.luan.audioplayers.AudioContextAndroid;
import xyz.luan.audioplayers.source.Source;

/* JADX INFO: compiled from: PlayerWrapper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0004J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0004J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\tH&J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0003H&J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H&J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0010H&J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0007H&J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH&J\b\u0010\u001c\u001a\u00020\tH&J\b\u0010\u001d\u001a\u00020\tH&J\b\u0010\u001e\u001a\u00020\tH&¨\u0006\u001f"}, d2 = {"Lxyz/luan/audioplayers/player/PlayerWrapper;", "", "getDuration", "", "()Ljava/lang/Integer;", "getCurrentPosition", "isLiveStream", "", TtmlNode.START, "", "pause", "stop", "seekTo", "position", "setVolume", "leftVolume", "", "rightVolume", "setRate", "rate", "setLooping", "looping", "updateContext", "context", "Lxyz/luan/audioplayers/AudioContextAndroid;", "setSource", "source", "Lxyz/luan/audioplayers/source/Source;", "prepare", "release", "reset", "audioplayers_android_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public interface PlayerWrapper {
    Integer getCurrentPosition();

    Integer getDuration();

    boolean isLiveStream();

    void pause();

    void prepare();

    void release();

    void reset();

    void seekTo(int position);

    void setLooping(boolean looping);

    void setRate(float rate);

    void setSource(Source source);

    void setVolume(float leftVolume, float rightVolume);

    void start();

    void stop();

    void updateContext(AudioContextAndroid context);
}

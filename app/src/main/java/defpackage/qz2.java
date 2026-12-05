package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface qz2 {
    void onCues(il0 il0Var);

    default void onCues(List list) {
    }

    default void onPositionDiscontinuity(int i) {
    }

    default void onPositionDiscontinuity(rz2 rz2Var, rz2 rz2Var2, int i) {
    }

    default void onRenderedFirstFrame() {
    }

    default void onAudioAttributesChanged(ui uiVar) {
    }

    default void onAvailableCommandsChanged(oz2 oz2Var) {
    }

    default void onIsLoadingChanged(boolean z) {
    }

    default void onIsPlayingChanged(boolean z) {
    }

    default void onLoadingChanged(boolean z) {
    }

    default void onMediaMetadataChanged(bd2 bd2Var) {
    }

    default void onMetadata(zk2 zk2Var) {
    }

    default void onPlaybackParametersChanged(gz2 gz2Var) {
    }

    default void onPlaybackStateChanged(int i) {
    }

    default void onPlaybackSuppressionReasonChanged(int i) {
    }

    default void onPlayerError(ez2 ez2Var) {
    }

    default void onPlayerErrorChanged(ez2 ez2Var) {
    }

    default void onPlaylistMetadataChanged(bd2 bd2Var) {
    }

    default void onRepeatModeChanged(int i) {
    }

    default void onShuffleModeEnabledChanged(boolean z) {
    }

    default void onSkipSilenceEnabledChanged(boolean z) {
    }

    default void onTrackSelectionParametersChanged(jj4 jj4Var) {
    }

    default void onTracksChanged(mj4 mj4Var) {
    }

    default void onVideoSizeChanged(bz4 bz4Var) {
    }

    default void onVolumeChanged(float f) {
    }

    default void onEvents(sz2 sz2Var, pz2 pz2Var) {
    }

    default void onMediaItemTransition(tc2 tc2Var, int i) {
    }

    default void onPlayWhenReadyChanged(boolean z, int i) {
    }

    default void onPlayerStateChanged(boolean z, int i) {
    }

    default void onSurfaceSizeChanged(int i, int i2) {
    }

    default void onTimelineChanged(qb4 qb4Var, int i) {
    }
}

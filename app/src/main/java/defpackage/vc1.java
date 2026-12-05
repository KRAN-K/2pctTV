package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vc1 implements qz2 {
    public final cs R;
    public final qz2 S;

    public vc1(cs csVar, qz2 qz2Var) {
        this.R = csVar;
        this.S = qz2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vc1)) {
            return false;
        }
        vc1 vc1Var = (vc1) obj;
        if (this.R.equals(vc1Var.R)) {
            return this.S.equals(vc1Var.S);
        }
        return false;
    }

    public final int hashCode() {
        return this.S.hashCode() + (this.R.hashCode() * 31);
    }

    @Override // defpackage.qz2
    public final void onAudioAttributesChanged(ui uiVar) {
        this.S.onAudioAttributesChanged(uiVar);
    }

    @Override // defpackage.qz2
    public final void onAvailableCommandsChanged(oz2 oz2Var) {
        this.S.onAvailableCommandsChanged(oz2Var);
    }

    @Override // defpackage.qz2
    public final void onCues(List list) {
        this.S.onCues(list);
    }

    @Override // defpackage.qz2
    public final void onEvents(sz2 sz2Var, pz2 pz2Var) {
        this.S.onEvents(this.R, pz2Var);
    }

    @Override // defpackage.qz2
    public final void onIsLoadingChanged(boolean z) {
        this.S.onIsLoadingChanged(z);
    }

    @Override // defpackage.qz2
    public final void onIsPlayingChanged(boolean z) {
        this.S.onIsPlayingChanged(z);
    }

    @Override // defpackage.qz2
    public final void onLoadingChanged(boolean z) {
        this.S.onIsLoadingChanged(z);
    }

    @Override // defpackage.qz2
    public final void onMediaItemTransition(tc2 tc2Var, int i) {
        this.S.onMediaItemTransition(tc2Var, i);
    }

    @Override // defpackage.qz2
    public final void onMediaMetadataChanged(bd2 bd2Var) {
        this.S.onMediaMetadataChanged(bd2Var);
    }

    @Override // defpackage.qz2
    public final void onMetadata(zk2 zk2Var) {
        this.S.onMetadata(zk2Var);
    }

    @Override // defpackage.qz2
    public final void onPlayWhenReadyChanged(boolean z, int i) {
        this.S.onPlayWhenReadyChanged(z, i);
    }

    @Override // defpackage.qz2
    public final void onPlaybackParametersChanged(gz2 gz2Var) {
        this.S.onPlaybackParametersChanged(gz2Var);
    }

    @Override // defpackage.qz2
    public final void onPlaybackStateChanged(int i) {
        this.S.onPlaybackStateChanged(i);
    }

    @Override // defpackage.qz2
    public final void onPlaybackSuppressionReasonChanged(int i) {
        this.S.onPlaybackSuppressionReasonChanged(i);
    }

    @Override // defpackage.qz2
    public final void onPlayerError(ez2 ez2Var) {
        this.S.onPlayerError(ez2Var);
    }

    @Override // defpackage.qz2
    public final void onPlayerErrorChanged(ez2 ez2Var) {
        this.S.onPlayerErrorChanged(ez2Var);
    }

    @Override // defpackage.qz2
    public final void onPlayerStateChanged(boolean z, int i) {
        this.S.onPlayerStateChanged(z, i);
    }

    @Override // defpackage.qz2
    public final void onPlaylistMetadataChanged(bd2 bd2Var) {
        this.S.onPlaylistMetadataChanged(bd2Var);
    }

    @Override // defpackage.qz2
    public final void onPositionDiscontinuity(int i) {
        this.S.onPositionDiscontinuity(i);
    }

    @Override // defpackage.qz2
    public final void onRenderedFirstFrame() {
        this.S.onRenderedFirstFrame();
    }

    @Override // defpackage.qz2
    public final void onRepeatModeChanged(int i) {
        this.S.onRepeatModeChanged(i);
    }

    @Override // defpackage.qz2
    public final void onShuffleModeEnabledChanged(boolean z) {
        this.S.onShuffleModeEnabledChanged(z);
    }

    @Override // defpackage.qz2
    public final void onSkipSilenceEnabledChanged(boolean z) {
        this.S.onSkipSilenceEnabledChanged(z);
    }

    @Override // defpackage.qz2
    public final void onSurfaceSizeChanged(int i, int i2) {
        this.S.onSurfaceSizeChanged(i, i2);
    }

    @Override // defpackage.qz2
    public final void onTimelineChanged(qb4 qb4Var, int i) {
        this.S.onTimelineChanged(qb4Var, i);
    }

    @Override // defpackage.qz2
    public final void onTrackSelectionParametersChanged(jj4 jj4Var) {
        this.S.onTrackSelectionParametersChanged(jj4Var);
    }

    @Override // defpackage.qz2
    public final void onTracksChanged(mj4 mj4Var) {
        this.S.onTracksChanged(mj4Var);
    }

    @Override // defpackage.qz2
    public final void onVideoSizeChanged(bz4 bz4Var) {
        this.S.onVideoSizeChanged(bz4Var);
    }

    @Override // defpackage.qz2
    public final void onVolumeChanged(float f) {
        this.S.onVolumeChanged(f);
    }

    @Override // defpackage.qz2
    public final void onCues(il0 il0Var) {
        this.S.onCues(il0Var);
    }

    @Override // defpackage.qz2
    public final void onPositionDiscontinuity(rz2 rz2Var, rz2 rz2Var2, int i) {
        this.S.onPositionDiscontinuity(rz2Var, rz2Var2, i);
    }
}

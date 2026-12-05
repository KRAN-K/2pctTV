package androidx.media3.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.aj4;
import defpackage.bd2;
import defpackage.bz4;
import defpackage.c7;
import defpackage.cu3;
import defpackage.d56;
import defpackage.d7;
import defpackage.db1;
import defpackage.dh3;
import defpackage.dj3;
import defpackage.dp0;
import defpackage.ez2;
import defpackage.fj4;
import defpackage.gz2;
import defpackage.il0;
import defpackage.jj4;
import defpackage.lj4;
import defpackage.lt1;
import defpackage.lw4;
import defpackage.mc1;
import defpackage.mj4;
import defpackage.nb4;
import defpackage.oz2;
import defpackage.pb4;
import defpackage.pz2;
import defpackage.qb4;
import defpackage.ql3;
import defpackage.qt1;
import defpackage.qz2;
import defpackage.r26;
import defpackage.rz2;
import defpackage.st1;
import defpackage.su0;
import defpackage.sz2;
import defpackage.tc2;
import defpackage.uc2;
import defpackage.ui;
import defpackage.wv;
import defpackage.zk2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {
    public static final int DEFAULT_REPEAT_TOGGLE_MODES = 0;
    public static final int DEFAULT_SHOW_TIMEOUT_MS = 5000;
    public static final int DEFAULT_TIME_BAR_MIN_UPDATE_INTERVAL_MS = 200;
    private static final int MAX_UPDATE_INTERVAL_MS = 1000;
    public static final int MAX_WINDOWS_FOR_MULTI_WINDOW_TIME_BAR = 100;
    private static final float[] PLAYBACK_SPEEDS;
    private static final int SETTINGS_AUDIO_TRACK_SELECTION_POSITION = 1;
    private static final int SETTINGS_PLAYBACK_SPEED_POSITION = 0;
    private long[] adGroupTimesMs;
    private final View audioTrackButton;
    private final AudioTrackSelectionAdapter audioTrackSelectionAdapter;
    private final float buttonAlphaDisabled;
    private final float buttonAlphaEnabled;
    private final ComponentListener componentListener;
    private final PlayerControlViewLayoutManager controlViewLayoutManager;
    private long currentWindowOffset;
    private final TextView durationView;
    private long[] extraAdGroupTimesMs;
    private boolean[] extraPlayedAdGroups;
    private final View fastForwardButton;
    private final TextView fastForwardButtonTextView;
    private final StringBuilder formatBuilder;
    private final Formatter formatter;
    private final ImageView fullScreenButton;
    private final String fullScreenEnterContentDescription;
    private final Drawable fullScreenEnterDrawable;
    private final String fullScreenExitContentDescription;
    private final Drawable fullScreenExitDrawable;
    private boolean isAttachedToWindow;
    private boolean isFullScreen;
    private final ImageView minimalFullScreenButton;
    private boolean multiWindowTimeBar;
    private boolean needToHideBars;
    private final ImageView nextButton;
    private OnFullScreenModeChangedListener onFullScreenModeChangedListener;
    private final Drawable pauseButtonDrawable;
    private final nb4 period;
    private final Drawable playButtonDrawable;
    private final ImageView playPauseButton;
    private final PlaybackSpeedAdapter playbackSpeedAdapter;
    private final View playbackSpeedButton;
    private boolean[] playedAdGroups;
    private sz2 player;
    private final TextView positionView;
    private final ImageView previousButton;
    private ProgressUpdateListener progressUpdateListener;
    private final String repeatAllButtonContentDescription;
    private final Drawable repeatAllButtonDrawable;
    private final String repeatOffButtonContentDescription;
    private final Drawable repeatOffButtonDrawable;
    private final String repeatOneButtonContentDescription;
    private final Drawable repeatOneButtonDrawable;
    private final ImageView repeatToggleButton;
    private int repeatToggleModes;
    private final Resources resources;
    private final View rewindButton;
    private final TextView rewindButtonTextView;
    private boolean scrubbing;
    private final SettingsAdapter settingsAdapter;
    private final View settingsButton;
    private final RecyclerView settingsView;
    private final PopupWindow settingsWindow;
    private final int settingsWindowMargin;
    private boolean showMultiWindowTimeBar;
    private boolean showPlayButtonIfSuppressed;
    private int showTimeoutMs;
    private final ImageView shuffleButton;
    private final Drawable shuffleOffButtonDrawable;
    private final String shuffleOffContentDescription;
    private final Drawable shuffleOnButtonDrawable;
    private final String shuffleOnContentDescription;
    private final ImageView subtitleButton;
    private final Drawable subtitleOffButtonDrawable;
    private final String subtitleOffContentDescription;
    private final Drawable subtitleOnButtonDrawable;
    private final String subtitleOnContentDescription;
    private final TextTrackSelectionAdapter textTrackSelectionAdapter;
    private final TimeBar timeBar;
    private int timeBarMinUpdateIntervalMs;
    private final TrackNameProvider trackNameProvider;
    private final Runnable updateProgressAction;
    private final CopyOnWriteArrayList<VisibilityListener> visibilityListeners;
    private final ImageView vrButton;
    private final pb4 window;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public final class AudioTrackSelectionAdapter extends TrackSelectionAdapter {
        private AudioTrackSelectionAdapter() {
            super();
        }

        private boolean hasSelectionOverride(jj4 jj4Var) {
            for (int i = 0; i < this.tracks.size(); i++) {
                if (jj4Var.A.containsKey(this.tracks.get(i).trackGroup.b)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onBindViewHolderAtZeroPosition$0(View view) {
            if (PlayerControlView.this.player == null || !PlayerControlView.this.player.q0(29)) {
                return;
            }
            jj4 jj4VarG0 = PlayerControlView.this.player.G0();
            sz2 sz2Var = PlayerControlView.this.player;
            int i = lw4.a;
            sz2Var.O(jj4VarG0.a().d(1).m(1, false).b());
            PlayerControlView.this.settingsAdapter.setSubTextAtPosition(1, PlayerControlView.this.getResources().getString(R.string.exo_track_selection_auto));
            PlayerControlView.this.settingsWindow.dismiss();
        }

        @Override // androidx.media3.ui.PlayerControlView.TrackSelectionAdapter
        public void init(List<TrackInformation> list) {
            this.tracks = list;
            sz2 sz2Var = PlayerControlView.this.player;
            sz2Var.getClass();
            jj4 jj4VarG0 = sz2Var.G0();
            if (list.isEmpty()) {
                PlayerControlView.this.settingsAdapter.setSubTextAtPosition(1, PlayerControlView.this.getResources().getString(R.string.exo_track_selection_none));
                return;
            }
            if (!hasSelectionOverride(jj4VarG0)) {
                PlayerControlView.this.settingsAdapter.setSubTextAtPosition(1, PlayerControlView.this.getResources().getString(R.string.exo_track_selection_auto));
                return;
            }
            for (int i = 0; i < list.size(); i++) {
                TrackInformation trackInformation = list.get(i);
                if (trackInformation.isSelected()) {
                    PlayerControlView.this.settingsAdapter.setSubTextAtPosition(1, trackInformation.trackName);
                    return;
                }
            }
        }

        @Override // androidx.media3.ui.PlayerControlView.TrackSelectionAdapter
        public void onBindViewHolderAtZeroPosition(SubSettingViewHolder subSettingViewHolder) {
            subSettingViewHolder.textView.setText(R.string.exo_track_selection_auto);
            sz2 sz2Var = PlayerControlView.this.player;
            sz2Var.getClass();
            subSettingViewHolder.checkView.setVisibility(hasSelectionOverride(sz2Var.G0()) ? 4 : 0);
            subSettingViewHolder.itemView.setOnClickListener(new a(this, 0));
        }

        @Override // androidx.media3.ui.PlayerControlView.TrackSelectionAdapter
        public void onTrackSelection(String str) {
            PlayerControlView.this.settingsAdapter.setSubTextAtPosition(1, str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public final class ComponentListener implements qz2, TimeBar.OnScrubListener, View.OnClickListener, PopupWindow.OnDismissListener {
        private ComponentListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            sz2 sz2Var = PlayerControlView.this.player;
            if (sz2Var == null) {
                return;
            }
            PlayerControlView.this.controlViewLayoutManager.resetHideCallbacks();
            if (PlayerControlView.this.nextButton == view) {
                if (sz2Var.q0(9)) {
                    sz2Var.J0();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.previousButton == view) {
                if (sz2Var.q0(7)) {
                    sz2Var.V();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.fastForwardButton == view) {
                if (sz2Var.e() == 4 || !sz2Var.q0(12)) {
                    return;
                }
                sz2Var.K0();
                return;
            }
            if (PlayerControlView.this.rewindButton == view) {
                if (sz2Var.q0(11)) {
                    sz2Var.M0();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.playPauseButton == view) {
                lw4.I(sz2Var, PlayerControlView.this.showPlayButtonIfSuppressed);
                return;
            }
            if (PlayerControlView.this.repeatToggleButton == view) {
                if (sz2Var.q0(15)) {
                    sz2Var.g(d56.a(sz2Var.i(), PlayerControlView.this.repeatToggleModes));
                    return;
                }
                return;
            }
            if (PlayerControlView.this.shuffleButton == view) {
                if (sz2Var.q0(14)) {
                    sz2Var.v(!sz2Var.F0());
                    return;
                }
                return;
            }
            if (PlayerControlView.this.settingsButton == view) {
                PlayerControlView.this.controlViewLayoutManager.removeHideCallbacks();
                PlayerControlView playerControlView = PlayerControlView.this;
                playerControlView.displaySettingsWindow(playerControlView.settingsAdapter, PlayerControlView.this.settingsButton);
                return;
            }
            if (PlayerControlView.this.playbackSpeedButton == view) {
                PlayerControlView.this.controlViewLayoutManager.removeHideCallbacks();
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.displaySettingsWindow(playerControlView2.playbackSpeedAdapter, PlayerControlView.this.playbackSpeedButton);
            } else if (PlayerControlView.this.audioTrackButton == view) {
                PlayerControlView.this.controlViewLayoutManager.removeHideCallbacks();
                PlayerControlView playerControlView3 = PlayerControlView.this;
                playerControlView3.displaySettingsWindow(playerControlView3.audioTrackSelectionAdapter, PlayerControlView.this.audioTrackButton);
            } else if (PlayerControlView.this.subtitleButton == view) {
                PlayerControlView.this.controlViewLayoutManager.removeHideCallbacks();
                PlayerControlView playerControlView4 = PlayerControlView.this;
                playerControlView4.displaySettingsWindow(playerControlView4.textTrackSelectionAdapter, PlayerControlView.this.subtitleButton);
            }
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onCues(il0 il0Var) {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (PlayerControlView.this.needToHideBars) {
                PlayerControlView.this.controlViewLayoutManager.resetHideCallbacks();
            }
        }

        @Override // defpackage.qz2
        public void onEvents(sz2 sz2Var, pz2 pz2Var) {
            db1 db1Var = pz2Var.a;
            db1 db1Var2 = pz2Var.a;
            if (db1Var.a(4, 5, 13)) {
                PlayerControlView.this.updatePlayPauseButton();
            }
            if (db1Var2.a(4, 5, 7, 13)) {
                PlayerControlView.this.updateProgress();
            }
            if (db1Var2.a(8, 13)) {
                PlayerControlView.this.updateRepeatModeButton();
            }
            if (db1Var2.a(9, 13)) {
                PlayerControlView.this.updateShuffleButton();
            }
            if (db1Var2.a(8, 9, 11, 0, 16, 17, 13)) {
                PlayerControlView.this.updateNavigation();
            }
            if (db1Var2.a(11, 0, 13)) {
                PlayerControlView.this.updateTimeline();
            }
            if (db1Var2.a(12, 13)) {
                PlayerControlView.this.updatePlaybackSpeedList();
            }
            if (db1Var2.a(2, 13)) {
                PlayerControlView.this.updateTrackLists();
            }
        }

        @Override // defpackage.qz2
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
        }

        @Override // androidx.media3.ui.TimeBar.OnScrubListener
        public void onScrubMove(TimeBar timeBar, long j) {
            if (PlayerControlView.this.positionView != null) {
                PlayerControlView.this.positionView.setText(lw4.C(PlayerControlView.this.formatBuilder, PlayerControlView.this.formatter, j));
            }
        }

        @Override // androidx.media3.ui.TimeBar.OnScrubListener
        public void onScrubStart(TimeBar timeBar, long j) {
            PlayerControlView.this.scrubbing = true;
            if (PlayerControlView.this.positionView != null) {
                PlayerControlView.this.positionView.setText(lw4.C(PlayerControlView.this.formatBuilder, PlayerControlView.this.formatter, j));
            }
            PlayerControlView.this.controlViewLayoutManager.removeHideCallbacks();
        }

        @Override // androidx.media3.ui.TimeBar.OnScrubListener
        public void onScrubStop(TimeBar timeBar, long j, boolean z) {
            PlayerControlView.this.scrubbing = false;
            if (!z && PlayerControlView.this.player != null) {
                PlayerControlView playerControlView = PlayerControlView.this;
                playerControlView.seekToTimeBarPosition(playerControlView.player, j);
            }
            PlayerControlView.this.controlViewLayoutManager.resetHideCallbacks();
        }

        @Override // defpackage.qz2
        @Deprecated
        public /* bridge */ /* synthetic */ void onCues(List list) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(rz2 rz2Var, rz2 rz2Var2, int i) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onAudioAttributesChanged(ui uiVar) {
        }

        public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(oz2 oz2Var) {
        }

        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(su0 su0Var) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
        }

        @Override // defpackage.qz2
        @Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
        }

        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onMediaMetadataChanged(bd2 bd2Var) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onMetadata(zk2 zk2Var) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(gz2 gz2Var) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onPlayerError(ez2 ez2Var) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(ez2 ez2Var) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(bd2 bd2Var) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
        }

        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
        }

        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(jj4 jj4Var) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onTracksChanged(mj4 mj4Var) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(bz4 bz4Var) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
        }

        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onMediaItemTransition(tc2 tc2Var, int i) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        }

        @Override // defpackage.qz2
        @Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onTimelineChanged(qb4 qb4Var, int i) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @Deprecated
    public interface OnFullScreenModeChangedListener {
        void onFullScreenModeChanged(boolean z);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public final class PlaybackSpeedAdapter extends androidx.recyclerview.widget.c {
        private final String[] playbackSpeedTexts;
        private final float[] playbackSpeeds;
        private int selectedIndex;

        public PlaybackSpeedAdapter(String[] strArr, float[] fArr) {
            this.playbackSpeedTexts = strArr;
            this.playbackSpeeds = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolder$0(int i, View view) {
            if (i != this.selectedIndex) {
                PlayerControlView.this.setPlaybackSpeed(this.playbackSpeeds[i]);
            }
            PlayerControlView.this.settingsWindow.dismiss();
        }

        @Override // androidx.recyclerview.widget.c
        public int getItemCount() {
            return this.playbackSpeedTexts.length;
        }

        public String getSelectedText() {
            return this.playbackSpeedTexts[this.selectedIndex];
        }

        public void updateSelectedIndex(float f) {
            int i = 0;
            float f2 = Float.MAX_VALUE;
            int i2 = 0;
            while (true) {
                float[] fArr = this.playbackSpeeds;
                if (i >= fArr.length) {
                    this.selectedIndex = i2;
                    return;
                }
                float fAbs = Math.abs(f - fArr[i]);
                if (fAbs < f2) {
                    i2 = i;
                    f2 = fAbs;
                }
                i++;
            }
        }

        @Override // androidx.recyclerview.widget.c
        public void onBindViewHolder(SubSettingViewHolder subSettingViewHolder, final int i) {
            String[] strArr = this.playbackSpeedTexts;
            if (i < strArr.length) {
                subSettingViewHolder.textView.setText(strArr[i]);
            }
            if (i == this.selectedIndex) {
                subSettingViewHolder.itemView.setSelected(true);
                subSettingViewHolder.checkView.setVisibility(0);
            } else {
                subSettingViewHolder.itemView.setSelected(false);
                subSettingViewHolder.checkView.setVisibility(4);
            }
            subSettingViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.R.lambda$onBindViewHolder$0(i, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.c
        public SubSettingViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new SubSettingViewHolder(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface ProgressUpdateListener {
        void onProgressUpdate(long j, long j2);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public final class SettingViewHolder extends androidx.recyclerview.widget.g {
        private final ImageView iconView;
        private final TextView mainTextView;
        private final TextView subTextView;

        public SettingViewHolder(View view) {
            super(view);
            if (lw4.a < 26) {
                view.setFocusable(true);
            }
            this.mainTextView = (TextView) view.findViewById(R.id.exo_main_text);
            this.subTextView = (TextView) view.findViewById(R.id.exo_sub_text);
            this.iconView = (ImageView) view.findViewById(R.id.exo_icon);
            view.setOnClickListener(new a(this, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            PlayerControlView.this.onSettingViewClicked(getBindingAdapterPosition());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public class SettingsAdapter extends androidx.recyclerview.widget.c {
        private final Drawable[] iconIds;
        private final String[] mainTexts;
        private final String[] subTexts;

        public SettingsAdapter(String[] strArr, Drawable[] drawableArr) {
            this.mainTexts = strArr;
            this.subTexts = new String[strArr.length];
            this.iconIds = drawableArr;
        }

        private boolean shouldShowSetting(int i) {
            if (PlayerControlView.this.player == null) {
                return false;
            }
            if (i != 0) {
                return i != 1 || (PlayerControlView.this.player.q0(30) && PlayerControlView.this.player.q0(29));
            }
            return PlayerControlView.this.player.q0(13);
        }

        @Override // androidx.recyclerview.widget.c
        public int getItemCount() {
            return this.mainTexts.length;
        }

        @Override // androidx.recyclerview.widget.c
        public long getItemId(int i) {
            return i;
        }

        public boolean hasSettingsToShow() {
            return shouldShowSetting(1) || shouldShowSetting(0);
        }

        public void setSubTextAtPosition(int i, String str) {
            this.subTexts[i] = str;
        }

        @Override // androidx.recyclerview.widget.c
        public void onBindViewHolder(SettingViewHolder settingViewHolder, int i) {
            if (shouldShowSetting(i)) {
                settingViewHolder.itemView.setLayoutParams(new dh3(-1, -2));
            } else {
                settingViewHolder.itemView.setLayoutParams(new dh3(0, 0));
            }
            settingViewHolder.mainTextView.setText(this.mainTexts[i]);
            if (this.subTexts[i] == null) {
                settingViewHolder.subTextView.setVisibility(8);
            } else {
                settingViewHolder.subTextView.setText(this.subTexts[i]);
            }
            if (this.iconIds[i] == null) {
                settingViewHolder.iconView.setVisibility(8);
            } else {
                settingViewHolder.iconView.setImageDrawable(this.iconIds[i]);
            }
        }

        @Override // androidx.recyclerview.widget.c
        public SettingViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return PlayerControlView.this.new SettingViewHolder(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(R.layout.exo_styled_settings_list_item, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class SubSettingViewHolder extends androidx.recyclerview.widget.g {
        public final View checkView;
        public final TextView textView;

        public SubSettingViewHolder(View view) {
            super(view);
            if (lw4.a < 26) {
                view.setFocusable(true);
            }
            this.textView = (TextView) view.findViewById(R.id.exo_text);
            this.checkView = view.findViewById(R.id.exo_check);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public final class TextTrackSelectionAdapter extends TrackSelectionAdapter {
        private TextTrackSelectionAdapter() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolderAtZeroPosition$0(View view) {
            if (PlayerControlView.this.player == null || !PlayerControlView.this.player.q0(29)) {
                return;
            }
            PlayerControlView.this.player.O(PlayerControlView.this.player.G0().a().d(3).h().b());
            PlayerControlView.this.settingsWindow.dismiss();
        }

        @Override // androidx.media3.ui.PlayerControlView.TrackSelectionAdapter
        public void init(List<TrackInformation> list) {
            boolean z = false;
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).isSelected()) {
                    z = true;
                    break;
                }
            }
            if (PlayerControlView.this.subtitleButton != null) {
                ImageView imageView = PlayerControlView.this.subtitleButton;
                PlayerControlView playerControlView = PlayerControlView.this;
                imageView.setImageDrawable(z ? playerControlView.subtitleOnButtonDrawable : playerControlView.subtitleOffButtonDrawable);
                PlayerControlView.this.subtitleButton.setContentDescription(z ? PlayerControlView.this.subtitleOnContentDescription : PlayerControlView.this.subtitleOffContentDescription);
            }
            this.tracks = list;
        }

        @Override // androidx.media3.ui.PlayerControlView.TrackSelectionAdapter
        public void onBindViewHolderAtZeroPosition(SubSettingViewHolder subSettingViewHolder) {
            boolean z;
            subSettingViewHolder.textView.setText(R.string.exo_track_selection_none);
            int i = 0;
            while (true) {
                if (i >= this.tracks.size()) {
                    z = true;
                    break;
                } else {
                    if (this.tracks.get(i).isSelected()) {
                        z = false;
                        break;
                    }
                    i++;
                }
            }
            subSettingViewHolder.checkView.setVisibility(z ? 0 : 4);
            subSettingViewHolder.itemView.setOnClickListener(new a(this, 2));
        }

        @Override // androidx.media3.ui.PlayerControlView.TrackSelectionAdapter, androidx.recyclerview.widget.c
        public void onBindViewHolder(SubSettingViewHolder subSettingViewHolder, int i) {
            super.onBindViewHolder(subSettingViewHolder, i);
            if (i > 0) {
                subSettingViewHolder.checkView.setVisibility(this.tracks.get(i + (-1)).isSelected() ? 0 : 4);
            }
        }

        @Override // androidx.media3.ui.PlayerControlView.TrackSelectionAdapter
        public void onTrackSelection(String str) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class TrackInformation {
        public final lj4 trackGroup;
        public final int trackIndex;
        public final String trackName;

        public TrackInformation(mj4 mj4Var, int i, int i2, String str) {
            this.trackGroup = (lj4) mj4Var.a.get(i);
            this.trackIndex = i2;
            this.trackName = str;
        }

        public boolean isSelected() {
            lj4 lj4Var = this.trackGroup;
            return lj4Var.e[this.trackIndex];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public abstract class TrackSelectionAdapter extends androidx.recyclerview.widget.c {
        protected List<TrackInformation> tracks = new ArrayList();

        public TrackSelectionAdapter() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onBindViewHolder$0(sz2 sz2Var, aj4 aj4Var, TrackInformation trackInformation, View view) {
            if (sz2Var.q0(29)) {
                sz2Var.O(sz2Var.G0().a().j(new fj4(aj4Var, st1.q(Integer.valueOf(trackInformation.trackIndex)))).m(trackInformation.trackGroup.b.c, false).b());
                onTrackSelection(trackInformation.trackName);
                PlayerControlView.this.settingsWindow.dismiss();
            }
        }

        public void clear() {
            this.tracks = Collections.EMPTY_LIST;
        }

        @Override // androidx.recyclerview.widget.c
        public int getItemCount() {
            if (this.tracks.isEmpty()) {
                return 0;
            }
            return this.tracks.size() + 1;
        }

        public abstract void init(List<TrackInformation> list);

        public abstract void onBindViewHolderAtZeroPosition(SubSettingViewHolder subSettingViewHolder);

        public abstract void onTrackSelection(String str);

        @Override // androidx.recyclerview.widget.c
        public void onBindViewHolder(SubSettingViewHolder subSettingViewHolder, int i) {
            final sz2 sz2Var = PlayerControlView.this.player;
            if (sz2Var == null) {
                return;
            }
            if (i == 0) {
                onBindViewHolderAtZeroPosition(subSettingViewHolder);
                return;
            }
            final TrackInformation trackInformation = this.tracks.get(i - 1);
            final aj4 aj4Var = trackInformation.trackGroup.b;
            boolean z = sz2Var.G0().A.get(aj4Var) != null && trackInformation.isSelected();
            subSettingViewHolder.textView.setText(trackInformation.trackName);
            subSettingViewHolder.checkView.setVisibility(z ? 0 : 4);
            subSettingViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.R.lambda$onBindViewHolder$0(sz2Var, aj4Var, trackInformation, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.c
        public SubSettingViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new SubSettingViewHolder(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @Deprecated
    public interface VisibilityListener {
        void onVisibilityChange(int i);
    }

    static {
        uc2.a("media3.ui");
        PLAYBACK_SPEEDS = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    private static boolean canShowMultiWindowTimeBar(sz2 sz2Var, pb4 pb4Var) {
        qb4 qb4VarB0;
        int windowCount;
        if (sz2Var.q0(17) && (windowCount = (qb4VarB0 = sz2Var.B0()).getWindowCount()) > 1 && windowCount <= 100) {
            for (int i = 0; i < windowCount; i++) {
                if (qb4VarB0.getWindow(i, pb4Var).m != -9223372036854775807L) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void displaySettingsWindow(androidx.recyclerview.widget.c cVar, View view) {
        this.settingsView.setAdapter(cVar);
        updateSettingsWindowSize();
        this.needToHideBars = false;
        this.settingsWindow.dismiss();
        this.needToHideBars = true;
        this.settingsWindow.showAsDropDown(view, (getWidth() - this.settingsWindow.getWidth()) - this.settingsWindowMargin, (-this.settingsWindow.getHeight()) - this.settingsWindowMargin);
    }

    private st1 gatherSupportedTrackInfosOfType(mj4 mj4Var, int i) {
        cu3.c(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        st1 st1Var = mj4Var.a;
        int i2 = 0;
        for (int i3 = 0; i3 < st1Var.size(); i3++) {
            lj4 lj4Var = (lj4) st1Var.get(i3);
            if (lj4Var.b.c == i) {
                for (int i4 = 0; i4 < lj4Var.a; i4++) {
                    if (lj4Var.c(i4)) {
                        mc1 mc1VarA = lj4Var.a(i4);
                        if ((mc1VarA.e & 2) == 0) {
                            TrackInformation trackInformation = new TrackInformation(mj4Var, i3, i4, this.trackNameProvider.getTrackName(mc1VarA));
                            int i5 = i2 + 1;
                            if (objArrCopyOf.length < i5) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, lt1.d(objArrCopyOf.length, i5));
                            }
                            objArrCopyOf[i2] = trackInformation;
                            i2 = i5;
                        }
                    }
                }
            }
        }
        return st1.k(i2, objArrCopyOf);
    }

    private void initTrackSelectionAdapter() {
        this.textTrackSelectionAdapter.clear();
        this.audioTrackSelectionAdapter.clear();
        sz2 sz2Var = this.player;
        if (sz2Var != null && sz2Var.q0(30) && this.player.q0(29)) {
            mj4 mj4VarI0 = this.player.i0();
            this.audioTrackSelectionAdapter.init(gatherSupportedTrackInfosOfType(mj4VarI0, 1));
            if (this.controlViewLayoutManager.getShowButton(this.subtitleButton)) {
                this.textTrackSelectionAdapter.init(gatherSupportedTrackInfosOfType(mj4VarI0, 3));
                return;
            }
            TextTrackSelectionAdapter textTrackSelectionAdapter = this.textTrackSelectionAdapter;
            qt1 qt1Var = st1.S;
            textTrackSelectionAdapter.init(dj3.V);
        }
    }

    private static void initializeFullScreenButton(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    @SuppressLint({"InlinedApi"})
    private static boolean isHandledMediaKey(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFullScreenButtonClicked(View view) {
        if (this.onFullScreenModeChangedListener == null) {
            return;
        }
        boolean z = !this.isFullScreen;
        this.isFullScreen = z;
        updateFullScreenButtonForState(this.fullScreenButton, z);
        updateFullScreenButtonForState(this.minimalFullScreenButton, this.isFullScreen);
        OnFullScreenModeChangedListener onFullScreenModeChangedListener = this.onFullScreenModeChangedListener;
        if (onFullScreenModeChangedListener != null) {
            onFullScreenModeChangedListener.onFullScreenModeChanged(this.isFullScreen);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        int i10 = i8 - i6;
        if (!(i3 - i == i7 - i5 && i9 == i10) && this.settingsWindow.isShowing()) {
            updateSettingsWindowSize();
            this.settingsWindow.update(view, (getWidth() - this.settingsWindow.getWidth()) - this.settingsWindowMargin, (-this.settingsWindow.getHeight()) - this.settingsWindowMargin, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSettingViewClicked(int i) {
        if (i == 0) {
            PlaybackSpeedAdapter playbackSpeedAdapter = this.playbackSpeedAdapter;
            View view = this.settingsButton;
            view.getClass();
            displaySettingsWindow(playbackSpeedAdapter, view);
            return;
        }
        if (i != 1) {
            this.settingsWindow.dismiss();
            return;
        }
        AudioTrackSelectionAdapter audioTrackSelectionAdapter = this.audioTrackSelectionAdapter;
        View view2 = this.settingsButton;
        view2.getClass();
        displaySettingsWindow(audioTrackSelectionAdapter, view2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seekToTimeBarPosition(sz2 sz2Var, long j) {
        if (this.multiWindowTimeBar) {
            if (sz2Var.q0(17) && sz2Var.q0(10)) {
                qb4 qb4VarB0 = sz2Var.B0();
                int windowCount = qb4VarB0.getWindowCount();
                int i = 0;
                while (true) {
                    long jE0 = lw4.e0(qb4VarB0.getWindow(i, this.window).m);
                    if (j < jE0) {
                        break;
                    }
                    if (i == windowCount - 1) {
                        j = jE0;
                        break;
                    } else {
                        j -= jE0;
                        i++;
                    }
                }
                sz2Var.p(i, j);
            }
        } else if (sz2Var.q0(5)) {
            sz2Var.c(j);
        }
        updateProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f) {
        sz2 sz2Var = this.player;
        if (sz2Var == null || !sz2Var.q0(13)) {
            return;
        }
        sz2 sz2Var2 = this.player;
        sz2Var2.b(new gz2(f, sz2Var2.j().b));
    }

    private boolean shouldEnablePlayPauseButton() {
        sz2 sz2Var = this.player;
        if (sz2Var == null || !sz2Var.q0(1)) {
            return false;
        }
        return (this.player.q0(17) && this.player.B0().isEmpty()) ? false : true;
    }

    private void updateButton(boolean z, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.buttonAlphaEnabled : this.buttonAlphaDisabled);
    }

    private void updateFastForwardButton() {
        sz2 sz2Var = this.player;
        int iB0 = (int) ((sz2Var != null ? sz2Var.b0() : 15000L) / 1000);
        TextView textView = this.fastForwardButtonTextView;
        if (textView != null) {
            textView.setText(String.valueOf(iB0));
        }
        View view = this.fastForwardButton;
        if (view != null) {
            view.setContentDescription(this.resources.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, iB0, Integer.valueOf(iB0)));
        }
    }

    private void updateFullScreenButtonForState(ImageView imageView, boolean z) {
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setImageDrawable(this.fullScreenExitDrawable);
            imageView.setContentDescription(this.fullScreenExitContentDescription);
        } else {
            imageView.setImageDrawable(this.fullScreenEnterDrawable);
            imageView.setContentDescription(this.fullScreenEnterContentDescription);
        }
    }

    private static void updateFullScreenButtonVisibility(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNavigation() {
        boolean zQ0;
        boolean zQ1;
        boolean zQ2;
        boolean zQ3;
        boolean zQ4;
        if (isVisible() && this.isAttachedToWindow) {
            sz2 sz2Var = this.player;
            if (sz2Var != null) {
                zQ0 = (this.showMultiWindowTimeBar && canShowMultiWindowTimeBar(sz2Var, this.window)) ? sz2Var.q0(10) : sz2Var.q0(5);
                zQ2 = sz2Var.q0(7);
                zQ3 = sz2Var.q0(11);
                zQ4 = sz2Var.q0(12);
                zQ1 = sz2Var.q0(9);
            } else {
                zQ0 = false;
                zQ1 = false;
                zQ2 = false;
                zQ3 = false;
                zQ4 = false;
            }
            if (zQ3) {
                updateRewindButton();
            }
            if (zQ4) {
                updateFastForwardButton();
            }
            updateButton(zQ2, this.previousButton);
            updateButton(zQ3, this.rewindButton);
            updateButton(zQ4, this.fastForwardButton);
            updateButton(zQ1, this.nextButton);
            TimeBar timeBar = this.timeBar;
            if (timeBar != null) {
                timeBar.setEnabled(zQ0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayPauseButton() {
        if (isVisible() && this.isAttachedToWindow && this.playPauseButton != null) {
            boolean zA0 = lw4.a0(this.player, this.showPlayButtonIfSuppressed);
            Drawable drawable = zA0 ? this.playButtonDrawable : this.pauseButtonDrawable;
            int i = zA0 ? R.string.exo_controls_play_description : R.string.exo_controls_pause_description;
            this.playPauseButton.setImageDrawable(drawable);
            this.playPauseButton.setContentDescription(this.resources.getString(i));
            updateButton(shouldEnablePlayPauseButton(), this.playPauseButton);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlaybackSpeedList() {
        sz2 sz2Var = this.player;
        if (sz2Var == null) {
            return;
        }
        this.playbackSpeedAdapter.updateSelectedIndex(sz2Var.j().a);
        this.settingsAdapter.setSubTextAtPosition(0, this.playbackSpeedAdapter.getSelectedText());
        updateSettingsButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateProgress() {
        long jC0;
        long jH0;
        if (isVisible() && this.isAttachedToWindow) {
            sz2 sz2Var = this.player;
            if (sz2Var == null || !sz2Var.q0(16)) {
                jC0 = 0;
                jH0 = 0;
            } else {
                jC0 = sz2Var.c0() + this.currentWindowOffset;
                jH0 = sz2Var.H0() + this.currentWindowOffset;
            }
            TextView textView = this.positionView;
            if (textView != null && !this.scrubbing) {
                textView.setText(lw4.C(this.formatBuilder, this.formatter, jC0));
            }
            TimeBar timeBar = this.timeBar;
            if (timeBar != null) {
                timeBar.setPosition(jC0);
                this.timeBar.setBufferedPosition(jH0);
            }
            ProgressUpdateListener progressUpdateListener = this.progressUpdateListener;
            if (progressUpdateListener != null) {
                progressUpdateListener.onProgressUpdate(jC0, jH0);
            }
            removeCallbacks(this.updateProgressAction);
            int iE = sz2Var == null ? 1 : sz2Var.e();
            if (sz2Var == null || !sz2Var.k0()) {
                if (iE == 4 || iE == 1) {
                    return;
                }
                postDelayed(this.updateProgressAction, 1000L);
                return;
            }
            TimeBar timeBar2 = this.timeBar;
            long jMin = Math.min(timeBar2 != null ? timeBar2.getPreferredUpdateDelay() : 1000L, 1000 - (jC0 % 1000));
            float f = sz2Var.j().a;
            postDelayed(this.updateProgressAction, lw4.i(f > 0.0f ? (long) (jMin / f) : 1000L, this.timeBarMinUpdateIntervalMs, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRepeatModeButton() {
        ImageView imageView;
        if (isVisible() && this.isAttachedToWindow && (imageView = this.repeatToggleButton) != null) {
            if (this.repeatToggleModes == 0) {
                updateButton(false, imageView);
                return;
            }
            sz2 sz2Var = this.player;
            if (sz2Var == null || !sz2Var.q0(15)) {
                updateButton(false, this.repeatToggleButton);
                this.repeatToggleButton.setImageDrawable(this.repeatOffButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatOffButtonContentDescription);
                return;
            }
            updateButton(true, this.repeatToggleButton);
            int i = sz2Var.i();
            if (i == 0) {
                this.repeatToggleButton.setImageDrawable(this.repeatOffButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatOffButtonContentDescription);
            } else if (i == 1) {
                this.repeatToggleButton.setImageDrawable(this.repeatOneButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatOneButtonContentDescription);
            } else {
                if (i != 2) {
                    return;
                }
                this.repeatToggleButton.setImageDrawable(this.repeatAllButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatAllButtonContentDescription);
            }
        }
    }

    private void updateRewindButton() {
        sz2 sz2Var = this.player;
        int iQ0 = (int) ((sz2Var != null ? sz2Var.Q0() : 5000L) / 1000);
        TextView textView = this.rewindButtonTextView;
        if (textView != null) {
            textView.setText(String.valueOf(iQ0));
        }
        View view = this.rewindButton;
        if (view != null) {
            view.setContentDescription(this.resources.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, iQ0, Integer.valueOf(iQ0)));
        }
    }

    private void updateSettingsButton() {
        updateButton(this.settingsAdapter.hasSettingsToShow(), this.settingsButton);
    }

    private void updateSettingsWindowSize() {
        this.settingsView.measure(0, 0);
        this.settingsWindow.setWidth(Math.min(this.settingsView.getMeasuredWidth(), getWidth() - (this.settingsWindowMargin * 2)));
        this.settingsWindow.setHeight(Math.min(getHeight() - (this.settingsWindowMargin * 2), this.settingsView.getMeasuredHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateShuffleButton() {
        ImageView imageView;
        if (isVisible() && this.isAttachedToWindow && (imageView = this.shuffleButton) != null) {
            sz2 sz2Var = this.player;
            if (!this.controlViewLayoutManager.getShowButton(imageView)) {
                updateButton(false, this.shuffleButton);
                return;
            }
            if (sz2Var == null || !sz2Var.q0(14)) {
                updateButton(false, this.shuffleButton);
                this.shuffleButton.setImageDrawable(this.shuffleOffButtonDrawable);
                this.shuffleButton.setContentDescription(this.shuffleOffContentDescription);
            } else {
                updateButton(true, this.shuffleButton);
                this.shuffleButton.setImageDrawable(sz2Var.F0() ? this.shuffleOnButtonDrawable : this.shuffleOffButtonDrawable);
                this.shuffleButton.setContentDescription(sz2Var.F0() ? this.shuffleOnContentDescription : this.shuffleOffContentDescription);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1 A[PHI: r8
  0x00a1: PHI (r8v6 long) = (r8v5 long), (r8v13 long) binds: [B:37:0x0090, B:39:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:63:0x0108  */
    /* JADX WARN: Code duplicated, block: B:74:0x0152  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc A[SYNTHETIC] */
    public void updateTimeline() {
        long jQ;
        int i;
        pb4 pb4Var;
        long j;
        long j2;
        int i2;
        boolean z;
        long[] jArr;
        c7 c7VarB;
        int i3;
        int i4;
        boolean z2;
        int i5;
        int length;
        sz2 sz2Var = this.player;
        if (sz2Var == null) {
            return;
        }
        boolean z3 = true;
        this.multiWindowTimeBar = this.showMultiWindowTimeBar && canShowMultiWindowTimeBar(sz2Var, this.window);
        long j3 = 0;
        this.currentWindowOffset = 0L;
        qb4 qb4VarB0 = sz2Var.q0(17) ? sz2Var.B0() : qb4.EMPTY;
        long j4 = -9223372036854775807L;
        if (qb4VarB0.isEmpty()) {
            if (sz2Var.q0(16)) {
                long jA = sz2Var.A();
                if (jA != -9223372036854775807L) {
                    jQ = lw4.Q(jA);
                } else {
                    jQ = 0;
                }
            } else {
                jQ = 0;
            }
            i = 0;
        } else {
            int iP0 = sz2Var.p0();
            boolean z4 = this.multiWindowTimeBar;
            int i6 = z4 ? 0 : iP0;
            int windowCount = z4 ? qb4VarB0.getWindowCount() - 1 : iP0;
            long j5 = 0;
            i = 0;
            while (i6 <= windowCount) {
                if (i6 == iP0) {
                    this.currentWindowOffset = lw4.e0(j5);
                }
                qb4VarB0.getWindow(i6, this.window);
                pb4 pb4Var2 = this.window;
                long j6 = j3;
                if (pb4Var2.m == j4) {
                    r26.g(this.multiWindowTimeBar ^ z3);
                    break;
                }
                int i7 = pb4Var2.n;
                while (true) {
                    pb4Var = this.window;
                    if (i7 <= pb4Var.o) {
                        qb4VarB0.getPeriod(i7, this.period);
                        d7 d7Var = this.period.g;
                        int i8 = d7Var.e;
                        int i9 = d7Var.b;
                        while (i8 < i9) {
                            long j7 = j4;
                            long jB = this.period.b(i8);
                            if (jB == Long.MIN_VALUE) {
                                jB = this.period.d;
                                if (jB == j7) {
                                    i2 = iP0;
                                    z = z3;
                                    j = j6;
                                } else {
                                    j = j6;
                                    j2 = jB + this.period.e;
                                    if (j2 >= j) {
                                        jArr = this.adGroupTimesMs;
                                        if (i == jArr.length) {
                                            if (jArr.length == 0) {
                                                length = 1;
                                            } else {
                                                length = jArr.length * 2;
                                            }
                                            this.adGroupTimesMs = Arrays.copyOf(jArr, length);
                                            this.playedAdGroups = Arrays.copyOf(this.playedAdGroups, length);
                                        }
                                        this.adGroupTimesMs[i] = lw4.e0(j2 + j5);
                                        boolean[] zArr = this.playedAdGroups;
                                        c7VarB = this.period.g.b(i8);
                                        i3 = c7VarB.b;
                                        if (i3 != -1) {
                                            i4 = 0;
                                            while (true) {
                                                if (i4 < i3) {
                                                    i2 = iP0;
                                                    z = true;
                                                    z2 = false;
                                                    break;
                                                }
                                                i5 = c7VarB.f[i4];
                                                i2 = iP0;
                                                z = true;
                                                if (i5 != 0 || i5 == 1) {
                                                    z2 = true;
                                                    break;
                                                } else {
                                                    i4++;
                                                    iP0 = i2;
                                                }
                                            }
                                        } else {
                                            i2 = iP0;
                                            z = true;
                                            z2 = true;
                                        }
                                        zArr[i] = !z2;
                                        i++;
                                    } else {
                                        i2 = iP0;
                                        z = true;
                                    }
                                }
                            } else {
                                j = j6;
                                j2 = jB + this.period.e;
                                if (j2 >= j) {
                                    jArr = this.adGroupTimesMs;
                                    if (i == jArr.length) {
                                        if (jArr.length == 0) {
                                            length = 1;
                                        } else {
                                            length = jArr.length * 2;
                                        }
                                        this.adGroupTimesMs = Arrays.copyOf(jArr, length);
                                        this.playedAdGroups = Arrays.copyOf(this.playedAdGroups, length);
                                    }
                                    this.adGroupTimesMs[i] = lw4.e0(j2 + j5);
                                    boolean[] zArr2 = this.playedAdGroups;
                                    c7VarB = this.period.g.b(i8);
                                    i3 = c7VarB.b;
                                    if (i3 != -1) {
                                        i2 = iP0;
                                        z = true;
                                        z2 = true;
                                    } else {
                                        i4 = 0;
                                        while (true) {
                                            if (i4 < i3) {
                                                i2 = iP0;
                                                z = true;
                                                z2 = false;
                                                break;
                                            } else {
                                                i5 = c7VarB.f[i4];
                                                i2 = iP0;
                                                z = true;
                                                if (i5 != 0) {
                                                }
                                                z2 = true;
                                                break;
                                            }
                                            i4++;
                                            iP0 = i2;
                                        }
                                    }
                                    zArr2[i] = !z2;
                                    i++;
                                } else {
                                    i2 = iP0;
                                    z = true;
                                }
                            }
                            i8++;
                            z3 = z;
                            j4 = j7;
                            j6 = j;
                            iP0 = i2;
                        }
                        i7++;
                        iP0 = iP0;
                    }
                }
                j5 += pb4Var.m;
                i6++;
                z3 = z3;
                j3 = j6;
                iP0 = iP0;
            }
            jQ = j5;
        }
        long jE0 = lw4.e0(jQ);
        TextView textView = this.durationView;
        if (textView != null) {
            textView.setText(lw4.C(this.formatBuilder, this.formatter, jE0));
        }
        TimeBar timeBar = this.timeBar;
        if (timeBar != null) {
            timeBar.setDuration(jE0);
            int length2 = this.extraAdGroupTimesMs.length;
            int i10 = i + length2;
            long[] jArr2 = this.adGroupTimesMs;
            if (i10 > jArr2.length) {
                this.adGroupTimesMs = Arrays.copyOf(jArr2, i10);
                this.playedAdGroups = Arrays.copyOf(this.playedAdGroups, i10);
            }
            System.arraycopy(this.extraAdGroupTimesMs, 0, this.adGroupTimesMs, i, length2);
            System.arraycopy(this.extraPlayedAdGroups, 0, this.playedAdGroups, i, length2);
            this.timeBar.setAdGroupTimesMs(this.adGroupTimesMs, this.playedAdGroups, i10);
        }
        updateProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTrackLists() {
        initTrackSelectionAdapter();
        updateButton(this.textTrackSelectionAdapter.getItemCount() > 0, this.subtitleButton);
        updateSettingsButton();
    }

    @Deprecated
    public void addVisibilityListener(VisibilityListener visibilityListener) {
        visibilityListener.getClass();
        this.visibilityListeners.add(visibilityListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return dispatchMediaKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        sz2 sz2Var = this.player;
        if (sz2Var == null || !isHandledMediaKey(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (sz2Var.e() == 4 || !sz2Var.q0(12)) {
                return true;
            }
            sz2Var.K0();
            return true;
        }
        if (keyCode == 89 && sz2Var.q0(11)) {
            sz2Var.M0();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            lw4.I(sz2Var, this.showPlayButtonIfSuppressed);
            return true;
        }
        if (keyCode == 87) {
            if (!sz2Var.q0(9)) {
                return true;
            }
            sz2Var.J0();
            return true;
        }
        if (keyCode == 88) {
            if (!sz2Var.q0(7)) {
                return true;
            }
            sz2Var.V();
            return true;
        }
        if (keyCode == 126) {
            lw4.H(sz2Var);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        lw4.G(sz2Var);
        return true;
    }

    public sz2 getPlayer() {
        return this.player;
    }

    public int getRepeatToggleModes() {
        return this.repeatToggleModes;
    }

    public boolean getShowShuffleButton() {
        return this.controlViewLayoutManager.getShowButton(this.shuffleButton);
    }

    public boolean getShowSubtitleButton() {
        return this.controlViewLayoutManager.getShowButton(this.subtitleButton);
    }

    public int getShowTimeoutMs() {
        return this.showTimeoutMs;
    }

    public boolean getShowVrButton() {
        return this.controlViewLayoutManager.getShowButton(this.vrButton);
    }

    public void hide() {
        this.controlViewLayoutManager.hide();
    }

    public void hideImmediately() {
        this.controlViewLayoutManager.hideImmediately();
    }

    public boolean isAnimationEnabled() {
        return this.controlViewLayoutManager.isAnimationEnabled();
    }

    public boolean isFullyVisible() {
        return this.controlViewLayoutManager.isFullyVisible();
    }

    public boolean isVisible() {
        return getVisibility() == 0;
    }

    public void notifyOnVisibilityChange() {
        Iterator<VisibilityListener> it = this.visibilityListeners.iterator();
        while (it.hasNext()) {
            it.next().onVisibilityChange(getVisibility());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.controlViewLayoutManager.onAttachedToWindow();
        this.isAttachedToWindow = true;
        if (isFullyVisible()) {
            this.controlViewLayoutManager.resetHideCallbacks();
        }
        updateAll();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.controlViewLayoutManager.onDetachedFromWindow();
        this.isAttachedToWindow = false;
        removeCallbacks(this.updateProgressAction);
        this.controlViewLayoutManager.removeHideCallbacks();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.controlViewLayoutManager.onLayout(z, i, i2, i3, i4);
    }

    @Deprecated
    public void removeVisibilityListener(VisibilityListener visibilityListener) {
        this.visibilityListeners.remove(visibilityListener);
    }

    public void requestPlayPauseFocus() {
        ImageView imageView = this.playPauseButton;
        if (imageView != null) {
            imageView.requestFocus();
        }
    }

    public void setAnimationEnabled(boolean z) {
        this.controlViewLayoutManager.setAnimationEnabled(z);
    }

    public void setExtraAdGroupMarkers(long[] jArr, boolean[] zArr) {
        if (jArr == null) {
            this.extraAdGroupTimesMs = new long[0];
            this.extraPlayedAdGroups = new boolean[0];
        } else {
            zArr.getClass();
            r26.c(jArr.length == zArr.length);
            this.extraAdGroupTimesMs = jArr;
            this.extraPlayedAdGroups = zArr;
        }
        updateTimeline();
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(OnFullScreenModeChangedListener onFullScreenModeChangedListener) {
        this.onFullScreenModeChangedListener = onFullScreenModeChangedListener;
        updateFullScreenButtonVisibility(this.fullScreenButton, onFullScreenModeChangedListener != null);
        updateFullScreenButtonVisibility(this.minimalFullScreenButton, onFullScreenModeChangedListener != null);
    }

    public void setPlayer(sz2 sz2Var) {
        r26.g(Looper.myLooper() == Looper.getMainLooper());
        r26.c(sz2Var == null || sz2Var.D0() == Looper.getMainLooper());
        sz2 sz2Var2 = this.player;
        if (sz2Var2 == sz2Var) {
            return;
        }
        if (sz2Var2 != null) {
            sz2Var2.s0(this.componentListener);
        }
        this.player = sz2Var;
        if (sz2Var != null) {
            sz2Var.z(this.componentListener);
        }
        updateAll();
    }

    public void setProgressUpdateListener(ProgressUpdateListener progressUpdateListener) {
        this.progressUpdateListener = progressUpdateListener;
    }

    public void setRepeatToggleModes(int i) {
        this.repeatToggleModes = i;
        sz2 sz2Var = this.player;
        if (sz2Var != null && sz2Var.q0(15)) {
            int i2 = this.player.i();
            if (i == 0 && i2 != 0) {
                this.player.g(0);
            } else if (i == 1 && i2 == 2) {
                this.player.g(1);
            } else if (i == 2 && i2 == 1) {
                this.player.g(2);
            }
        }
        this.controlViewLayoutManager.setShowButton(this.repeatToggleButton, i != 0);
        updateRepeatModeButton();
    }

    public void setShowFastForwardButton(boolean z) {
        this.controlViewLayoutManager.setShowButton(this.fastForwardButton, z);
        updateNavigation();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.showMultiWindowTimeBar = z;
        updateTimeline();
    }

    public void setShowNextButton(boolean z) {
        this.controlViewLayoutManager.setShowButton(this.nextButton, z);
        updateNavigation();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.showPlayButtonIfSuppressed = z;
        updatePlayPauseButton();
    }

    public void setShowPreviousButton(boolean z) {
        this.controlViewLayoutManager.setShowButton(this.previousButton, z);
        updateNavigation();
    }

    public void setShowRewindButton(boolean z) {
        this.controlViewLayoutManager.setShowButton(this.rewindButton, z);
        updateNavigation();
    }

    public void setShowShuffleButton(boolean z) {
        this.controlViewLayoutManager.setShowButton(this.shuffleButton, z);
        updateShuffleButton();
    }

    public void setShowSubtitleButton(boolean z) {
        this.controlViewLayoutManager.setShowButton(this.subtitleButton, z);
    }

    public void setShowTimeoutMs(int i) {
        this.showTimeoutMs = i;
        if (isFullyVisible()) {
            this.controlViewLayoutManager.resetHideCallbacks();
        }
    }

    public void setShowVrButton(boolean z) {
        this.controlViewLayoutManager.setShowButton(this.vrButton, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.timeBarMinUpdateIntervalMs = lw4.h(i, 16, MAX_UPDATE_INTERVAL_MS);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.vrButton;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            updateButton(onClickListener != null, this.vrButton);
        }
    }

    public void show() {
        this.controlViewLayoutManager.show();
    }

    public void updateAll() {
        updatePlayPauseButton();
        updateNavigation();
        updateRepeatModeButton();
        updateShuffleButton();
        updateTrackLists();
        updatePlaybackSpeedList();
        updateTimeline();
    }

    public PlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static int getRepeatToggleModes(TypedArray typedArray, int i) {
        return typedArray.getInt(R.styleable.PlayerControlView_repeat_toggle_modes, i);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) throws Throwable {
        int i2;
        int i3;
        PlayerControlView playerControlView;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z7;
        int i16;
        int i17;
        boolean z8;
        Context context2;
        int i18;
        int i19;
        Typeface typeface;
        ImageView imageView;
        ImageView imageView2;
        Resources resources;
        PlayerControlView playerControlView2;
        Typeface typefaceA;
        boolean z9;
        super(context, attributeSet, i);
        int i20 = R.layout.exo_player_control_view;
        int i21 = R.drawable.exo_styled_controls_play;
        int i22 = R.drawable.exo_styled_controls_pause;
        int i23 = R.drawable.exo_styled_controls_next;
        int i24 = R.drawable.exo_styled_controls_simple_fastforward;
        int resourceId = R.drawable.exo_styled_controls_previous;
        int i25 = R.drawable.exo_styled_controls_simple_rewind;
        int i26 = R.drawable.exo_styled_controls_fullscreen_exit;
        int i27 = R.drawable.exo_styled_controls_fullscreen_enter;
        int i28 = R.drawable.exo_styled_controls_repeat_off;
        int i29 = R.drawable.exo_styled_controls_repeat_one;
        int i30 = R.drawable.exo_styled_controls_repeat_all;
        int i31 = R.drawable.exo_styled_controls_shuffle_on;
        int i32 = R.drawable.exo_styled_controls_shuffle_off;
        int i33 = R.drawable.exo_styled_controls_subtitle_on;
        int i34 = R.drawable.exo_styled_controls_subtitle_off;
        int i35 = R.drawable.exo_styled_controls_vr;
        this.showPlayButtonIfSuppressed = true;
        this.showTimeoutMs = 5000;
        this.repeatToggleModes = 0;
        this.timeBarMinUpdateIntervalMs = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R.styleable.PlayerControlView, i, 0);
            try {
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_controller_layout_id, i20);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_play_icon, i21);
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_pause_icon, i22);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_next_icon, i23);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_fastforward_icon, i24);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_previous_icon, resourceId);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_rewind_icon, i25);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_fullscreen_exit_icon, i26);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_fullscreen_enter_icon, i27);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_repeat_off_icon, i28);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_repeat_one_icon, i29);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_repeat_all_icon, i30);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_shuffle_on_icon, i31);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_shuffle_off_icon, i32);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_subtitle_on_icon, i33);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_subtitle_off_icon, i34);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_vr_icon, i35);
                playerControlView = this;
                try {
                    playerControlView.showTimeoutMs = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerControlView_show_timeout, playerControlView.showTimeoutMs);
                    playerControlView.repeatToggleModes = getRepeatToggleModes(typedArrayObtainStyledAttributes, playerControlView.repeatToggleModes);
                    boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_rewind_button, true);
                    boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_fastforward_button, true);
                    boolean z12 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_previous_button, true);
                    boolean z13 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_next_button, true);
                    boolean z14 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_shuffle_button, false);
                    boolean z15 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_subtitle_button, false);
                    boolean z16 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_vr_button, false);
                    playerControlView.setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerControlView_time_bar_min_update_interval, playerControlView.timeBarMinUpdateIntervalMs));
                    boolean z17 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_animation_enabled, true);
                    typedArrayObtainStyledAttributes.recycle();
                    z6 = z17;
                    i8 = resourceId12;
                    i9 = resourceId13;
                    i10 = resourceId14;
                    i6 = resourceId15;
                    i11 = resourceId16;
                    i3 = resourceId7;
                    i4 = resourceId17;
                    z = z10;
                    z3 = z14;
                    z4 = z15;
                    z5 = z16;
                    i2 = resourceId3;
                    i5 = resourceId2;
                    i12 = resourceId5;
                    i13 = resourceId6;
                    i7 = resourceId8;
                    i14 = resourceId10;
                    i15 = resourceId11;
                    z2 = z11;
                    z7 = z13;
                    i16 = resourceId4;
                    i17 = resourceId9;
                    z8 = z12;
                } catch (Throwable th) {
                    th = th;
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            i2 = i21;
            i3 = i25;
            playerControlView = this;
            i4 = i35;
            i5 = i20;
            i6 = i33;
            i7 = i26;
            i8 = i30;
            i9 = i31;
            i10 = i32;
            i11 = i34;
            z = true;
            z2 = true;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = true;
            i12 = i23;
            i13 = i24;
            i14 = i28;
            i15 = i29;
            z7 = true;
            i16 = i22;
            i17 = i27;
            z8 = true;
        }
        LayoutInflater.from(context).inflate(i5, playerControlView);
        playerControlView.setDescendantFocusability(262144);
        ComponentListener componentListener = new ComponentListener();
        playerControlView.componentListener = componentListener;
        playerControlView.visibilityListeners = new CopyOnWriteArrayList<>();
        playerControlView.period = new nb4();
        playerControlView.window = new pb4();
        StringBuilder sb = new StringBuilder();
        playerControlView.formatBuilder = sb;
        int i36 = i17;
        int i37 = i14;
        playerControlView.formatter = new Formatter(sb, Locale.getDefault());
        playerControlView.adGroupTimesMs = new long[0];
        playerControlView.playedAdGroups = new boolean[0];
        playerControlView.extraAdGroupTimesMs = new long[0];
        playerControlView.extraPlayedAdGroups = new boolean[0];
        playerControlView.updateProgressAction = new dp0(playerControlView, 29);
        playerControlView.durationView = (TextView) playerControlView.findViewById(R.id.exo_duration);
        playerControlView.positionView = (TextView) playerControlView.findViewById(R.id.exo_position);
        ImageView imageView3 = (ImageView) playerControlView.findViewById(R.id.exo_subtitle);
        playerControlView.subtitleButton = imageView3;
        if (imageView3 != null) {
            imageView3.setOnClickListener(componentListener);
        }
        ImageView imageView4 = (ImageView) playerControlView.findViewById(R.id.exo_fullscreen);
        playerControlView.fullScreenButton = imageView4;
        int i38 = 18;
        initializeFullScreenButton(imageView4, new defpackage.i(playerControlView, i38));
        ImageView imageView5 = (ImageView) playerControlView.findViewById(R.id.exo_minimal_fullscreen);
        playerControlView.minimalFullScreenButton = imageView5;
        initializeFullScreenButton(imageView5, new defpackage.i(playerControlView, i38));
        View viewFindViewById = playerControlView.findViewById(R.id.exo_settings);
        playerControlView.settingsButton = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(componentListener);
        }
        View viewFindViewById2 = playerControlView.findViewById(R.id.exo_playback_speed);
        playerControlView.playbackSpeedButton = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(componentListener);
        }
        View viewFindViewById3 = playerControlView.findViewById(R.id.exo_audio_track);
        playerControlView.audioTrackButton = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(componentListener);
        }
        TimeBar timeBar = (TimeBar) playerControlView.findViewById(R.id.exo_progress);
        View viewFindViewById4 = playerControlView.findViewById(R.id.exo_progress_placeholder);
        if (timeBar != null) {
            playerControlView.timeBar = timeBar;
            context2 = context;
            i18 = i15;
            i19 = resourceId;
            typeface = null;
        } else if (viewFindViewById4 != null) {
            i19 = resourceId;
            i18 = i15;
            typeface = null;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, R.style.ExoStyledControls_TimeBar);
            context2 = context;
            defaultTimeBar.setId(R.id.exo_progress);
            defaultTimeBar.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            playerControlView.timeBar = defaultTimeBar;
        } else {
            context2 = context;
            i18 = i15;
            i19 = resourceId;
            typeface = null;
            playerControlView.timeBar = null;
        }
        TimeBar timeBar2 = playerControlView.timeBar;
        if (timeBar2 != null) {
            timeBar2.addListener(componentListener);
        }
        Resources resources2 = context2.getResources();
        playerControlView.resources = resources2;
        ImageView imageView6 = (ImageView) playerControlView.findViewById(R.id.exo_play_pause);
        playerControlView.playPauseButton = imageView6;
        if (imageView6 != null) {
            imageView6.setOnClickListener(componentListener);
        }
        ImageView imageView7 = (ImageView) playerControlView.findViewById(R.id.exo_prev);
        playerControlView.previousButton = imageView7;
        if (imageView7 != null) {
            imageView7.setImageDrawable(lw4.s(context2, resources2, i19));
            imageView7.setOnClickListener(componentListener);
        }
        ImageView imageView8 = (ImageView) playerControlView.findViewById(R.id.exo_next);
        playerControlView.nextButton = imageView8;
        if (imageView8 != null) {
            imageView8.setImageDrawable(lw4.s(context2, resources2, i12));
            imageView8.setOnClickListener(componentListener);
        }
        int i39 = R.font.roboto_medium_numbers;
        ThreadLocal threadLocal = ql3.a;
        if (context2.isRestricted()) {
            imageView = imageView7;
            imageView2 = imageView8;
            playerControlView2 = playerControlView;
            typefaceA = typeface;
            resources = resources2;
        } else {
            imageView = imageView7;
            imageView2 = imageView8;
            resources = resources2;
            playerControlView2 = this;
            typefaceA = ql3.a(context2, i39, new TypedValue(), 0, null, false, false);
        }
        ImageView imageView9 = (ImageView) playerControlView2.findViewById(R.id.exo_rew);
        TextView textView = (TextView) playerControlView2.findViewById(R.id.exo_rew_with_amount);
        if (imageView9 != null) {
            imageView9.setImageDrawable(lw4.s(context2, resources, i3));
            playerControlView2.rewindButton = imageView9;
            playerControlView2.rewindButtonTextView = null;
        } else if (textView != null) {
            textView.setTypeface(typefaceA);
            playerControlView2.rewindButtonTextView = textView;
            playerControlView2.rewindButton = textView;
        } else {
            playerControlView2.rewindButtonTextView = null;
            playerControlView2.rewindButton = null;
        }
        View view = playerControlView2.rewindButton;
        if (view != null) {
            view.setOnClickListener(componentListener);
        }
        ImageView imageView10 = (ImageView) playerControlView2.findViewById(R.id.exo_ffwd);
        TextView textView2 = (TextView) playerControlView2.findViewById(R.id.exo_ffwd_with_amount);
        if (imageView10 != null) {
            imageView10.setImageDrawable(lw4.s(context2, resources, i13));
            playerControlView2.fastForwardButton = imageView10;
            playerControlView2.fastForwardButtonTextView = null;
        } else if (textView2 != null) {
            textView2.setTypeface(typefaceA);
            playerControlView2.fastForwardButtonTextView = textView2;
            playerControlView2.fastForwardButton = textView2;
        } else {
            playerControlView2.fastForwardButtonTextView = null;
            playerControlView2.fastForwardButton = null;
        }
        View view2 = playerControlView2.fastForwardButton;
        if (view2 != null) {
            view2.setOnClickListener(componentListener);
        }
        ImageView imageView11 = (ImageView) playerControlView2.findViewById(R.id.exo_repeat_toggle);
        playerControlView2.repeatToggleButton = imageView11;
        if (imageView11 != null) {
            imageView11.setOnClickListener(componentListener);
        }
        ImageView imageView12 = (ImageView) playerControlView2.findViewById(R.id.exo_shuffle);
        playerControlView2.shuffleButton = imageView12;
        if (imageView12 != null) {
            imageView12.setOnClickListener(componentListener);
        }
        playerControlView2.buttonAlphaEnabled = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        playerControlView2.buttonAlphaDisabled = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        ImageView imageView13 = (ImageView) playerControlView2.findViewById(R.id.exo_vr);
        playerControlView2.vrButton = imageView13;
        if (imageView13 != null) {
            imageView13.setImageDrawable(lw4.s(context2, resources, i4));
            playerControlView2.updateButton(false, imageView13);
        }
        PlayerControlViewLayoutManager playerControlViewLayoutManager = new PlayerControlViewLayoutManager(playerControlView2);
        playerControlView2.controlViewLayoutManager = playerControlViewLayoutManager;
        playerControlViewLayoutManager.setAnimationEnabled(z6);
        SettingsAdapter settingsAdapter = playerControlView2.new SettingsAdapter(new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{lw4.s(context2, resources, R.drawable.exo_styled_controls_speed), lw4.s(context2, resources, R.drawable.exo_styled_controls_audiotrack)});
        playerControlView2.settingsAdapter = settingsAdapter;
        playerControlView2.settingsWindowMargin = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context2).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
        playerControlView2.settingsView = recyclerView;
        recyclerView.setAdapter(settingsAdapter);
        playerControlView2.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        playerControlView2.settingsWindow = popupWindow;
        if (lw4.a < 23) {
            z9 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z9 = false;
        }
        popupWindow.setOnDismissListener(componentListener);
        playerControlView2.needToHideBars = true;
        playerControlView2.trackNameProvider = new DefaultTrackNameProvider(playerControlView2.getResources());
        playerControlView2.subtitleOnButtonDrawable = lw4.s(context2, resources, i6);
        playerControlView2.subtitleOffButtonDrawable = lw4.s(context2, resources, i11);
        playerControlView2.subtitleOnContentDescription = resources.getString(R.string.exo_controls_cc_enabled_description);
        playerControlView2.subtitleOffContentDescription = resources.getString(R.string.exo_controls_cc_disabled_description);
        playerControlView2.textTrackSelectionAdapter = new TextTrackSelectionAdapter();
        playerControlView2.audioTrackSelectionAdapter = new AudioTrackSelectionAdapter();
        playerControlView2.playbackSpeedAdapter = playerControlView2.new PlaybackSpeedAdapter(resources.getStringArray(R.array.exo_controls_playback_speeds), PLAYBACK_SPEEDS);
        playerControlView2.playButtonDrawable = lw4.s(context2, resources, i2);
        playerControlView2.pauseButtonDrawable = lw4.s(context2, resources, i16);
        playerControlView2.fullScreenExitDrawable = lw4.s(context2, resources, i7);
        playerControlView2.fullScreenEnterDrawable = lw4.s(context2, resources, i36);
        playerControlView2.repeatOffButtonDrawable = lw4.s(context2, resources, i37);
        playerControlView2.repeatOneButtonDrawable = lw4.s(context2, resources, i18);
        playerControlView2.repeatAllButtonDrawable = lw4.s(context2, resources, i8);
        playerControlView2.shuffleOnButtonDrawable = lw4.s(context2, resources, i9);
        playerControlView2.shuffleOffButtonDrawable = lw4.s(context2, resources, i10);
        playerControlView2.fullScreenExitContentDescription = resources.getString(R.string.exo_controls_fullscreen_exit_description);
        playerControlView2.fullScreenEnterContentDescription = resources.getString(R.string.exo_controls_fullscreen_enter_description);
        playerControlView2.repeatOffButtonContentDescription = resources.getString(R.string.exo_controls_repeat_off_description);
        playerControlView2.repeatOneButtonContentDescription = resources.getString(R.string.exo_controls_repeat_one_description);
        playerControlView2.repeatAllButtonContentDescription = resources.getString(R.string.exo_controls_repeat_all_description);
        playerControlView2.shuffleOnContentDescription = resources.getString(R.string.exo_controls_shuffle_on_description);
        playerControlView2.shuffleOffContentDescription = resources.getString(R.string.exo_controls_shuffle_off_description);
        playerControlViewLayoutManager.setShowButton((ViewGroup) playerControlView2.findViewById(R.id.exo_bottom_bar), true);
        playerControlViewLayoutManager.setShowButton(playerControlView2.fastForwardButton, z2);
        playerControlViewLayoutManager.setShowButton(playerControlView2.rewindButton, z);
        playerControlViewLayoutManager.setShowButton(imageView, z8);
        playerControlViewLayoutManager.setShowButton(imageView2, z7);
        playerControlViewLayoutManager.setShowButton(imageView12, z3);
        playerControlViewLayoutManager.setShowButton(imageView3, z4);
        playerControlViewLayoutManager.setShowButton(imageView13, z5);
        playerControlViewLayoutManager.setShowButton(imageView11, playerControlView2.repeatToggleModes != 0 ? true : z9);
        playerControlView2.addOnLayoutChangeListener(new wv(playerControlView2, 4));
    }
}

package androidx.media3.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.ui.LegacyPlayerControlView;
import defpackage.bd2;
import defpackage.bz4;
import defpackage.c7;
import defpackage.d56;
import defpackage.d7;
import defpackage.db1;
import defpackage.ez2;
import defpackage.gz2;
import defpackage.il0;
import defpackage.jj4;
import defpackage.lw4;
import defpackage.mj4;
import defpackage.nb4;
import defpackage.oz2;
import defpackage.pb4;
import defpackage.pz2;
import defpackage.qb4;
import defpackage.qz2;
import defpackage.r26;
import defpackage.rz2;
import defpackage.su0;
import defpackage.sz2;
import defpackage.tc2;
import defpackage.uc2;
import defpackage.ui;
import defpackage.zk2;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class LegacyPlayerControlView extends FrameLayout {
    public static final int DEFAULT_REPEAT_TOGGLE_MODES = 0;
    public static final int DEFAULT_SHOW_TIMEOUT_MS = 5000;
    public static final int DEFAULT_TIME_BAR_MIN_UPDATE_INTERVAL_MS = 200;
    private static final int MAX_UPDATE_INTERVAL_MS = 1000;
    public static final int MAX_WINDOWS_FOR_MULTI_WINDOW_TIME_BAR = 100;
    private long[] adGroupTimesMs;
    private final float buttonAlphaDisabled;
    private final float buttonAlphaEnabled;
    private final ComponentListener componentListener;
    private long currentBufferedPosition;
    private long currentPosition;
    private long currentWindowOffset;
    private final TextView durationView;
    private long[] extraAdGroupTimesMs;
    private boolean[] extraPlayedAdGroups;
    private final View fastForwardButton;
    private final StringBuilder formatBuilder;
    private final Formatter formatter;
    private final Runnable hideAction;
    private long hideAtMs;
    private boolean isAttachedToWindow;
    private boolean multiWindowTimeBar;
    private final View nextButton;
    private final View pauseButton;
    private final nb4 period;
    private final View playButton;
    private boolean[] playedAdGroups;
    private sz2 player;
    private final TextView positionView;
    private final View previousButton;
    private ProgressUpdateListener progressUpdateListener;
    private final String repeatAllButtonContentDescription;
    private final Drawable repeatAllButtonDrawable;
    private final String repeatOffButtonContentDescription;
    private final Drawable repeatOffButtonDrawable;
    private final String repeatOneButtonContentDescription;
    private final Drawable repeatOneButtonDrawable;
    private final ImageView repeatToggleButton;
    private int repeatToggleModes;
    private final View rewindButton;
    private boolean scrubbing;
    private boolean showFastForwardButton;
    private boolean showMultiWindowTimeBar;
    private boolean showNextButton;
    private boolean showPlayButtonIfSuppressed;
    private boolean showPreviousButton;
    private boolean showRewindButton;
    private boolean showShuffleButton;
    private int showTimeoutMs;
    private final ImageView shuffleButton;
    private final Drawable shuffleOffButtonDrawable;
    private final String shuffleOffContentDescription;
    private final Drawable shuffleOnButtonDrawable;
    private final String shuffleOnContentDescription;
    private final TimeBar timeBar;
    private int timeBarMinUpdateIntervalMs;
    private final Runnable updateProgressAction;
    private final CopyOnWriteArrayList<VisibilityListener> visibilityListeners;
    private final View vrButton;
    private final pb4 window;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Api21 {
        private Api21() {
        }

        public static boolean isAccessibilityFocused(View view) {
            return view.isAccessibilityFocused();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public final class ComponentListener implements qz2, TimeBar.OnScrubListener, View.OnClickListener {
        private ComponentListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            sz2 sz2Var = LegacyPlayerControlView.this.player;
            if (sz2Var == null) {
                return;
            }
            if (LegacyPlayerControlView.this.nextButton == view) {
                sz2Var.J0();
                return;
            }
            if (LegacyPlayerControlView.this.previousButton == view) {
                sz2Var.V();
                return;
            }
            if (LegacyPlayerControlView.this.fastForwardButton == view) {
                if (sz2Var.e() != 4) {
                    sz2Var.K0();
                    return;
                }
                return;
            }
            if (LegacyPlayerControlView.this.rewindButton == view) {
                sz2Var.M0();
                return;
            }
            if (LegacyPlayerControlView.this.playButton == view) {
                lw4.H(sz2Var);
                return;
            }
            if (LegacyPlayerControlView.this.pauseButton == view) {
                lw4.G(sz2Var);
            } else if (LegacyPlayerControlView.this.repeatToggleButton == view) {
                sz2Var.g(d56.a(sz2Var.i(), LegacyPlayerControlView.this.repeatToggleModes));
            } else if (LegacyPlayerControlView.this.shuffleButton == view) {
                sz2Var.v(!sz2Var.F0());
            }
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onCues(il0 il0Var) {
        }

        @Override // defpackage.qz2
        public void onEvents(sz2 sz2Var, pz2 pz2Var) {
            db1 db1Var = pz2Var.a;
            db1 db1Var2 = pz2Var.a;
            if (db1Var.a(4, 5)) {
                LegacyPlayerControlView.this.updatePlayPauseButton();
            }
            if (db1Var2.a(4, 5, 7)) {
                LegacyPlayerControlView.this.updateProgress();
            }
            if (pz2Var.a(8)) {
                LegacyPlayerControlView.this.updateRepeatModeButton();
            }
            if (pz2Var.a(9)) {
                LegacyPlayerControlView.this.updateShuffleButton();
            }
            if (db1Var2.a(8, 9, 11, 0, 13)) {
                LegacyPlayerControlView.this.updateNavigation();
            }
            if (db1Var2.a(11, 0)) {
                LegacyPlayerControlView.this.updateTimeline();
            }
        }

        @Override // defpackage.qz2
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
        }

        @Override // androidx.media3.ui.TimeBar.OnScrubListener
        public void onScrubMove(TimeBar timeBar, long j) {
            if (LegacyPlayerControlView.this.positionView != null) {
                LegacyPlayerControlView.this.positionView.setText(lw4.C(LegacyPlayerControlView.this.formatBuilder, LegacyPlayerControlView.this.formatter, j));
            }
        }

        @Override // androidx.media3.ui.TimeBar.OnScrubListener
        public void onScrubStart(TimeBar timeBar, long j) {
            LegacyPlayerControlView.this.scrubbing = true;
            if (LegacyPlayerControlView.this.positionView != null) {
                LegacyPlayerControlView.this.positionView.setText(lw4.C(LegacyPlayerControlView.this.formatBuilder, LegacyPlayerControlView.this.formatter, j));
            }
        }

        @Override // androidx.media3.ui.TimeBar.OnScrubListener
        public void onScrubStop(TimeBar timeBar, long j, boolean z) {
            LegacyPlayerControlView.this.scrubbing = false;
            if (z || LegacyPlayerControlView.this.player == null) {
                return;
            }
            LegacyPlayerControlView legacyPlayerControlView = LegacyPlayerControlView.this;
            legacyPlayerControlView.seekToTimeBarPosition(legacyPlayerControlView.player, j);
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
    public interface ProgressUpdateListener {
        void onProgressUpdate(long j, long j2);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface VisibilityListener {
        void onVisibilityChange(int i);
    }

    static {
        uc2.a("media3.ui");
    }

    public LegacyPlayerControlView(Context context) {
        this(context, null);
    }

    private static boolean canShowMultiWindowTimeBar(qb4 qb4Var, pb4 pb4Var) {
        if (qb4Var.getWindowCount() > 100) {
            return false;
        }
        int windowCount = qb4Var.getWindowCount();
        for (int i = 0; i < windowCount; i++) {
            if (qb4Var.getWindow(i, pb4Var).m == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    private void hideAfterTimeout() {
        removeCallbacks(this.hideAction);
        if (this.showTimeoutMs <= 0) {
            this.hideAtMs = -9223372036854775807L;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i = this.showTimeoutMs;
        this.hideAtMs = jUptimeMillis + ((long) i);
        if (this.isAttachedToWindow) {
            postDelayed(this.hideAction, i);
        }
    }

    @SuppressLint({"InlinedApi"})
    private static boolean isHandledMediaKey(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    private void requestPlayPauseAccessibilityFocus() {
        View view;
        View view2;
        boolean zA0 = lw4.a0(this.player, this.showPlayButtonIfSuppressed);
        if (zA0 && (view2 = this.playButton) != null) {
            view2.sendAccessibilityEvent(8);
        } else {
            if (zA0 || (view = this.pauseButton) == null) {
                return;
            }
            view.sendAccessibilityEvent(8);
        }
    }

    private void requestPlayPauseFocus() {
        View view;
        View view2;
        boolean zA0 = lw4.a0(this.player, this.showPlayButtonIfSuppressed);
        if (zA0 && (view2 = this.playButton) != null) {
            view2.requestFocus();
        } else {
            if (zA0 || (view = this.pauseButton) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    private void seekTo(sz2 sz2Var, int i, long j) {
        sz2Var.p(i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seekToTimeBarPosition(sz2 sz2Var, long j) {
        int iP0;
        qb4 qb4VarB0 = sz2Var.B0();
        if (this.multiWindowTimeBar && !qb4VarB0.isEmpty()) {
            int windowCount = qb4VarB0.getWindowCount();
            iP0 = 0;
            while (true) {
                long jE0 = lw4.e0(qb4VarB0.getWindow(iP0, this.window).m);
                if (j < jE0) {
                    break;
                }
                if (iP0 == windowCount - 1) {
                    j = jE0;
                    break;
                } else {
                    j -= jE0;
                    iP0++;
                }
            }
        } else {
            iP0 = sz2Var.p0();
        }
        seekTo(sz2Var, iP0, j);
        updateProgress();
    }

    private void updateAll() {
        updatePlayPauseButton();
        updateNavigation();
        updateRepeatModeButton();
        updateShuffleButton();
        updateTimeline();
    }

    private void updateButton(boolean z, boolean z2, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z2);
        view.setAlpha(z2 ? this.buttonAlphaEnabled : this.buttonAlphaDisabled);
        view.setVisibility(z ? 0 : 8);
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
                zQ0 = sz2Var.q0(5);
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
            updateButton(this.showPreviousButton, zQ2, this.previousButton);
            updateButton(this.showRewindButton, zQ3, this.rewindButton);
            updateButton(this.showFastForwardButton, zQ4, this.fastForwardButton);
            updateButton(this.showNextButton, zQ1, this.nextButton);
            TimeBar timeBar = this.timeBar;
            if (timeBar != null) {
                timeBar.setEnabled(zQ0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayPauseButton() {
        boolean z;
        boolean z2;
        if (isVisible() && this.isAttachedToWindow) {
            boolean zA0 = lw4.a0(this.player, this.showPlayButtonIfSuppressed);
            View view = this.playButton;
            boolean z3 = true;
            if (view != null) {
                z = !zA0 && view.isFocused();
                if (lw4.a < 21) {
                    z2 = z;
                } else {
                    z2 = !zA0 && Api21.isAccessibilityFocused(this.playButton);
                }
                this.playButton.setVisibility(zA0 ? 0 : 8);
            } else {
                z = false;
                z2 = false;
            }
            View view2 = this.pauseButton;
            if (view2 != null) {
                z |= zA0 && view2.isFocused();
                if (lw4.a < 21) {
                    z3 = z;
                } else if (!zA0 || !Api21.isAccessibilityFocused(this.pauseButton)) {
                    z3 = false;
                }
                z2 |= z3;
                this.pauseButton.setVisibility(zA0 ? 8 : 0);
            }
            if (z) {
                requestPlayPauseFocus();
            }
            if (z2) {
                requestPlayPauseAccessibilityFocus();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateProgress() {
        long jC0;
        long jH0;
        if (isVisible() && this.isAttachedToWindow) {
            sz2 sz2Var = this.player;
            if (sz2Var != null) {
                jC0 = sz2Var.c0() + this.currentWindowOffset;
                jH0 = sz2Var.H0() + this.currentWindowOffset;
            } else {
                jC0 = 0;
                jH0 = 0;
            }
            boolean z = jC0 != this.currentPosition;
            boolean z2 = jH0 != this.currentBufferedPosition;
            this.currentPosition = jC0;
            this.currentBufferedPosition = jH0;
            TextView textView = this.positionView;
            if (textView != null && !this.scrubbing && z) {
                textView.setText(lw4.C(this.formatBuilder, this.formatter, jC0));
            }
            TimeBar timeBar = this.timeBar;
            if (timeBar != null) {
                timeBar.setPosition(jC0);
                this.timeBar.setBufferedPosition(jH0);
            }
            ProgressUpdateListener progressUpdateListener = this.progressUpdateListener;
            if (progressUpdateListener != null && (z || z2)) {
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
                updateButton(false, false, imageView);
                return;
            }
            sz2 sz2Var = this.player;
            if (sz2Var == null) {
                updateButton(true, false, imageView);
                this.repeatToggleButton.setImageDrawable(this.repeatOffButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatOffButtonContentDescription);
                return;
            }
            updateButton(true, true, imageView);
            int i = sz2Var.i();
            if (i == 0) {
                this.repeatToggleButton.setImageDrawable(this.repeatOffButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatOffButtonContentDescription);
            } else if (i == 1) {
                this.repeatToggleButton.setImageDrawable(this.repeatOneButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatOneButtonContentDescription);
            } else if (i == 2) {
                this.repeatToggleButton.setImageDrawable(this.repeatAllButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatAllButtonContentDescription);
            }
            this.repeatToggleButton.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateShuffleButton() {
        ImageView imageView;
        if (isVisible() && this.isAttachedToWindow && (imageView = this.shuffleButton) != null) {
            sz2 sz2Var = this.player;
            if (!this.showShuffleButton) {
                updateButton(false, false, imageView);
                return;
            }
            if (sz2Var == null) {
                updateButton(true, false, imageView);
                this.shuffleButton.setImageDrawable(this.shuffleOffButtonDrawable);
                this.shuffleButton.setContentDescription(this.shuffleOffContentDescription);
            } else {
                updateButton(true, true, imageView);
                this.shuffleButton.setImageDrawable(sz2Var.F0() ? this.shuffleOnButtonDrawable : this.shuffleOffButtonDrawable);
                this.shuffleButton.setContentDescription(sz2Var.F0() ? this.shuffleOnContentDescription : this.shuffleOffContentDescription);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0097 A[PHI: r5
  0x0097: PHI (r5v10 long) = (r5v9 long), (r5v16 long) binds: [B:33:0x0088, B:35:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0 A[SYNTHETIC] */
    public void updateTimeline() {
        int i;
        pb4 pb4Var;
        long j;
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
        this.multiWindowTimeBar = this.showMultiWindowTimeBar && canShowMultiWindowTimeBar(sz2Var.B0(), this.window);
        long j2 = 0;
        this.currentWindowOffset = 0L;
        qb4 qb4VarB0 = sz2Var.B0();
        if (qb4VarB0.isEmpty()) {
            i = 0;
        } else {
            int iP0 = sz2Var.p0();
            boolean z4 = this.multiWindowTimeBar;
            int i6 = z4 ? 0 : iP0;
            int windowCount = z4 ? qb4VarB0.getWindowCount() - 1 : iP0;
            long j3 = 0;
            i = 0;
            while (i6 <= windowCount) {
                if (i6 == iP0) {
                    this.currentWindowOffset = lw4.e0(j3);
                }
                qb4VarB0.getWindow(i6, this.window);
                pb4 pb4Var2 = this.window;
                long j4 = -9223372036854775807L;
                if (pb4Var2.m == -9223372036854775807L) {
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
                            long j5 = j2;
                            long jB = this.period.b(i8);
                            if (jB == Long.MIN_VALUE) {
                                jB = this.period.d;
                                if (jB == j4) {
                                    i2 = iP0;
                                    z = z3;
                                } else {
                                    j = jB + this.period.e;
                                    if (j >= j5) {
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
                                        this.adGroupTimesMs[i] = lw4.e0(j + j3);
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
                                j = jB + this.period.e;
                                if (j >= j5) {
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
                                    this.adGroupTimesMs[i] = lw4.e0(j + j3);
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
                            j2 = j5;
                            iP0 = i2;
                            j4 = -9223372036854775807L;
                        }
                        i7++;
                        iP0 = iP0;
                        j4 = -9223372036854775807L;
                    }
                }
                j3 += pb4Var.m;
                i6++;
                z3 = z3;
                iP0 = iP0;
            }
            j2 = j3;
        }
        long jE0 = lw4.e0(j2);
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
            if (sz2Var.e() == 4) {
                return true;
            }
            sz2Var.K0();
            return true;
        }
        if (keyCode == 89) {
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
            sz2Var.J0();
            return true;
        }
        if (keyCode == 88) {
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

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.hideAction);
        } else if (motionEvent.getAction() == 1) {
            hideAfterTimeout();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public sz2 getPlayer() {
        return this.player;
    }

    public int getRepeatToggleModes() {
        return this.repeatToggleModes;
    }

    public boolean getShowShuffleButton() {
        return this.showShuffleButton;
    }

    public int getShowTimeoutMs() {
        return this.showTimeoutMs;
    }

    public boolean getShowVrButton() {
        View view = this.vrButton;
        return view != null && view.getVisibility() == 0;
    }

    public void hide() {
        if (isVisible()) {
            setVisibility(8);
            Iterator<VisibilityListener> it = this.visibilityListeners.iterator();
            while (it.hasNext()) {
                it.next().onVisibilityChange(getVisibility());
            }
            removeCallbacks(this.updateProgressAction);
            removeCallbacks(this.hideAction);
            this.hideAtMs = -9223372036854775807L;
        }
    }

    public boolean isVisible() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttachedToWindow = true;
        long j = this.hideAtMs;
        if (j != -9223372036854775807L) {
            long jUptimeMillis = j - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                hide();
            } else {
                postDelayed(this.hideAction, jUptimeMillis);
            }
        } else if (isVisible()) {
            hideAfterTimeout();
        }
        updateAll();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isAttachedToWindow = false;
        removeCallbacks(this.updateProgressAction);
        removeCallbacks(this.hideAction);
    }

    public void removeVisibilityListener(VisibilityListener visibilityListener) {
        this.visibilityListeners.remove(visibilityListener);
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
        if (sz2Var != null) {
            int i2 = sz2Var.i();
            if (i == 0 && i2 != 0) {
                this.player.g(0);
            } else if (i == 1 && i2 == 2) {
                this.player.g(1);
            } else if (i == 2 && i2 == 1) {
                this.player.g(2);
            }
        }
        updateRepeatModeButton();
    }

    public void setShowFastForwardButton(boolean z) {
        this.showFastForwardButton = z;
        updateNavigation();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.showMultiWindowTimeBar = z;
        updateTimeline();
    }

    public void setShowNextButton(boolean z) {
        this.showNextButton = z;
        updateNavigation();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.showPlayButtonIfSuppressed = z;
        updatePlayPauseButton();
    }

    public void setShowPreviousButton(boolean z) {
        this.showPreviousButton = z;
        updateNavigation();
    }

    public void setShowRewindButton(boolean z) {
        this.showRewindButton = z;
        updateNavigation();
    }

    public void setShowShuffleButton(boolean z) {
        this.showShuffleButton = z;
        updateShuffleButton();
    }

    public void setShowTimeoutMs(int i) {
        this.showTimeoutMs = i;
        if (isVisible()) {
            hideAfterTimeout();
        }
    }

    public void setShowVrButton(boolean z) {
        View view = this.vrButton;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.timeBarMinUpdateIntervalMs = lw4.h(i, 16, MAX_UPDATE_INTERVAL_MS);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.vrButton;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            updateButton(getShowVrButton(), onClickListener != null, this.vrButton);
        }
    }

    public void show() {
        if (!isVisible()) {
            setVisibility(0);
            Iterator<VisibilityListener> it = this.visibilityListeners.iterator();
            while (it.hasNext()) {
                it.next().onVisibilityChange(getVisibility());
            }
            updateAll();
            requestPlayPauseFocus();
            requestPlayPauseAccessibilityFocus();
        }
        hideAfterTimeout();
    }

    public LegacyPlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static int getRepeatToggleModes(TypedArray typedArray, int i) {
        return typedArray.getInt(R.styleable.LegacyPlayerControlView_repeat_toggle_modes, i);
    }

    public LegacyPlayerControlView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public LegacyPlayerControlView(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        int resourceId = R.layout.exo_legacy_player_control_view;
        this.showPlayButtonIfSuppressed = true;
        this.showTimeoutMs = 5000;
        this.repeatToggleModes = 0;
        this.timeBarMinUpdateIntervalMs = 200;
        this.hideAtMs = -9223372036854775807L;
        this.showRewindButton = true;
        this.showFastForwardButton = true;
        this.showPreviousButton = true;
        this.showNextButton = true;
        this.showShuffleButton = false;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R.styleable.LegacyPlayerControlView, i, 0);
            try {
                this.showTimeoutMs = typedArrayObtainStyledAttributes.getInt(R.styleable.LegacyPlayerControlView_show_timeout, this.showTimeoutMs);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.LegacyPlayerControlView_controller_layout_id, resourceId);
                this.repeatToggleModes = getRepeatToggleModes(typedArrayObtainStyledAttributes, this.repeatToggleModes);
                this.showRewindButton = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LegacyPlayerControlView_show_rewind_button, this.showRewindButton);
                this.showFastForwardButton = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LegacyPlayerControlView_show_fastforward_button, this.showFastForwardButton);
                this.showPreviousButton = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LegacyPlayerControlView_show_previous_button, this.showPreviousButton);
                this.showNextButton = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LegacyPlayerControlView_show_next_button, this.showNextButton);
                this.showShuffleButton = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LegacyPlayerControlView_show_shuffle_button, this.showShuffleButton);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(R.styleable.LegacyPlayerControlView_time_bar_min_update_interval, this.timeBarMinUpdateIntervalMs));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.visibilityListeners = new CopyOnWriteArrayList<>();
        this.period = new nb4();
        this.window = new pb4();
        StringBuilder sb = new StringBuilder();
        this.formatBuilder = sb;
        this.formatter = new Formatter(sb, Locale.getDefault());
        this.adGroupTimesMs = new long[0];
        this.playedAdGroups = new boolean[0];
        this.extraAdGroupTimesMs = new long[0];
        this.extraPlayedAdGroups = new boolean[0];
        ComponentListener componentListener = new ComponentListener();
        this.componentListener = componentListener;
        final int i2 = 0;
        this.updateProgressAction = new Runnable(this) { // from class: i22
            public final /* synthetic */ LegacyPlayerControlView S;

            {
                this.S = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        this.S.updateProgress();
                        break;
                    default:
                        this.S.hide();
                        break;
                }
            }
        };
        final int i3 = 1;
        this.hideAction = new Runnable(this) { // from class: i22
            public final /* synthetic */ LegacyPlayerControlView S;

            {
                this.S = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        this.S.updateProgress();
                        break;
                    default:
                        this.S.hide();
                        break;
                }
            }
        };
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        TimeBar timeBar = (TimeBar) findViewById(R.id.exo_progress);
        View viewFindViewById = findViewById(R.id.exo_progress_placeholder);
        if (timeBar != null) {
            this.timeBar = timeBar;
        } else if (viewFindViewById != null) {
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2);
            defaultTimeBar.setId(R.id.exo_progress);
            defaultTimeBar.setLayoutParams(viewFindViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
            viewGroup.removeView(viewFindViewById);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.timeBar = defaultTimeBar;
        } else {
            this.timeBar = null;
        }
        this.durationView = (TextView) findViewById(R.id.exo_duration);
        this.positionView = (TextView) findViewById(R.id.exo_position);
        TimeBar timeBar2 = this.timeBar;
        if (timeBar2 != null) {
            timeBar2.addListener(componentListener);
        }
        View viewFindViewById2 = findViewById(R.id.exo_play);
        this.playButton = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(componentListener);
        }
        View viewFindViewById3 = findViewById(R.id.exo_pause);
        this.pauseButton = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(componentListener);
        }
        View viewFindViewById4 = findViewById(R.id.exo_prev);
        this.previousButton = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(componentListener);
        }
        View viewFindViewById5 = findViewById(R.id.exo_next);
        this.nextButton = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(componentListener);
        }
        View viewFindViewById6 = findViewById(R.id.exo_rew);
        this.rewindButton = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(componentListener);
        }
        View viewFindViewById7 = findViewById(R.id.exo_ffwd);
        this.fastForwardButton = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(componentListener);
        }
        ImageView imageView = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.repeatToggleButton = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(componentListener);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_shuffle);
        this.shuffleButton = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(componentListener);
        }
        View viewFindViewById8 = findViewById(R.id.exo_vr);
        this.vrButton = viewFindViewById8;
        setShowVrButton(false);
        updateButton(false, false, viewFindViewById8);
        Resources resources = context.getResources();
        this.buttonAlphaEnabled = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.buttonAlphaDisabled = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.repeatOffButtonDrawable = lw4.s(context, resources, R.drawable.exo_legacy_controls_repeat_off);
        this.repeatOneButtonDrawable = lw4.s(context, resources, R.drawable.exo_legacy_controls_repeat_one);
        this.repeatAllButtonDrawable = lw4.s(context, resources, R.drawable.exo_legacy_controls_repeat_all);
        this.shuffleOnButtonDrawable = lw4.s(context, resources, R.drawable.exo_legacy_controls_shuffle_on);
        this.shuffleOffButtonDrawable = lw4.s(context, resources, R.drawable.exo_legacy_controls_shuffle_off);
        this.repeatOffButtonContentDescription = resources.getString(R.string.exo_controls_repeat_off_description);
        this.repeatOneButtonContentDescription = resources.getString(R.string.exo_controls_repeat_one_description);
        this.repeatAllButtonContentDescription = resources.getString(R.string.exo_controls_repeat_all_description);
        this.shuffleOnContentDescription = resources.getString(R.string.exo_controls_shuffle_on_description);
        this.shuffleOffContentDescription = resources.getString(R.string.exo_controls_shuffle_off_description);
        this.currentPosition = -9223372036854775807L;
        this.currentBufferedPosition = -9223372036854775807L;
    }
}

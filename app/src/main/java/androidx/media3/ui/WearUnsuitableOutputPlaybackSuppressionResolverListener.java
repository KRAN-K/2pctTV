package androidx.media3.ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.SystemClock;
import defpackage.bd2;
import defpackage.bz4;
import defpackage.ez2;
import defpackage.gz2;
import defpackage.i74;
import defpackage.il0;
import defpackage.jj4;
import defpackage.lw4;
import defpackage.mj4;
import defpackage.oz2;
import defpackage.pz2;
import defpackage.qb4;
import defpackage.qz2;
import defpackage.r26;
import defpackage.rz2;
import defpackage.su0;
import defpackage.sz2;
import defpackage.tc2;
import defpackage.ui;
import defpackage.yb0;
import defpackage.zk2;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class WearUnsuitableOutputPlaybackSuppressionResolverListener implements qz2 {
    public static final long DEFAULT_PLAYBACK_SUPPRESSION_AUTO_RESUME_TIMEOUT_MS = TimeUnit.MINUTES.toMillis(5);
    private static final String EXTRA_BLUETOOTH_SETTINGS_CLOSE_ON_CONNECT = "EXTRA_CLOSE_ON_CONNECT";
    private static final String EXTRA_BLUETOOTH_SETTINGS_CONNECTION_ONLY = "EXTRA_CONNECTION_ONLY";
    private static final String EXTRA_BLUETOOTH_SETTINGS_FILTER_TYPE = "android.bluetooth.devicepicker.extra.FILTER_TYPE";
    private static final String EXTRA_OUTPUT_SWITCHER_PACKAGE_NAME = "com.android.settings.panel.extra.PACKAGE_NAME";
    private static final int FILTER_TYPE_AUDIO = 1;
    private static final String OUTPUT_SWITCHER_INTENT_ACTION_NAME = "com.android.settings.panel.action.MEDIA_OUTPUT";
    private final Context applicationContext;
    private final long autoResumeTimeoutAfterUnsuitableOutputSuppressionMs;
    private final yb0 clock;
    private long unsuitableOutputPlaybackSuppressionStartRealtimeMs;

    public WearUnsuitableOutputPlaybackSuppressionResolverListener(Context context) {
        this(context, DEFAULT_PLAYBACK_SUPPRESSION_AUTO_RESUME_TIMEOUT_MS);
    }

    private static ComponentName getSystemOrSystemUpdatedAppComponent(Context context, Intent intent) {
        ApplicationInfo applicationInfo;
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 0).iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                return new ComponentName(activityInfo.packageName, activityInfo.name);
            }
        }
        return null;
    }

    private static void launchSystemMediaOutputSwitcherUi(Context context) {
        Intent intentPutExtra = new Intent(OUTPUT_SWITCHER_INTENT_ACTION_NAME).addFlags(268435456).putExtra(EXTRA_OUTPUT_SWITCHER_PACKAGE_NAME, context.getPackageName());
        ComponentName systemOrSystemUpdatedAppComponent = getSystemOrSystemUpdatedAppComponent(context, intentPutExtra);
        if (systemOrSystemUpdatedAppComponent != null) {
            intentPutExtra.setComponent(systemOrSystemUpdatedAppComponent);
            context.startActivity(intentPutExtra);
            return;
        }
        Intent intentPutExtra2 = new Intent("android.settings.BLUETOOTH_SETTINGS").addFlags(268468224).putExtra(EXTRA_BLUETOOTH_SETTINGS_CLOSE_ON_CONNECT, true).putExtra(EXTRA_BLUETOOTH_SETTINGS_CONNECTION_ONLY, true).putExtra(EXTRA_BLUETOOTH_SETTINGS_FILTER_TYPE, 1);
        ComponentName systemOrSystemUpdatedAppComponent2 = getSystemOrSystemUpdatedAppComponent(context, intentPutExtra2);
        if (systemOrSystemUpdatedAppComponent2 != null) {
            intentPutExtra2.setComponent(systemOrSystemUpdatedAppComponent2);
            context.startActivity(intentPutExtra2);
        }
    }

    @Override // defpackage.qz2
    public /* bridge */ /* synthetic */ void onCues(il0 il0Var) {
    }

    @Override // defpackage.qz2
    public void onEvents(sz2 sz2Var, pz2 pz2Var) {
        Context context = this.applicationContext;
        if (lw4.a < 20 || !context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return;
        }
        if ((pz2Var.a(6) || pz2Var.a(5)) && sz2Var.s() && sz2Var.z0() == 3) {
            sz2Var.pause();
            ((i74) this.clock).getClass();
            this.unsuitableOutputPlaybackSuppressionStartRealtimeMs = SystemClock.elapsedRealtime();
            if (pz2Var.a(5)) {
                launchSystemMediaOutputSwitcherUi(this.applicationContext);
                return;
            }
            return;
        }
        if (pz2Var.a(6) && sz2Var.z0() == 0 && this.unsuitableOutputPlaybackSuppressionStartRealtimeMs != -9223372036854775807L) {
            ((i74) this.clock).getClass();
            if (SystemClock.elapsedRealtime() - this.unsuitableOutputPlaybackSuppressionStartRealtimeMs < this.autoResumeTimeoutAfterUnsuitableOutputSuppressionMs) {
                this.unsuitableOutputPlaybackSuppressionStartRealtimeMs = -9223372036854775807L;
                sz2Var.f();
            }
        }
    }

    @Override // defpackage.qz2
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
    }

    public WearUnsuitableOutputPlaybackSuppressionResolverListener(Context context, long j) {
        this(context, j, yb0.a);
    }

    @Override // defpackage.qz2
    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
    }

    @Override // defpackage.qz2
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(rz2 rz2Var, rz2 rz2Var2, int i) {
    }

    public WearUnsuitableOutputPlaybackSuppressionResolverListener(Context context, long j, yb0 yb0Var) {
        r26.c(j >= 0);
        this.applicationContext = context.getApplicationContext();
        this.autoResumeTimeoutAfterUnsuitableOutputSuppressionMs = j;
        this.clock = yb0Var;
        this.unsuitableOutputPlaybackSuppressionStartRealtimeMs = -9223372036854775807L;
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

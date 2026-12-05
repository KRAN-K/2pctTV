package androidx.media3.exoplayer.ima;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.UiElement;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import defpackage.bd2;
import defpackage.bz4;
import defpackage.c7;
import defpackage.cd2;
import defpackage.d7;
import defpackage.dj3;
import defpackage.ez2;
import defpackage.g;
import defpackage.gz2;
import defpackage.hc2;
import defpackage.il0;
import defpackage.in0;
import defpackage.jc2;
import defpackage.jj4;
import defpackage.kc2;
import defpackage.lc2;
import defpackage.lk1;
import defpackage.lw4;
import defpackage.mc2;
import defpackage.mj4;
import defpackage.nb4;
import defpackage.nc2;
import defpackage.o8;
import defpackage.oc2;
import defpackage.oz2;
import defpackage.pc2;
import defpackage.pz2;
import defpackage.qb4;
import defpackage.qi5;
import defpackage.qz2;
import defpackage.r26;
import defpackage.r8;
import defpackage.rz2;
import defpackage.st;
import defpackage.su0;
import defpackage.sz2;
import defpackage.t00;
import defpackage.t8;
import defpackage.tc2;
import defpackage.ui;
import defpackage.v6;
import defpackage.w7;
import defpackage.zk2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class AdTagLoader implements qz2 {
    private static final int AD_PROGRESS_UPDATE_INTERVAL_MS = 200;
    private static final int IMA_AD_STATE_NONE = 0;
    private static final int IMA_AD_STATE_PAUSED = 2;
    private static final int IMA_AD_STATE_PLAYING = 1;
    private static final long IMA_DURATION_UNSET = -1;
    private static final String IMA_SDK_SETTINGS_PLAYER_TYPE = "google/exo.ext.ima";
    private static final String IMA_SDK_SETTINGS_PLAYER_VERSION = "1.4.0";
    private static final String TAG = "AdTagLoader";
    private static final long THRESHOLD_AD_MATCH_US = 1000;
    private static final long THRESHOLD_AD_PRELOAD_MS = 4000;
    private static final long THRESHOLD_END_OF_CONTENT_MS = 5000;
    private final List<VideoAdPlayer.VideoAdPlayerCallback> adCallbacks;
    private final AdDisplayContainer adDisplayContainer;
    private final st adInfoByAdMediaInfo;
    private final Runnable adLoadTimeoutRunnable;
    private d7 adPlaybackState;
    private final in0 adTagDataSpec;
    private final Object adsId;
    private final AdsLoader adsLoader;
    private AdsManager adsManager;
    private boolean bufferingAd;
    private final ComponentListener componentListener;
    private final ImaUtil.Configuration configuration;
    private long contentDurationMs;
    private final List<o8> eventListeners;
    private long fakeContentProgressElapsedRealtimeMs;
    private long fakeContentProgressOffsetMs;
    private final Handler handler;
    private AdInfo imaAdInfo;
    private AdMediaInfo imaAdMediaInfo;
    private int imaAdState;
    private final ImaUtil.ImaFactory imaFactory;
    private boolean imaPausedContent;
    private boolean isAdsManagerInitialized;
    private VideoProgressUpdate lastAdProgress;
    private VideoProgressUpdate lastContentProgress;
    private int lastVolumePercent;
    private r8 pendingAdLoadError;
    private String pendingAdMimeType;
    private AdInfo pendingAdPrepareErrorAdInfo;
    private Object pendingAdRequestContext;
    private long pendingContentPositionMs;
    private final nb4 period;
    private sz2 player;
    private boolean playingAd;
    private int playingAdIndexInAdGroup;
    private boolean released;
    private boolean sentContentComplete;
    private boolean sentPendingContentPositionMs;
    private final List<String> supportedMimeTypes;
    private qb4 timeline;
    private final Runnable updateAdProgressRunnable;
    private long waitingForPreloadElapsedRealtimeMs;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.ima.AdTagLoader$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType;

        static {
            int[] iArr = new int[AdEvent.AdEventType.values().length];
            $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType = iArr;
            try {
                iArr[AdEvent.AdEventType.AD_BREAK_FETCH_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.CONTENT_PAUSE_REQUESTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.TAPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.CLICKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.CONTENT_RESUME_REQUESTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.LOG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.LOADED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AdInfo {
        public final int adGroupIndex;
        public final int adIndexInAdGroup;

        public AdInfo(int i, int i2) {
            this.adGroupIndex = i;
            this.adIndexInAdGroup = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && AdInfo.class == obj.getClass()) {
                AdInfo adInfo = (AdInfo) obj;
                if (this.adGroupIndex == adInfo.adGroupIndex && this.adIndexInAdGroup == adInfo.adIndexInAdGroup) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.adGroupIndex * 31) + this.adIndexInAdGroup;
        }

        public String toString() {
            return "(" + this.adGroupIndex + ", " + this.adIndexInAdGroup + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public final class ComponentListener implements AdsLoader.AdsLoadedListener, ContentProgressProvider, AdEvent.AdEventListener, AdErrorEvent.AdErrorListener, VideoAdPlayer {
        private ComponentListener() {
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void addCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
            AdTagLoader.this.adCallbacks.add(videoAdPlayerCallback);
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
        public VideoProgressUpdate getAdProgress() {
            throw new IllegalStateException("Unexpected call to getAdProgress when using preloading");
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider
        public VideoProgressUpdate getContentProgress() {
            VideoProgressUpdate contentVideoProgressUpdate = AdTagLoader.this.getContentVideoProgressUpdate();
            if (AdTagLoader.this.configuration.debugModeEnabled) {
                qi5.c("Content progress: " + ImaUtil.getStringForVideoProgressUpdate(contentVideoProgressUpdate));
            }
            if (AdTagLoader.this.waitingForPreloadElapsedRealtimeMs != -9223372036854775807L) {
                if (SystemClock.elapsedRealtime() - AdTagLoader.this.waitingForPreloadElapsedRealtimeMs >= AdTagLoader.THRESHOLD_AD_PRELOAD_MS) {
                    AdTagLoader.this.waitingForPreloadElapsedRealtimeMs = -9223372036854775807L;
                    AdTagLoader.this.handleAdGroupLoadError(new IOException("Ad preloading timed out"));
                    AdTagLoader.this.maybeNotifyPendingAdLoadError();
                    return contentVideoProgressUpdate;
                }
            } else if (AdTagLoader.this.pendingContentPositionMs != -9223372036854775807L && AdTagLoader.this.player != null && AdTagLoader.this.player.e() == 2 && AdTagLoader.this.isWaitingForFirstAdToPreload()) {
                AdTagLoader.this.waitingForPreloadElapsedRealtimeMs = SystemClock.elapsedRealtime();
            }
            return contentVideoProgressUpdate;
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VolumeProvider
        public int getVolume() {
            return AdTagLoader.this.getPlayerVolumePercent();
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void loadAd(AdMediaInfo adMediaInfo, AdPodInfo adPodInfo) {
            try {
                AdTagLoader.this.loadAdInternal(adMediaInfo, adPodInfo);
            } catch (RuntimeException e) {
                AdTagLoader.this.maybeNotifyInternalError("loadAd", e);
            }
        }

        @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
        public void onAdError(AdErrorEvent adErrorEvent) {
            AdError error = adErrorEvent.getError();
            if (AdTagLoader.this.configuration.debugModeEnabled) {
                synchronized (qi5.a) {
                    qi5.a("onAdError", error);
                }
            }
            if (AdTagLoader.this.adsManager == null) {
                AdTagLoader.this.pendingAdRequestContext = null;
                AdTagLoader.this.adPlaybackState = new d7(AdTagLoader.this.adsId, new long[0]);
                AdTagLoader.this.updateAdPlaybackState();
            } else if (ImaUtil.isAdGroupLoadError(error)) {
                try {
                    AdTagLoader.this.handleAdGroupLoadError(error);
                } catch (RuntimeException e) {
                    AdTagLoader.this.maybeNotifyInternalError("onAdError", e);
                }
            }
            if (AdTagLoader.this.pendingAdLoadError == null) {
                AdTagLoader.this.pendingAdLoadError = new r8(error);
            }
            AdTagLoader.this.maybeNotifyPendingAdLoadError();
        }

        @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
        public void onAdEvent(AdEvent adEvent) {
            AdEvent.AdEventType type = adEvent.getType();
            if (AdTagLoader.this.configuration.debugModeEnabled && type != AdEvent.AdEventType.AD_PROGRESS) {
                qi5.c("onAdEvent: " + type);
            }
            try {
                AdTagLoader.this.handleAdEvent(adEvent);
            } catch (RuntimeException e) {
                AdTagLoader.this.maybeNotifyInternalError("onAdEvent", e);
            }
        }

        @Override // com.google.ads.interactivemedia.v3.api.AdsLoader.AdsLoadedListener
        public void onAdsManagerLoaded(AdsManagerLoadedEvent adsManagerLoadedEvent) {
            AdsManager adsManager = adsManagerLoadedEvent.getAdsManager();
            if (!lw4.a(AdTagLoader.this.pendingAdRequestContext, adsManagerLoadedEvent.getUserRequestContext())) {
                adsManager.destroy();
                return;
            }
            AdTagLoader.this.pendingAdRequestContext = null;
            AdTagLoader.this.adsManager = adsManager;
            adsManager.addAdErrorListener(this);
            if (AdTagLoader.this.configuration.applicationAdErrorListener != null) {
                adsManager.addAdErrorListener(AdTagLoader.this.configuration.applicationAdErrorListener);
            }
            adsManager.addAdEventListener(this);
            if (AdTagLoader.this.configuration.applicationAdEventListener != null) {
                adsManager.addAdEventListener(AdTagLoader.this.configuration.applicationAdEventListener);
            }
            try {
                AdTagLoader.this.adPlaybackState = new d7(AdTagLoader.this.adsId, ImaUtil.getAdGroupTimesUsForCuePoints(adsManager.getAdCuePoints()));
                AdTagLoader.this.updateAdPlaybackState();
            } catch (RuntimeException e) {
                AdTagLoader.this.maybeNotifyInternalError("onAdsManagerLoaded", e);
            }
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void pauseAd(AdMediaInfo adMediaInfo) {
            try {
                AdTagLoader.this.pauseAdInternal(adMediaInfo);
            } catch (RuntimeException e) {
                AdTagLoader.this.maybeNotifyInternalError("pauseAd", e);
            }
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void playAd(AdMediaInfo adMediaInfo) {
            try {
                AdTagLoader.this.playAdInternal(adMediaInfo);
            } catch (RuntimeException e) {
                AdTagLoader.this.maybeNotifyInternalError("playAd", e);
            }
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void removeCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
            AdTagLoader.this.adCallbacks.remove(videoAdPlayerCallback);
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void stopAd(AdMediaInfo adMediaInfo) {
            try {
                AdTagLoader.this.stopAdInternal(adMediaInfo);
            } catch (RuntimeException e) {
                AdTagLoader.this.maybeNotifyInternalError("stopAd", e);
            }
        }

        public /* synthetic */ ComponentListener(AdTagLoader adTagLoader, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void release() {
        }
    }

    public AdTagLoader(Context context, ImaUtil.Configuration configuration, ImaUtil.ImaFactory imaFactory, List<String> list, in0 in0Var, Object obj, ViewGroup viewGroup) {
        this.configuration = configuration;
        this.imaFactory = imaFactory;
        ImaSdkSettings imaSdkSettingsCreateImaSdkSettings = configuration.imaSdkSettings;
        final int i = 1;
        if (imaSdkSettingsCreateImaSdkSettings == null) {
            imaSdkSettingsCreateImaSdkSettings = imaFactory.createImaSdkSettings();
            if (configuration.debugModeEnabled) {
                imaSdkSettingsCreateImaSdkSettings.setDebugMode(true);
            }
        }
        imaSdkSettingsCreateImaSdkSettings.setPlayerType(IMA_SDK_SETTINGS_PLAYER_TYPE);
        imaSdkSettingsCreateImaSdkSettings.setPlayerVersion(IMA_SDK_SETTINGS_PLAYER_VERSION);
        this.supportedMimeTypes = list;
        this.adTagDataSpec = in0Var;
        this.adsId = obj;
        this.period = new nb4();
        Looper imaLooper = ImaUtil.getImaLooper();
        int i2 = lw4.a;
        this.handler = new Handler(imaLooper, null);
        ComponentListener componentListener = new ComponentListener(this, null);
        this.componentListener = componentListener;
        this.eventListeners = new ArrayList();
        ArrayList arrayList = new ArrayList(1);
        this.adCallbacks = arrayList;
        VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback = configuration.applicationVideoAdPlayerCallback;
        if (videoAdPlayerCallback != null) {
            arrayList.add(videoAdPlayerCallback);
        }
        final int i3 = 0;
        this.updateAdProgressRunnable = new Runnable(this) { // from class: androidx.media3.exoplayer.ima.a
            public final /* synthetic */ AdTagLoader S;

            {
                this.S = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        this.S.updateAdProgress();
                        break;
                    default:
                        this.S.handleAdLoadTimeout();
                        break;
                }
            }
        };
        this.adInfoByAdMediaInfo = lk1.b();
        VideoProgressUpdate videoProgressUpdate = VideoProgressUpdate.VIDEO_TIME_NOT_READY;
        this.lastContentProgress = videoProgressUpdate;
        this.lastAdProgress = videoProgressUpdate;
        this.fakeContentProgressElapsedRealtimeMs = -9223372036854775807L;
        this.fakeContentProgressOffsetMs = -9223372036854775807L;
        this.pendingContentPositionMs = -9223372036854775807L;
        this.waitingForPreloadElapsedRealtimeMs = -9223372036854775807L;
        this.contentDurationMs = -9223372036854775807L;
        this.timeline = qb4.EMPTY;
        this.adPlaybackState = d7.g;
        this.adLoadTimeoutRunnable = new Runnable(this) { // from class: androidx.media3.exoplayer.ima.a
            public final /* synthetic */ AdTagLoader S;

            {
                this.S = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        this.S.updateAdProgress();
                        break;
                    default:
                        this.S.handleAdLoadTimeout();
                        break;
                }
            }
        };
        if (viewGroup != null) {
            this.adDisplayContainer = imaFactory.createAdDisplayContainer(viewGroup, componentListener);
        } else {
            this.adDisplayContainer = imaFactory.createAudioAdDisplayContainer(context, componentListener);
        }
        Collection<CompanionAdSlot> collection = configuration.companionAdSlots;
        if (collection != null) {
            this.adDisplayContainer.setCompanionSlots(collection);
        }
        this.adsLoader = requestAds(context, imaSdkSettingsCreateImaSdkSettings, this.adDisplayContainer);
    }

    private void destroyAdsManager() {
        AdsManager adsManager = this.adsManager;
        if (adsManager != null) {
            adsManager.removeAdErrorListener(this.componentListener);
            AdErrorEvent.AdErrorListener adErrorListener = this.configuration.applicationAdErrorListener;
            if (adErrorListener != null) {
                this.adsManager.removeAdErrorListener(adErrorListener);
            }
            this.adsManager.removeAdEventListener(this.componentListener);
            AdEvent.AdEventListener adEventListener = this.configuration.applicationAdEventListener;
            if (adEventListener != null) {
                this.adsManager.removeAdEventListener(adEventListener);
            }
            this.adsManager.destroy();
            this.adsManager = null;
        }
    }

    private void ensureSentContentCompleteIfAtEndOfStream() {
        c7 c7VarB;
        int i;
        if (this.sentContentComplete || this.contentDurationMs == -9223372036854775807L || this.pendingContentPositionMs != -9223372036854775807L) {
            return;
        }
        sz2 sz2Var = this.player;
        sz2Var.getClass();
        long contentPeriodPositionMs = getContentPeriodPositionMs(sz2Var, this.timeline, this.period);
        if (THRESHOLD_END_OF_CONTENT_MS + contentPeriodPositionMs < this.contentDurationMs) {
            return;
        }
        int iD = this.adPlaybackState.d(lw4.Q(contentPeriodPositionMs), lw4.Q(this.contentDurationMs));
        if (iD == -1 || this.adPlaybackState.b(iD).a == Long.MIN_VALUE || ((i = (c7VarB = this.adPlaybackState.b(iD)).b) != -1 && c7VarB.b(-1) >= i)) {
            sendContentComplete();
        }
    }

    private int getAdGroupIndexForAdPod(AdPodInfo adPodInfo) {
        return adPodInfo.getPodIndex() == -1 ? this.adPlaybackState.b - 1 : getAdGroupIndexForCuePointTimeSeconds(adPodInfo.getTimeOffset());
    }

    private int getAdGroupIndexForCuePointTimeSeconds(double d) {
        long jRound = Math.round(((double) ((float) d)) * 1000000.0d);
        int i = 0;
        while (true) {
            d7 d7Var = this.adPlaybackState;
            if (i >= d7Var.b) {
                throw new IllegalStateException("Failed to find cue point");
            }
            long j = d7Var.b(i).a;
            if (j != Long.MIN_VALUE && Math.abs(j - jRound) < THRESHOLD_AD_MATCH_US) {
                return i;
            }
            i++;
        }
    }

    private String getAdMediaInfoString(AdMediaInfo adMediaInfo) {
        AdInfo adInfo = (AdInfo) this.adInfoByAdMediaInfo.get(adMediaInfo);
        StringBuilder sb = new StringBuilder("AdMediaInfo[");
        sb.append(adMediaInfo == null ? "null" : adMediaInfo.getUrl());
        sb.append(", ");
        sb.append(adInfo);
        sb.append("]");
        return sb.toString();
    }

    private VideoProgressUpdate getAdVideoProgressUpdate() {
        sz2 sz2Var = this.player;
        if (sz2Var == null) {
            return this.lastAdProgress;
        }
        if (this.imaAdState == 0 || !this.playingAd) {
            return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
        }
        long duration = sz2Var.getDuration();
        return duration == -9223372036854775807L ? VideoProgressUpdate.VIDEO_TIME_NOT_READY : new VideoProgressUpdate(this.player.P0(), duration);
    }

    private static long getContentPeriodPositionMs(sz2 sz2Var, qb4 qb4Var, nb4 nb4Var) {
        long jC0 = sz2Var.c0();
        return qb4Var.isEmpty() ? jC0 : jC0 - lw4.e0(qb4Var.getPeriod(sz2Var.B(), nb4Var).e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VideoProgressUpdate getContentVideoProgressUpdate() {
        boolean z = this.contentDurationMs != -9223372036854775807L;
        long contentPeriodPositionMs = this.pendingContentPositionMs;
        if (contentPeriodPositionMs != -9223372036854775807L) {
            this.sentPendingContentPositionMs = true;
        } else {
            sz2 sz2Var = this.player;
            if (sz2Var == null) {
                return this.lastContentProgress;
            }
            if (this.fakeContentProgressElapsedRealtimeMs != -9223372036854775807L) {
                contentPeriodPositionMs = this.fakeContentProgressOffsetMs + (SystemClock.elapsedRealtime() - this.fakeContentProgressElapsedRealtimeMs);
            } else {
                if (this.imaAdState != 0 || this.playingAd || !z) {
                    return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
                }
                contentPeriodPositionMs = getContentPeriodPositionMs(sz2Var, this.timeline, this.period);
            }
        }
        return new VideoProgressUpdate(contentPeriodPositionMs, z ? this.contentDurationMs : IMA_DURATION_UNSET);
    }

    private int getLoadingAdGroupIndex() {
        sz2 sz2Var = this.player;
        if (sz2Var == null) {
            return -1;
        }
        long jQ = lw4.Q(getContentPeriodPositionMs(sz2Var, this.timeline, this.period));
        int iD = this.adPlaybackState.d(jQ, lw4.Q(this.contentDurationMs));
        return iD == -1 ? this.adPlaybackState.c(jQ, lw4.Q(this.contentDurationMs)) : iD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getPlayerVolumePercent() {
        sz2 sz2Var = this.player;
        if (sz2Var == null) {
            return this.lastVolumePercent;
        }
        if (sz2Var.q0(22)) {
            return (int) (sz2Var.getVolume() * 100.0f);
        }
        return sz2Var.i0().a(1) ? 100 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void handleAdEvent(AdEvent adEvent) {
        if (this.adsManager == null) {
            return;
        }
        int i = 0;
        switch (AnonymousClass1.$SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[adEvent.getType().ordinal()]) {
            case 1:
                String str = adEvent.getAdData().get("adBreakTime");
                str.getClass();
                if (this.configuration.debugModeEnabled) {
                    qi5.c("Fetch error for ad at " + str + " seconds");
                }
                double d = Double.parseDouble(str);
                markAdGroupInErrorStateAndClearPendingContentPosition(d == -1.0d ? this.adPlaybackState.b - 1 : getAdGroupIndexForCuePointTimeSeconds(d));
                break;
            case 2:
                this.imaPausedContent = true;
                pauseContentInternal();
                break;
            case 3:
                while (i < this.eventListeners.size()) {
                    this.eventListeners.get(i).getClass();
                    i++;
                }
                break;
            case 4:
                while (i < this.eventListeners.size()) {
                    this.eventListeners.get(i).getClass();
                    i++;
                }
                break;
            case 5:
                this.imaPausedContent = false;
                resumeContentInternal();
                break;
            case 6:
                qi5.f("AdEvent: " + adEvent.getAdData());
                break;
            case 7:
                this.pendingAdMimeType = adEvent.getAd().getContentType();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAdGroupLoadError(Exception exc) {
        int loadingAdGroupIndex = getLoadingAdGroupIndex();
        if (loadingAdGroupIndex == -1) {
            qi5.h("Unable to determine ad group index for ad group load error", exc);
            return;
        }
        markAdGroupInErrorStateAndClearPendingContentPosition(loadingAdGroupIndex);
        if (this.pendingAdLoadError == null) {
            this.pendingAdLoadError = new r8(new IOException(cd2.l(loadingAdGroupIndex, "Failed to load ad group "), exc));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAdLoadTimeout() {
        handleAdGroupLoadError(new IOException("Ad loading timed out"));
        maybeNotifyPendingAdLoadError();
    }

    private void handleAdPrepareError(int i, int i2, Exception exc) {
        if (this.configuration.debugModeEnabled) {
            String strK = t00.k(i2, i, "Prepare error for ad ", " in group ");
            synchronized (qi5.a) {
                qi5.a(strK, exc);
            }
        }
        if (this.adsManager == null) {
            qi5.g("Ignoring ad prepare error after release");
            return;
        }
        if (this.imaAdState == 0) {
            this.fakeContentProgressElapsedRealtimeMs = SystemClock.elapsedRealtime();
            long jE0 = lw4.e0(this.adPlaybackState.b(i).a);
            this.fakeContentProgressOffsetMs = jE0;
            if (jE0 == Long.MIN_VALUE) {
                this.fakeContentProgressOffsetMs = this.contentDurationMs;
            }
            this.pendingAdPrepareErrorAdInfo = new AdInfo(i, i2);
        } else {
            AdMediaInfo adMediaInfo = this.imaAdMediaInfo;
            adMediaInfo.getClass();
            if (i2 > this.playingAdIndexInAdGroup) {
                for (int i3 = 0; i3 < this.adCallbacks.size(); i3++) {
                    this.adCallbacks.get(i3).onEnded(adMediaInfo);
                }
            }
            this.playingAdIndexInAdGroup = this.adPlaybackState.b(i).b(-1);
            for (int i4 = 0; i4 < this.adCallbacks.size(); i4++) {
                this.adCallbacks.get(i4).onError(adMediaInfo);
            }
        }
        this.adPlaybackState = this.adPlaybackState.i(i, i2);
        updateAdPlaybackState();
    }

    private void handlePlayerStateChanged(boolean z, int i) {
        if (this.playingAd && this.imaAdState == 1) {
            boolean z2 = this.bufferingAd;
            if (!z2 && i == 2) {
                this.bufferingAd = true;
                AdMediaInfo adMediaInfo = this.imaAdMediaInfo;
                adMediaInfo.getClass();
                for (int i2 = 0; i2 < this.adCallbacks.size(); i2++) {
                    this.adCallbacks.get(i2).onBuffering(adMediaInfo);
                }
                stopUpdatingAdProgress();
            } else if (z2 && i == 3) {
                this.bufferingAd = false;
                updateAdProgress();
            }
        }
        int i3 = this.imaAdState;
        if (i3 == 0 && i == 2 && z) {
            ensureSentContentCompleteIfAtEndOfStream();
            return;
        }
        if (i3 == 0 || i != 4) {
            return;
        }
        AdMediaInfo adMediaInfo2 = this.imaAdMediaInfo;
        if (adMediaInfo2 == null) {
            qi5.g("onEnded without ad media info");
        } else {
            for (int i4 = 0; i4 < this.adCallbacks.size(); i4++) {
                this.adCallbacks.get(i4).onEnded(adMediaInfo2);
            }
        }
        if (this.configuration.debugModeEnabled) {
            qi5.c("VideoAdPlayerCallback.onEnded in onPlaybackStateChanged");
        }
    }

    private void handleTimelineOrPositionChanged() {
        sz2 sz2Var = this.player;
        if (this.adsManager == null || sz2Var == null) {
            return;
        }
        if (!this.playingAd && !sz2Var.m()) {
            ensureSentContentCompleteIfAtEndOfStream();
            if (!this.sentContentComplete && !this.timeline.isEmpty()) {
                long contentPeriodPositionMs = getContentPeriodPositionMs(sz2Var, this.timeline, this.period);
                this.timeline.getPeriod(sz2Var.B(), this.period);
                nb4 nb4Var = this.period;
                if (nb4Var.g.d(lw4.Q(contentPeriodPositionMs), nb4Var.d) != -1) {
                    this.sentPendingContentPositionMs = false;
                    this.pendingContentPositionMs = contentPeriodPositionMs;
                }
            }
        }
        boolean z = this.playingAd;
        int i = this.playingAdIndexInAdGroup;
        boolean zM = sz2Var.m();
        this.playingAd = zM;
        int iM = zM ? sz2Var.M() : -1;
        this.playingAdIndexInAdGroup = iM;
        if (z && iM != i) {
            AdMediaInfo adMediaInfo = this.imaAdMediaInfo;
            if (adMediaInfo == null) {
                qi5.g("onEnded without ad media info");
            } else {
                AdInfo adInfo = (AdInfo) this.adInfoByAdMediaInfo.get(adMediaInfo);
                int i2 = this.playingAdIndexInAdGroup;
                if (i2 == -1 || (adInfo != null && adInfo.adIndexInAdGroup < i2)) {
                    for (int i3 = 0; i3 < this.adCallbacks.size(); i3++) {
                        this.adCallbacks.get(i3).onEnded(adMediaInfo);
                    }
                    if (this.configuration.debugModeEnabled) {
                        qi5.c("VideoAdPlayerCallback.onEnded in onTimelineChanged/onPositionDiscontinuity");
                    }
                }
            }
        }
        if (!this.sentContentComplete && !z && this.playingAd && this.imaAdState == 0) {
            c7 c7VarB = this.adPlaybackState.b(sz2Var.o0());
            if (c7VarB.a == Long.MIN_VALUE) {
                sendContentComplete();
            } else {
                this.fakeContentProgressElapsedRealtimeMs = SystemClock.elapsedRealtime();
                long jE0 = lw4.e0(c7VarB.a);
                this.fakeContentProgressOffsetMs = jE0;
                if (jE0 == Long.MIN_VALUE) {
                    this.fakeContentProgressOffsetMs = this.contentDurationMs;
                }
            }
        }
        if (isWaitingForCurrentAdToLoad()) {
            this.handler.removeCallbacks(this.adLoadTimeoutRunnable);
            this.handler.postDelayed(this.adLoadTimeoutRunnable, this.configuration.adPreloadTimeoutMs);
        }
    }

    private static boolean hasMidrollAdGroups(d7 d7Var) {
        int i = d7Var.b;
        if (i != 1) {
            return (i == 2 && d7Var.b(0).a == 0 && d7Var.b(1).a == Long.MIN_VALUE) ? false : true;
        }
        long j = d7Var.b(0).a;
        return (j == 0 || j == Long.MIN_VALUE) ? false : true;
    }

    private boolean isWaitingForCurrentAdToLoad() {
        int iO0;
        sz2 sz2Var = this.player;
        if (sz2Var == null || (iO0 = sz2Var.o0()) == -1) {
            return false;
        }
        c7 c7VarB = this.adPlaybackState.b(iO0);
        int iM = sz2Var.M();
        int i = c7VarB.b;
        return i == -1 || i <= iM || c7VarB.f[iM] == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isWaitingForFirstAdToPreload() {
        int loadingAdGroupIndex;
        sz2 sz2Var = this.player;
        if (sz2Var == null || (loadingAdGroupIndex = getLoadingAdGroupIndex()) == -1) {
            return false;
        }
        c7 c7VarB = this.adPlaybackState.b(loadingAdGroupIndex);
        int i = c7VarB.b;
        return (i == -1 || i == 0 || c7VarB.f[0] == 0) && lw4.e0(c7VarB.a) - getContentPeriodPositionMs(sz2Var, this.timeline, this.period) < this.configuration.adPreloadTimeoutMs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deactivate$0(sz2 sz2Var) {
        sz2Var.s0(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAdInternal(AdMediaInfo adMediaInfo, AdPodInfo adPodInfo) {
        int i;
        oc2 oc2Var;
        c7 c7VarB;
        int i2;
        if (this.adsManager == null) {
            if (this.configuration.debugModeEnabled) {
                qi5.c("loadAd after release " + getAdMediaInfoString(adMediaInfo) + ", ad pod " + adPodInfo);
                return;
            }
            return;
        }
        int adGroupIndexForAdPod = getAdGroupIndexForAdPod(adPodInfo);
        boolean z = true;
        int adPosition = adPodInfo.getAdPosition() - 1;
        AdInfo adInfo = new AdInfo(adGroupIndexForAdPod, adPosition);
        this.adInfoByAdMediaInfo.e(adMediaInfo, adInfo);
        if (this.configuration.debugModeEnabled) {
            qi5.c("loadAd " + getAdMediaInfoString(adMediaInfo));
        }
        d7 d7Var = this.adPlaybackState;
        if (adGroupIndexForAdPod < d7Var.b && (i2 = (c7VarB = d7Var.b(adGroupIndexForAdPod)).b) != -1 && adPosition < i2 && c7VarB.f[adPosition] == 4) {
            return;
        }
        sz2 sz2Var = this.player;
        if (sz2Var != null && sz2Var.o0() == adGroupIndexForAdPod && this.player.M() == adPosition) {
            this.handler.removeCallbacks(this.adLoadTimeoutRunnable);
        }
        d7 d7VarG = this.adPlaybackState.g(adInfo.adGroupIndex, Math.max(adPodInfo.getTotalAds(), this.adPlaybackState.b(adInfo.adGroupIndex).f.length));
        this.adPlaybackState = d7VarG;
        c7 c7VarB2 = d7VarG.b(adInfo.adGroupIndex);
        for (int i3 = 0; i3 < adPosition; i3++) {
            if (c7VarB2.f[i3] == 0) {
                this.adPlaybackState = this.adPlaybackState.i(adGroupIndexForAdPod, i3);
            }
        }
        hc2 hc2Var = new hc2();
        kc2 kc2Var = new kc2();
        List list = Collections.EMPTY_LIST;
        dj3 dj3Var = dj3.V;
        mc2 mc2Var = new mc2();
        pc2 pc2Var = pc2.d;
        String url = adMediaInfo.getUrl();
        Uri uri = url == null ? null : Uri.parse(url);
        String str = this.pendingAdMimeType;
        if (str != null) {
            this.pendingAdMimeType = null;
        } else {
            str = null;
        }
        d7 d7Var2 = this.adPlaybackState;
        int i4 = adInfo.adGroupIndex;
        int i5 = adInfo.adIndexInAdGroup;
        if (((Uri) kc2Var.e) != null && ((UUID) kc2Var.d) == null) {
            z = false;
        }
        r26.g(z);
        if (uri != null) {
            i = i4;
            oc2Var = new oc2(uri, str, ((UUID) kc2Var.d) != null ? new lc2(kc2Var) : null, null, list, null, dj3Var, -9223372036854775807L);
        } else {
            i = i4;
            oc2Var = null;
        }
        this.adPlaybackState = d7Var2.j(i, i5, new tc2("", new jc2(hc2Var), oc2Var, new nc2(mc2Var), bd2.J, pc2Var));
        updateAdPlaybackState();
    }

    private void markAdGroupInErrorStateAndClearPendingContentPosition(int i) {
        c7 c7VarB = this.adPlaybackState.b(i);
        if (c7VarB.b == -1) {
            d7 d7VarG = this.adPlaybackState.g(i, Math.max(1, c7VarB.f.length));
            this.adPlaybackState = d7VarG;
            c7VarB = d7VarG.b(i);
        }
        for (int i2 = 0; i2 < c7VarB.b; i2++) {
            if (c7VarB.f[i2] == 0) {
                if (this.configuration.debugModeEnabled) {
                    qi5.c("Removing ad " + i2 + " in ad group " + i);
                }
                this.adPlaybackState = this.adPlaybackState.i(i, i2);
            }
        }
        updateAdPlaybackState();
        this.pendingContentPositionMs = -9223372036854775807L;
        this.fakeContentProgressElapsedRealtimeMs = -9223372036854775807L;
    }

    private void maybeInitializeAdsManager(long j, long j2) {
        AdsManager adsManager = this.adsManager;
        if (this.isAdsManagerInitialized || adsManager == null) {
            return;
        }
        this.isAdsManagerInitialized = true;
        AdsRenderingSettings adsRenderingSettings = setupAdsRendering(j, j2);
        if (adsRenderingSettings == null) {
            destroyAdsManager();
        } else {
            adsManager.init(adsRenderingSettings);
            adsManager.start();
            if (this.configuration.debugModeEnabled) {
                qi5.c("Initialized with ads rendering settings: " + adsRenderingSettings);
            }
        }
        updateAdPlaybackState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeNotifyInternalError(String str, Exception exc) {
        String str2 = "Internal error in " + str;
        qi5.e(TAG, str2, exc);
        int i = 0;
        while (true) {
            d7 d7Var = this.adPlaybackState;
            if (i >= d7Var.b) {
                break;
            }
            this.adPlaybackState = d7Var.q(i);
            i++;
        }
        updateAdPlaybackState();
        for (int i2 = 0; i2 < this.eventListeners.size(); i2++) {
            ((t8) this.eventListeners.get(i2)).a(new r8(new RuntimeException(str2, exc)), this.adTagDataSpec);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeNotifyPendingAdLoadError() {
        if (this.pendingAdLoadError != null) {
            for (int i = 0; i < this.eventListeners.size(); i++) {
                ((t8) this.eventListeners.get(i)).a(this.pendingAdLoadError, this.adTagDataSpec);
            }
            this.pendingAdLoadError = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseAdInternal(AdMediaInfo adMediaInfo) {
        if (this.configuration.debugModeEnabled) {
            qi5.c("pauseAd " + getAdMediaInfoString(adMediaInfo));
        }
        if (this.adsManager == null || this.imaAdState == 0) {
            return;
        }
        if (this.configuration.debugModeEnabled && !adMediaInfo.equals(this.imaAdMediaInfo)) {
            qi5.g("Unexpected pauseAd for " + getAdMediaInfoString(adMediaInfo) + ", expected " + getAdMediaInfoString(this.imaAdMediaInfo));
        }
        this.imaAdState = 2;
        for (int i = 0; i < this.adCallbacks.size(); i++) {
            this.adCallbacks.get(i).onPause(adMediaInfo);
        }
    }

    private void pauseContentInternal() {
        this.imaAdState = 0;
        if (this.sentPendingContentPositionMs) {
            this.pendingContentPositionMs = -9223372036854775807L;
            this.sentPendingContentPositionMs = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playAdInternal(AdMediaInfo adMediaInfo) {
        if (this.configuration.debugModeEnabled) {
            qi5.c("playAd " + getAdMediaInfoString(adMediaInfo));
        }
        if (this.adsManager == null) {
            return;
        }
        if (this.imaAdState == 1) {
            qi5.g("Unexpected playAd without stopAd");
        }
        int i = 0;
        if (this.imaAdState == 0) {
            this.fakeContentProgressElapsedRealtimeMs = -9223372036854775807L;
            this.fakeContentProgressOffsetMs = -9223372036854775807L;
            this.imaAdState = 1;
            this.imaAdMediaInfo = adMediaInfo;
            AdInfo adInfo = (AdInfo) this.adInfoByAdMediaInfo.get(adMediaInfo);
            adInfo.getClass();
            this.imaAdInfo = adInfo;
            for (int i2 = 0; i2 < this.adCallbacks.size(); i2++) {
                this.adCallbacks.get(i2).onPlay(adMediaInfo);
            }
            AdInfo adInfo2 = this.pendingAdPrepareErrorAdInfo;
            if (adInfo2 != null && adInfo2.equals(this.imaAdInfo)) {
                this.pendingAdPrepareErrorAdInfo = null;
                while (i < this.adCallbacks.size()) {
                    this.adCallbacks.get(i).onError(adMediaInfo);
                    i++;
                }
            }
            updateAdProgress();
        } else {
            this.imaAdState = 1;
            r26.g(adMediaInfo.equals(this.imaAdMediaInfo));
            while (i < this.adCallbacks.size()) {
                this.adCallbacks.get(i).onResume(adMediaInfo);
                i++;
            }
        }
        sz2 sz2Var = this.player;
        if (sz2Var == null || !sz2Var.s()) {
            AdsManager adsManager = this.adsManager;
            adsManager.getClass();
            adsManager.pause();
        }
    }

    private AdsLoader requestAds(Context context, ImaSdkSettings imaSdkSettings, AdDisplayContainer adDisplayContainer) {
        AdsLoader adsLoaderCreateAdsLoader = this.imaFactory.createAdsLoader(context, imaSdkSettings, adDisplayContainer);
        adsLoaderCreateAdsLoader.addAdErrorListener(this.componentListener);
        AdErrorEvent.AdErrorListener adErrorListener = this.configuration.applicationAdErrorListener;
        if (adErrorListener != null) {
            adsLoaderCreateAdsLoader.addAdErrorListener(adErrorListener);
        }
        adsLoaderCreateAdsLoader.addAdsLoadedListener(this.componentListener);
        try {
            AdsRequest adsRequestForAdTagDataSpec = ImaUtil.getAdsRequestForAdTagDataSpec(this.imaFactory, this.adTagDataSpec);
            Object obj = new Object();
            this.pendingAdRequestContext = obj;
            adsRequestForAdTagDataSpec.setUserRequestContext(obj);
            Boolean bool = this.configuration.enableContinuousPlayback;
            if (bool != null) {
                adsRequestForAdTagDataSpec.setContinuousPlayback(bool.booleanValue());
            }
            int i = this.configuration.vastLoadTimeoutMs;
            if (i != -1) {
                adsRequestForAdTagDataSpec.setVastLoadTimeout(i);
            }
            adsRequestForAdTagDataSpec.setContentProgressProvider(this.componentListener);
            adsLoaderCreateAdsLoader.requestAds(adsRequestForAdTagDataSpec);
            return adsLoaderCreateAdsLoader;
        } catch (IOException e) {
            this.adPlaybackState = new d7(this.adsId, new long[0]);
            updateAdPlaybackState();
            this.pendingAdLoadError = new r8(e);
            maybeNotifyPendingAdLoadError();
            return adsLoaderCreateAdsLoader;
        }
    }

    private void resumeContentInternal() {
        AdInfo adInfo = this.imaAdInfo;
        if (adInfo != null) {
            this.adPlaybackState = this.adPlaybackState.q(adInfo.adGroupIndex);
            updateAdPlaybackState();
        }
    }

    private void sendContentComplete() {
        int i = 0;
        for (int i2 = 0; i2 < this.adCallbacks.size(); i2++) {
            this.adCallbacks.get(i2).onContentComplete();
        }
        this.sentContentComplete = true;
        if (this.configuration.debugModeEnabled) {
            qi5.c("adsLoader.contentComplete");
        }
        while (true) {
            d7 d7Var = this.adPlaybackState;
            if (i >= d7Var.b) {
                updateAdPlaybackState();
                return;
            } else {
                if (d7Var.b(i).a != Long.MIN_VALUE) {
                    this.adPlaybackState = this.adPlaybackState.q(i);
                }
                i++;
            }
        }
    }

    private AdsRenderingSettings setupAdsRendering(long j, long j2) {
        AdsRenderingSettings adsRenderingSettingsCreateAdsRenderingSettings = this.imaFactory.createAdsRenderingSettings();
        adsRenderingSettingsCreateAdsRenderingSettings.setEnablePreloading(true);
        List<String> list = this.configuration.adMediaMimeTypes;
        if (list == null) {
            list = this.supportedMimeTypes;
        }
        adsRenderingSettingsCreateAdsRenderingSettings.setMimeTypes(list);
        int i = this.configuration.mediaLoadTimeoutMs;
        if (i != -1) {
            adsRenderingSettingsCreateAdsRenderingSettings.setLoadVideoTimeout(i);
        }
        int i2 = this.configuration.mediaBitrate;
        if (i2 != -1) {
            adsRenderingSettingsCreateAdsRenderingSettings.setBitrateKbps(i2 / 1000);
        }
        adsRenderingSettingsCreateAdsRenderingSettings.setFocusSkipButtonWhenAvailable(this.configuration.focusSkipButtonWhenAvailable);
        Set<UiElement> set = this.configuration.adUiElements;
        if (set != null) {
            adsRenderingSettingsCreateAdsRenderingSettings.setUiElements(set);
        }
        int iD = this.adPlaybackState.d(lw4.Q(j), lw4.Q(j2));
        if (iD != -1) {
            if (this.adPlaybackState.b(iD).a != lw4.Q(j) && !this.configuration.playAdBeforeStartPosition) {
                iD++;
            } else if (hasMidrollAdGroups(this.adPlaybackState)) {
                this.pendingContentPositionMs = j;
            }
            if (iD > 0) {
                for (int i3 = 0; i3 < iD; i3++) {
                    this.adPlaybackState = this.adPlaybackState.q(i3);
                }
                d7 d7Var = this.adPlaybackState;
                if (iD == d7Var.b) {
                    return null;
                }
                long j3 = d7Var.b(iD).a;
                long j4 = this.adPlaybackState.b(iD - 1).a;
                if (j3 == Long.MIN_VALUE) {
                    adsRenderingSettingsCreateAdsRenderingSettings.setPlayAdsAfterTime((j4 / 1000000.0d) + 1.0d);
                    return adsRenderingSettingsCreateAdsRenderingSettings;
                }
                adsRenderingSettingsCreateAdsRenderingSettings.setPlayAdsAfterTime(((j3 + j4) / 2.0d) / 1000000.0d);
            }
        }
        return adsRenderingSettingsCreateAdsRenderingSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopAdInternal(AdMediaInfo adMediaInfo) {
        c7 c7VarB;
        int i;
        if (this.configuration.debugModeEnabled) {
            qi5.c("stopAd " + getAdMediaInfoString(adMediaInfo));
        }
        if (this.adsManager == null) {
            return;
        }
        if (this.imaAdState == 0) {
            AdInfo adInfo = (AdInfo) this.adInfoByAdMediaInfo.get(adMediaInfo);
            if (adInfo != null) {
                this.adPlaybackState = this.adPlaybackState.p(adInfo.adGroupIndex, adInfo.adIndexInAdGroup);
                updateAdPlaybackState();
                return;
            }
            return;
        }
        this.imaAdState = 0;
        stopUpdatingAdProgress();
        this.imaAdInfo.getClass();
        AdInfo adInfo2 = this.imaAdInfo;
        int i2 = adInfo2.adGroupIndex;
        int i3 = adInfo2.adIndexInAdGroup;
        d7 d7Var = this.adPlaybackState;
        if (i2 < d7Var.b && (i = (c7VarB = d7Var.b(i2)).b) != -1 && i3 < i && c7VarB.f[i3] == 4) {
            return;
        }
        d7 d7VarO = this.adPlaybackState.o(i2, i3);
        if (d7VarO.c != 0) {
            d7VarO = new d7(d7VarO.a, d7VarO.f, 0L, d7VarO.d, d7VarO.e);
        }
        this.adPlaybackState = d7VarO;
        updateAdPlaybackState();
        if (this.playingAd) {
            return;
        }
        this.imaAdMediaInfo = null;
        this.imaAdInfo = null;
    }

    private void stopUpdatingAdProgress() {
        this.handler.removeCallbacks(this.updateAdProgressRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAdPlaybackState() {
        for (int i = 0; i < this.eventListeners.size(); i++) {
            o8 o8Var = this.eventListeners.get(i);
            d7 d7Var = this.adPlaybackState;
            t8 t8Var = (t8) o8Var;
            if (!t8Var.b) {
                t8Var.a.post(new g(t8Var, d7Var, 5));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAdProgress() {
        VideoProgressUpdate adVideoProgressUpdate = getAdVideoProgressUpdate();
        if (this.configuration.debugModeEnabled) {
            qi5.c("Ad progress: " + ImaUtil.getStringForVideoProgressUpdate(adVideoProgressUpdate));
        }
        AdMediaInfo adMediaInfo = this.imaAdMediaInfo;
        adMediaInfo.getClass();
        for (int i = 0; i < this.adCallbacks.size(); i++) {
            this.adCallbacks.get(i).onAdProgress(adMediaInfo, adVideoProgressUpdate);
        }
        this.handler.removeCallbacks(this.updateAdProgressRunnable);
        this.handler.postDelayed(this.updateAdProgressRunnable, 200L);
    }

    public void activate(sz2 sz2Var) {
        AdInfo adInfo;
        this.player = sz2Var;
        sz2Var.z(this);
        boolean zS = sz2Var.s();
        onTimelineChanged(sz2Var.B0(), 1);
        AdsManager adsManager = this.adsManager;
        if (d7.g.equals(this.adPlaybackState) || adsManager == null || !this.imaPausedContent) {
            return;
        }
        int iD = this.adPlaybackState.d(lw4.Q(getContentPeriodPositionMs(sz2Var, this.timeline, this.period)), lw4.Q(this.contentDurationMs));
        if (iD != -1 && (adInfo = this.imaAdInfo) != null && adInfo.adGroupIndex != iD) {
            if (this.configuration.debugModeEnabled) {
                qi5.c("Discarding preloaded ad " + this.imaAdInfo);
            }
            adsManager.discardAdBreak();
        }
        if (zS) {
            adsManager.resume();
        }
    }

    public void addListenerWithAdView(o8 o8Var, w7 w7Var) {
        boolean zIsEmpty = this.eventListeners.isEmpty();
        this.eventListeners.add(o8Var);
        if (!zIsEmpty) {
            if (d7.g.equals(this.adPlaybackState)) {
                return;
            }
            d7 d7Var = this.adPlaybackState;
            t8 t8Var = (t8) o8Var;
            if (t8Var.b) {
                return;
            }
            t8Var.a.post(new g(t8Var, d7Var, 5));
            return;
        }
        this.lastVolumePercent = 0;
        VideoProgressUpdate videoProgressUpdate = VideoProgressUpdate.VIDEO_TIME_NOT_READY;
        this.lastAdProgress = videoProgressUpdate;
        this.lastContentProgress = videoProgressUpdate;
        maybeNotifyPendingAdLoadError();
        if (!d7.g.equals(this.adPlaybackState)) {
            d7 d7Var2 = this.adPlaybackState;
            t8 t8Var2 = (t8) o8Var;
            if (!t8Var2.b) {
                t8Var2.a.post(new g(t8Var2, d7Var2, 5));
            }
        } else if (this.adsManager != null) {
            this.adPlaybackState = new d7(this.adsId, ImaUtil.getAdGroupTimesUsForCuePoints(this.adsManager.getAdCuePoints()));
            updateAdPlaybackState();
        }
        for (v6 v6Var : w7Var.getAdOverlayInfos()) {
            this.adDisplayContainer.registerFriendlyObstruction(this.imaFactory.createFriendlyObstruction(v6Var.a, ImaUtil.getFriendlyObstructionPurpose(v6Var.b), v6Var.c));
        }
    }

    public void deactivate() {
        sz2 sz2Var = this.player;
        sz2Var.getClass();
        if (!d7.g.equals(this.adPlaybackState) && this.imaPausedContent) {
            AdsManager adsManager = this.adsManager;
            if (adsManager != null) {
                adsManager.pause();
            }
            d7 d7Var = this.adPlaybackState;
            long jQ = this.playingAd ? lw4.Q(sz2Var.P0()) : 0L;
            if (d7Var.c != jQ) {
                d7Var = new d7(d7Var.a, d7Var.f, jQ, d7Var.d, d7Var.e);
            }
            this.adPlaybackState = d7Var;
        }
        this.lastVolumePercent = getPlayerVolumePercent();
        this.lastAdProgress = getAdVideoProgressUpdate();
        this.lastContentProgress = getContentVideoProgressUpdate();
        this.handler.post(new b(this, sz2Var, 0));
        this.player = null;
    }

    public void focusSkipButton() {
        AdsManager adsManager = this.adsManager;
        if (adsManager != null) {
            adsManager.focus();
        }
    }

    public AdDisplayContainer getAdDisplayContainer() {
        return this.adDisplayContainer;
    }

    public AdsLoader getAdsLoader() {
        return this.adsLoader;
    }

    public void handlePrepareComplete(int i, int i2) {
        AdInfo adInfo = new AdInfo(i, i2);
        if (this.configuration.debugModeEnabled) {
            qi5.c("Prepared ad " + adInfo);
        }
        AdMediaInfo adMediaInfo = (AdMediaInfo) this.adInfoByAdMediaInfo.g().get(adInfo);
        if (adMediaInfo == null) {
            qi5.g("Unexpected prepared ad " + adInfo);
        } else {
            for (int i3 = 0; i3 < this.adCallbacks.size(); i3++) {
                this.adCallbacks.get(i3).onLoaded(adMediaInfo);
            }
        }
    }

    public void handlePrepareError(int i, int i2, IOException iOException) {
        if (this.player == null) {
            return;
        }
        try {
            handleAdPrepareError(i, i2, iOException);
        } catch (RuntimeException e) {
            maybeNotifyInternalError("handlePrepareError", e);
        }
    }

    public void maybePreloadAds(long j, long j2) {
        maybeInitializeAdsManager(j, j2);
    }

    @Override // defpackage.qz2
    public /* bridge */ /* synthetic */ void onCues(il0 il0Var) {
    }

    @Override // defpackage.qz2
    public void onPlayWhenReadyChanged(boolean z, int i) {
        sz2 sz2Var;
        AdsManager adsManager = this.adsManager;
        if (adsManager == null || (sz2Var = this.player) == null) {
            return;
        }
        int i2 = this.imaAdState;
        if (i2 == 1 && !z) {
            adsManager.pause();
        } else if (i2 == 2 && z) {
            adsManager.resume();
        } else {
            handlePlayerStateChanged(z, sz2Var.e());
        }
    }

    @Override // defpackage.qz2
    public void onPlaybackStateChanged(int i) {
        sz2 sz2Var = this.player;
        if (this.adsManager == null || sz2Var == null) {
            return;
        }
        if (i == 2 && !sz2Var.m() && isWaitingForFirstAdToPreload()) {
            this.waitingForPreloadElapsedRealtimeMs = SystemClock.elapsedRealtime();
        } else if (i == 3) {
            this.waitingForPreloadElapsedRealtimeMs = -9223372036854775807L;
        }
        handlePlayerStateChanged(sz2Var.s(), i);
    }

    @Override // defpackage.qz2
    public void onPlayerError(ez2 ez2Var) {
        if (this.imaAdState != 0) {
            AdMediaInfo adMediaInfo = this.imaAdMediaInfo;
            adMediaInfo.getClass();
            for (int i = 0; i < this.adCallbacks.size(); i++) {
                this.adCallbacks.get(i).onError(adMediaInfo);
            }
        }
    }

    @Override // defpackage.qz2
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
    }

    @Override // defpackage.qz2
    public void onTimelineChanged(qb4 qb4Var, int i) {
        sz2 sz2Var;
        if (qb4Var.isEmpty() || (sz2Var = this.player) == null) {
            return;
        }
        this.timeline = qb4Var;
        long j = qb4Var.getPeriod(sz2Var.B(), this.period).d;
        this.contentDurationMs = lw4.e0(j);
        d7 d7Var = this.adPlaybackState;
        long j2 = d7Var.d;
        if (j != j2) {
            if (j2 != j) {
                d7Var = new d7(d7Var.a, d7Var.f, d7Var.c, j, d7Var.e);
            }
            this.adPlaybackState = d7Var;
            updateAdPlaybackState();
        }
        maybeInitializeAdsManager(getContentPeriodPositionMs(sz2Var, qb4Var, this.period), this.contentDurationMs);
        handleTimelineOrPositionChanged();
    }

    public void release() {
        if (this.released) {
            return;
        }
        this.released = true;
        this.pendingAdRequestContext = null;
        destroyAdsManager();
        this.adsLoader.removeAdsLoadedListener(this.componentListener);
        this.adsLoader.removeAdErrorListener(this.componentListener);
        AdErrorEvent.AdErrorListener adErrorListener = this.configuration.applicationAdErrorListener;
        if (adErrorListener != null) {
            this.adsLoader.removeAdErrorListener(adErrorListener);
        }
        this.adsLoader.release();
        int i = 0;
        this.imaPausedContent = false;
        this.imaAdState = 0;
        this.imaAdMediaInfo = null;
        stopUpdatingAdProgress();
        this.imaAdInfo = null;
        this.pendingAdLoadError = null;
        while (true) {
            d7 d7Var = this.adPlaybackState;
            if (i >= d7Var.b) {
                updateAdPlaybackState();
                return;
            } else {
                this.adPlaybackState = d7Var.q(i);
                i++;
            }
        }
    }

    public void removeListener(o8 o8Var) {
        this.eventListeners.remove(o8Var);
        if (this.eventListeners.isEmpty()) {
            this.adDisplayContainer.unregisterAllFriendlyObstructions();
        }
    }

    public void skipAd() {
        AdsManager adsManager = this.adsManager;
        if (adsManager != null) {
            adsManager.skip();
        }
    }

    @Override // defpackage.qz2
    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
    }

    @Override // defpackage.qz2
    public void onPositionDiscontinuity(rz2 rz2Var, rz2 rz2Var2, int i) {
        handleTimelineOrPositionChanged();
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
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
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
    public /* bridge */ /* synthetic */ void onEvents(sz2 sz2Var, pz2 pz2Var) {
    }

    @Override // defpackage.qz2
    public /* bridge */ /* synthetic */ void onMediaItemTransition(tc2 tc2Var, int i) {
    }

    @Override // defpackage.qz2
    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
    }

    @Override // defpackage.qz2
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
    }
}

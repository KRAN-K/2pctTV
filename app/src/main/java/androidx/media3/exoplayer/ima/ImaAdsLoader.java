package androidx.media3.exoplayer.ima;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.FriendlyObstruction;
import com.google.ads.interactivemedia.v3.api.FriendlyObstructionPurpose;
import com.google.ads.interactivemedia.v3.api.ImaSdkFactory;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.UiElement;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import defpackage.bd2;
import defpackage.bz4;
import defpackage.dj3;
import defpackage.ez2;
import defpackage.gz2;
import defpackage.il0;
import defpackage.in0;
import defpackage.jj4;
import defpackage.lw4;
import defpackage.mj4;
import defpackage.nb4;
import defpackage.o8;
import defpackage.oz2;
import defpackage.p8;
import defpackage.pb4;
import defpackage.pz2;
import defpackage.qb4;
import defpackage.qt1;
import defpackage.qz2;
import defpackage.r26;
import defpackage.rz2;
import defpackage.st1;
import defpackage.su0;
import defpackage.sz2;
import defpackage.tc2;
import defpackage.u8;
import defpackage.uc2;
import defpackage.ui;
import defpackage.w7;
import defpackage.wt1;
import defpackage.zk2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ImaAdsLoader implements p8 {
    private final HashMap<Object, AdTagLoader> adTagLoaderByAdsId;
    private final HashMap<u8, AdTagLoader> adTagLoaderByAdsMediaSource;
    private final ImaUtil.Configuration configuration;
    private final Context context;
    private AdTagLoader currentAdTagLoader;
    private final ImaUtil.ImaFactory imaFactory;
    private sz2 nextPlayer;
    private final nb4 period;
    private sz2 player;
    private final PlayerListenerImpl playerListener;
    private List<String> supportedMimeTypes;
    private boolean wasSetPlayerCalled;
    private final pb4 window;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Builder {
        public static final long DEFAULT_AD_PRELOAD_TIMEOUT_MS = 10000;
        private AdErrorEvent.AdErrorListener adErrorListener;
        private AdEvent.AdEventListener adEventListener;
        private List<String> adMediaMimeTypes;
        private long adPreloadTimeoutMs;
        private Set<UiElement> adUiElements;
        private Collection<CompanionAdSlot> companionAdSlots;
        private final Context context;
        private boolean debugModeEnabled;
        private Boolean enableContinuousPlayback;
        private boolean focusSkipButtonWhenAvailable;
        private ImaUtil.ImaFactory imaFactory;
        private ImaSdkSettings imaSdkSettings;
        private int mediaBitrate;
        private int mediaLoadTimeoutMs;
        private boolean playAdBeforeStartPosition;
        private int vastLoadTimeoutMs;
        private VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback;

        public Builder(Context context) {
            context.getClass();
            this.context = context.getApplicationContext();
            this.adPreloadTimeoutMs = DEFAULT_AD_PRELOAD_TIMEOUT_MS;
            this.vastLoadTimeoutMs = -1;
            this.mediaLoadTimeoutMs = -1;
            this.mediaBitrate = -1;
            this.focusSkipButtonWhenAvailable = true;
            this.playAdBeforeStartPosition = true;
            this.imaFactory = new DefaultImaFactory();
        }

        public ImaAdsLoader build() {
            return new ImaAdsLoader(this.context, new ImaUtil.Configuration(this.adPreloadTimeoutMs, this.vastLoadTimeoutMs, this.mediaLoadTimeoutMs, this.focusSkipButtonWhenAvailable, this.playAdBeforeStartPosition, this.mediaBitrate, this.enableContinuousPlayback, this.adMediaMimeTypes, this.adUiElements, this.companionAdSlots, this.adErrorListener, this.adEventListener, this.videoAdPlayerCallback, this.imaSdkSettings, this.debugModeEnabled), this.imaFactory);
        }

        public Builder setAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
            adErrorListener.getClass();
            this.adErrorListener = adErrorListener;
            return this;
        }

        public Builder setAdEventListener(AdEvent.AdEventListener adEventListener) {
            adEventListener.getClass();
            this.adEventListener = adEventListener;
            return this;
        }

        public Builder setAdMediaMimeTypes(List<String> list) {
            list.getClass();
            this.adMediaMimeTypes = st1.m(list);
            return this;
        }

        public Builder setAdPreloadTimeoutMs(long j) {
            r26.c(j == -9223372036854775807L || j > 0);
            this.adPreloadTimeoutMs = j;
            return this;
        }

        public Builder setAdUiElements(Set<UiElement> set) {
            set.getClass();
            this.adUiElements = wt1.m(set);
            return this;
        }

        public Builder setCompanionAdSlots(Collection<CompanionAdSlot> collection) {
            collection.getClass();
            this.companionAdSlots = st1.m(collection);
            return this;
        }

        public Builder setDebugModeEnabled(boolean z) {
            this.debugModeEnabled = z;
            return this;
        }

        public Builder setEnableContinuousPlayback(boolean z) {
            this.enableContinuousPlayback = Boolean.valueOf(z);
            return this;
        }

        public Builder setFocusSkipButtonWhenAvailable(boolean z) {
            this.focusSkipButtonWhenAvailable = z;
            return this;
        }

        public Builder setImaFactory(ImaUtil.ImaFactory imaFactory) {
            imaFactory.getClass();
            this.imaFactory = imaFactory;
            return this;
        }

        public Builder setImaSdkSettings(ImaSdkSettings imaSdkSettings) {
            imaSdkSettings.getClass();
            this.imaSdkSettings = imaSdkSettings;
            return this;
        }

        public Builder setMaxMediaBitrate(int i) {
            r26.c(i > 0);
            this.mediaBitrate = i;
            return this;
        }

        public Builder setMediaLoadTimeoutMs(int i) {
            r26.c(i > 0);
            this.mediaLoadTimeoutMs = i;
            return this;
        }

        public Builder setPlayAdBeforeStartPosition(boolean z) {
            this.playAdBeforeStartPosition = z;
            return this;
        }

        public Builder setVastLoadTimeoutMs(int i) {
            r26.c(i > 0);
            this.vastLoadTimeoutMs = i;
            return this;
        }

        public Builder setVideoAdPlayerCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
            videoAdPlayerCallback.getClass();
            this.videoAdPlayerCallback = videoAdPlayerCallback;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class DefaultImaFactory implements ImaUtil.ImaFactory {
        private DefaultImaFactory() {
        }

        @Override // androidx.media3.exoplayer.ima.ImaUtil.ImaFactory
        public AdDisplayContainer createAdDisplayContainer(ViewGroup viewGroup, VideoAdPlayer videoAdPlayer) {
            return ImaSdkFactory.createAdDisplayContainer(viewGroup, videoAdPlayer);
        }

        @Override // androidx.media3.exoplayer.ima.ImaUtil.ImaFactory
        public AdsLoader createAdsLoader(Context context, ImaSdkSettings imaSdkSettings, AdDisplayContainer adDisplayContainer) {
            return ImaSdkFactory.getInstance().createAdsLoader(context, imaSdkSettings, adDisplayContainer);
        }

        @Override // androidx.media3.exoplayer.ima.ImaUtil.ImaFactory
        public AdsRenderingSettings createAdsRenderingSettings() {
            return ImaSdkFactory.getInstance().createAdsRenderingSettings();
        }

        @Override // androidx.media3.exoplayer.ima.ImaUtil.ImaFactory
        public AdsRequest createAdsRequest() {
            return ImaSdkFactory.getInstance().createAdsRequest();
        }

        @Override // androidx.media3.exoplayer.ima.ImaUtil.ImaFactory
        public AdDisplayContainer createAudioAdDisplayContainer(Context context, VideoAdPlayer videoAdPlayer) {
            return ImaSdkFactory.createAudioAdDisplayContainer(context, videoAdPlayer);
        }

        @Override // androidx.media3.exoplayer.ima.ImaUtil.ImaFactory
        public FriendlyObstruction createFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
            return ImaSdkFactory.getInstance().createFriendlyObstruction(view, friendlyObstructionPurpose, str);
        }

        @Override // androidx.media3.exoplayer.ima.ImaUtil.ImaFactory
        public ImaSdkSettings createImaSdkSettings() {
            ImaSdkSettings imaSdkSettingsCreateImaSdkSettings = ImaSdkFactory.getInstance().createImaSdkSettings();
            imaSdkSettingsCreateImaSdkSettings.setLanguage(lw4.D()[0]);
            return imaSdkSettingsCreateImaSdkSettings;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public final class PlayerListenerImpl implements qz2 {
        private PlayerListenerImpl() {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onCues(il0 il0Var) {
        }

        @Override // defpackage.qz2
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
        }

        @Override // defpackage.qz2
        public void onRepeatModeChanged(int i) {
            ImaAdsLoader.this.maybePreloadNextPeriodAds();
        }

        @Override // defpackage.qz2
        public void onShuffleModeEnabledChanged(boolean z) {
            ImaAdsLoader.this.maybePreloadNextPeriodAds();
        }

        @Override // defpackage.qz2
        public void onTimelineChanged(qb4 qb4Var, int i) {
            if (qb4Var.isEmpty()) {
                return;
            }
            ImaAdsLoader.this.maybeUpdateCurrentAdTagLoader();
            ImaAdsLoader.this.maybePreloadNextPeriodAds();
        }

        @Override // defpackage.qz2
        @Deprecated
        public /* bridge */ /* synthetic */ void onCues(List list) {
        }

        @Override // defpackage.qz2
        public void onPositionDiscontinuity(rz2 rz2Var, rz2 rz2Var2, int i) {
            ImaAdsLoader.this.maybeUpdateCurrentAdTagLoader();
            ImaAdsLoader.this.maybePreloadNextPeriodAds();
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

        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
        }

        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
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
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        }

        @Override // defpackage.qz2
        @Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        }
    }

    static {
        uc2.a("media3.exoplayer.ima");
    }

    private AdTagLoader getCurrentAdTagLoader() {
        Object obj;
        AdTagLoader adTagLoader;
        sz2 sz2Var = this.player;
        if (sz2Var == null) {
            return null;
        }
        qb4 qb4VarB0 = sz2Var.B0();
        if (qb4VarB0.isEmpty() || (obj = qb4VarB0.getPeriod(sz2Var.B(), this.period).g.a) == null || (adTagLoader = this.adTagLoaderByAdsId.get(obj)) == null || !this.adTagLoaderByAdsMediaSource.containsValue(adTagLoader)) {
            return null;
        }
        return adTagLoader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybePreloadNextPeriodAds() {
        int nextPeriodIndex;
        AdTagLoader adTagLoader;
        sz2 sz2Var = this.player;
        if (sz2Var == null) {
            return;
        }
        qb4 qb4VarB0 = sz2Var.B0();
        if (qb4VarB0.isEmpty() || (nextPeriodIndex = qb4VarB0.getNextPeriodIndex(sz2Var.B(), this.period, this.window, sz2Var.i(), sz2Var.F0())) == -1) {
            return;
        }
        qb4VarB0.getPeriod(nextPeriodIndex, this.period);
        Object obj = this.period.g.a;
        if (obj == null || (adTagLoader = this.adTagLoaderByAdsId.get(obj)) == null || adTagLoader == this.currentAdTagLoader) {
            return;
        }
        pb4 pb4Var = this.window;
        nb4 nb4Var = this.period;
        adTagLoader.maybePreloadAds(lw4.e0(((Long) qb4VarB0.getPeriodPositionUs(pb4Var, nb4Var, nb4Var.c, -9223372036854775807L).second).longValue()), lw4.e0(this.period.d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeUpdateCurrentAdTagLoader() {
        AdTagLoader adTagLoader = this.currentAdTagLoader;
        AdTagLoader currentAdTagLoader = getCurrentAdTagLoader();
        if (lw4.a(adTagLoader, currentAdTagLoader)) {
            return;
        }
        if (adTagLoader != null) {
            adTagLoader.deactivate();
        }
        this.currentAdTagLoader = currentAdTagLoader;
        if (currentAdTagLoader != null) {
            sz2 sz2Var = this.player;
            sz2Var.getClass();
            currentAdTagLoader.activate(sz2Var);
        }
    }

    public void focusSkipButton() {
        AdTagLoader adTagLoader = this.currentAdTagLoader;
        if (adTagLoader != null) {
            adTagLoader.focusSkipButton();
        }
    }

    public AdDisplayContainer getAdDisplayContainer() {
        AdTagLoader adTagLoader = this.currentAdTagLoader;
        if (adTagLoader != null) {
            return adTagLoader.getAdDisplayContainer();
        }
        return null;
    }

    public AdsLoader getAdsLoader() {
        AdTagLoader adTagLoader = this.currentAdTagLoader;
        if (adTagLoader != null) {
            return adTagLoader.getAdsLoader();
        }
        return null;
    }

    @Override // defpackage.p8
    public void handlePrepareComplete(u8 u8Var, int i, int i2) {
        if (this.player == null) {
            return;
        }
        AdTagLoader adTagLoader = this.adTagLoaderByAdsMediaSource.get(u8Var);
        adTagLoader.getClass();
        adTagLoader.handlePrepareComplete(i, i2);
    }

    @Override // defpackage.p8
    public void handlePrepareError(u8 u8Var, int i, int i2, IOException iOException) {
        if (this.player == null) {
            return;
        }
        AdTagLoader adTagLoader = this.adTagLoaderByAdsMediaSource.get(u8Var);
        adTagLoader.getClass();
        adTagLoader.handlePrepareError(i, i2, iOException);
    }

    public void release() {
        sz2 sz2Var = this.player;
        if (sz2Var != null) {
            sz2Var.s0(this.playerListener);
            this.player = null;
            maybeUpdateCurrentAdTagLoader();
        }
        this.nextPlayer = null;
        Iterator<AdTagLoader> it = this.adTagLoaderByAdsMediaSource.values().iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.adTagLoaderByAdsMediaSource.clear();
        Iterator<AdTagLoader> it2 = this.adTagLoaderByAdsId.values().iterator();
        while (it2.hasNext()) {
            it2.next().release();
        }
        this.adTagLoaderByAdsId.clear();
    }

    public void requestAds(in0 in0Var, Object obj, ViewGroup viewGroup) {
        if (this.adTagLoaderByAdsId.containsKey(obj)) {
            return;
        }
        this.adTagLoaderByAdsId.put(obj, new AdTagLoader(this.context, this.configuration, this.imaFactory, this.supportedMimeTypes, in0Var, obj, viewGroup));
    }

    public void setPlayer(sz2 sz2Var) {
        r26.g(Looper.myLooper() == ImaUtil.getImaLooper());
        r26.g(sz2Var == null || sz2Var.D0() == ImaUtil.getImaLooper());
        this.nextPlayer = sz2Var;
        this.wasSetPlayerCalled = true;
    }

    @Override // defpackage.p8
    public void setSupportedContentTypes(int... iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (i == 0) {
                arrayList.add("application/dash+xml");
            } else if (i == 2) {
                arrayList.add("application/x-mpegURL");
            } else if (i == 4) {
                arrayList.addAll(Arrays.asList("video/mp4", "video/webm", "video/3gpp", "audio/mp4", "audio/mpeg"));
            }
        }
        this.supportedMimeTypes = Collections.unmodifiableList(arrayList);
    }

    public void skipAd() {
        AdTagLoader adTagLoader = this.currentAdTagLoader;
        if (adTagLoader != null) {
            adTagLoader.skipAd();
        }
    }

    @Override // defpackage.p8
    public void start(u8 u8Var, in0 in0Var, Object obj, w7 w7Var, o8 o8Var) {
        r26.f("Set player using adsLoader.setPlayer before preparing the player.", this.wasSetPlayerCalled);
        if (this.adTagLoaderByAdsMediaSource.isEmpty()) {
            sz2 sz2Var = this.nextPlayer;
            this.player = sz2Var;
            if (sz2Var == null) {
                return;
            } else {
                sz2Var.z(this.playerListener);
            }
        }
        AdTagLoader adTagLoader = this.adTagLoaderByAdsId.get(obj);
        if (adTagLoader == null) {
            requestAds(in0Var, obj, w7Var.getAdViewGroup());
            adTagLoader = this.adTagLoaderByAdsId.get(obj);
        }
        HashMap<u8, AdTagLoader> map = this.adTagLoaderByAdsMediaSource;
        adTagLoader.getClass();
        map.put(u8Var, adTagLoader);
        adTagLoader.addListenerWithAdView(o8Var, w7Var);
        maybeUpdateCurrentAdTagLoader();
    }

    @Override // defpackage.p8
    public void stop(u8 u8Var, o8 o8Var) {
        AdTagLoader adTagLoaderRemove = this.adTagLoaderByAdsMediaSource.remove(u8Var);
        maybeUpdateCurrentAdTagLoader();
        if (adTagLoaderRemove != null) {
            adTagLoaderRemove.removeListener(o8Var);
        }
        if (this.player == null || !this.adTagLoaderByAdsMediaSource.isEmpty()) {
            return;
        }
        this.player.s0(this.playerListener);
        this.player = null;
    }

    private ImaAdsLoader(Context context, ImaUtil.Configuration configuration, ImaUtil.ImaFactory imaFactory) {
        this.context = context.getApplicationContext();
        this.configuration = configuration;
        this.imaFactory = imaFactory;
        this.playerListener = new PlayerListenerImpl();
        qt1 qt1Var = st1.S;
        this.supportedMimeTypes = dj3.V;
        this.adTagLoaderByAdsId = new HashMap<>();
        this.adTagLoaderByAdsMediaSource = new HashMap<>();
        this.period = new nb4();
        this.window = new pb4();
    }
}

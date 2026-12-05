package androidx.media3.exoplayer.ima;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.CuePoint;
import com.google.ads.interactivemedia.v3.api.FriendlyObstructionPurpose;
import com.google.ads.interactivemedia.v3.api.ImaSdkFactory;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamManager;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer;
import defpackage.a62;
import defpackage.aj2;
import defpackage.ba4;
import defpackage.bd2;
import defpackage.bz4;
import defpackage.c7;
import defpackage.cc0;
import defpackage.cj2;
import defpackage.cu3;
import defpackage.d7;
import defpackage.dg0;
import defpackage.dj3;
import defpackage.ez2;
import defpackage.gz2;
import defpackage.hc2;
import defpackage.ij3;
import defpackage.il0;
import defpackage.jc2;
import defpackage.jd2;
import defpackage.jj4;
import defpackage.kc2;
import defpackage.lc2;
import defpackage.lf0;
import defpackage.lw4;
import defpackage.mc2;
import defpackage.mj4;
import defpackage.mj5;
import defpackage.n51;
import defpackage.nb4;
import defpackage.nc2;
import defpackage.ne1;
import defpackage.o34;
import defpackage.oc2;
import defpackage.oz2;
import defpackage.p9;
import defpackage.pb4;
import defpackage.pc2;
import defpackage.pj4;
import defpackage.pz2;
import defpackage.q52;
import defpackage.qb4;
import defpackage.qi5;
import defpackage.qt1;
import defpackage.qz2;
import defpackage.r26;
import defpackage.r66;
import defpackage.rk3;
import defpackage.rz2;
import defpackage.sr1;
import defpackage.ss3;
import defpackage.st1;
import defpackage.su0;
import defpackage.sz2;
import defpackage.tc2;
import defpackage.u52;
import defpackage.ui;
import defpackage.ut1;
import defpackage.uu4;
import defpackage.v52;
import defpackage.v6;
import defpackage.vy0;
import defpackage.w7;
import defpackage.x52;
import defpackage.xs3;
import defpackage.y61;
import defpackage.yk2;
import defpackage.zc1;
import defpackage.zi2;
import defpackage.zk2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ImaServerSideAdInsertionMediaSource extends lf0 {
    private static final String TAG = "ImaSSAIMediaSource";
    private d7 adPlaybackState;
    private final String adsId;
    private final AdsLoader adsLoader;
    private final AdErrorEvent.AdErrorListener applicationAdErrorListener;
    private final AdEvent.AdEventListener applicationAdEventListener;
    private final ComponentListener componentListener;
    private final zi2 contentMediaSourceFactory;
    private qb4 contentTimeline;
    private final boolean isLiveStream;
    private IOException loadError;
    private final int loadVideoTimeoutMs;
    private a62 loader;
    private final Handler mainHandler;
    private tc2 mediaItem;
    private final sz2 player;
    private final com.google.ads.interactivemedia.v3.api.AdsLoader sdkAdsLoader;
    private xs3 serverSideAdInsertionMediaSource;
    private final StreamEventListener streamEventListener;
    private String streamId;
    private StreamManager streamManager;
    private final StreamPlayer streamPlayer;
    private final StreamRequest streamRequest;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.ima.ImaServerSideAdInsertionMediaSource$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType;

        static {
            int[] iArr = new int[AdEvent.AdEventType.values().length];
            $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType = iArr;
            try {
                iArr[AdEvent.AdEventType.CUEPOINTS_CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.SKIPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AdsLoader {
        private final Map<String, d7> adPlaybackStateMap;
        private final ImaUtil.ServerSideAdInsertionConfiguration configuration;
        private final Context context;
        private final Map<String, MediaSourceResourceHolder> mediaSourceResources;
        private sz2 player;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class MediaSourceResourceHolder {
            public final com.google.ads.interactivemedia.v3.api.AdsLoader adsLoader;
            public final ImaServerSideAdInsertionMediaSource imaServerSideAdInsertionMediaSource;
            public final StreamPlayer streamPlayer;

            private MediaSourceResourceHolder(ImaServerSideAdInsertionMediaSource imaServerSideAdInsertionMediaSource, StreamPlayer streamPlayer, com.google.ads.interactivemedia.v3.api.AdsLoader adsLoader) {
                this.imaServerSideAdInsertionMediaSource = imaServerSideAdInsertionMediaSource;
                this.streamPlayer = streamPlayer;
                this.adsLoader = adsLoader;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static class State {
            private static final String FIELD_AD_PLAYBACK_STATES;
            private final ut1 adPlaybackStates;

            static {
                int i = lw4.a;
                FIELD_AD_PLAYBACK_STATES = Integer.toString(1, 36);
            }

            public State(ut1 ut1Var) {
                this.adPlaybackStates = ut1Var;
            }

            public static State fromBundle(Bundle bundle) {
                ne1 ne1Var = new ne1(4);
                Bundle bundle2 = bundle.getBundle(FIELD_AD_PLAYBACK_STATES);
                bundle2.getClass();
                Iterator<String> it = bundle2.keySet().iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    Bundle bundle3 = bundle2.getBundle(next);
                    bundle3.getClass();
                    d7 d7VarA = d7.a(bundle3);
                    int i = d7VarA.b - d7VarA.e;
                    c7[] c7VarArr = new c7[i];
                    int i2 = 0;
                    while (i2 < i) {
                        c7 c7Var = d7VarA.f[i2];
                        long j = c7Var.a;
                        int i3 = c7Var.b;
                        int i4 = c7Var.c;
                        int[] iArr = c7Var.f;
                        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
                        tc2[] tc2VarArr = c7Var.e;
                        Bundle bundle4 = bundle2;
                        tc2[] tc2VarArr2 = (tc2[]) Arrays.copyOf(tc2VarArr, tc2VarArr.length);
                        long[] jArr = c7Var.g;
                        c7VarArr[i2] = new c7(j, i3, i4, iArrCopyOf, tc2VarArr2, Arrays.copyOf(jArr, jArr.length), c7Var.h, c7Var.i);
                        i2++;
                        bundle2 = bundle4;
                        it = it;
                    }
                    ne1Var.D(next, new d7(next, c7VarArr, d7VarA.c, d7VarA.d, d7VarA.e));
                }
                return new State(ne1Var.h());
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof State)) {
                    return false;
                }
                ut1 ut1Var = this.adPlaybackStates;
                ut1 ut1Var2 = ((State) obj).adPlaybackStates;
                ut1Var.getClass();
                return mj5.c(ut1Var, ut1Var2);
            }

            public int hashCode() {
                return this.adPlaybackStates.hashCode();
            }

            public Bundle toBundle() {
                Bundle bundle = new Bundle();
                Bundle bundle2 = new Bundle();
                uu4 uu4VarJ = this.adPlaybackStates.entrySet().iterator();
                while (uu4VarJ.hasNext()) {
                    Map.Entry entry = (Map.Entry) uu4VarJ.next();
                    bundle2.putBundle((String) entry.getKey(), ((d7) entry.getValue()).f());
                }
                bundle.putBundle(FIELD_AD_PLAYBACK_STATES, bundle2);
                return bundle;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMediaSourceResources(ImaServerSideAdInsertionMediaSource imaServerSideAdInsertionMediaSource, StreamPlayer streamPlayer, com.google.ads.interactivemedia.v3.api.AdsLoader adsLoader) {
            this.mediaSourceResources.put(imaServerSideAdInsertionMediaSource.adsId, new MediaSourceResourceHolder(imaServerSideAdInsertionMediaSource, streamPlayer, adsLoader));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public d7 getAdPlaybackState(String str) {
            d7 d7Var = this.adPlaybackStateMap.get(str);
            return d7Var != null ? d7Var : d7.g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdPlaybackState(String str, d7 d7Var) {
            this.adPlaybackStateMap.put(str, d7Var);
        }

        public void focusSkipButton() {
            MediaSourceResourceHolder mediaSourceResourceHolder;
            sz2 sz2Var = this.player;
            if (sz2Var == null || sz2Var.e() == 1 || this.player.e() == 4 || this.player.R() <= 0) {
                return;
            }
            Object obj = this.player.B0().getPeriod(this.player.B(), new nb4()).g.a;
            if (!(obj instanceof String) || (mediaSourceResourceHolder = this.mediaSourceResources.get(obj)) == null || mediaSourceResourceHolder.imaServerSideAdInsertionMediaSource.streamManager == null) {
                return;
            }
            mediaSourceResourceHolder.imaServerSideAdInsertionMediaSource.streamManager.focus();
        }

        public State release() {
            for (MediaSourceResourceHolder mediaSourceResourceHolder : this.mediaSourceResources.values()) {
                mediaSourceResourceHolder.streamPlayer.release();
                mediaSourceResourceHolder.imaServerSideAdInsertionMediaSource.setStreamManager(null);
                mediaSourceResourceHolder.adsLoader.release();
            }
            State state = new State(ut1.a(this.adPlaybackStateMap));
            this.adPlaybackStateMap.clear();
            this.mediaSourceResources.clear();
            this.player = null;
            return state;
        }

        public void replaceAdTagParameters(Map<String, String> map) {
            MediaSourceResourceHolder mediaSourceResourceHolder;
            sz2 sz2Var = this.player;
            if (sz2Var == null || sz2Var.e() == 1 || this.player.e() == 4 || this.player.R() <= 0) {
                return;
            }
            Object obj = this.player.B0().getPeriod(this.player.B(), new nb4()).g.a;
            if (!(obj instanceof String) || (mediaSourceResourceHolder = this.mediaSourceResources.get(obj)) == null || mediaSourceResourceHolder.imaServerSideAdInsertionMediaSource.streamManager == null) {
                return;
            }
            mediaSourceResourceHolder.imaServerSideAdInsertionMediaSource.streamManager.replaceAdTagParameters(map);
        }

        public void setPlayer(sz2 sz2Var) {
            this.player = sz2Var;
        }

        private AdsLoader(Context context, ImaUtil.ServerSideAdInsertionConfiguration serverSideAdInsertionConfiguration, State state) {
            this.context = context.getApplicationContext();
            this.configuration = serverSideAdInsertionConfiguration;
            this.mediaSourceResources = new HashMap();
            this.adPlaybackStateMap = new HashMap();
            uu4 uu4VarJ = state.adPlaybackStates.entrySet().iterator();
            while (uu4VarJ.hasNext()) {
                Map.Entry entry = (Map.Entry) uu4VarJ.next();
                this.adPlaybackStateMap.put((String) entry.getKey(), (d7) entry.getValue());
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Builder {
            private AdErrorEvent.AdErrorListener adErrorListener;
            private AdEvent.AdEventListener adEventListener;
            private final w7 adViewProvider;
            private st1 companionAdSlots;
            private final Context context;
            private boolean focusSkipButtonWhenAvailable;
            private ImaSdkSettings imaSdkSettings;
            private State state;
            private StreamEventListener streamEventListener;

            public Builder(Context context, w7 w7Var) {
                this.context = context;
                this.adViewProvider = w7Var;
                qt1 qt1Var = st1.S;
                this.companionAdSlots = dj3.V;
                this.state = new State(ij3.X);
                this.focusSkipButtonWhenAvailable = true;
                this.streamEventListener = new y61(9);
            }

            public AdsLoader build() {
                ImaSdkSettings imaSdkSettingsCreateImaSdkSettings = this.imaSdkSettings;
                if (imaSdkSettingsCreateImaSdkSettings == null) {
                    imaSdkSettingsCreateImaSdkSettings = ImaSdkFactory.getInstance().createImaSdkSettings();
                    imaSdkSettingsCreateImaSdkSettings.setLanguage(lw4.D()[0]);
                }
                ImaSdkSettings imaSdkSettings = imaSdkSettingsCreateImaSdkSettings;
                return new AdsLoader(this.context, new ImaUtil.ServerSideAdInsertionConfiguration(this.adViewProvider, imaSdkSettings, this.streamEventListener, this.adEventListener, this.adErrorListener, this.companionAdSlots, this.focusSkipButtonWhenAvailable, imaSdkSettings.isDebugMode()), this.state);
            }

            public Builder setAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
                this.adErrorListener = adErrorListener;
                return this;
            }

            public Builder setAdEventListener(AdEvent.AdEventListener adEventListener) {
                this.adEventListener = adEventListener;
                return this;
            }

            public Builder setAdsLoaderState(State state) {
                this.state = state;
                return this;
            }

            public Builder setCompanionAdSlots(Collection<CompanionAdSlot> collection) {
                this.companionAdSlots = st1.m(collection);
                return this;
            }

            public Builder setFocusSkipButtonWhenAvailable(boolean z) {
                this.focusSkipButtonWhenAvailable = z;
                return this;
            }

            public Builder setImaSdkSettings(ImaSdkSettings imaSdkSettings) {
                this.imaSdkSettings = imaSdkSettings;
                return this;
            }

            public Builder setStreamEventListener(StreamEventListener streamEventListener) {
                this.streamEventListener = streamEventListener;
                return this;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$new$0(tc2 tc2Var, String str) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public final class ComponentListener implements AdEvent.AdEventListener, qz2, ss3 {
        private final AdEvent.AdEventListener adEventListener;

        public ComponentListener(AdEvent.AdEventListener adEventListener) {
            this.adEventListener = adEventListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAdPlaybackStateUpdateRequested$0(qb4 qb4Var) {
            ImaServerSideAdInsertionMediaSource.this.setContentTimeline(qb4Var);
        }

        @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
        public void onAdEvent(AdEvent adEvent) {
            this.adEventListener.onAdEvent(adEvent);
        }

        @Override // defpackage.ss3
        public boolean onAdPlaybackStateUpdateRequested(qb4 qb4Var) {
            ImaServerSideAdInsertionMediaSource.this.mainHandler.post(new b(this, qb4Var, 1));
            return !ImaServerSideAdInsertionMediaSource.this.isLiveStream || Objects.equals(ImaServerSideAdInsertionMediaSource.this.streamRequest.getFormat(), StreamRequest.StreamFormat.DASH);
        }

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onCues(il0 il0Var) {
        }

        @Override // defpackage.qz2
        public void onMetadata(zk2 zk2Var) {
            if (!ImaServerSideAdInsertionMediaSource.isCurrentAdPlaying(ImaServerSideAdInsertionMediaSource.this.player, ImaServerSideAdInsertionMediaSource.this.getMediaItem(), ImaServerSideAdInsertionMediaSource.this.adsId)) {
                return;
            }
            int i = 0;
            while (true) {
                yk2[] yk2VarArr = zk2Var.R;
                if (i >= yk2VarArr.length) {
                    return;
                }
                yk2 yk2Var = yk2VarArr[i];
                if (yk2Var instanceof ba4) {
                    ba4 ba4Var = (ba4) yk2Var;
                    if ("TXXX".equals(ba4Var.R)) {
                        ImaServerSideAdInsertionMediaSource.this.streamPlayer.triggerUserTextReceived((String) ba4Var.T.get(0));
                    }
                } else if (yk2Var instanceof n51) {
                    ImaServerSideAdInsertionMediaSource.this.streamPlayer.triggerUserTextReceived(new String(((n51) yk2Var).V));
                }
                i++;
            }
        }

        @Override // defpackage.qz2
        public void onPlaybackStateChanged(int i) {
            if (i == 4 && ImaServerSideAdInsertionMediaSource.isCurrentAdPlaying(ImaServerSideAdInsertionMediaSource.this.player, ImaServerSideAdInsertionMediaSource.this.getMediaItem(), ImaServerSideAdInsertionMediaSource.this.adsId)) {
                ImaServerSideAdInsertionMediaSource.this.streamPlayer.onContentCompleted();
            }
        }

        @Override // defpackage.qz2
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
        }

        @Override // defpackage.qz2
        public void onVolumeChanged(float f) {
            if (ImaServerSideAdInsertionMediaSource.isCurrentAdPlaying(ImaServerSideAdInsertionMediaSource.this.player, ImaServerSideAdInsertionMediaSource.this.getMediaItem(), ImaServerSideAdInsertionMediaSource.this.adsId)) {
                ImaServerSideAdInsertionMediaSource.this.streamPlayer.onContentVolumeChanged((int) Math.floor(f * 100.0f));
            }
        }

        @Override // defpackage.qz2
        @Deprecated
        public /* bridge */ /* synthetic */ void onCues(List list) {
        }

        @Override // defpackage.qz2
        public void onPositionDiscontinuity(rz2 rz2Var, rz2 rz2Var2, int i) {
            int iIntValue;
            Pair<Integer, Integer> adGroupAndIndexInVodMultiPeriodTimeline;
            if (i == 0 || (ImaServerSideAdInsertionMediaSource.this.isLiveStream && i == 4)) {
                tc2 mediaItem = ImaServerSideAdInsertionMediaSource.this.getMediaItem();
                if (mediaItem.equals(rz2Var.c) && !mediaItem.equals(rz2Var2.c)) {
                    ImaServerSideAdInsertionMediaSource.this.streamPlayer.onContentCompleted();
                }
                if (mediaItem.equals(rz2Var.c) && mediaItem.equals(rz2Var2.c)) {
                    String str = ImaServerSideAdInsertionMediaSource.this.adsId;
                    qb4 qb4VarB0 = ImaServerSideAdInsertionMediaSource.this.player.B0();
                    Object obj = rz2Var2.d;
                    obj.getClass();
                    if (str.equals(qb4VarB0.getPeriodByUid(obj, new nb4()).g.a) && (iIntValue = rz2Var.h) != -1) {
                        int iIntValue2 = rz2Var.i;
                        qb4 qb4VarB1 = ImaServerSideAdInsertionMediaSource.this.player.B0();
                        pb4 window = qb4VarB1.getWindow(rz2Var.b, new pb4());
                        int i2 = window.o;
                        int i3 = window.n;
                        if (i2 > i3) {
                            if (i == 4) {
                                ImaServerSideAdInsertionMediaSource imaServerSideAdInsertionMediaSource = ImaServerSideAdInsertionMediaSource.this;
                                imaServerSideAdInsertionMediaSource.setAdPlaybackState(ImaUtil.handleAdPeriodRemovedFromTimeline(imaServerSideAdInsertionMediaSource.player.B(), qb4VarB1, ImaServerSideAdInsertionMediaSource.this.adPlaybackState));
                                return;
                            }
                            int i4 = rz2Var.e - i3;
                            if (window.a()) {
                                d7 d7Var = ImaServerSideAdInsertionMediaSource.this.adPlaybackState;
                                qb4 qb4Var = ImaServerSideAdInsertionMediaSource.this.contentTimeline;
                                qb4Var.getClass();
                                adGroupAndIndexInVodMultiPeriodTimeline = ImaUtil.getAdGroupAndIndexInLiveMultiPeriodTimeline(i4, d7Var, qb4Var);
                            } else {
                                d7 d7Var2 = ImaServerSideAdInsertionMediaSource.this.adPlaybackState;
                                qb4 qb4Var2 = ImaServerSideAdInsertionMediaSource.this.contentTimeline;
                                qb4Var2.getClass();
                                adGroupAndIndexInVodMultiPeriodTimeline = ImaUtil.getAdGroupAndIndexInVodMultiPeriodTimeline(i4, d7Var2, qb4Var2);
                            }
                            iIntValue = ((Integer) adGroupAndIndexInVodMultiPeriodTimeline.first).intValue();
                            iIntValue2 = ((Integer) adGroupAndIndexInVodMultiPeriodTimeline.second).intValue();
                        }
                        int i5 = ImaServerSideAdInsertionMediaSource.this.adPlaybackState.b(iIntValue).f[iIntValue2];
                        if (i5 == 1 || i5 == 0) {
                            d7 d7VarO = ImaServerSideAdInsertionMediaSource.this.adPlaybackState.o(iIntValue, iIntValue2);
                            c7 c7VarB = d7VarO.b(iIntValue);
                            if (ImaServerSideAdInsertionMediaSource.this.isLiveStream && rz2Var2.h == -1) {
                                int[] iArr = c7VarB.f;
                                if (iIntValue2 < iArr.length - 1) {
                                    int i6 = iIntValue2 + 1;
                                    if (iArr[i6] == 1) {
                                        qi5.g("Detected late ad event. Regrouping trailing ads into separate ad group.");
                                        d7VarO = ImaUtil.splitAdGroup(c7VarB, iIntValue, i6, d7VarO);
                                    }
                                }
                            }
                            ImaServerSideAdInsertionMediaSource.this.setAdPlaybackState(d7VarO);
                        }
                    }
                }
            }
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
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(gz2 gz2Var) {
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

        @Override // defpackage.qz2
        public /* bridge */ /* synthetic */ void onTimelineChanged(qb4 qb4Var, int i) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public class MultiPeriodLiveAdEventListener implements AdEvent.AdEventListener {
        private MultiPeriodLiveAdEventListener() {
        }

        @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
        public void onAdEvent(AdEvent adEvent) {
            if (Objects.equals(adEvent.getType(), AdEvent.AdEventType.LOADED)) {
                AdPodInfo adPodInfo = adEvent.getAd().getAdPodInfo();
                qb4 qb4VarB0 = ImaServerSideAdInsertionMediaSource.this.player.B0();
                pb4 pb4Var = new pb4();
                nb4 nb4Var = new nb4();
                long adGroupDurationUsForLiveAdPeriodIndex = ImaUtil.getAdGroupDurationUsForLiveAdPeriodIndex(qb4VarB0, adPodInfo, ImaServerSideAdInsertionMediaSource.this.player.B(), pb4Var, nb4Var);
                long windowStartTimeUs = ImaUtil.getWindowStartTimeUs(pb4Var.f, pb4Var.p) + nb4Var.e;
                long jSecToUsRounded = nb4Var.d;
                if (jSecToUsRounded == -9223372036854775807L) {
                    jSecToUsRounded = ImaUtil.secToUsRounded(adEvent.getAd().getDuration());
                }
                ImaServerSideAdInsertionMediaSource.this.setAdPlaybackState(ImaUtil.addLiveAdBreak(windowStartTimeUs, jSecToUsRounded, adPodInfo.getAdPosition(), adGroupDurationUsForLiveAdPeriodIndex, adPodInfo.getTotalAds(), ImaServerSideAdInsertionMediaSource.this.adPlaybackState));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public class SinglePeriodLiveAdEventListener implements AdEvent.AdEventListener {
        private SinglePeriodLiveAdEventListener() {
        }

        @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
        public void onAdEvent(AdEvent adEvent) {
            if (Objects.equals(adEvent.getType(), AdEvent.AdEventType.LOADED)) {
                d7 d7Var = ImaServerSideAdInsertionMediaSource.this.adPlaybackState;
                qb4 qb4VarB0 = ImaServerSideAdInsertionMediaSource.this.player.B0();
                nb4 nb4Var = new nb4();
                long j = qb4VarB0.getPeriod(ImaServerSideAdInsertionMediaSource.this.player.B(), nb4Var).e;
                long jB = ImaServerSideAdInsertionMediaSource.this.player.m() ? nb4Var.b(ImaServerSideAdInsertionMediaSource.this.player.o0()) : lw4.Q(ImaServerSideAdInsertionMediaSource.this.player.c0());
                Ad ad = adEvent.getAd();
                AdPodInfo adPodInfo = ad.getAdPodInfo();
                long j2 = jB - j;
                long jSecToUsRounded = ImaUtil.secToUsRounded(ad.getDuration());
                int adPosition = adPodInfo.getAdPosition();
                long jSecToUsRounded2 = ImaUtil.secToUsRounded(adPodInfo.getMaxDuration());
                int totalAds = adPodInfo.getTotalAds();
                if (d7Var.equals(d7.g)) {
                    d7Var = new d7(ImaServerSideAdInsertionMediaSource.this.adsId, new long[0]);
                }
                ImaServerSideAdInsertionMediaSource.this.setAdPlaybackState(ImaUtil.addLiveAdBreak(j2, jSecToUsRounded, adPosition, jSecToUsRounded2, totalAds, d7Var));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface StreamEventListener {
        void onStreamIdChanged(tc2 tc2Var, String str);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class StreamManagerLoadable implements x52, com.google.ads.interactivemedia.v3.api.AdsLoader.AdsLoadedListener, AdErrorEvent.AdErrorListener {
        private final AdErrorEvent.AdErrorListener adErrorListener;
        private final com.google.ads.interactivemedia.v3.api.AdsLoader adsLoader;
        private volatile boolean cancelled;
        private final dg0 conditionVariable;
        private volatile Uri contentUri;
        private volatile boolean error;
        private volatile int errorCode;
        private volatile String errorMessage;
        private final ImaServerSideAdInsertionMediaSource imaServerSideAdInsertionMediaSource;
        private final StreamRequest request;
        private final StreamPlayer streamPlayer;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$load$0(String str, List list) {
            this.contentUri = Uri.parse(str);
            this.conditionVariable.c();
        }

        @Override // defpackage.x52
        public void cancelLoad() {
            this.cancelled = true;
        }

        public Uri getContentUri() {
            return this.contentUri;
        }

        @Override // defpackage.x52
        public void load() throws IOException {
            try {
                this.streamPlayer.setStreamLoadListener(new StreamPlayer.StreamLoadListener() { // from class: androidx.media3.exoplayer.ima.c
                    @Override // androidx.media3.exoplayer.ima.ImaServerSideAdInsertionMediaSource.StreamPlayer.StreamLoadListener
                    public final void onLoadStream(String str, List list) {
                        this.a.lambda$load$0(str, list);
                    }
                });
                AdErrorEvent.AdErrorListener adErrorListener = this.adErrorListener;
                if (adErrorListener != null) {
                    this.adsLoader.addAdErrorListener(adErrorListener);
                }
                this.adsLoader.addAdsLoadedListener(this);
                this.adsLoader.addAdErrorListener(this);
                this.adsLoader.requestStream(this.request);
                while (this.contentUri == null && !this.cancelled && !this.error) {
                    try {
                        this.conditionVariable.a();
                    } catch (InterruptedException unused) {
                    }
                }
                if (this.error && this.contentUri == null) {
                    throw new IOException(this.errorMessage + " [errorCode: " + this.errorCode + "]");
                }
            } finally {
                this.adsLoader.removeAdsLoadedListener(this);
                this.adsLoader.removeAdErrorListener(this);
                AdErrorEvent.AdErrorListener adErrorListener2 = this.adErrorListener;
                if (adErrorListener2 != null) {
                    this.adsLoader.removeAdErrorListener(adErrorListener2);
                }
            }
        }

        @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
        public void onAdError(AdErrorEvent adErrorEvent) {
            this.error = true;
            if (adErrorEvent.getError() != null) {
                String message = adErrorEvent.getError().getMessage();
                if (message != null) {
                    this.errorMessage = message.replace('\n', ' ');
                }
                this.errorCode = adErrorEvent.getError().getErrorCodeNumber();
            }
            this.conditionVariable.c();
        }

        @Override // com.google.ads.interactivemedia.v3.api.AdsLoader.AdsLoadedListener
        public void onAdsManagerLoaded(AdsManagerLoadedEvent adsManagerLoadedEvent) {
            StreamManager streamManager = adsManagerLoadedEvent.getStreamManager();
            if (streamManager != null) {
                this.imaServerSideAdInsertionMediaSource.setStreamManager(streamManager);
                return;
            }
            this.error = true;
            this.errorMessage = "streamManager is null after ads manager has been loaded";
            this.conditionVariable.c();
        }

        private StreamManagerLoadable(com.google.ads.interactivemedia.v3.api.AdsLoader adsLoader, ImaServerSideAdInsertionMediaSource imaServerSideAdInsertionMediaSource, StreamRequest streamRequest, StreamPlayer streamPlayer, AdErrorEvent.AdErrorListener adErrorListener) {
            this.adsLoader = adsLoader;
            this.imaServerSideAdInsertionMediaSource = imaServerSideAdInsertionMediaSource;
            this.request = streamRequest;
            this.streamPlayer = streamPlayer;
            this.adErrorListener = adErrorListener;
            this.conditionVariable = new dg0();
            this.errorCode = -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public final class StreamManagerLoadableCallback implements u52 {
        private StreamManagerLoadableCallback() {
        }

        @Override // defpackage.u52
        public void onLoadCanceled(StreamManagerLoadable streamManagerLoadable, long j, long j2, boolean z) {
            r26.g(z);
        }

        @Override // defpackage.u52
        public void onLoadCompleted(StreamManagerLoadable streamManagerLoadable, long j, long j2) {
            ImaServerSideAdInsertionMediaSource imaServerSideAdInsertionMediaSource = ImaServerSideAdInsertionMediaSource.this;
            Uri contentUri = streamManagerLoadable.getContentUri();
            contentUri.getClass();
            imaServerSideAdInsertionMediaSource.setContentUri(contentUri);
        }

        @Override // defpackage.u52
        public v52 onLoadError(StreamManagerLoadable streamManagerLoadable, long j, long j2, IOException iOException, int i) {
            ImaServerSideAdInsertionMediaSource.this.loadError = iOException;
            return a62.e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public class VodAdEventListener implements AdEvent.AdEventListener {
        private VodAdEventListener() {
        }

        @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
        public void onAdEvent(AdEvent adEvent) {
            d7 vodAdGroupPlaceholders = ImaServerSideAdInsertionMediaSource.this.adPlaybackState;
            int i = AnonymousClass2.$SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[adEvent.getType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    vodAdGroupPlaceholders = ImaServerSideAdInsertionMediaSource.setVodAdInPlaceholder(adEvent.getAd(), vodAdGroupPlaceholders);
                } else if (i == 3) {
                    vodAdGroupPlaceholders = ImaServerSideAdInsertionMediaSource.skipAd(adEvent.getAd(), vodAdGroupPlaceholders);
                }
            } else if (vodAdGroupPlaceholders.equals(d7.g)) {
                StreamManager streamManager = ImaServerSideAdInsertionMediaSource.this.streamManager;
                streamManager.getClass();
                vodAdGroupPlaceholders = ImaServerSideAdInsertionMediaSource.setVodAdGroupPlaceholders(streamManager.getCuePoints(), new d7(ImaServerSideAdInsertionMediaSource.this.adsId, new long[0]));
            }
            ImaServerSideAdInsertionMediaSource.this.setAdPlaybackState(vodAdGroupPlaceholders);
        }
    }

    private static void assertSingleInstanceInPlaylist(sz2 sz2Var) {
        int i = 0;
        for (int i2 = 0; i2 < sz2Var.R(); i2++) {
            tc2 tc2VarX = sz2Var.x(i2);
            oc2 oc2Var = tc2VarX.b;
            if (oc2Var != null && "ssai".equals(oc2Var.a.getScheme()) && "dai.google.com".equals(tc2VarX.b.a.getAuthority()) && (i = i + 1) > 1) {
                throw new IllegalStateException("Multiple IMA server side ad insertion sources not supported.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static StreamDisplayContainer createStreamDisplayContainer(ImaSdkFactory imaSdkFactory, ImaUtil.ServerSideAdInsertionConfiguration serverSideAdInsertionConfiguration, StreamPlayer streamPlayer) {
        ViewGroup adViewGroup = serverSideAdInsertionConfiguration.adViewProvider.getAdViewGroup();
        adViewGroup.getClass();
        StreamDisplayContainer streamDisplayContainerCreateStreamDisplayContainer = ImaSdkFactory.createStreamDisplayContainer(adViewGroup, streamPlayer);
        streamDisplayContainerCreateStreamDisplayContainer.setCompanionSlots(serverSideAdInsertionConfiguration.companionAdSlots);
        registerFriendlyObstructions(imaSdkFactory, streamDisplayContainerCreateStreamDisplayContainer, serverSideAdInsertionConfiguration.adViewProvider);
        return streamDisplayContainerCreateStreamDisplayContainer;
    }

    private static long getAdDuration(double d, double d2) {
        return lw4.Q(ImaUtil.secToMsRounded(d2 - d));
    }

    private void invalidateServerSideAdInsertionAdPlaybackState() {
        qb4 qb4Var;
        ut1 ut1VarI;
        if (this.adPlaybackState.equals(d7.g) || (qb4Var = this.contentTimeline) == null || this.serverSideAdInsertionMediaSource == null) {
            return;
        }
        if (Objects.equals(this.streamRequest.getFormat(), StreamRequest.StreamFormat.DASH)) {
            ut1VarI = ImaUtil.splitAdPlaybackStateForPeriods(this.adPlaybackState, qb4Var);
        } else {
            Object obj = qb4Var.getPeriod(qb4Var.getWindow(0, new pb4()).n, new nb4(), true).b;
            obj.getClass();
            d7 d7Var = this.adPlaybackState;
            cu3.b(obj, d7Var);
            ut1VarI = ij3.i(1, new Object[]{obj, d7Var}, null);
        }
        this.streamPlayer.setAdPlaybackStates(this.adsId, ut1VarI, qb4Var);
        xs3 xs3Var = this.serverSideAdInsertionMediaSource;
        xs3Var.getClass();
        xs3Var.getClass();
        r26.c(!ut1VarI.isEmpty());
        Object obj2 = ((d7) ut1VarI.values().d().get(0)).a;
        obj2.getClass();
        uu4 uu4VarJ = ut1VarI.entrySet().iterator();
        while (uu4VarJ.hasNext()) {
            Map.Entry entry = (Map.Entry) uu4VarJ.next();
            Object key = entry.getKey();
            d7 d7Var2 = (d7) entry.getValue();
            Object obj3 = d7Var2.a;
            int i = lw4.a;
            r26.c(obj2.equals(obj3));
            d7 d7Var3 = (d7) xs3Var.Y.get(key);
            if (d7Var3 != null) {
                for (int i2 = d7Var2.e; i2 < d7Var2.b; i2++) {
                    c7 c7VarB = d7Var2.b(i2);
                    r26.c(c7VarB.i);
                    if (i2 < d7Var3.b && r66.b(d7Var2, i2) < r66.b(d7Var3, i2)) {
                        c7 c7VarB2 = d7Var2.b(i2 + 1);
                        r26.c(c7VarB.h + c7VarB2.h == d7Var3.b(i2).h);
                        r26.c(c7VarB.a + c7VarB.h == c7VarB2.a);
                    }
                    if (c7VarB.a == Long.MIN_VALUE) {
                        r26.c(r66.b(d7Var2, i2) == 0);
                    }
                }
            }
        }
        synchronized (xs3Var) {
            try {
                Handler handler = xs3Var.W;
                if (handler == null) {
                    xs3Var.Y = ut1VarI;
                } else {
                    handler.post(new rk3(xs3Var, ut1VarI, qb4Var, 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.isLiveStream) {
            return;
        }
        this.adsLoader.setAdPlaybackState(this.adsId, this.adPlaybackState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isCurrentAdPlaying(sz2 sz2Var, tc2 tc2Var, Object obj) {
        if (sz2Var.e() == 1) {
            return false;
        }
        nb4 nb4Var = new nb4();
        sz2Var.B0().getPeriod(sz2Var.B(), nb4Var);
        return (nb4Var.f && tc2Var.equals(sz2Var.u())) || (obj != null && obj.equals(nb4Var.g.a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$prepareSourceInternal$0() {
        sz2 sz2Var = this.player;
        sz2Var.getClass();
        assertSingleInstanceInPlaylist(sz2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseSourceInternal$1() {
        this.player.s0(this.componentListener);
        setStreamManager(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setContentUri$2() {
        d7 d7Var = new d7(this.adsId, new long[0]);
        int i = d7Var.b;
        setAdPlaybackState(d7Var.m(i, Long.MIN_VALUE).l(i));
    }

    private static void registerFriendlyObstructions(ImaSdkFactory imaSdkFactory, StreamDisplayContainer streamDisplayContainer, w7 w7Var) {
        for (int i = 0; i < w7Var.getAdOverlayInfos().size(); i++) {
            v6 v6Var = (v6) w7Var.getAdOverlayInfos().get(i);
            View view = v6Var.a;
            FriendlyObstructionPurpose friendlyObstructionPurpose = ImaUtil.getFriendlyObstructionPurpose(v6Var.b);
            String str = v6Var.c;
            if (str == null) {
                str = "Unknown reason";
            }
            streamDisplayContainer.registerFriendlyObstruction(imaSdkFactory.createFriendlyObstruction(view, friendlyObstructionPurpose, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAdPlaybackState(d7 d7Var) {
        if (d7Var.equals(this.adPlaybackState)) {
            return;
        }
        this.adPlaybackState = d7Var;
        invalidateServerSideAdInsertionAdPlaybackState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContentTimeline(qb4 qb4Var) {
        if (qb4Var.equals(this.contentTimeline)) {
            return;
        }
        if (this.isLiveStream && Objects.equals(this.streamRequest.getFormat(), StreamRequest.StreamFormat.DASH)) {
            this.adPlaybackState = ImaUtil.maybeCorrectPreviouslyUnknownAdDurations(qb4Var, this.adPlaybackState);
        }
        this.contentTimeline = qb4Var;
        invalidateServerSideAdInsertionAdPlaybackState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContentUri(Uri uri) {
        oc2 oc2Var;
        if (this.serverSideAdInsertionMediaSource == null) {
            tc2 mediaItem = getMediaItem();
            hc2 hc2Var = new hc2();
            qt1 qt1Var = st1.S;
            dj3 dj3Var = dj3.V;
            List listUnmodifiableList = Collections.EMPTY_LIST;
            dj3 dj3Var2 = dj3.V;
            pc2 pc2Var = pc2.d;
            oc2 oc2Var2 = mediaItem.b;
            oc2Var2.getClass();
            lc2 lc2Var = oc2Var2.c;
            kc2 kc2VarA = lc2Var != null ? lc2Var.a() : new kc2();
            UUID uuid = (UUID) kc2VarA.d;
            mc2 mc2VarA = mediaItem.c.a();
            oc2 oc2Var3 = mediaItem.b;
            String str = oc2Var3.f;
            List list = oc2Var3.e;
            if (list != null && !list.isEmpty()) {
                listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
            }
            List list2 = listUnmodifiableList;
            r26.g(((Uri) kc2VarA.e) == null || uuid != null);
            if (uri != null) {
                oc2Var = new oc2(uri, null, uuid != null ? new lc2(kc2VarA) : null, null, list2, str, dj3Var2, -9223372036854775807L);
            } else {
                oc2Var = null;
            }
            xs3 xs3Var = new xs3(this.contentMediaSourceFactory.createMediaSource(new tc2("", new jc2(hc2Var), oc2Var, new nc2(mc2VarA), bd2.J, pc2Var)), this.componentListener);
            this.serverSideAdInsertionMediaSource = xs3Var;
            if (this.isLiveStream) {
                this.mainHandler.post(new sr1(this, 2));
            }
            prepareChildSource(null, xs3Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStreamManager(StreamManager streamManager) {
        StreamManager streamManager2 = this.streamManager;
        if (streamManager2 == streamManager) {
            return;
        }
        if (streamManager2 != null) {
            AdEvent.AdEventListener adEventListener = this.applicationAdEventListener;
            if (adEventListener != null) {
                streamManager2.removeAdEventListener(adEventListener);
            }
            AdErrorEvent.AdErrorListener adErrorListener = this.applicationAdErrorListener;
            if (adErrorListener != null) {
                this.streamManager.removeAdErrorListener(adErrorListener);
            }
            this.streamManager.removeAdEventListener(this.componentListener);
            this.streamManager.destroy();
            this.streamId = null;
        }
        this.streamManager = streamManager;
        if (streamManager != null) {
            String streamId = streamManager.getStreamId();
            if (!Objects.equals(this.streamId, streamId)) {
                this.streamId = streamId;
                this.streamEventListener.onStreamIdChanged(getMediaItem(), streamId);
            }
            streamManager.addAdEventListener(this.componentListener);
            AdEvent.AdEventListener adEventListener2 = this.applicationAdEventListener;
            if (adEventListener2 != null) {
                streamManager.addAdEventListener(adEventListener2);
            }
            AdErrorEvent.AdErrorListener adErrorListener2 = this.applicationAdErrorListener;
            if (adErrorListener2 != null) {
                streamManager.addAdErrorListener(adErrorListener2);
            }
            AdsRenderingSettings adsRenderingSettingsCreateAdsRenderingSettings = ImaSdkFactory.getInstance().createAdsRenderingSettings();
            adsRenderingSettingsCreateAdsRenderingSettings.setLoadVideoTimeout(this.loadVideoTimeoutMs);
            adsRenderingSettingsCreateAdsRenderingSettings.setFocusSkipButtonWhenAvailable(this.adsLoader.configuration.focusSkipButtonWhenAvailable);
            streamManager.init(adsRenderingSettingsCreateAdsRenderingSettings);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d7 setVodAdGroupPlaceholders(List<CuePoint> list, d7 d7Var) {
        d7 d7VarA = d7Var;
        for (int i = 0; i < list.size(); i++) {
            CuePoint cuePoint = list.get(i);
            d7VarA = r66.a(d7VarA, lw4.Q(ImaUtil.secToMsRounded(cuePoint.getStartTime())), 0L, getAdDuration(cuePoint.getStartTime(), cuePoint.getEndTime()));
        }
        return d7VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d7 setVodAdInPlaceholder(Ad ad, d7 d7Var) {
        AdPodInfo adPodInfo = ad.getAdPodInfo();
        int podIndex = adPodInfo.getPodIndex() == -1 ? d7Var.b - 1 : adPodInfo.getPodIndex();
        c7 c7VarB = d7Var.b(podIndex);
        int adPosition = adPodInfo.getAdPosition() - 1;
        if (c7VarB.b < adPodInfo.getTotalAds()) {
            return ImaUtil.expandAdGroupPlaceholder(podIndex, lw4.Q(ImaUtil.secToMsRounded(adPodInfo.getMaxDuration())), adPosition, lw4.Q(ImaUtil.secToMsRounded(ad.getDuration())), adPodInfo.getTotalAds(), d7Var);
        }
        return adPosition < c7VarB.b + (-1) ? ImaUtil.updateAdDurationInAdGroup(podIndex, adPosition, lw4.Q(ImaUtil.secToMsRounded(ad.getDuration())), d7Var) : d7Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d7 skipAd(Ad ad, d7 d7Var) {
        AdPodInfo adPodInfo = ad.getAdPodInfo();
        return d7Var.p(adPodInfo.getPodIndex(), adPodInfo.getAdPosition() - 1);
    }

    @Override // defpackage.cj2
    public boolean canUpdateMediaItem(tc2 tc2Var) {
        tc2 mediaItem = getMediaItem();
        oc2 oc2Var = mediaItem.b;
        oc2Var.getClass();
        oc2 oc2Var2 = tc2Var.b;
        return oc2Var2 != null && oc2Var2.a.equals(oc2Var.a) && oc2Var2.e.equals(oc2Var.e) && lw4.a(oc2Var2.f, oc2Var.f) && lw4.a(oc2Var2.c, oc2Var.c) && mediaItem.c.equals(tc2Var.c);
    }

    @Override // defpackage.cj2
    public jd2 createPeriod(aj2 aj2Var, p9 p9Var, long j) {
        xs3 xs3Var = this.serverSideAdInsertionMediaSource;
        xs3Var.getClass();
        return xs3Var.createPeriod(aj2Var, p9Var, j);
    }

    @Override // defpackage.cj2
    public /* bridge */ /* synthetic */ qb4 getInitialTimeline() {
        return null;
    }

    @Override // defpackage.cj2
    public synchronized tc2 getMediaItem() {
        return this.mediaItem;
    }

    @Override // defpackage.cj2
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return true;
    }

    @Override // defpackage.lf0, defpackage.cj2
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        super.maybeThrowSourceInfoRefreshError();
        IOException iOException = this.loadError;
        if (iOException == null) {
            return;
        }
        this.loadError = null;
        throw iOException;
    }

    @Override // defpackage.lf0, defpackage.fs
    public void prepareSourceInternal(pj4 pj4Var) {
        this.mainHandler.post(new sr1(this, 0));
        super.prepareSourceInternal(pj4Var);
        if (this.loader == null) {
            a62 a62Var = new a62("ImaServerSideAdInsertionMediaSource");
            this.player.z(this.componentListener);
            a62Var.f(new StreamManagerLoadable(this.sdkAdsLoader, this, this.streamRequest, this.streamPlayer, this.applicationAdErrorListener), new StreamManagerLoadableCallback(), 0);
            this.loader = a62Var;
        }
    }

    @Override // defpackage.cj2
    public void releasePeriod(jd2 jd2Var) {
        xs3 xs3Var = this.serverSideAdInsertionMediaSource;
        xs3Var.getClass();
        xs3Var.releasePeriod(jd2Var);
    }

    @Override // defpackage.lf0, defpackage.fs
    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        a62 a62Var = this.loader;
        if (a62Var != null) {
            a62Var.e(null);
            this.mainHandler.post(new sr1(this, 1));
            this.loader = null;
        }
        this.contentTimeline = null;
        this.serverSideAdInsertionMediaSource = null;
    }

    @Override // defpackage.cj2
    public synchronized void updateMediaItem(tc2 tc2Var) {
        this.mediaItem = tc2Var;
    }

    private ImaServerSideAdInsertionMediaSource(sz2 sz2Var, tc2 tc2Var, StreamRequest streamRequest, AdsLoader adsLoader, com.google.ads.interactivemedia.v3.api.AdsLoader adsLoader2, StreamPlayer streamPlayer, zi2 zi2Var) {
        this.player = sz2Var;
        this.mediaItem = tc2Var;
        this.streamRequest = streamRequest;
        this.adsLoader = adsLoader;
        this.sdkAdsLoader = adsLoader2;
        this.streamPlayer = streamPlayer;
        this.contentMediaSourceFactory = zi2Var;
        this.streamEventListener = adsLoader.configuration.streamEventListener;
        this.applicationAdEventListener = adsLoader.configuration.applicationAdEventListener;
        this.applicationAdErrorListener = adsLoader.configuration.applicationAdErrorListener;
        r26.c(sz2Var.D0() == Looper.getMainLooper());
        this.mainHandler = new Handler(Looper.getMainLooper());
        oc2 oc2Var = tc2Var.b;
        oc2Var.getClass();
        Uri uri = oc2Var.a;
        boolean zIsLiveStream = ImaServerSideAdInsertionUriBuilder.isLiveStream(uri);
        this.isLiveStream = zIsLiveStream;
        String adsId = ImaServerSideAdInsertionUriBuilder.getAdsId(uri);
        this.adsId = adsId;
        this.loadVideoTimeoutMs = ImaServerSideAdInsertionUriBuilder.getLoadVideoTimeoutMs(uri);
        this.componentListener = new ComponentListener(zIsLiveStream ? Objects.equals(ImaServerSideAdInsertionUriBuilder.createStreamRequest(uri).getFormat(), StreamRequest.StreamFormat.DASH) ? new MultiPeriodLiveAdEventListener() : new SinglePeriodLiveAdEventListener() : new VodAdEventListener());
        this.adPlaybackState = adsLoader.getAdPlaybackState(adsId);
    }

    @Override // defpackage.lf0
    public void onChildSourceInfoRefreshed(Void r1, cj2 cj2Var, final qb4 qb4Var) {
        final tc2 mediaItem = getMediaItem();
        refreshSourceInfo(new zc1(qb4Var) { // from class: androidx.media3.exoplayer.ima.ImaServerSideAdInsertionMediaSource.1
            @Override // defpackage.zc1, defpackage.qb4
            public pb4 getWindow(int i, pb4 pb4Var, long j) {
                qb4Var.getWindow(i, pb4Var, j);
                pb4Var.c = mediaItem;
                return pb4Var;
            }
        });
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class StreamPlayer implements VideoStreamPlayer {
        private ut1 adPlaybackStates;
        private Object adsId;
        private final List<VideoStreamPlayer.VideoStreamPlayerCallback> callbacks;
        private qb4 contentTimeline;
        private final boolean isDashStream;
        private final tc2 mediaItem;
        private final nb4 period;
        private final sz2 player;
        private StreamLoadListener streamLoadListener;
        private final pb4 window;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public interface StreamLoadListener {
            void onLoadStream(String str, List<HashMap<String, String>> list);
        }

        public StreamPlayer(sz2 sz2Var, tc2 tc2Var, StreamRequest streamRequest) {
            this.player = sz2Var;
            this.mediaItem = tc2Var;
            this.isDashStream = streamRequest.getFormat() == StreamRequest.StreamFormat.DASH;
            this.callbacks = new ArrayList(1);
            this.adPlaybackStates = ij3.X;
            this.window = new pb4();
            this.period = new nb4();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void triggerUserTextReceived(String str) {
            Iterator<VideoStreamPlayer.VideoStreamPlayerCallback> it = this.callbacks.iterator();
            while (it.hasNext()) {
                it.next().onUserTextReceived(str);
            }
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer
        public void addCallback(VideoStreamPlayer.VideoStreamPlayerCallback videoStreamPlayerCallback) {
            this.callbacks.add(videoStreamPlayerCallback);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x00a5  */
        @Override // com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider
        public VideoProgressUpdate getContentProgress() {
            long jH;
            long jC0;
            long jE0;
            if (!ImaServerSideAdInsertionMediaSource.isCurrentAdPlaying(this.player, this.mediaItem, this.adsId)) {
                return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
            }
            if (this.adPlaybackStates.isEmpty()) {
                return new VideoProgressUpdate(0L, -9223372036854775807L);
            }
            qb4 qb4VarB0 = this.player.B0();
            int iB = this.player.B();
            qb4VarB0.getPeriod(iB, this.period, true);
            qb4VarB0.getWindow(this.player.p0(), this.window);
            if (!this.isDashStream || !this.window.a()) {
                qb4 qb4Var = this.contentTimeline;
                qb4Var.getClass();
                nb4 period = qb4Var.getPeriod(iB - this.window.n, new nb4(), true);
                d7 d7Var = (d7) this.adPlaybackStates.get(period.b);
                d7Var.getClass();
                sz2 sz2Var = this.player;
                qb4 qb4VarB1 = sz2Var.B0();
                if (qb4VarB1.isEmpty()) {
                    jH = -9223372036854775807L;
                } else {
                    nb4 period2 = qb4VarB1.getPeriod(sz2Var.B(), new nb4());
                    if (lw4.a(period2.g.a, d7Var.a)) {
                        jH = sz2Var.m() ? r66.h(sz2Var.o0(), sz2Var.M(), lw4.Q(sz2Var.P0()), d7Var) : r66.i(lw4.Q(sz2Var.P0()) - period2.e, -1, d7Var);
                    } else {
                        jH = -9223372036854775807L;
                    }
                }
                long jE1 = lw4.e0(jH);
                pb4 pb4Var = this.window;
                long j = pb4Var.f;
                if (j != -9223372036854775807L) {
                    jE0 = lw4.e0(this.period.e) + j;
                } else if (iB > pb4Var.n) {
                    qb4 qb4Var2 = this.contentTimeline;
                    qb4Var2.getClass();
                    qb4Var2.getPeriod((iB - this.window.n) - 1, period, true);
                    jE0 = lw4.e0(period.e + period.d);
                } else {
                    jC0 = jE1;
                }
                jC0 = jE0 + jE1;
            } else if (this.player.m()) {
                jC0 = this.player.P0() + lw4.e0(this.period.e) + this.window.f;
            } else {
                jC0 = this.window.f + this.player.c0();
            }
            qb4 qb4Var3 = this.contentTimeline;
            qb4Var3.getClass();
            return new VideoProgressUpdate(jC0, lw4.e0(qb4Var3.getWindow(0, this.window).m));
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VolumeProvider
        public int getVolume() {
            return (int) Math.floor(this.player.getVolume() * 100.0f);
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer
        public void loadUrl(String str, List<HashMap<String, String>> list) {
            StreamLoadListener streamLoadListener = this.streamLoadListener;
            if (streamLoadListener != null) {
                streamLoadListener.onLoadStream(str, list);
            }
        }

        public void onContentCompleted() {
            Iterator<VideoStreamPlayer.VideoStreamPlayerCallback> it = this.callbacks.iterator();
            while (it.hasNext()) {
                it.next().onContentComplete();
            }
        }

        public void onContentVolumeChanged(int i) {
            Iterator<VideoStreamPlayer.VideoStreamPlayerCallback> it = this.callbacks.iterator();
            while (it.hasNext()) {
                it.next().onVolumeChanged(i);
            }
        }

        public void release() {
            this.callbacks.clear();
            this.adsId = null;
            this.adPlaybackStates = ij3.X;
            this.contentTimeline = null;
            this.streamLoadListener = null;
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer
        public void removeCallback(VideoStreamPlayer.VideoStreamPlayerCallback videoStreamPlayerCallback) {
            this.callbacks.remove(videoStreamPlayerCallback);
        }

        public void setAdPlaybackStates(Object obj, ut1 ut1Var, qb4 qb4Var) {
            this.adsId = obj;
            this.adPlaybackStates = ut1Var;
            this.contentTimeline = qb4Var;
        }

        public void setStreamLoadListener(StreamLoadListener streamLoadListener) {
            streamLoadListener.getClass();
            this.streamLoadListener = streamLoadListener;
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer
        public void onAdBreakEnded() {
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer
        public void onAdBreakStarted() {
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer
        public void onAdPeriodEnded() {
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer
        public void onAdPeriodStarted() {
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer
        public void pause() {
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer
        public void resume() {
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer
        public void seek(long j) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Factory implements zi2 {
        private final AdsLoader adsLoader;
        private final zi2 contentMediaSourceFactory;

        public Factory(AdsLoader adsLoader, zi2 zi2Var) {
            this.adsLoader = adsLoader;
            this.contentMediaSourceFactory = zi2Var;
        }

        @Override // defpackage.zi2
        public cj2 createMediaSource(tc2 tc2Var) {
            tc2Var.b.getClass();
            sz2 sz2Var = this.adsLoader.player;
            sz2Var.getClass();
            oc2 oc2Var = tc2Var.b;
            oc2Var.getClass();
            StreamRequest streamRequestCreateStreamRequest = ImaServerSideAdInsertionUriBuilder.createStreamRequest(oc2Var.a);
            StreamPlayer streamPlayer = new StreamPlayer(sz2Var, tc2Var, streamRequestCreateStreamRequest);
            ImaSdkFactory imaSdkFactory = ImaSdkFactory.getInstance();
            com.google.ads.interactivemedia.v3.api.AdsLoader adsLoaderCreateAdsLoader = imaSdkFactory.createAdsLoader(this.adsLoader.context, this.adsLoader.configuration.imaSdkSettings, ImaServerSideAdInsertionMediaSource.createStreamDisplayContainer(imaSdkFactory, this.adsLoader.configuration, streamPlayer));
            ImaServerSideAdInsertionMediaSource imaServerSideAdInsertionMediaSource = new ImaServerSideAdInsertionMediaSource(sz2Var, tc2Var, streamRequestCreateStreamRequest, this.adsLoader, adsLoaderCreateAdsLoader, streamPlayer, this.contentMediaSourceFactory);
            this.adsLoader.addMediaSourceResources(imaServerSideAdInsertionMediaSource, streamPlayer, adsLoaderCreateAdsLoader);
            return imaServerSideAdInsertionMediaSource;
        }

        @Override // defpackage.zi2
        public int[] getSupportedTypes() {
            return this.contentMediaSourceFactory.getSupportedTypes();
        }

        @Override // defpackage.zi2
        public zi2 setDrmSessionManagerProvider(vy0 vy0Var) {
            this.contentMediaSourceFactory.setDrmSessionManagerProvider(vy0Var);
            return this;
        }

        @Override // defpackage.zi2
        public zi2 setLoadErrorHandlingPolicy(q52 q52Var) {
            this.contentMediaSourceFactory.setLoadErrorHandlingPolicy(q52Var);
            return this;
        }

        @Override // defpackage.zi2
        @Deprecated
        public zi2 experimentalParseSubtitlesDuringExtraction(boolean z) {
            return this;
        }

        public zi2 setCmcdConfigurationFactory(cc0 cc0Var) {
            return this;
        }

        @Override // defpackage.zi2
        public zi2 setSubtitleParserFactory(o34 o34Var) {
            return this;
        }
    }
}

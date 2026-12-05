package com.google.ads.interactivemedia.v3.impl.data;

import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import com.google.ads.interactivemedia.v3.api.player.ResizablePlayer;
import com.google.ads.interactivemedia.v3.impl.AdsRequestImpl;
import com.google.ads.interactivemedia.v3.internal.zzqf;
import com.google.ads.interactivemedia.v3.internal.zzqh;
import com.google.ads.interactivemedia.v3.internal.zzqi;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzbr {
    private static final boolean SUPPORTS_NATIVE_NETWORKING = true;

    public static zzbq builder() {
        return new zzz();
    }

    public static zzbr create(AdsRequest adsRequest, String str, Map<String, String> map, List<zzcq> list, Map<String, String> map2, String str2, zzcy zzcyVar, ImaSdkSettings imaSdkSettings, com.google.ads.interactivemedia.v3.impl.zzs zzsVar, boolean z, boolean z2, String str3, zzbv zzbvVar, AdDisplayContainer adDisplayContainer) {
        String adTagUrl = adsRequest.getAdTagUrl();
        String adsResponse = adsRequest.getAdsResponse();
        AdsRequestImpl adsRequestImpl = (AdsRequestImpl) adsRequest;
        AdsRequestImpl.AutoPlayState autoPlayStateZzb = adsRequestImpl.zzb();
        AdsRequestImpl.MutePlayState mutePlayStateZzd = adsRequestImpl.zzd();
        AdsRequestImpl.ContinuousPlayState continuousPlayStateZzc = adsRequestImpl.zzc();
        Float fZze = adsRequestImpl.zze();
        List<String> listZzi = adsRequestImpl.zzi();
        String strZzh = adsRequestImpl.zzh();
        String contentUrl = adsRequest.getContentUrl();
        Float fZzg = adsRequestImpl.zzg();
        Float fZzf = adsRequestImpl.zzf();
        Map<String, String> companionSlots = getCompanionSlots((com.google.ads.interactivemedia.v3.impl.zzc) adDisplayContainer);
        ViewGroup adContainer = adDisplayContainer.getAdContainer();
        zzbq zzbqVarBuilder = builder();
        zzbqVarBuilder.adTagUrl(adTagUrl);
        zzbqVarBuilder.adsResponse(adsResponse);
        zzbqVarBuilder.companionSlots(companionSlots);
        zzbqVarBuilder.consentSettings(map);
        zzbqVarBuilder.contentDuration(fZze);
        zzbqVarBuilder.contentKeywords(listZzi);
        zzbqVarBuilder.contentTitle(strZzh);
        zzbqVarBuilder.contentUrl(contentUrl);
        zzbqVarBuilder.env(str);
        zzbqVarBuilder.secureSignals(list);
        zzbqVarBuilder.identifierInfo(zzbvVar);
        Boolean boolValueOf = Boolean.valueOf(z);
        zzbqVarBuilder.isTv(boolValueOf);
        zzbqVarBuilder.isAndroidTvAdsFramework(Boolean.valueOf(z2));
        zzbqVarBuilder.linearAdSlotWidth(Integer.valueOf(adContainer.getWidth()));
        zzbqVarBuilder.linearAdSlotHeight(Integer.valueOf(adContainer.getHeight()));
        zzbqVarBuilder.liveStreamPrefetchSeconds(fZzf);
        zzbqVarBuilder.marketAppInfo(zzsVar);
        zzbqVarBuilder.msParameter(str3);
        zzbqVarBuilder.network(str2);
        zzbqVarBuilder.videoEnvironment(zzcyVar);
        Boolean bool = Boolean.TRUE;
        zzbqVarBuilder.omidAdSessionsOnStartedOnly(bool);
        zzbqVarBuilder.platformSignals(map2);
        zzbqVarBuilder.settings(imaSdkSettings);
        zzbqVarBuilder.supportsExternalNavigation(Boolean.valueOf(z ^ SUPPORTS_NATIVE_NETWORKING));
        zzbqVarBuilder.supportsIconClickFallback(boolValueOf);
        zzbqVarBuilder.supportsNativeNetworking(bool);
        zzbqVarBuilder.supportsResizing(Boolean.valueOf(adDisplayContainer.getPlayer() instanceof ResizablePlayer));
        zzbqVarBuilder.usesCustomVideoPlayback(bool);
        zzbqVarBuilder.vastLoadTimeout(fZzg);
        zzbqVarBuilder.videoContinuousPlay(continuousPlayStateZzc);
        zzbqVarBuilder.videoPlayActivation(autoPlayStateZzb);
        zzbqVarBuilder.videoPlayMuted(mutePlayStateZzd);
        return zzbqVarBuilder.build();
    }

    public static zzbr createFromStreamRequest(StreamRequest streamRequest, String str, Map<String, String> map, List<zzcq> list, Map<String, String> map2, String str2, zzcy zzcyVar, ImaSdkSettings imaSdkSettings, com.google.ads.interactivemedia.v3.impl.zzs zzsVar, boolean z, boolean z2, String str3, zzbv zzbvVar, StreamDisplayContainer streamDisplayContainer) {
        Map<String, String> companionSlots = getCompanionSlots((com.google.ads.interactivemedia.v3.impl.zzbq) streamDisplayContainer);
        ViewGroup adContainer = streamDisplayContainer.getAdContainer();
        StreamRequest.StreamFormat format = streamRequest.getFormat();
        StreamRequest.StreamFormat streamFormat = StreamRequest.StreamFormat.DASH;
        zzbq zzbqVarBuilder = builder();
        zzbqVarBuilder.adTagParameters(streamRequest.getAdTagParameters());
        zzbqVarBuilder.apiKey(streamRequest.getApiKey());
        zzbqVarBuilder.assetKey(streamRequest.getAssetKey());
        zzbqVarBuilder.authToken(streamRequest.getAuthToken());
        zzbqVarBuilder.companionSlots(companionSlots);
        zzbqVarBuilder.consentSettings(map);
        zzbqVarBuilder.contentSourceId(streamRequest.getContentSourceId());
        zzbqVarBuilder.contentUrl(streamRequest.getContentUrl());
        zzbqVarBuilder.customAssetKey(streamRequest.getCustomAssetKey());
        zzbqVarBuilder.enableNonce(Boolean.valueOf(streamRequest.getEnableNonce()));
        zzbqVarBuilder.env(str);
        zzbqVarBuilder.secureSignals(list);
        zzbqVarBuilder.format(format == streamFormat ? "dash" : "hls");
        zzbqVarBuilder.identifierInfo(zzbvVar);
        Boolean boolValueOf = Boolean.valueOf(z);
        zzbqVarBuilder.isTv(boolValueOf);
        zzbqVarBuilder.isAndroidTvAdsFramework(Boolean.valueOf(z2));
        zzbqVarBuilder.linearAdSlotWidth(Integer.valueOf(adContainer.getWidth()));
        zzbqVarBuilder.linearAdSlotHeight(Integer.valueOf(adContainer.getHeight()));
        zzbqVarBuilder.liveStreamEventId(streamRequest.getLiveStreamEventId());
        zzbqVarBuilder.marketAppInfo(zzsVar);
        zzbqVarBuilder.msParameter(str3);
        zzbqVarBuilder.network(str2);
        zzbqVarBuilder.videoEnvironment(zzcyVar);
        zzbqVarBuilder.networkCode(streamRequest.getNetworkCode());
        zzbqVarBuilder.contentSourceUrl(streamRequest.getContentSourceUrl());
        zzbqVarBuilder.adTagUrl(streamRequest.getAdTagUrl());
        zzbqVarBuilder.oAuthToken(streamRequest.getOAuthToken());
        Boolean bool = Boolean.TRUE;
        zzbqVarBuilder.omidAdSessionsOnStartedOnly(bool);
        zzbqVarBuilder.platformSignals(map2);
        zzbqVarBuilder.projectNumber(streamRequest.getProjectNumber());
        zzbqVarBuilder.region(streamRequest.getRegion());
        zzbqVarBuilder.settings(imaSdkSettings);
        zzbqVarBuilder.streamActivityMonitorId(streamRequest.getStreamActivityMonitorId());
        zzbqVarBuilder.supportsExternalNavigation(Boolean.valueOf(z ^ SUPPORTS_NATIVE_NETWORKING));
        zzbqVarBuilder.supportsIconClickFallback(boolValueOf);
        zzbqVarBuilder.supportsNativeNetworking(bool);
        zzbqVarBuilder.supportsResizing(Boolean.valueOf(streamDisplayContainer.getVideoStreamPlayer() instanceof ResizablePlayer));
        zzbqVarBuilder.useQAStreamBaseUrl(streamRequest.getUseQAStreamBaseUrl());
        zzbqVarBuilder.videoId(streamRequest.getVideoId());
        zzbqVarBuilder.vodConfigId(streamRequest.getVodConfigId());
        return zzbqVarBuilder.build();
    }

    private static Map<String, String> getCompanionSlots(com.google.ads.interactivemedia.v3.impl.zzab zzabVar) {
        Map mapZza = zzabVar.zza();
        if (mapZza == null || mapZza.isEmpty()) {
            return null;
        }
        zzqh zzqhVar = new zzqh();
        for (String str : mapZza.keySet()) {
            CompanionAdSlot companionAdSlot = (CompanionAdSlot) mapZza.get(str);
            zzqhVar.zza(str, companionAdSlot.getWidth() + "x" + companionAdSlot.getHeight());
        }
        return zzqhVar.zzc();
    }

    public abstract zzqi<String, String> adTagParameters();

    public abstract String adTagUrl();

    public abstract String adsResponse();

    public abstract String apiKey();

    public abstract String assetKey();

    public abstract String authToken();

    public abstract zzqi<String, String> companionSlots();

    public abstract zzqi<String, String> consentSettings();

    public abstract Float contentDuration();

    public abstract zzqf<String> contentKeywords();

    public abstract String contentSourceId();

    public abstract String contentSourceUrl();

    public abstract String contentTitle();

    public abstract String contentUrl();

    public abstract String customAssetKey();

    public abstract Boolean enableNonce();

    public abstract String env();

    public abstract String format();

    public abstract zzbv identifierInfo();

    public abstract Boolean isAndroidTvAdsFramework();

    public abstract Boolean isTv();

    public abstract Integer linearAdSlotHeight();

    public abstract Integer linearAdSlotWidth();

    public abstract String liveStreamEventId();

    public abstract Float liveStreamPrefetchSeconds();

    public abstract com.google.ads.interactivemedia.v3.impl.zzs marketAppInfo();

    public abstract String msParameter();

    public abstract String network();

    public abstract String networkCode();

    public abstract String oAuthToken();

    public abstract Boolean omidAdSessionsOnStartedOnly();

    public abstract zzqi<String, String> platformSignals();

    public abstract String projectNumber();

    public abstract String region();

    public abstract zzqf<zzcq> secureSignals();

    public abstract ImaSdkSettings settings();

    public abstract String streamActivityMonitorId();

    public abstract Boolean supportsExternalNavigation();

    public abstract Boolean supportsIconClickFallback();

    public abstract Boolean supportsNativeNetworking();

    public abstract Boolean supportsResizing();

    public abstract Boolean useQAStreamBaseUrl();

    public abstract Boolean usesCustomVideoPlayback();

    public abstract Float vastLoadTimeout();

    public abstract AdsRequestImpl.ContinuousPlayState videoContinuousPlay();

    public abstract zzcy videoEnvironment();

    public abstract String videoId();

    public abstract AdsRequestImpl.AutoPlayState videoPlayActivation();

    public abstract AdsRequestImpl.MutePlayState videoPlayMuted();

    public abstract String vodConfigId();
}

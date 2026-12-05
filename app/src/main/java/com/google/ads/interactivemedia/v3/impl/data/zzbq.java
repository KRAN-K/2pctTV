package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.impl.AdsRequestImpl;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface zzbq {
    zzbq adTagParameters(Map<String, String> map);

    zzbq adTagUrl(String str);

    zzbq adsResponse(String str);

    zzbq apiKey(String str);

    zzbq assetKey(String str);

    zzbq authToken(String str);

    zzbr build();

    zzbq companionSlots(Map<String, String> map);

    zzbq consentSettings(Map<String, String> map);

    zzbq contentDuration(Float f);

    zzbq contentKeywords(List<String> list);

    zzbq contentSourceId(String str);

    zzbq contentSourceUrl(String str);

    zzbq contentTitle(String str);

    zzbq contentUrl(String str);

    zzbq customAssetKey(String str);

    zzbq enableNonce(Boolean bool);

    zzbq env(String str);

    zzbq format(String str);

    zzbq identifierInfo(zzbv zzbvVar);

    zzbq isAndroidTvAdsFramework(Boolean bool);

    zzbq isTv(Boolean bool);

    zzbq linearAdSlotHeight(Integer num);

    zzbq linearAdSlotWidth(Integer num);

    zzbq liveStreamEventId(String str);

    zzbq liveStreamPrefetchSeconds(Float f);

    zzbq marketAppInfo(com.google.ads.interactivemedia.v3.impl.zzs zzsVar);

    zzbq msParameter(String str);

    zzbq network(String str);

    zzbq networkCode(String str);

    zzbq oAuthToken(String str);

    zzbq omidAdSessionsOnStartedOnly(Boolean bool);

    zzbq platformSignals(Map<String, String> map);

    zzbq projectNumber(String str);

    zzbq region(String str);

    zzbq secureSignals(List<zzcq> list);

    zzbq settings(ImaSdkSettings imaSdkSettings);

    zzbq streamActivityMonitorId(String str);

    zzbq supportsExternalNavigation(Boolean bool);

    zzbq supportsIconClickFallback(Boolean bool);

    zzbq supportsNativeNetworking(Boolean bool);

    zzbq supportsResizing(Boolean bool);

    zzbq useQAStreamBaseUrl(Boolean bool);

    zzbq usesCustomVideoPlayback(Boolean bool);

    zzbq vastLoadTimeout(Float f);

    zzbq videoContinuousPlay(AdsRequestImpl.ContinuousPlayState continuousPlayState);

    zzbq videoEnvironment(zzcy zzcyVar);

    zzbq videoId(String str);

    zzbq videoPlayActivation(AdsRequestImpl.AutoPlayState autoPlayState);

    zzbq videoPlayMuted(AdsRequestImpl.MutePlayState mutePlayState);

    zzbq vodConfigId(String str);
}

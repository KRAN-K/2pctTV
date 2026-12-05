package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.impl.AdsRequestImpl;
import com.google.ads.interactivemedia.v3.internal.zzqf;
import com.google.ads.interactivemedia.v3.internal.zzqi;
import defpackage.sc0;
import defpackage.t00;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzab extends zzbr {
    private final zzqi<String, String> adTagParameters;
    private final String adTagUrl;
    private final String adsResponse;
    private final String apiKey;
    private final String assetKey;
    private final String authToken;
    private final zzqi<String, String> companionSlots;
    private final zzqi<String, String> consentSettings;
    private final Float contentDuration;
    private final zzqf<String> contentKeywords;
    private final String contentSourceId;
    private final String contentSourceUrl;
    private final String contentTitle;
    private final String contentUrl;
    private final String customAssetKey;
    private final Boolean enableNonce;
    private final String env;
    private final String format;
    private final zzbv identifierInfo;
    private final Boolean isAndroidTvAdsFramework;
    private final Boolean isTv;
    private final Integer linearAdSlotHeight;
    private final Integer linearAdSlotWidth;
    private final String liveStreamEventId;
    private final Float liveStreamPrefetchSeconds;
    private final com.google.ads.interactivemedia.v3.impl.zzs marketAppInfo;
    private final String msParameter;
    private final String network;
    private final String networkCode;
    private final String oAuthToken;
    private final Boolean omidAdSessionsOnStartedOnly;
    private final zzqi<String, String> platformSignals;
    private final String projectNumber;
    private final String region;
    private final zzqf<zzcq> secureSignals;
    private final ImaSdkSettings settings;
    private final String streamActivityMonitorId;
    private final Boolean supportsExternalNavigation;
    private final Boolean supportsIconClickFallback;
    private final Boolean supportsNativeNetworking;
    private final Boolean supportsResizing;
    private final Boolean useQAStreamBaseUrl;
    private final Boolean usesCustomVideoPlayback;
    private final Float vastLoadTimeout;
    private final AdsRequestImpl.ContinuousPlayState videoContinuousPlay;
    private final zzcy videoEnvironment;
    private final String videoId;
    private final AdsRequestImpl.AutoPlayState videoPlayActivation;
    private final AdsRequestImpl.MutePlayState videoPlayMuted;
    private final String vodConfigId;

    private zzab(zzqi<String, String> zzqiVar, String str, String str2, String str3, String str4, String str5, zzqi<String, String> zzqiVar2, Float f, zzqf<String> zzqfVar, String str6, String str7, String str8, String str9, zzqi<String, String> zzqiVar3, String str10, Boolean bool, String str11, zzqf<zzcq> zzqfVar2, String str12, zzbv zzbvVar, Boolean bool2, Boolean bool3, Integer num, Integer num2, String str13, Float f2, com.google.ads.interactivemedia.v3.impl.zzs zzsVar, String str14, String str15, zzcy zzcyVar, String str16, String str17, Boolean bool4, zzqi<String, String> zzqiVar4, String str18, String str19, ImaSdkSettings imaSdkSettings, Boolean bool5, Boolean bool6, Boolean bool7, String str20, Boolean bool8, Boolean bool9, Boolean bool10, Float f3, String str21, AdsRequestImpl.AutoPlayState autoPlayState, AdsRequestImpl.ContinuousPlayState continuousPlayState, AdsRequestImpl.MutePlayState mutePlayState, String str22) {
        this.adTagParameters = zzqiVar;
        this.adTagUrl = str;
        this.adsResponse = str2;
        this.apiKey = str3;
        this.assetKey = str4;
        this.authToken = str5;
        this.companionSlots = zzqiVar2;
        this.contentDuration = f;
        this.contentKeywords = zzqfVar;
        this.contentSourceUrl = str6;
        this.contentTitle = str7;
        this.contentUrl = str8;
        this.contentSourceId = str9;
        this.consentSettings = zzqiVar3;
        this.customAssetKey = str10;
        this.enableNonce = bool;
        this.env = str11;
        this.secureSignals = zzqfVar2;
        this.format = str12;
        this.identifierInfo = zzbvVar;
        this.isTv = bool2;
        this.isAndroidTvAdsFramework = bool3;
        this.linearAdSlotWidth = num;
        this.linearAdSlotHeight = num2;
        this.liveStreamEventId = str13;
        this.liveStreamPrefetchSeconds = f2;
        this.marketAppInfo = zzsVar;
        this.msParameter = str14;
        this.network = str15;
        this.videoEnvironment = zzcyVar;
        this.networkCode = str16;
        this.oAuthToken = str17;
        this.omidAdSessionsOnStartedOnly = bool4;
        this.platformSignals = zzqiVar4;
        this.projectNumber = str18;
        this.region = str19;
        this.settings = imaSdkSettings;
        this.supportsExternalNavigation = bool5;
        this.supportsIconClickFallback = bool6;
        this.supportsNativeNetworking = bool7;
        this.streamActivityMonitorId = str20;
        this.supportsResizing = bool8;
        this.useQAStreamBaseUrl = bool9;
        this.usesCustomVideoPlayback = bool10;
        this.vastLoadTimeout = f3;
        this.videoId = str21;
        this.videoPlayActivation = autoPlayState;
        this.videoContinuousPlay = continuousPlayState;
        this.videoPlayMuted = mutePlayState;
        this.vodConfigId = str22;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public zzqi<String, String> adTagParameters() {
        return this.adTagParameters;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String adTagUrl() {
        return this.adTagUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String adsResponse() {
        return this.adsResponse;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String apiKey() {
        return this.apiKey;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String assetKey() {
        return this.assetKey;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String authToken() {
        return this.authToken;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public zzqi<String, String> companionSlots() {
        return this.companionSlots;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public zzqi<String, String> consentSettings() {
        return this.consentSettings;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Float contentDuration() {
        return this.contentDuration;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public zzqf<String> contentKeywords() {
        return this.contentKeywords;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String contentSourceId() {
        return this.contentSourceId;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String contentSourceUrl() {
        return this.contentSourceUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String contentTitle() {
        return this.contentTitle;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String contentUrl() {
        return this.contentUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String customAssetKey() {
        return this.customAssetKey;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Boolean enableNonce() {
        return this.enableNonce;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String env() {
        return this.env;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbr) {
            zzbr zzbrVar = (zzbr) obj;
            zzqi<String, String> zzqiVar = this.adTagParameters;
            if (zzqiVar != null ? zzqiVar.equals(zzbrVar.adTagParameters()) : zzbrVar.adTagParameters() == null) {
                String str = this.adTagUrl;
                if (str != null ? str.equals(zzbrVar.adTagUrl()) : zzbrVar.adTagUrl() == null) {
                    String str2 = this.adsResponse;
                    if (str2 != null ? str2.equals(zzbrVar.adsResponse()) : zzbrVar.adsResponse() == null) {
                        String str3 = this.apiKey;
                        if (str3 != null ? str3.equals(zzbrVar.apiKey()) : zzbrVar.apiKey() == null) {
                            String str4 = this.assetKey;
                            if (str4 != null ? str4.equals(zzbrVar.assetKey()) : zzbrVar.assetKey() == null) {
                                String str5 = this.authToken;
                                if (str5 != null ? str5.equals(zzbrVar.authToken()) : zzbrVar.authToken() == null) {
                                    zzqi<String, String> zzqiVar2 = this.companionSlots;
                                    if (zzqiVar2 != null ? zzqiVar2.equals(zzbrVar.companionSlots()) : zzbrVar.companionSlots() == null) {
                                        Float f = this.contentDuration;
                                        if (f != null ? f.equals(zzbrVar.contentDuration()) : zzbrVar.contentDuration() == null) {
                                            zzqf<String> zzqfVar = this.contentKeywords;
                                            if (zzqfVar != null ? zzqfVar.equals(zzbrVar.contentKeywords()) : zzbrVar.contentKeywords() == null) {
                                                String str6 = this.contentSourceUrl;
                                                if (str6 != null ? str6.equals(zzbrVar.contentSourceUrl()) : zzbrVar.contentSourceUrl() == null) {
                                                    String str7 = this.contentTitle;
                                                    if (str7 != null ? str7.equals(zzbrVar.contentTitle()) : zzbrVar.contentTitle() == null) {
                                                        String str8 = this.contentUrl;
                                                        if (str8 != null ? str8.equals(zzbrVar.contentUrl()) : zzbrVar.contentUrl() == null) {
                                                            String str9 = this.contentSourceId;
                                                            if (str9 != null ? str9.equals(zzbrVar.contentSourceId()) : zzbrVar.contentSourceId() == null) {
                                                                zzqi<String, String> zzqiVar3 = this.consentSettings;
                                                                if (zzqiVar3 != null ? zzqiVar3.equals(zzbrVar.consentSettings()) : zzbrVar.consentSettings() == null) {
                                                                    String str10 = this.customAssetKey;
                                                                    if (str10 != null ? str10.equals(zzbrVar.customAssetKey()) : zzbrVar.customAssetKey() == null) {
                                                                        Boolean bool = this.enableNonce;
                                                                        if (bool != null ? bool.equals(zzbrVar.enableNonce()) : zzbrVar.enableNonce() == null) {
                                                                            String str11 = this.env;
                                                                            if (str11 != null ? str11.equals(zzbrVar.env()) : zzbrVar.env() == null) {
                                                                                zzqf<zzcq> zzqfVar2 = this.secureSignals;
                                                                                if (zzqfVar2 != null ? zzqfVar2.equals(zzbrVar.secureSignals()) : zzbrVar.secureSignals() == null) {
                                                                                    String str12 = this.format;
                                                                                    if (str12 != null ? str12.equals(zzbrVar.format()) : zzbrVar.format() == null) {
                                                                                        zzbv zzbvVar = this.identifierInfo;
                                                                                        if (zzbvVar != null ? zzbvVar.equals(zzbrVar.identifierInfo()) : zzbrVar.identifierInfo() == null) {
                                                                                            Boolean bool2 = this.isTv;
                                                                                            if (bool2 != null ? bool2.equals(zzbrVar.isTv()) : zzbrVar.isTv() == null) {
                                                                                                Boolean bool3 = this.isAndroidTvAdsFramework;
                                                                                                if (bool3 != null ? bool3.equals(zzbrVar.isAndroidTvAdsFramework()) : zzbrVar.isAndroidTvAdsFramework() == null) {
                                                                                                    Integer num = this.linearAdSlotWidth;
                                                                                                    if (num != null ? num.equals(zzbrVar.linearAdSlotWidth()) : zzbrVar.linearAdSlotWidth() == null) {
                                                                                                        Integer num2 = this.linearAdSlotHeight;
                                                                                                        if (num2 != null ? num2.equals(zzbrVar.linearAdSlotHeight()) : zzbrVar.linearAdSlotHeight() == null) {
                                                                                                            String str13 = this.liveStreamEventId;
                                                                                                            if (str13 != null ? str13.equals(zzbrVar.liveStreamEventId()) : zzbrVar.liveStreamEventId() == null) {
                                                                                                                Float f2 = this.liveStreamPrefetchSeconds;
                                                                                                                if (f2 != null ? f2.equals(zzbrVar.liveStreamPrefetchSeconds()) : zzbrVar.liveStreamPrefetchSeconds() == null) {
                                                                                                                    com.google.ads.interactivemedia.v3.impl.zzs zzsVar = this.marketAppInfo;
                                                                                                                    if (zzsVar != null ? zzsVar.equals(zzbrVar.marketAppInfo()) : zzbrVar.marketAppInfo() == null) {
                                                                                                                        String str14 = this.msParameter;
                                                                                                                        if (str14 != null ? str14.equals(zzbrVar.msParameter()) : zzbrVar.msParameter() == null) {
                                                                                                                            String str15 = this.network;
                                                                                                                            if (str15 != null ? str15.equals(zzbrVar.network()) : zzbrVar.network() == null) {
                                                                                                                                zzcy zzcyVar = this.videoEnvironment;
                                                                                                                                if (zzcyVar != null ? zzcyVar.equals(zzbrVar.videoEnvironment()) : zzbrVar.videoEnvironment() == null) {
                                                                                                                                    String str16 = this.networkCode;
                                                                                                                                    if (str16 != null ? str16.equals(zzbrVar.networkCode()) : zzbrVar.networkCode() == null) {
                                                                                                                                        String str17 = this.oAuthToken;
                                                                                                                                        if (str17 != null ? str17.equals(zzbrVar.oAuthToken()) : zzbrVar.oAuthToken() == null) {
                                                                                                                                            Boolean bool4 = this.omidAdSessionsOnStartedOnly;
                                                                                                                                            if (bool4 != null ? bool4.equals(zzbrVar.omidAdSessionsOnStartedOnly()) : zzbrVar.omidAdSessionsOnStartedOnly() == null) {
                                                                                                                                                zzqi<String, String> zzqiVar4 = this.platformSignals;
                                                                                                                                                if (zzqiVar4 != null ? zzqiVar4.equals(zzbrVar.platformSignals()) : zzbrVar.platformSignals() == null) {
                                                                                                                                                    String str18 = this.projectNumber;
                                                                                                                                                    if (str18 != null ? str18.equals(zzbrVar.projectNumber()) : zzbrVar.projectNumber() == null) {
                                                                                                                                                        String str19 = this.region;
                                                                                                                                                        if (str19 != null ? str19.equals(zzbrVar.region()) : zzbrVar.region() == null) {
                                                                                                                                                            ImaSdkSettings imaSdkSettings = this.settings;
                                                                                                                                                            if (imaSdkSettings != null ? imaSdkSettings.equals(zzbrVar.settings()) : zzbrVar.settings() == null) {
                                                                                                                                                                Boolean bool5 = this.supportsExternalNavigation;
                                                                                                                                                                if (bool5 != null ? bool5.equals(zzbrVar.supportsExternalNavigation()) : zzbrVar.supportsExternalNavigation() == null) {
                                                                                                                                                                    Boolean bool6 = this.supportsIconClickFallback;
                                                                                                                                                                    if (bool6 != null ? bool6.equals(zzbrVar.supportsIconClickFallback()) : zzbrVar.supportsIconClickFallback() == null) {
                                                                                                                                                                        Boolean bool7 = this.supportsNativeNetworking;
                                                                                                                                                                        if (bool7 != null ? bool7.equals(zzbrVar.supportsNativeNetworking()) : zzbrVar.supportsNativeNetworking() == null) {
                                                                                                                                                                            String str20 = this.streamActivityMonitorId;
                                                                                                                                                                            if (str20 != null ? str20.equals(zzbrVar.streamActivityMonitorId()) : zzbrVar.streamActivityMonitorId() == null) {
                                                                                                                                                                                Boolean bool8 = this.supportsResizing;
                                                                                                                                                                                if (bool8 != null ? bool8.equals(zzbrVar.supportsResizing()) : zzbrVar.supportsResizing() == null) {
                                                                                                                                                                                    Boolean bool9 = this.useQAStreamBaseUrl;
                                                                                                                                                                                    if (bool9 != null ? bool9.equals(zzbrVar.useQAStreamBaseUrl()) : zzbrVar.useQAStreamBaseUrl() == null) {
                                                                                                                                                                                        Boolean bool10 = this.usesCustomVideoPlayback;
                                                                                                                                                                                        if (bool10 != null ? bool10.equals(zzbrVar.usesCustomVideoPlayback()) : zzbrVar.usesCustomVideoPlayback() == null) {
                                                                                                                                                                                            Float f3 = this.vastLoadTimeout;
                                                                                                                                                                                            if (f3 != null ? f3.equals(zzbrVar.vastLoadTimeout()) : zzbrVar.vastLoadTimeout() == null) {
                                                                                                                                                                                                String str21 = this.videoId;
                                                                                                                                                                                                if (str21 != null ? str21.equals(zzbrVar.videoId()) : zzbrVar.videoId() == null) {
                                                                                                                                                                                                    AdsRequestImpl.AutoPlayState autoPlayState = this.videoPlayActivation;
                                                                                                                                                                                                    if (autoPlayState != null ? autoPlayState.equals(zzbrVar.videoPlayActivation()) : zzbrVar.videoPlayActivation() == null) {
                                                                                                                                                                                                        AdsRequestImpl.ContinuousPlayState continuousPlayState = this.videoContinuousPlay;
                                                                                                                                                                                                        if (continuousPlayState != null ? continuousPlayState.equals(zzbrVar.videoContinuousPlay()) : zzbrVar.videoContinuousPlay() == null) {
                                                                                                                                                                                                            AdsRequestImpl.MutePlayState mutePlayState = this.videoPlayMuted;
                                                                                                                                                                                                            if (mutePlayState != null ? mutePlayState.equals(zzbrVar.videoPlayMuted()) : zzbrVar.videoPlayMuted() == null) {
                                                                                                                                                                                                                String str22 = this.vodConfigId;
                                                                                                                                                                                                                if (str22 != null ? str22.equals(zzbrVar.vodConfigId()) : zzbrVar.vodConfigId() == null) {
                                                                                                                                                                                                                    return true;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String format() {
        return this.format;
    }

    public int hashCode() {
        zzqi<String, String> zzqiVar = this.adTagParameters;
        int iHashCode = zzqiVar == null ? 0 : zzqiVar.hashCode();
        String str = this.adTagUrl;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        int i = iHashCode ^ 1000003;
        String str2 = this.adsResponse;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.apiKey;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.assetKey;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.authToken;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        zzqi<String, String> zzqiVar2 = this.companionSlots;
        int iHashCode7 = (iHashCode6 ^ (zzqiVar2 == null ? 0 : zzqiVar2.hashCode())) * 1000003;
        Float f = this.contentDuration;
        int iHashCode8 = (iHashCode7 ^ (f == null ? 0 : f.hashCode())) * 1000003;
        zzqf<String> zzqfVar = this.contentKeywords;
        int iHashCode9 = (iHashCode8 ^ (zzqfVar == null ? 0 : zzqfVar.hashCode())) * 1000003;
        String str6 = this.contentSourceUrl;
        int iHashCode10 = (iHashCode9 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.contentTitle;
        int iHashCode11 = (iHashCode10 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.contentUrl;
        int iHashCode12 = (iHashCode11 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.contentSourceId;
        int iHashCode13 = (iHashCode12 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        zzqi<String, String> zzqiVar3 = this.consentSettings;
        int iHashCode14 = (iHashCode13 ^ (zzqiVar3 == null ? 0 : zzqiVar3.hashCode())) * 1000003;
        String str10 = this.customAssetKey;
        int iHashCode15 = (iHashCode14 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        Boolean bool = this.enableNonce;
        int iHashCode16 = (iHashCode15 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        String str11 = this.env;
        int iHashCode17 = (iHashCode16 ^ (str11 == null ? 0 : str11.hashCode())) * 1000003;
        zzqf<zzcq> zzqfVar2 = this.secureSignals;
        int iHashCode18 = (iHashCode17 ^ (zzqfVar2 == null ? 0 : zzqfVar2.hashCode())) * 1000003;
        String str12 = this.format;
        int iHashCode19 = (iHashCode18 ^ (str12 == null ? 0 : str12.hashCode())) * 1000003;
        zzbv zzbvVar = this.identifierInfo;
        int iHashCode20 = (iHashCode19 ^ (zzbvVar == null ? 0 : zzbvVar.hashCode())) * 1000003;
        Boolean bool2 = this.isTv;
        int iHashCode21 = (iHashCode20 ^ (bool2 == null ? 0 : bool2.hashCode())) * 1000003;
        Boolean bool3 = this.isAndroidTvAdsFramework;
        int iHashCode22 = (iHashCode21 ^ (bool3 == null ? 0 : bool3.hashCode())) * 1000003;
        Integer num = this.linearAdSlotWidth;
        int iHashCode23 = (iHashCode22 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        Integer num2 = this.linearAdSlotHeight;
        int iHashCode24 = (iHashCode23 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str13 = this.liveStreamEventId;
        int iHashCode25 = (iHashCode24 ^ (str13 == null ? 0 : str13.hashCode())) * 1000003;
        Float f2 = this.liveStreamPrefetchSeconds;
        int iHashCode26 = (iHashCode25 ^ (f2 == null ? 0 : f2.hashCode())) * 1000003;
        com.google.ads.interactivemedia.v3.impl.zzs zzsVar = this.marketAppInfo;
        int iHashCode27 = (iHashCode26 ^ (zzsVar == null ? 0 : zzsVar.hashCode())) * 1000003;
        String str14 = this.msParameter;
        int iHashCode28 = (iHashCode27 ^ (str14 == null ? 0 : str14.hashCode())) * 1000003;
        String str15 = this.network;
        int iHashCode29 = (iHashCode28 ^ (str15 == null ? 0 : str15.hashCode())) * 1000003;
        zzcy zzcyVar = this.videoEnvironment;
        int iHashCode30 = (iHashCode29 ^ (zzcyVar == null ? 0 : zzcyVar.hashCode())) * 1000003;
        String str16 = this.networkCode;
        int iHashCode31 = (iHashCode30 ^ (str16 == null ? 0 : str16.hashCode())) * 1000003;
        String str17 = this.oAuthToken;
        int iHashCode32 = (iHashCode31 ^ (str17 == null ? 0 : str17.hashCode())) * 1000003;
        Boolean bool4 = this.omidAdSessionsOnStartedOnly;
        int iHashCode33 = (iHashCode32 ^ (bool4 == null ? 0 : bool4.hashCode())) * 1000003;
        zzqi<String, String> zzqiVar4 = this.platformSignals;
        int iHashCode34 = (iHashCode33 ^ (zzqiVar4 == null ? 0 : zzqiVar4.hashCode())) * 1000003;
        String str18 = this.projectNumber;
        int iHashCode35 = (iHashCode34 ^ (str18 == null ? 0 : str18.hashCode())) * 1000003;
        String str19 = this.region;
        int iHashCode36 = (iHashCode35 ^ (str19 == null ? 0 : str19.hashCode())) * 1000003;
        ImaSdkSettings imaSdkSettings = this.settings;
        int iHashCode37 = (iHashCode36 ^ (imaSdkSettings == null ? 0 : imaSdkSettings.hashCode())) * 1000003;
        Boolean bool5 = this.supportsExternalNavigation;
        int iHashCode38 = (iHashCode37 ^ (bool5 == null ? 0 : bool5.hashCode())) * 1000003;
        Boolean bool6 = this.supportsIconClickFallback;
        int iHashCode39 = (iHashCode38 ^ (bool6 == null ? 0 : bool6.hashCode())) * 1000003;
        Boolean bool7 = this.supportsNativeNetworking;
        int iHashCode40 = (iHashCode39 ^ (bool7 == null ? 0 : bool7.hashCode())) * 1000003;
        String str20 = this.streamActivityMonitorId;
        int iHashCode41 = (iHashCode40 ^ (str20 == null ? 0 : str20.hashCode())) * 1000003;
        Boolean bool8 = this.supportsResizing;
        int iHashCode42 = (iHashCode41 ^ (bool8 == null ? 0 : bool8.hashCode())) * 1000003;
        Boolean bool9 = this.useQAStreamBaseUrl;
        int iHashCode43 = (iHashCode42 ^ (bool9 == null ? 0 : bool9.hashCode())) * 1000003;
        Boolean bool10 = this.usesCustomVideoPlayback;
        int iHashCode44 = (iHashCode43 ^ (bool10 == null ? 0 : bool10.hashCode())) * 1000003;
        Float f3 = this.vastLoadTimeout;
        int iHashCode45 = (iHashCode44 ^ (f3 == null ? 0 : f3.hashCode())) * 1000003;
        String str21 = this.videoId;
        int iHashCode46 = (iHashCode45 ^ (str21 == null ? 0 : str21.hashCode())) * 1000003;
        AdsRequestImpl.AutoPlayState autoPlayState = this.videoPlayActivation;
        int iHashCode47 = (iHashCode46 ^ (autoPlayState == null ? 0 : autoPlayState.hashCode())) * 1000003;
        AdsRequestImpl.ContinuousPlayState continuousPlayState = this.videoContinuousPlay;
        int iHashCode48 = (iHashCode47 ^ (continuousPlayState == null ? 0 : continuousPlayState.hashCode())) * 1000003;
        AdsRequestImpl.MutePlayState mutePlayState = this.videoPlayMuted;
        int iHashCode49 = (iHashCode48 ^ (mutePlayState == null ? 0 : mutePlayState.hashCode())) * 1000003;
        String str22 = this.vodConfigId;
        return iHashCode49 ^ (str22 != null ? str22.hashCode() : 0);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public zzbv identifierInfo() {
        return this.identifierInfo;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Boolean isAndroidTvAdsFramework() {
        return this.isAndroidTvAdsFramework;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Boolean isTv() {
        return this.isTv;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Integer linearAdSlotHeight() {
        return this.linearAdSlotHeight;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Integer linearAdSlotWidth() {
        return this.linearAdSlotWidth;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String liveStreamEventId() {
        return this.liveStreamEventId;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Float liveStreamPrefetchSeconds() {
        return this.liveStreamPrefetchSeconds;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public com.google.ads.interactivemedia.v3.impl.zzs marketAppInfo() {
        return this.marketAppInfo;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String msParameter() {
        return this.msParameter;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String network() {
        return this.network;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String networkCode() {
        return this.networkCode;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String oAuthToken() {
        return this.oAuthToken;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Boolean omidAdSessionsOnStartedOnly() {
        return this.omidAdSessionsOnStartedOnly;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public zzqi<String, String> platformSignals() {
        return this.platformSignals;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String projectNumber() {
        return this.projectNumber;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String region() {
        return this.region;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public zzqf<zzcq> secureSignals() {
        return this.secureSignals;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public ImaSdkSettings settings() {
        return this.settings;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String streamActivityMonitorId() {
        return this.streamActivityMonitorId;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Boolean supportsExternalNavigation() {
        return this.supportsExternalNavigation;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Boolean supportsIconClickFallback() {
        return this.supportsIconClickFallback;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Boolean supportsNativeNetworking() {
        return this.supportsNativeNetworking;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Boolean supportsResizing() {
        return this.supportsResizing;
    }

    public String toString() {
        AdsRequestImpl.MutePlayState mutePlayState = this.videoPlayMuted;
        AdsRequestImpl.ContinuousPlayState continuousPlayState = this.videoContinuousPlay;
        AdsRequestImpl.AutoPlayState autoPlayState = this.videoPlayActivation;
        ImaSdkSettings imaSdkSettings = this.settings;
        zzqi<String, String> zzqiVar = this.platformSignals;
        zzcy zzcyVar = this.videoEnvironment;
        com.google.ads.interactivemedia.v3.impl.zzs zzsVar = this.marketAppInfo;
        zzbv zzbvVar = this.identifierInfo;
        zzqf<zzcq> zzqfVar = this.secureSignals;
        zzqi<String, String> zzqiVar2 = this.consentSettings;
        zzqf<String> zzqfVar2 = this.contentKeywords;
        zzqi<String, String> zzqiVar3 = this.companionSlots;
        String strValueOf = String.valueOf(this.adTagParameters);
        String strValueOf2 = String.valueOf(zzqiVar3);
        String strValueOf3 = String.valueOf(zzqfVar2);
        String strValueOf4 = String.valueOf(zzqiVar2);
        String strValueOf5 = String.valueOf(zzqfVar);
        String strValueOf6 = String.valueOf(zzbvVar);
        String strValueOf7 = String.valueOf(zzsVar);
        String strValueOf8 = String.valueOf(zzcyVar);
        String strValueOf9 = String.valueOf(zzqiVar);
        String strValueOf10 = String.valueOf(imaSdkSettings);
        String strValueOf11 = String.valueOf(autoPlayState);
        String strValueOf12 = String.valueOf(continuousPlayState);
        String strValueOf13 = String.valueOf(mutePlayState);
        StringBuilder sbS = t00.s("GsonAdsRequest{adTagParameters=", strValueOf, ", adTagUrl=");
        sbS.append(this.adTagUrl);
        sbS.append(", adsResponse=");
        sbS.append(this.adsResponse);
        sbS.append(", apiKey=");
        sbS.append(this.apiKey);
        sbS.append(", assetKey=");
        sbS.append(this.assetKey);
        sbS.append(", authToken=");
        sc0.u(sbS, this.authToken, ", companionSlots=", strValueOf2, ", contentDuration=");
        sbS.append(this.contentDuration);
        sbS.append(", contentKeywords=");
        sbS.append(strValueOf3);
        sbS.append(", contentSourceUrl=");
        sbS.append(this.contentSourceUrl);
        sbS.append(", contentTitle=");
        sbS.append(this.contentTitle);
        sbS.append(", contentUrl=");
        sbS.append(this.contentUrl);
        String str = this.videoId;
        Float f = this.vastLoadTimeout;
        Boolean bool = this.usesCustomVideoPlayback;
        Boolean bool2 = this.useQAStreamBaseUrl;
        Boolean bool3 = this.supportsResizing;
        String str2 = this.streamActivityMonitorId;
        Boolean bool4 = this.supportsNativeNetworking;
        Boolean bool5 = this.supportsIconClickFallback;
        Boolean bool6 = this.supportsExternalNavigation;
        String str3 = this.region;
        String str4 = this.projectNumber;
        Boolean bool7 = this.omidAdSessionsOnStartedOnly;
        String str5 = this.oAuthToken;
        String str6 = this.networkCode;
        String str7 = this.network;
        String str8 = this.msParameter;
        Float f2 = this.liveStreamPrefetchSeconds;
        String str9 = this.liveStreamEventId;
        Integer num = this.linearAdSlotHeight;
        Integer num2 = this.linearAdSlotWidth;
        Boolean bool8 = this.isAndroidTvAdsFramework;
        Boolean bool9 = this.isTv;
        String str10 = this.format;
        String str11 = this.env;
        Boolean bool10 = this.enableNonce;
        String str12 = this.customAssetKey;
        sc0.u(sbS, ", contentSourceId=", this.contentSourceId, ", consentSettings=", strValueOf4);
        sbS.append(", customAssetKey=");
        sbS.append(str12);
        sbS.append(", enableNonce=");
        sbS.append(bool10);
        sc0.u(sbS, ", env=", str11, ", secureSignals=", strValueOf5);
        sc0.u(sbS, ", format=", str10, ", identifierInfo=", strValueOf6);
        sbS.append(", isTv=");
        sbS.append(bool9);
        sbS.append(", isAndroidTvAdsFramework=");
        sbS.append(bool8);
        sbS.append(", linearAdSlotWidth=");
        sbS.append(num2);
        sbS.append(", linearAdSlotHeight=");
        sbS.append(num);
        sbS.append(", liveStreamEventId=");
        sbS.append(str9);
        sbS.append(", liveStreamPrefetchSeconds=");
        sbS.append(f2);
        sc0.u(sbS, ", marketAppInfo=", strValueOf7, ", msParameter=", str8);
        sc0.u(sbS, ", network=", str7, ", videoEnvironment=", strValueOf8);
        sc0.u(sbS, ", networkCode=", str6, ", oAuthToken=", str5);
        sbS.append(", omidAdSessionsOnStartedOnly=");
        sbS.append(bool7);
        sbS.append(", platformSignals=");
        sbS.append(strValueOf9);
        sc0.u(sbS, ", projectNumber=", str4, ", region=", str3);
        sbS.append(", settings=");
        sbS.append(strValueOf10);
        sbS.append(", supportsExternalNavigation=");
        sbS.append(bool6);
        sbS.append(", supportsIconClickFallback=");
        sbS.append(bool5);
        sbS.append(", supportsNativeNetworking=");
        sbS.append(bool4);
        sbS.append(", streamActivityMonitorId=");
        sbS.append(str2);
        sbS.append(", supportsResizing=");
        sbS.append(bool3);
        sbS.append(", useQAStreamBaseUrl=");
        sbS.append(bool2);
        sbS.append(", usesCustomVideoPlayback=");
        sbS.append(bool);
        sbS.append(", vastLoadTimeout=");
        sbS.append(f);
        sbS.append(", videoId=");
        sbS.append(str);
        String str13 = this.vodConfigId;
        sc0.u(sbS, ", videoPlayActivation=", strValueOf11, ", videoContinuousPlay=", strValueOf12);
        sc0.u(sbS, ", videoPlayMuted=", strValueOf13, ", vodConfigId=", str13);
        sbS.append("}");
        return sbS.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Boolean useQAStreamBaseUrl() {
        return this.useQAStreamBaseUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Boolean usesCustomVideoPlayback() {
        return this.usesCustomVideoPlayback;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public Float vastLoadTimeout() {
        return this.vastLoadTimeout;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public AdsRequestImpl.ContinuousPlayState videoContinuousPlay() {
        return this.videoContinuousPlay;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public zzcy videoEnvironment() {
        return this.videoEnvironment;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String videoId() {
        return this.videoId;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public AdsRequestImpl.AutoPlayState videoPlayActivation() {
        return this.videoPlayActivation;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public AdsRequestImpl.MutePlayState videoPlayMuted() {
        return this.videoPlayMuted;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbr
    public String vodConfigId() {
        return this.vodConfigId;
    }
}

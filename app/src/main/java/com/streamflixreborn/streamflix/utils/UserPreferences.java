package com.streamflixreborn.streamflix.utils;

import com.streamflixreborn.streamflix.providers.Provider;
import defpackage.xv1;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class UserPreferences {
    public static final String DOH_DISABLED_VALUE = "disabled";
    public static final String PROVIDER_AUTOUPDATE = "AUTOUPDATE_URL";
    public static final String PROVIDER_LOGO = "LOGO";
    public static final String PROVIDER_PORTAL_URL = "PORTAL_URL";
    public static final String PROVIDER_PREFERRED_SERVER = "PREFERRED_SERVER";
    public static final String PROVIDER_URL = "URL";
    private static Provider currentProvider;
    private static String providerLanguage;
    private static boolean serverAutoSubtitlesDisabled;
    public static final UserPreferences INSTANCE = new UserPreferences();
    private static String streamingcommunityDomain = "streamingunity.cc";
    private static String cuevanaDomain = "cuevana.gs";
    private static String poseidonDomain = "www.poseidonhd2.co";
    private static String serienstreamDomain = "serienstream.to";
    private static String moflixDomain = "moflix-stream.xyz";
    private static boolean enableTmdb = true;
    private static String tmdbApiKey = "";
    private static final ConcurrentHashMap<String, Map<String, String>> providerCache = new ConcurrentHashMap<>();

    private UserPreferences() {
    }

    public final void clearProviderCache(String str) {
        xv1.f(str, "providerName");
        providerCache.remove(str);
    }

    public final String getCuevanaDomain() {
        return cuevanaDomain;
    }

    public final Provider getCurrentProvider() {
        return currentProvider;
    }

    public final String getDohProviderUrl() {
        return DOH_DISABLED_VALUE;
    }

    public final boolean getEnableTmdb() {
        return enableTmdb;
    }

    public final String getMoflixDomain() {
        return moflixDomain;
    }

    public final String getPoseidonDomain() {
        return poseidonDomain;
    }

    public final String getProviderCache(Provider provider, String str) {
        xv1.f(provider, "provider");
        xv1.f(str, "key");
        Map<String, String> map = providerCache.get(provider.getName());
        String str2 = map != null ? map.get(str) : null;
        return str2 == null ? "" : str2;
    }

    public final String getProviderLanguage() {
        return providerLanguage;
    }

    public final String getSerienstreamDomain() {
        return serienstreamDomain;
    }

    public final boolean getServerAutoSubtitlesDisabled() {
        return serverAutoSubtitlesDisabled;
    }

    public final String getStreamingcommunityDomain() {
        return streamingcommunityDomain;
    }

    public final String getTmdbApiKey() {
        return tmdbApiKey;
    }

    public final void setCuevanaDomain(String str) {
        xv1.f(str, "<set-?>");
        cuevanaDomain = str;
    }

    public final void setCurrentProvider(Provider provider) {
        currentProvider = provider;
    }

    public final void setEnableTmdb(boolean z) {
        enableTmdb = z;
    }

    public final void setMoflixDomain(String str) {
        xv1.f(str, "<set-?>");
        moflixDomain = str;
    }

    public final void setPoseidonDomain(String str) {
        xv1.f(str, "<set-?>");
        poseidonDomain = str;
    }

    public final void setProviderCache(Provider provider, String str, String str2) {
        String name;
        Map<String, String> mapPutIfAbsent;
        xv1.f(str, "key");
        xv1.f(str2, "value");
        if (provider == null || (name = provider.getName()) == null) {
            Provider provider2 = currentProvider;
            if (provider2 == null) {
                return;
            } else {
                name = provider2.getName();
            }
        }
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = providerCache;
        Map<String, String> concurrentHashMap2 = concurrentHashMap.get(name);
        if (concurrentHashMap2 == null && (mapPutIfAbsent = concurrentHashMap.putIfAbsent(name, (concurrentHashMap2 = new ConcurrentHashMap<>()))) != null) {
            concurrentHashMap2 = mapPutIfAbsent;
        }
        concurrentHashMap2.put(str, str2);
    }

    public final void setProviderLanguage(String str) {
        providerLanguage = str;
    }

    public final void setSerienstreamDomain(String str) {
        xv1.f(str, "<set-?>");
        serienstreamDomain = str;
    }

    public final void setServerAutoSubtitlesDisabled(boolean z) {
        serverAutoSubtitlesDisabled = z;
    }

    public final void setStreamingcommunityDomain(String str) {
        xv1.f(str, "<set-?>");
        streamingcommunityDomain = str;
    }

    public final void setTmdbApiKey(String str) {
        xv1.f(str, "<set-?>");
        tmdbApiKey = str;
    }
}

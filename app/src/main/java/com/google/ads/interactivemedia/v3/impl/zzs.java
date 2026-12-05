package com.google.ads.interactivemedia.v3.impl;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzs {
    public static zzs create(int i, String str) {
        return new AutoValue_AdsLoaderImpl_MarketAppInfo(i, str);
    }

    public abstract int appVersion();

    public abstract String packageName();
}

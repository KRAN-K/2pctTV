package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.zzoo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@zzoo(zza = zzal.class)
public abstract class zzcj {
    public static zzcj create(zzci zzciVar, String str, String str2, String str3, String str4, int i, int i2) {
        return new zzal(zzciVar, str, str2, str4, str3, i, i2);
    }

    public abstract int connectionTimeoutMs();

    public abstract String content();

    public abstract String id();

    public abstract int readTimeoutMs();

    public abstract zzci requestType();

    public abstract String url();

    public abstract String userAgent();
}

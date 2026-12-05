package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.zzoo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@zzoo(zza = zzk.class)
public abstract class zzb {
    public static zza builder() {
        return new zzi();
    }

    public abstract String appState();

    public abstract String eventId();

    public abstract long nativeTime();

    public abstract zzbh nativeViewBounds();

    public abstract boolean nativeViewHidden();

    public abstract zzbh nativeViewVisibleBounds();

    public abstract double nativeVolume();

    public abstract String queryId();
}

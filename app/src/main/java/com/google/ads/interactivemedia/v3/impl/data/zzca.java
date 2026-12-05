package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.internal.zzoo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@zzoo(zza = zzag.class)
public abstract class zzca {
    public static zzca create(long j, AdErrorEvent adErrorEvent) {
        return create(j, (zzbx) null, (zzbz) null, adErrorEvent, (zzch) null);
    }

    public abstract AdErrorEvent adErrorEvent();

    public abstract zzbx component();

    public abstract zzcc eventTimestampInfo();

    public abstract Long latency();

    public abstract zzch loggableException();

    public abstract zzbz method();

    public abstract long timestamp();

    public static zzca create(long j, zzbx zzbxVar, zzbz zzbzVar) {
        return create(j, zzbxVar, zzbzVar, (AdErrorEvent) null, (zzch) null);
    }

    private static zzca create(long j, zzbx zzbxVar, zzbz zzbzVar, AdErrorEvent adErrorEvent, zzch zzchVar) {
        return new zzag(j, zzbxVar, zzbzVar, adErrorEvent, zzchVar, null, null);
    }

    public static zzca create(long j, zzbx zzbxVar, zzbz zzbzVar, zzcc zzccVar) {
        return new zzag(j, zzbxVar, zzbzVar, null, null, null, zzccVar);
    }

    public static zzca create(long j, zzbx zzbxVar, zzbz zzbzVar, long j2) {
        return new zzag(j, zzbxVar, zzbzVar, null, null, Long.valueOf(j2), null);
    }

    public static zzca create(long j, zzbx zzbxVar, zzbz zzbzVar, Throwable th) {
        return create(j, zzbxVar, zzbzVar, (AdErrorEvent) null, zzch.create(th));
    }

    public static zzca create(long j, zzbx zzbxVar, zzbz zzbzVar, long j2, zzcc zzccVar) {
        return new zzag(j, zzbxVar, zzbzVar, null, null, Long.valueOf(j2), zzccVar);
    }
}

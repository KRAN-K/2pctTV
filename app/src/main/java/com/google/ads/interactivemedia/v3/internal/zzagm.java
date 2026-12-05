package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzagm {
    private final Object zza;
    private final int zzb;

    public zzagm(Object obj) {
        this.zzb = System.identityHashCode(obj);
        this.zza = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzagm)) {
            return false;
        }
        zzagm zzagmVar = (zzagm) obj;
        return this.zzb == zzagmVar.zzb && this.zza == zzagmVar.zza;
    }

    public final int hashCode() {
        return this.zzb;
    }
}

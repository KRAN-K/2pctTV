package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzoa {
    private Long zza;
    private zzop zzb;
    private Boolean zzc;

    public final zzoa zza(Long l) {
        this.zza = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzoa zzb(zzop zzopVar) {
        this.zzb = zzopVar;
        return this;
    }

    public final zzoa zzc(Boolean bool) {
        this.zzc = bool;
        return this;
    }

    public final zzoc zzd() {
        return new zzoc(this, null);
    }
}

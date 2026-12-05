package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzou {
    private zzpg zza;
    private Long zzb;
    private zzop zzc;
    private zzov zzd;
    private Long zze;

    public final zzou zzb(Long l) {
        this.zze = l;
        return this;
    }

    public final zzou zzc(zzov zzovVar) {
        this.zzd = zzovVar;
        return this;
    }

    public final zzou zzd(zzop zzopVar) {
        this.zzc = zzopVar;
        return this;
    }

    public final zzou zze(zzpg zzpgVar) {
        this.zza = zzpgVar;
        return this;
    }

    public final zzou zzf(Long l) {
        this.zzb = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzox zzh() {
        return new zzox(this, null);
    }
}

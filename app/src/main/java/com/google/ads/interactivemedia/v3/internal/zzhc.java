package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzhc implements zznh {
    final /* synthetic */ zzhd zza;

    public zzhc(zzhd zzhdVar) {
        this.zza = zzhdVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zznh
    public final void zza(int i, long j) {
        this.zza.zzd.zzd(i, System.currentTimeMillis() - j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zznh
    public final void zzb(int i, long j, String str) {
        this.zza.zzd.zze(i, System.currentTimeMillis() - j, str);
    }
}

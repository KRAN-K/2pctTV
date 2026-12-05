package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzpq extends zzpk {
    final zzpy zza;
    final Object zzb;
    int zzc;

    public zzpq(zzpy zzpyVar, int i) {
        this.zza = zzpyVar;
        this.zzb = zzpyVar.zzb[i];
        this.zzc = i;
    }

    private final void zza() {
        int i = this.zzc;
        if (i != -1) {
            zzpy zzpyVar = this.zza;
            if (i <= zzpyVar.zzc && zzox.zza(this.zzb, zzpyVar.zzb[i])) {
                return;
            }
        }
        zzpy zzpyVar2 = this.zza;
        Object obj = this.zzb;
        this.zzc = zzpyVar2.zzd(obj, zzpz.zzc(obj));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpk, java.util.Map.Entry
    public final Object getKey() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpk, java.util.Map.Entry
    public final Object getValue() {
        zza();
        int i = this.zzc;
        if (i == -1) {
            return null;
        }
        return this.zza.zza[i];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpk, java.util.Map.Entry
    public final Object setValue(Object obj) {
        zza();
        int i = this.zzc;
        if (i == -1) {
            this.zza.zzh(this.zzb, obj, false);
            return null;
        }
        Object obj2 = this.zza.zza[i];
        if (zzox.zza(obj2, obj)) {
            return obj;
        }
        this.zza.zzv(this.zzc, obj, false);
        return obj2;
    }
}

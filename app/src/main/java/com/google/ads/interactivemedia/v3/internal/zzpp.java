package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzpp extends zzpk {
    final Object zza;
    int zzb;
    final /* synthetic */ zzpy zzc;

    public zzpp(zzpy zzpyVar, int i) {
        this.zzc = zzpyVar;
        this.zza = zzpyVar.zza[i];
        this.zzb = i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpk, java.util.Map.Entry
    public final Object getKey() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpk, java.util.Map.Entry
    public final Object getValue() {
        zza();
        int i = this.zzb;
        if (i == -1) {
            return null;
        }
        return this.zzc.zzb[i];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpk, java.util.Map.Entry
    public final Object setValue(Object obj) {
        zza();
        int i = this.zzb;
        if (i == -1) {
            this.zzc.zzg(this.zza, obj, false);
            return null;
        }
        Object obj2 = this.zzc.zzb[i];
        if (zzox.zza(obj2, obj)) {
            return obj;
        }
        this.zzc.zzw(this.zzb, obj, false);
        return obj2;
    }

    public final void zza() {
        int i = this.zzb;
        if (i != -1) {
            zzpy zzpyVar = this.zzc;
            if (i <= zzpyVar.zzc && zzox.zza(zzpyVar.zza[i], this.zza)) {
                return;
            }
        }
        zzpy zzpyVar2 = this.zzc;
        Object obj = this.zza;
        this.zzb = zzpyVar2.zzc(obj, zzpz.zzc(obj));
    }
}

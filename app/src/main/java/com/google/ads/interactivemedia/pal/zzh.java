package com.google.ads.interactivemedia.pal;

import defpackage.od5;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzh extends zzv {
    private od5 zza;
    private od5 zzb;
    private od5 zzc;
    private od5 zzd;
    private od5 zze;
    private int zzf;
    private byte zzg;

    @Override // com.google.ads.interactivemedia.pal.zzv
    public final zzv zza(int i) {
        this.zzf = i;
        this.zzg = (byte) 1;
        return this;
    }

    @Override // com.google.ads.interactivemedia.pal.zzv
    public final zzv zzb(od5 od5Var) {
        this.zzc = od5Var;
        return this;
    }

    @Override // com.google.ads.interactivemedia.pal.zzv
    public final zzv zzc(od5 od5Var) {
        this.zza = od5Var;
        return this;
    }

    @Override // com.google.ads.interactivemedia.pal.zzv
    public final zzv zzd(od5 od5Var) {
        this.zzb = od5Var;
        return this;
    }

    @Override // com.google.ads.interactivemedia.pal.zzv
    public final zzv zze(od5 od5Var) {
        this.zze = od5Var;
        return this;
    }

    @Override // com.google.ads.interactivemedia.pal.zzv
    public final zzv zzf(od5 od5Var) {
        this.zzd = od5Var;
        return this;
    }

    @Override // com.google.ads.interactivemedia.pal.zzv
    public final zzw zzg() {
        od5 od5Var;
        od5 od5Var2;
        od5 od5Var3;
        od5 od5Var4;
        od5 od5Var5;
        if (this.zzg == 1 && (od5Var = this.zza) != null && (od5Var2 = this.zzb) != null && (od5Var3 = this.zzc) != null && (od5Var4 = this.zzd) != null && (od5Var5 = this.zze) != null) {
            return new zzj(od5Var, od5Var2, od5Var3, od5Var4, od5Var5, this.zzf, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" nonceLoaderInitTime");
        }
        if (this.zzb == null) {
            sb.append(" nonceRequestTime");
        }
        if (this.zzc == null) {
            sb.append(" nonceLoadedTime");
        }
        if (this.zzd == null) {
            sb.append(" resourceFetchStartTime");
        }
        if (this.zze == null) {
            sb.append(" resourceFetchEndTime");
        }
        if (this.zzg == 0) {
            sb.append(" nonceLength");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}

package com.google.ads.interactivemedia.pal;

import defpackage.od5;
import defpackage.sc0;
import defpackage.t00;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzj extends zzw {
    private final od5 zza;
    private final od5 zzb;
    private final od5 zzc;
    private final od5 zzd;
    private final od5 zze;
    private final int zzf;

    public /* synthetic */ zzj(od5 od5Var, od5 od5Var2, od5 od5Var3, od5 od5Var4, od5 od5Var5, int i, zzi zziVar) {
        this.zza = od5Var;
        this.zzb = od5Var2;
        this.zzc = od5Var3;
        this.zzd = od5Var4;
        this.zze = od5Var5;
        this.zzf = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzw) {
            zzw zzwVar = (zzw) obj;
            if (this.zza.equals(zzwVar.zzc()) && this.zzb.equals(zzwVar.zzd()) && this.zzc.equals(zzwVar.zzb()) && this.zzd.equals(zzwVar.zzf()) && this.zze.equals(zzwVar.zze()) && this.zzf == zzwVar.zza()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode()) * 1000003) ^ this.zze.hashCode()) * 1000003) ^ this.zzf;
    }

    public final String toString() {
        String string = this.zza.toString();
        String string2 = this.zzb.toString();
        String string3 = this.zzc.toString();
        String string4 = this.zzd.toString();
        String string5 = this.zze.toString();
        int i = this.zzf;
        StringBuilder sbT = t00.t("NonceTimingData{nonceLoaderInitTime=", string, ", nonceRequestTime=", string2, ", nonceLoadedTime=");
        sc0.u(sbT, string3, ", resourceFetchStartTime=", string4, ", resourceFetchEndTime=");
        sbT.append(string5);
        sbT.append(", nonceLength=");
        sbT.append(i);
        sbT.append("}");
        return sbT.toString();
    }

    @Override // com.google.ads.interactivemedia.pal.zzw
    public final int zza() {
        return this.zzf;
    }

    @Override // com.google.ads.interactivemedia.pal.zzw
    public final od5 zzb() {
        return this.zzc;
    }

    @Override // com.google.ads.interactivemedia.pal.zzw
    public final od5 zzc() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.pal.zzw
    public final od5 zzd() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.pal.zzw
    public final od5 zze() {
        return this.zze;
    }

    @Override // com.google.ads.interactivemedia.pal.zzw
    public final od5 zzf() {
        return this.zzd;
    }
}

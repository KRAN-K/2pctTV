package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzli {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    public zzli(String str, Object obj, int i) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i;
    }

    public static zzli zza(String str, boolean z) {
        return new zzli(str, Boolean.valueOf(z), 1);
    }

    public final Object zzb() {
        zzlm zzlmVarZza = zzlo.zza();
        if (zzlmVarZza != null) {
            return this.zzc + (-1) != 0 ? zzlmVarZza.zzb(this.zza, ((Long) this.zzb).longValue()) : zzlmVarZza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
        }
        if (zzlo.zzb() != null) {
            zzlo.zzb().zza();
        }
        return this.zzb;
    }
}

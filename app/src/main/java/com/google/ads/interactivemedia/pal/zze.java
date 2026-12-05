package com.google.ads.interactivemedia.pal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zze extends zzp {
    private String zza;
    private String zzb;
    private String zzc;

    @Override // com.google.ads.interactivemedia.pal.zzp
    public final zzp zza(String str) {
        if (str == null) {
            throw new NullPointerException("Null correlator");
        }
        this.zzc = str;
        return this;
    }

    @Override // com.google.ads.interactivemedia.pal.zzp
    public final zzp zzb(String str) {
        if (str == null) {
            throw new NullPointerException("Null palVersion");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.ads.interactivemedia.pal.zzp
    public final zzp zzc(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.ads.interactivemedia.pal.zzp
    public final zzq zzd() {
        String str;
        String str2;
        String str3 = this.zza;
        if (str3 != null && (str = this.zzb) != null && (str2 = this.zzc) != null) {
            return new zzg(str3, str, str2, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" palVersion");
        }
        if (this.zzb == null) {
            sb.append(" sdkVersion");
        }
        if (this.zzc == null) {
            sb.append(" correlator");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}

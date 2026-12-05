package com.google.ads.interactivemedia.omid.library.adsession;

import com.google.ads.interactivemedia.v3.internal.zzcy;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzj {
    private final String zza = "Google1";
    private final String zzb = "3.33.0";

    private zzj(String str, String str2) {
    }

    public static zzj zza(String str, String str2) {
        zzcy.zza("Google1", "Name is null or empty");
        zzcy.zza("3.33.0", "Version is null or empty");
        return new zzj("Google1", "3.33.0");
    }

    public final String zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzb;
    }
}

package com.google.ads.interactivemedia.v3.internal;

import java.sql.Date;
import java.sql.Timestamp;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzaan {
    public static final boolean zza;
    public static final zzxd zzb;
    public static final zzxd zzc;
    public static final zzuv zzd;
    public static final zzuv zze;
    public static final zzuv zzf;

    static {
        boolean z;
        zzuv zzuvVar;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        zza = z;
        if (z) {
            zzb = new zzaal(Date.class);
            zzc = new zzaam(Timestamp.class);
            zzd = zzaae.zza;
            zze = zzaah.zza;
            zzuvVar = zzaak.zza;
        } else {
            zzuvVar = null;
            zzb = null;
            zzc = null;
            zzd = null;
            zze = null;
        }
        zzf = zzuvVar;
    }
}

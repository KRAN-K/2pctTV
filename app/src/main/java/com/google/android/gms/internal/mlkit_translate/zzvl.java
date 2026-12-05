package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzvl {
    private static zzvk zza;

    public static synchronized zzuy zza(zzus zzusVar) {
        try {
            if (zza == null) {
                zza = new zzvk(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (zzuy) zza.get(zzusVar);
    }

    public static synchronized zzuy zzb(String str) {
        return zza(zzus.zzd("translate").zzd());
    }
}

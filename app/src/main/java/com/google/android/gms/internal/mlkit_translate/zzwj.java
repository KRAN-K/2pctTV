package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzwj {
    private static zzwj zza;

    private zzwj() {
    }

    public static synchronized zzwj zza() {
        try {
            if (zza == null) {
                zza = new zzwj();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    public static final boolean zzb() {
        zza();
        return Boolean.parseBoolean("");
    }
}

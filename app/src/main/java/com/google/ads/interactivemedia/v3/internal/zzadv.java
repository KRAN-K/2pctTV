package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzadv {
    private static final zzadu zza;
    private static final zzadu zzb;

    static {
        zzadu zzaduVar = null;
        try {
            zzaduVar = (zzadu) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        zza = zzaduVar;
        zzb = new zzadu();
    }

    public static zzadu zza() {
        return zza;
    }

    public static zzadu zzb() {
        return zzb;
    }
}

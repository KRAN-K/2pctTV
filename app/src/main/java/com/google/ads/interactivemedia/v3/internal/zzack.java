package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzack implements zzadx {
    private static final zzack zza = new zzack();

    private zzack() {
    }

    public static zzack zza() {
        return zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadx
    public final zzadw zzb(Class cls) {
        if (!zzacq.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (zzadw) zzacq.zzaz(cls.asSubclass(zzacq.class)).zzj(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadx
    public final boolean zzc(Class cls) {
        return zzacq.class.isAssignableFrom(cls);
    }
}

package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzadq implements zzadx {
    private final zzadx[] zza;

    public zzadq(zzadx... zzadxVarArr) {
        this.zza = zzadxVarArr;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadx
    public final zzadw zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzadx zzadxVar = this.zza[i];
            if (zzadxVar.zzc(cls)) {
                return zzadxVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadx
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.zza[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

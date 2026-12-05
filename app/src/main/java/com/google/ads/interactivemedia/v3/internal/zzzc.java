package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzzc implements zzuv {
    @Override // com.google.ads.interactivemedia.v3.internal.zzuv
    public final zzuu zza(zztx zztxVar, zzaao zzaaoVar) {
        Class clsZzc = zzaaoVar.zzc();
        if (!Enum.class.isAssignableFrom(clsZzc) || clsZzc == Enum.class) {
            return null;
        }
        if (!clsZzc.isEnum()) {
            clsZzc = clsZzc.getSuperclass();
        }
        return new zzzs(clsZzc);
    }
}

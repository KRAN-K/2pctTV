package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzoq implements zzuv {
    @Override // com.google.ads.interactivemedia.v3.internal.zzuv
    public final zzuu zza(zztx zztxVar, zzaao zzaaoVar) {
        Class clsZzc = zzaaoVar.zzc();
        zzoo zzooVar = (zzoo) clsZzc.getAnnotation(zzoo.class);
        if (zzooVar == null || clsZzc == zzooVar.zza()) {
            return null;
        }
        return zztxVar.zza(zzaao.zza(zzooVar.zza()));
    }
}

package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzxa implements zzuv {
    private final zzvw zza;

    public zzxa(zzvw zzvwVar) {
        this.zza = zzvwVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuv
    public final zzuu zza(zztx zztxVar, zzaao zzaaoVar) {
        Type typeZzd = zzaaoVar.zzd();
        Class clsZzc = zzaaoVar.zzc();
        if (!Collection.class.isAssignableFrom(clsZzc)) {
            return null;
        }
        Type typeZzd2 = zzvc.zzd(typeZzd, clsZzc);
        return new zzwz(zztxVar, typeZzd2, zztxVar.zza(zzaao.zzb(typeZzd2)), this.zza.zza(zzaaoVar));
    }
}

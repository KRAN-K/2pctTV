package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzwx implements zzuv {
    @Override // com.google.ads.interactivemedia.v3.internal.zzuv
    public final zzuu zza(zztx zztxVar, zzaao zzaaoVar) {
        Type genericComponentType;
        Type typeZzd = zzaaoVar.zzd();
        if (typeZzd instanceof GenericArrayType) {
            genericComponentType = ((GenericArrayType) typeZzd).getGenericComponentType();
        } else {
            if (!(typeZzd instanceof Class)) {
                return null;
            }
            Class cls = (Class) typeZzd;
            if (!cls.isArray()) {
                return null;
            }
            genericComponentType = cls.getComponentType();
        }
        return new zzwy(zztxVar, zztxVar.zza(zzaao.zzb(genericComponentType)), zzvc.zza(genericComponentType));
    }
}

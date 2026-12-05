package com.google.ads.interactivemedia.v3.internal;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzxb implements zzuv {
    public final String toString() {
        return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuv
    public final zzuu zza(zztx zztxVar, zzaao zzaaoVar) {
        if (zzaaoVar.zzc() == Date.class) {
            return new zzxf(zzxd.zza, 2, 2, null);
        }
        return null;
    }
}

package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzxy extends zzxw {
    private final zzwl zza;

    public zzxy(zzwl zzwlVar, zzxz zzxzVar) {
        super(zzxzVar);
        this.zza = zzwlVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzxw
    public final Object zza() {
        return this.zza.zza();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzxw
    public final void zzc(Object obj, zzaaq zzaaqVar, zzxx zzxxVar) throws IllegalAccessException, IOException {
        zzxxVar.zzb(zzaaqVar, obj);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzxw
    public final Object zzb(Object obj) {
        return obj;
    }
}

package com.google.ads.interactivemedia.v3.internal;

import defpackage.cd2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzzj implements zzuv {
    final /* synthetic */ Class zza;
    final /* synthetic */ zzuu zzb;

    public zzzj(Class cls, zzuu zzuuVar) {
        this.zza = cls;
        this.zzb = zzuuVar;
    }

    public final String toString() {
        return cd2.B("Factory[typeHierarchy=", this.zza.getName(), ",adapter=", this.zzb.toString(), "]");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuv
    public final zzuu zza(zztx zztxVar, zzaao zzaaoVar) {
        Class cls = this.zza;
        Class<?> clsZzc = zzaaoVar.zzc();
        if (cls.isAssignableFrom(clsZzc)) {
            return new zzzi(this, clsZzc);
        }
        return null;
    }
}

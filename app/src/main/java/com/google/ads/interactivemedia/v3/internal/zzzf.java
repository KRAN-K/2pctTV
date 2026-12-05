package com.google.ads.interactivemedia.v3.internal;

import defpackage.cd2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzzf implements zzuv {
    final /* synthetic */ Class zza;
    final /* synthetic */ zzuu zzb;

    public zzzf(Class cls, zzuu zzuuVar) {
        this.zza = cls;
        this.zzb = zzuuVar;
    }

    public final String toString() {
        return cd2.B("Factory[type=", this.zza.getName(), ",adapter=", this.zzb.toString(), "]");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuv
    public final zzuu zza(zztx zztxVar, zzaao zzaaoVar) {
        if (zzaaoVar.zzc() == this.zza) {
            return this.zzb;
        }
        return null;
    }
}

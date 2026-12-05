package com.google.ads.interactivemedia.v3.internal;

import defpackage.sc0;
import defpackage.t00;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzzg implements zzuv {
    final /* synthetic */ Class zza;
    final /* synthetic */ Class zzb;
    final /* synthetic */ zzuu zzc;

    public zzzg(Class cls, Class cls2, zzuu zzuuVar) {
        this.zza = cls;
        this.zzb = cls2;
        this.zzc = zzuuVar;
    }

    public final String toString() {
        zzuu zzuuVar = this.zzc;
        Class cls = this.zza;
        String name = this.zzb.getName();
        String name2 = cls.getName();
        return sc0.i(t00.t("Factory[type=", name, "+", name2, ",adapter="), zzuuVar.toString(), "]");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuv
    public final zzuu zza(zztx zztxVar, zzaao zzaaoVar) {
        Class clsZzc = zzaaoVar.zzc();
        if (clsZzc == this.zza || clsZzc == this.zzb) {
            return this.zzc;
        }
        return null;
    }
}

package com.google.ads.interactivemedia.v3.internal;

import defpackage.t00;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzzi extends zzuu {
    final /* synthetic */ Class zza;
    final /* synthetic */ zzzj zzb;

    public zzzi(zzzj zzzjVar, Class cls) {
        this.zza = cls;
        this.zzb = zzzjVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final Object read(zzaaq zzaaqVar) throws IOException {
        Object obj = this.zzb.zzb.read(zzaaqVar);
        if (obj == null || this.zza.isInstance(obj)) {
            return obj;
        }
        Class cls = this.zza;
        Class<?> cls2 = obj.getClass();
        String name = cls.getName();
        String name2 = cls2.getName();
        String strZzf = zzaaqVar.zzf();
        StringBuilder sbT = t00.t("Expected a ", name, " but was ", name2, "; at path ");
        sbT.append(strZzf);
        throw new zzuk(sbT.toString());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final void write(zzaas zzaasVar, Object obj) throws IOException {
        this.zzb.zzb.write(zzaasVar, obj);
    }
}

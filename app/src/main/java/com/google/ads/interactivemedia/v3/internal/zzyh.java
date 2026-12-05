package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzyh<T> extends zzuu<T> {
    private final zztx zza;
    private final zzuu zzb;
    private final Type zzc;

    public zzyh(zztx zztxVar, zzuu zzuuVar, Type type) {
        this.zza = zztxVar;
        this.zzb = zzuuVar;
        this.zzc = type;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final T read(zzaaq zzaaqVar) throws IOException {
        return (T) this.zzb.read(zzaaqVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final void write(zzaas zzaasVar, T t) throws IOException {
        zzuu zzuuVarZza;
        Type type = this.zzc;
        Type type2 = (t == null || !((type instanceof Class) || (type instanceof TypeVariable))) ? type : t.getClass();
        zzuu zzuuVarZza2 = this.zzb;
        if (type2 != type) {
            zzuuVarZza2 = this.zza.zza(zzaao.zzb(type2));
            if (zzuuVarZza2 instanceof zzxw) {
                zzuu zzuuVar = this.zzb;
                while ((zzuuVar instanceof zzyc) && (zzuuVarZza = ((zzyc) zzuuVar).zza()) != zzuuVar) {
                    zzuuVar = zzuuVarZza;
                }
                if (!(zzuuVar instanceof zzxw)) {
                    zzuuVarZza2 = this.zzb;
                }
            }
        }
        zzuuVarZza2.write(zzaasVar, t);
    }
}

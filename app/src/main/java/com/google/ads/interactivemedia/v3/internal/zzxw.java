package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzxw<T, A> extends zzuu<T> {
    private final zzxz zza;

    public zzxw(zzxz zzxzVar) {
        this.zza = zzxzVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final T read(zzaaq zzaaqVar) throws IOException {
        if (zzaaqVar.zzr() == 9) {
            zzaaqVar.zzm();
            return null;
        }
        Object objZza = zza();
        Map map = this.zza.zzb;
        try {
            zzaaqVar.zzj();
            while (zzaaqVar.zzp()) {
                zzxx zzxxVar = (zzxx) map.get(zzaaqVar.zzg());
                if (zzxxVar == null) {
                    zzaaqVar.zzo();
                } else {
                    zzc(objZza, zzaaqVar, zzxxVar);
                }
            }
            zzaaqVar.zzl();
            return (T) zzb(objZza);
        } catch (IllegalAccessException e) {
            throw zzaab.zzb(e);
        } catch (IllegalStateException e2) {
            throw new zzuk(e2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final void write(zzaas zzaasVar, T t) throws IOException {
        if (t == null) {
            zzaasVar.zzg();
            return;
        }
        zzaasVar.zzc();
        try {
            Iterator it = this.zza.zzc.iterator();
            while (it.hasNext()) {
                ((zzxx) it.next()).zzc(zzaasVar, t);
            }
            zzaasVar.zze();
        } catch (IllegalAccessException e) {
            throw zzaab.zzb(e);
        }
    }

    public abstract Object zza();

    public abstract Object zzb(Object obj);

    public abstract void zzc(Object obj, zzaaq zzaaqVar, zzxx zzxxVar) throws IllegalAccessException, IOException;
}

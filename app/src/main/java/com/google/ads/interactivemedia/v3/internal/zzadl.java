package com.google.ads.interactivemedia.v3.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzadl extends zzadn {
    private zzadl() {
        super(null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadn
    public final List zza(Object obj, long j) {
        zzacw zzacwVar = (zzacw) zzafu.zzf(obj, j);
        if (zzacwVar.zzc()) {
            return zzacwVar;
        }
        int size = zzacwVar.size();
        zzacw zzacwVarZzd = zzacwVar.zzd(size == 0 ? 10 : size + size);
        zzafu.zzs(obj, j, zzacwVarZzd);
        return zzacwVarZzd;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadn
    public final void zzb(Object obj, long j) {
        ((zzacw) zzafu.zzf(obj, j)).zzb();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadn
    public final void zzc(Object obj, Object obj2, long j) {
        zzacw zzacwVarZzd = (zzacw) zzafu.zzf(obj, j);
        zzacw zzacwVar = (zzacw) zzafu.zzf(obj2, j);
        int size = zzacwVarZzd.size();
        int size2 = zzacwVar.size();
        if (size > 0 && size2 > 0) {
            if (!zzacwVarZzd.zzc()) {
                zzacwVarZzd = zzacwVarZzd.zzd(size2 + size);
            }
            zzacwVarZzd.addAll(zzacwVar);
        }
        if (size > 0) {
            zzacwVar = zzacwVarZzd;
        }
        zzafu.zzs(obj, j, zzacwVar);
    }

    public /* synthetic */ zzadl(zzadk zzadkVar) {
        super(null);
    }
}

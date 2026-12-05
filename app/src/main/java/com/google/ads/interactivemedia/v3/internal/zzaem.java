package com.google.ads.interactivemedia.v3.internal;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzaem extends zzabf {
    final zzaeq zza;
    zzabh zzb = zzb();
    final /* synthetic */ zzaes zzc;

    public zzaem(zzaes zzaesVar) {
        this.zzc = zzaesVar;
        this.zza = new zzaeq(zzaesVar, null);
    }

    private final zzabh zzb() {
        zzaeq zzaeqVar = this.zza;
        if (zzaeqVar.hasNext()) {
            return zzaeqVar.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabh
    public final byte zza() {
        zzabh zzabhVar = this.zzb;
        if (zzabhVar == null) {
            throw new NoSuchElementException();
        }
        byte bZza = zzabhVar.zza();
        if (!this.zzb.hasNext()) {
            this.zzb = zzb();
        }
        return bZza;
    }
}

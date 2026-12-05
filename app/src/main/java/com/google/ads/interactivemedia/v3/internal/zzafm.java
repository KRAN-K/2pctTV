package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzafm extends zzafk {
    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* synthetic */ int zza(Object obj) {
        return ((zzafl) obj).zza();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* synthetic */ int zzb(Object obj) {
        return ((zzafl) obj).zzb();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* bridge */ /* synthetic */ Object zzc(Object obj) {
        zzacq zzacqVar = (zzacq) obj;
        zzafl zzaflVar = zzacqVar.zzc;
        if (zzaflVar != zzafl.zzc()) {
            return zzaflVar;
        }
        zzafl zzaflVarZzf = zzafl.zzf();
        zzacqVar.zzc = zzaflVarZzf;
        return zzaflVarZzf;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* synthetic */ Object zzd(Object obj) {
        return ((zzacq) obj).zzc;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* bridge */ /* synthetic */ Object zze(Object obj, Object obj2) {
        if (!zzafl.zzc().equals(obj2)) {
            if (zzafl.zzc().equals(obj)) {
                return zzafl.zze((zzafl) obj, (zzafl) obj2);
            }
            ((zzafl) obj).zzd((zzafl) obj2);
        }
        return obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* synthetic */ Object zzf() {
        return zzafl.zzf();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* synthetic */ Object zzg(Object obj) {
        ((zzafl) obj).zzh();
        return obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* bridge */ /* synthetic */ void zzh(Object obj, int i, int i2) {
        ((zzafl) obj).zzj((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* bridge */ /* synthetic */ void zzi(Object obj, int i, long j) {
        ((zzafl) obj).zzj((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* bridge */ /* synthetic */ void zzj(Object obj, int i, Object obj2) {
        ((zzafl) obj).zzj((i << 3) | 3, obj2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* bridge */ /* synthetic */ void zzk(Object obj, int i, zzabn zzabnVar) {
        ((zzafl) obj).zzj((i << 3) | 2, zzabnVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* bridge */ /* synthetic */ void zzl(Object obj, int i, long j) {
        ((zzafl) obj).zzj(i << 3, Long.valueOf(j));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzm(Object obj) {
        ((zzacq) obj).zzc.zzh();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* synthetic */ void zzn(Object obj, Object obj2) {
        ((zzacq) obj).zzc = (zzafl) obj2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* synthetic */ void zzo(Object obj, Object obj2) {
        ((zzacq) obj).zzc = (zzafl) obj2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* synthetic */ void zzp(Object obj, zzagc zzagcVar) throws IOException {
        ((zzafl) obj).zzk(zzagcVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final /* synthetic */ void zzq(Object obj, zzagc zzagcVar) throws IOException {
        ((zzafl) obj).zzl(zzagcVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final boolean zzs(zzael zzaelVar) {
        return false;
    }
}

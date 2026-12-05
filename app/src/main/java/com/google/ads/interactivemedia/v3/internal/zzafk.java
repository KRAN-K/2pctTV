package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
abstract class zzafk {
    public abstract int zza(Object obj);

    public abstract int zzb(Object obj);

    public abstract Object zzc(Object obj);

    public abstract Object zzd(Object obj);

    public abstract Object zze(Object obj, Object obj2);

    public abstract Object zzf();

    public abstract Object zzg(Object obj);

    public abstract void zzh(Object obj, int i, int i2);

    public abstract void zzi(Object obj, int i, long j);

    public abstract void zzj(Object obj, int i, Object obj2);

    public abstract void zzk(Object obj, int i, zzabn zzabnVar);

    public abstract void zzl(Object obj, int i, long j);

    public abstract void zzm(Object obj);

    public abstract void zzn(Object obj, Object obj2);

    public abstract void zzo(Object obj, Object obj2);

    public abstract void zzp(Object obj, zzagc zzagcVar) throws IOException;

    public abstract void zzq(Object obj, zzagc zzagcVar) throws IOException;

    public final boolean zzr(Object obj, zzael zzaelVar) throws IOException {
        int iZzd = zzaelVar.zzd();
        int i = iZzd >>> 3;
        int i2 = iZzd & 7;
        if (i2 == 0) {
            zzl(obj, i, zzaelVar.zzl());
            return true;
        }
        if (i2 == 1) {
            zzi(obj, i, zzaelVar.zzk());
            return true;
        }
        if (i2 == 2) {
            zzk(obj, i, zzaelVar.zzp());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzacz.zza();
            }
            zzh(obj, i, zzaelVar.zzf());
            return true;
        }
        Object objZzf = zzf();
        int i3 = i << 3;
        while (zzaelVar.zzc() != Integer.MAX_VALUE && zzr(objZzf, zzaelVar)) {
        }
        if ((4 | i3) != zzaelVar.zzd()) {
            throw zzacz.zzb();
        }
        zzg(objZzf);
        zzj(obj, i, objZzf);
        return true;
    }

    public abstract boolean zzs(zzael zzaelVar);
}

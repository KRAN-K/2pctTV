package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzbg extends zzacq implements zzaea {
    private static final zzbg zzb;
    private int zzd;
    private zzabn zze;
    private zzabn zzf;
    private zzabn zzg;
    private zzabn zzh;

    static {
        zzbg zzbgVar = new zzbg();
        zzb = zzbgVar;
        zzacq.zzaL(zzbg.class, zzbgVar);
    }

    private zzbg() {
        zzabn zzabnVar = zzabn.zzb;
        this.zze = zzabnVar;
        this.zzf = zzabnVar;
        this.zzg = zzabnVar;
        this.zzh = zzabnVar;
    }

    public static zzbf zza() {
        return (zzbf) zzb.zzay();
    }

    public static zzbg zzc(byte[] bArr, zzacb zzacbVar) throws zzacz {
        return (zzbg) zzacq.zzaD(zzb, bArr, zzacbVar);
    }

    public static /* synthetic */ void zzh(zzbg zzbgVar, zzabn zzabnVar) {
        zzbgVar.zzd |= 1;
        zzbgVar.zze = zzabnVar;
    }

    public static /* synthetic */ void zzi(zzbg zzbgVar, zzabn zzabnVar) {
        zzbgVar.zzd |= 2;
        zzbgVar.zzf = zzabnVar;
    }

    public static /* synthetic */ void zzk(zzbg zzbgVar, zzabn zzabnVar) {
        zzbgVar.zzd |= 4;
        zzbgVar.zzg = zzabnVar;
    }

    public static /* synthetic */ void zzl(zzbg zzbgVar, zzabn zzabnVar) {
        zzbgVar.zzd |= 8;
        zzbgVar.zzh = zzabnVar;
    }

    public final zzabn zzd() {
        return this.zze;
    }

    public final zzabn zze() {
        return this.zzf;
    }

    public final zzabn zzf() {
        return this.zzh;
    }

    public final zzabn zzg() {
        return this.zzg;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacq
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzacq.zzaI(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzbg();
        }
        zzae zzaeVar = null;
        if (i2 == 4) {
            return new zzbf(zzaeVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

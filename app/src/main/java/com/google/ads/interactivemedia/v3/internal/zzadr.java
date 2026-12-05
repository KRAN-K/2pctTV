package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzadr implements zzaeu {
    private static final zzadx zza = new zzadp();
    private final zzadx zzb;

    public zzadr() {
        zzadx zzadxVar;
        zzack zzackVarZza = zzack.zza();
        try {
            zzadxVar = (zzadx) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            zzadxVar = zza;
        }
        zzadq zzadqVar = new zzadq(zzackVarZza, zzadxVar);
        byte[] bArr = zzacx.zzd;
        this.zzb = zzadqVar;
    }

    private static boolean zzb(zzadw zzadwVar) {
        return zzadwVar.zzc() + (-1) != 1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeu
    public final zzaet zza(Class cls) {
        zzaev.zzs(cls);
        zzadw zzadwVarZzb = this.zzb.zzb(cls);
        if (zzadwVarZzb.zzb()) {
            return zzacq.class.isAssignableFrom(cls) ? zzaed.zzc(zzaev.zzn(), zzace.zzb(), zzadwVarZzb.zza()) : zzaed.zzc(zzaev.zzm(), zzace.zza(), zzadwVarZzb.zza());
        }
        if (zzacq.class.isAssignableFrom(cls)) {
            return zzb(zzadwVarZzb) ? zzaec.zzm(cls, zzadwVarZzb, zzaeg.zzb(), zzadn.zze(), zzaev.zzn(), zzace.zzb(), zzadv.zzb()) : zzaec.zzm(cls, zzadwVarZzb, zzaeg.zzb(), zzadn.zze(), zzaev.zzn(), null, zzadv.zzb());
        }
        return zzb(zzadwVarZzb) ? zzaec.zzm(cls, zzadwVarZzb, zzaeg.zza(), zzadn.zzd(), zzaev.zzm(), zzace.zza(), zzadv.zza()) : zzaec.zzm(cls, zzadwVarZzb, zzaeg.zza(), zzadn.zzd(), zzaev.zzm(), null, zzadv.zza());
    }
}

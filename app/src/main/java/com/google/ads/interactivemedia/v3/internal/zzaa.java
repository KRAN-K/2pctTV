package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzaa extends zzacq implements zzaea {
    private static final zzaa zzb;
    private int zzd;
    private int zze = 2;

    static {
        zzaa zzaaVar = new zzaa();
        zzb = zzaaVar;
        zzacq.zzaL(zzaa.class, zzaaVar);
    }

    private zzaa() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacq
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzacq.zzaI(zzb, "\u0001\u0001\u0000\u0001\u001b\u001b\u0001\u0000\u0000\u0000\u001b᠌\u0000", new Object[]{"zzd", "zze", zzab.zza});
        }
        if (i2 == 3) {
            return new zzaa();
        }
        zzw zzwVar = null;
        if (i2 == 4) {
            return new zzz(zzwVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

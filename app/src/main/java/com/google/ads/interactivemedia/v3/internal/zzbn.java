package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzbn extends zzacq implements zzaea {
    private static final zzbn zzb;
    private int zzd;
    private String zze = "";

    static {
        zzbn zzbnVar = new zzbn();
        zzb = zzbnVar;
        zzacq.zzaL(zzbn.class, zzbnVar);
    }

    private zzbn() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacq
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzacq.zzaI(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzbn();
        }
        zzae zzaeVar = null;
        if (i2 == 4) {
            return new zzbm(zzaeVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zb6 extends xf6 {
    private static final zb6 zzb;
    private int zzd;
    private String zze = "";
    private long zzf;
    private long zzg;
    private cc6 zzh;

    static {
        zb6 zb6Var = new zb6();
        zzb = zb6Var;
        xf6.e(zb6.class, zb6Var);
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zb6();
        }
        if (i2 == 4) {
            return new g96(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

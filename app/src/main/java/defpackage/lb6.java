package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lb6 extends xf6 {
    private static final lb6 zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;

    static {
        lb6 lb6Var = new lb6();
        zzb = lb6Var;
        xf6.e(lb6.class, lb6Var);
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", rv5.f0, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new lb6();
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

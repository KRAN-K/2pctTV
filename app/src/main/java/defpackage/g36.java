package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g36 extends xf6 {
    private static final dg6 zzb = new s14(14);
    private static final g36 zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private bg6 zzh = yf6.U;

    static {
        g36 g36Var = new g36();
        zzd = g36Var;
        xf6.e(g36.class, g36Var);
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", jv5.g0});
        }
        if (i2 == 3) {
            return new g36();
        }
        if (i2 == 4) {
            return new ct5(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}

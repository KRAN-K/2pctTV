package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g86 extends xf6 {
    private static final g86 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        g86 g86Var = new g86();
        zzb = g86Var;
        xf6.e(g86.class, g86Var);
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", rv5.W, "zzf", "zzg", rv5.g0});
        }
        if (i2 == 3) {
            return new g86();
        }
        if (i2 == 4) {
            return new ct5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = xf6Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p86 extends xf6 {
    private static final p86 zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private int zzg;

    static {
        p86 p86Var = new p86();
        zzb = p86Var;
        xf6.e(p86.class, p86Var);
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", jv5.X, "zzf", "zzg", oi1.o0});
        }
        if (i2 == 3) {
            return new p86();
        }
        if (i2 == 4) {
            return new ct5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

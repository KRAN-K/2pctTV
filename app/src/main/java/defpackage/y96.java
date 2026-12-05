package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y96 extends xf6 {
    private static final y96 zzb;
    private int zzd;
    private gg6 zze;
    private gg6 zzf;
    private qa6 zzg;

    static {
        y96 y96Var = new y96();
        zzb = y96Var;
        xf6.e(y96.class, y96Var);
    }

    public y96() {
        zh6 zh6Var = zh6.U;
        this.zze = zh6Var;
        this.zzf = zh6Var;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", ab6.class, "zzf", l66.class, "zzg"});
        }
        if (i2 == 3) {
            return new y96();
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

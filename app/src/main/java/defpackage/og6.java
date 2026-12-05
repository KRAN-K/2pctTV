package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class og6 extends hb5 {
    private static final og6 zzb;
    private int zze;
    private rg6 zzf;
    private va5 zzg = va5.S;

    static {
        og6 og6Var = new og6();
        zzb = og6Var;
        hb5.f(og6.class, og6Var);
    }

    public static mg6 n() {
        return (mg6) zzb.h();
    }

    public static og6 o(va5 va5Var, bb5 bb5Var) {
        return (og6) hb5.j(zzb, va5Var, bb5Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new og6();
        }
        if (i2 == 4) {
            return new mg6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final rg6 p() {
        rg6 rg6Var = this.zzf;
        return rg6Var == null ? rg6.p() : rg6Var;
    }

    public final va5 q() {
        return this.zzg;
    }
}

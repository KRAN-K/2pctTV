package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ef6 extends hb5 {
    private static final ef6 zzb;
    private int zze;
    private int zzf;

    static {
        ef6 ef6Var = new ef6();
        zzb = ef6Var;
        hb5.f(ef6.class, ef6Var);
    }

    public static cf6 n() {
        return (cf6) zzb.h();
    }

    public static ef6 o(va5 va5Var, bb5 bb5Var) {
        return (ef6) hb5.j(zzb, va5Var, bb5Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new ef6();
        }
        if (i2 == 4) {
            return new cf6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }
}

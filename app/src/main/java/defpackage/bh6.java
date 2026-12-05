package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bh6 extends hb5 {
    private static final bh6 zzb;
    private int zze;
    private hh6 zzf;
    private va5 zzg = va5.S;

    static {
        bh6 bh6Var = new bh6();
        zzb = bh6Var;
        hb5.f(bh6.class, bh6Var);
    }

    public static zg6 n() {
        return (zg6) zzb.h();
    }

    public static bh6 o() {
        return zzb;
    }

    public static bh6 p(va5 va5Var, bb5 bb5Var) {
        return (bh6) hb5.j(zzb, va5Var, bb5Var);
    }

    public static /* synthetic */ void t(bh6 bh6Var, hh6 hh6Var) {
        hh6Var.getClass();
        bh6Var.zzf = hh6Var;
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
            return new bh6();
        }
        if (i2 == 4) {
            return new zg6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final hh6 q() {
        hh6 hh6Var = this.zzf;
        return hh6Var == null ? hh6.o() : hh6Var;
    }

    public final va5 r() {
        return this.zzg;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class di6 extends hb5 {
    private static final di6 zzb;
    private int zze;
    private th6 zzf;
    private va5 zzg = va5.S;

    static {
        di6 di6Var = new di6();
        zzb = di6Var;
        hb5.f(di6.class, di6Var);
    }

    public static bi6 o() {
        return (bi6) zzb.h();
    }

    public static di6 p() {
        return zzb;
    }

    public static di6 q(va5 va5Var, bb5 bb5Var) {
        return (di6) hb5.j(zzb, va5Var, bb5Var);
    }

    public static /* synthetic */ void t(di6 di6Var, th6 th6Var) {
        th6Var.getClass();
        di6Var.zzf = th6Var;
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
            return new di6();
        }
        if (i2 == 4) {
            return new bi6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final th6 n() {
        th6 th6Var = this.zzf;
        return th6Var == null ? th6.n() : th6Var;
    }

    public final va5 r() {
        return this.zzg;
    }

    public final boolean v() {
        return this.zzf != null;
    }
}

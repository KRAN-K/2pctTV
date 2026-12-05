package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oh6 extends hb5 {
    private static final oh6 zzb;
    private th6 zze;

    static {
        oh6 oh6Var = new oh6();
        zzb = oh6Var;
        hb5.f(oh6.class, oh6Var);
    }

    public static jh6 m() {
        return (jh6) zzb.h();
    }

    public static oh6 n(va5 va5Var, bb5 bb5Var) {
        return (oh6) hb5.j(zzb, va5Var, bb5Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new oh6();
        }
        if (i2 == 4) {
            return new jh6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final th6 o() {
        th6 th6Var = this.zze;
        return th6Var == null ? th6.n() : th6Var;
    }
}

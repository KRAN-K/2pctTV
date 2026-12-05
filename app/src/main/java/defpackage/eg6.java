package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eg6 extends hb5 {
    private static final eg6 zzb;
    private jg6 zze;

    static {
        eg6 eg6Var = new eg6();
        zzb = eg6Var;
        hb5.f(eg6.class, eg6Var);
    }

    public static cg6 m() {
        return (cg6) zzb.h();
    }

    public static eg6 n(va5 va5Var, bb5 bb5Var) {
        return (eg6) hb5.j(zzb, va5Var, bb5Var);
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
            return new eg6();
        }
        if (i2 == 4) {
            return new cg6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final jg6 o() {
        jg6 jg6Var = this.zze;
        return jg6Var == null ? jg6.o() : jg6Var;
    }
}

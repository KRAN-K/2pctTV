package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fj6 extends hb5 {
    private static final fj6 zzb;
    private String zze = "";

    static {
        fj6 fj6Var = new fj6();
        zzb = fj6Var;
        hb5.f(fj6.class, fj6Var);
    }

    public static fj6 m() {
        return zzb;
    }

    public static fj6 n(va5 va5Var, bb5 bb5Var) {
        return (fj6) hb5.j(zzb, va5Var, bb5Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new fj6();
        }
        if (i2 == 4) {
            return new ld5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String o() {
        return this.zze;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zi6 extends hb5 {
    private static final zi6 zzb;
    private int zze;
    private qb5 zzf = oc5.U;

    static {
        zi6 zi6Var = new zi6();
        zzb = zi6Var;
        hb5.f(zi6.class, zi6Var);
    }

    public static ui6 m() {
        return (ui6) zzb.h();
    }

    public static void o(zi6 zi6Var, xi6 xi6Var) {
        qb5 qb5Var = zi6Var.zzf;
        if (!((ra5) qb5Var).R) {
            zi6Var.zzf = hb5.d(qb5Var);
        }
        zi6Var.zzf.add(xi6Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zze", "zzf", xi6.class});
        }
        if (i2 == 3) {
            return new zi6();
        }
        if (i2 == 4) {
            return new ui6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

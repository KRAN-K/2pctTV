package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dj6 extends hb5 {
    private static final dj6 zzb;
    private int zze;
    private fj6 zzf;

    static {
        dj6 dj6Var = new dj6();
        zzb = dj6Var;
        hb5.f(dj6.class, dj6Var);
    }

    public static cj6 n() {
        return (cj6) zzb.h();
    }

    public static dj6 o(va5 va5Var, bb5 bb5Var) {
        return (dj6) hb5.j(zzb, va5Var, bb5Var);
    }

    public static /* synthetic */ void r(dj6 dj6Var, fj6 fj6Var) {
        fj6Var.getClass();
        dj6Var.zzf = fj6Var;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new dj6();
        }
        if (i2 == 4) {
            return new cj6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final fj6 p() {
        fj6 fj6Var = this.zzf;
        return fj6Var == null ? fj6.m() : fj6Var;
    }
}

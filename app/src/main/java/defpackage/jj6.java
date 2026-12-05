package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jj6 extends hb5 {
    private static final jj6 zzb;
    private int zze;
    private kj6 zzf;

    static {
        jj6 jj6Var = new jj6();
        zzb = jj6Var;
        hb5.f(jj6.class, jj6Var);
    }

    public static ij6 n() {
        return (ij6) zzb.h();
    }

    public static jj6 o(va5 va5Var, bb5 bb5Var) {
        return (jj6) hb5.j(zzb, va5Var, bb5Var);
    }

    public static /* synthetic */ void r(jj6 jj6Var, kj6 kj6Var) {
        kj6Var.getClass();
        jj6Var.zzf = kj6Var;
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
            return new jj6();
        }
        if (i2 == 4) {
            return new ij6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final kj6 p() {
        kj6 kj6Var = this.zzf;
        return kj6Var == null ? kj6.m() : kj6Var;
    }
}

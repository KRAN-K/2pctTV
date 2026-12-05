package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dd6 extends hb5 {
    private static final dd6 zzb;
    private int zze;
    private hd6 zzf;

    static {
        dd6 dd6Var = new dd6();
        zzb = dd6Var;
        hb5.f(dd6.class, dd6Var);
    }

    public static cd6 n() {
        return (cd6) zzb.h();
    }

    public static dd6 o(va5 va5Var, bb5 bb5Var) {
        return (dd6) hb5.j(zzb, va5Var, bb5Var);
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
            return new dd6();
        }
        if (i2 == 4) {
            return new cd6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final hd6 p() {
        hd6 hd6Var = this.zzf;
        return hd6Var == null ? hd6.o() : hd6Var;
    }
}

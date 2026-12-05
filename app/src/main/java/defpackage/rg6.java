package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rg6 extends hb5 {
    private static final rg6 zzb;
    private int zze;
    private jg6 zzf;
    private va5 zzg;
    private va5 zzh;

    static {
        rg6 rg6Var = new rg6();
        zzb = rg6Var;
        hb5.f(rg6.class, rg6Var);
    }

    public rg6() {
        ua5 ua5Var = va5.S;
        this.zzg = ua5Var;
        this.zzh = ua5Var;
    }

    public static pg6 o() {
        return (pg6) zzb.h();
    }

    public static rg6 p() {
        return zzb;
    }

    public static rg6 q(va5 va5Var, bb5 bb5Var) {
        return (rg6) hb5.j(zzb, va5Var, bb5Var);
    }

    public static /* synthetic */ void u(rg6 rg6Var, jg6 jg6Var) {
        jg6Var.getClass();
        rg6Var.zzf = jg6Var;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new rg6();
        }
        if (i2 == 4) {
            return new pg6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final jg6 n() {
        jg6 jg6Var = this.zzf;
        return jg6Var == null ? jg6.o() : jg6Var;
    }

    public final va5 r() {
        return this.zzg;
    }

    public final va5 s() {
        return this.zzh;
    }
}

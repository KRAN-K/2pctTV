package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dh6 extends hb5 {
    private static final dh6 zzb;
    private hh6 zze;
    private int zzf;
    private int zzg;

    static {
        dh6 dh6Var = new dh6();
        zzb = dh6Var;
        hb5.f(dh6.class, dh6Var);
    }

    public static ch6 n() {
        return (ch6) zzb.h();
    }

    public static dh6 o() {
        return zzb;
    }

    public static dh6 p(va5 va5Var, bb5 bb5Var) {
        return (dh6) hb5.j(zzb, va5Var, bb5Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new dh6();
        }
        if (i2 == 4) {
            return new ch6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zzf;
    }

    public final hh6 q() {
        hh6 hh6Var = this.zze;
        return hh6Var == null ? hh6.o() : hh6Var;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hh6 extends hb5 {
    private static final hh6 zzb;
    private int zze;
    private int zzf;

    static {
        hh6 hh6Var = new hh6();
        zzb = hh6Var;
        hb5.f(hh6.class, hh6Var);
    }

    public static gh6 n() {
        return (gh6) zzb.h();
    }

    public static hh6 o() {
        return zzb;
    }

    public static void r(hh6 hh6Var, int i) {
        if (i == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        hh6Var.zze = i - 2;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new hh6();
        }
        if (i2 == 4) {
            return new gh6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zzf;
    }

    public final int q() {
        int iG = m06.g(this.zze);
        if (iG == 0) {
            return 1;
        }
        return iG;
    }
}

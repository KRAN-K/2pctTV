package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ag6 extends hb5 {
    private static final ag6 zzb;
    private ii6 zze;

    static {
        ag6 ag6Var = new ag6();
        zzb = ag6Var;
        hb5.f(ag6.class, ag6Var);
    }

    public static zf6 m() {
        return (zf6) zzb.h();
    }

    public static ag6 n() {
        return zzb;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002\t", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new ag6();
        }
        if (i2 == 4) {
            return new zf6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final ii6 o() {
        ii6 ii6Var = this.zze;
        return ii6Var == null ? ii6.n() : ii6Var;
    }
}

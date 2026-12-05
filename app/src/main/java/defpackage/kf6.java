package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kf6 extends hb5 {
    private static final kf6 zzb;
    private int zze;
    private int zzf;

    static {
        kf6 kf6Var = new kf6();
        zzb = kf6Var;
        hb5.f(kf6.class, kf6Var);
    }

    public static jf6 n() {
        return (jf6) zzb.h();
    }

    public static kf6 o(va5 va5Var, bb5 bb5Var) {
        return (kf6) hb5.j(zzb, va5Var, bb5Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzf", "zze"});
        }
        if (i2 == 3) {
            return new kf6();
        }
        if (i2 == 4) {
            return new jf6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }
}

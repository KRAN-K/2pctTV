package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ee6 extends hb5 {
    private static final ee6 zzb;
    private ie6 zze;
    private int zzf;

    static {
        ee6 ee6Var = new ee6();
        zzb = ee6Var;
        hb5.f(ee6.class, ee6Var);
    }

    public static de6 n() {
        return (de6) zzb.h();
    }

    public static ee6 o() {
        return zzb;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new ee6();
        }
        if (i2 == 4) {
            return new de6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zzf;
    }

    public final ie6 p() {
        ie6 ie6Var = this.zze;
        return ie6Var == null ? ie6.o() : ie6Var;
    }
}

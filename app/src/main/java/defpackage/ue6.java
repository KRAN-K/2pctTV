package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ue6 extends hb5 {
    private static final ue6 zzb;
    private int zze;

    static {
        ue6 ue6Var = new ue6();
        zzb = ue6Var;
        hb5.f(ue6.class, ue6Var);
    }

    public static se6 n() {
        return (se6) zzb.h();
    }

    public static ue6 o() {
        return zzb;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new ue6();
        }
        if (i2 == 4) {
            return new se6(zzb);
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

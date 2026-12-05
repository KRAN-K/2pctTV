package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hd6 extends hb5 {
    private static final hd6 zzb;
    private int zze;

    static {
        hd6 hd6Var = new hd6();
        zzb = hd6Var;
        hb5.f(hd6.class, hd6Var);
    }

    public static gd6 n() {
        return (gd6) zzb.h();
    }

    public static hd6 o() {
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
            return new hd6();
        }
        if (i2 == 4) {
            return new gd6(zzb);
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

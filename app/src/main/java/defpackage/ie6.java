package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ie6 extends hb5 {
    private static final ie6 zzb;
    private int zze;

    static {
        ie6 ie6Var = new ie6();
        zzb = ie6Var;
        hb5.f(ie6.class, ie6Var);
    }

    public static ge6 n() {
        return (ge6) zzb.h();
    }

    public static ie6 o() {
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
            return new ie6();
        }
        if (i2 == 4) {
            return new ge6(zzb);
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

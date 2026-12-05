package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yh6 extends hb5 {
    private static final yh6 zzb;
    private int zze;
    private di6 zzf;
    private va5 zzg = va5.S;

    static {
        yh6 yh6Var = new yh6();
        zzb = yh6Var;
        hb5.f(yh6.class, yh6Var);
    }

    public static wh6 n() {
        return (wh6) zzb.h();
    }

    public static yh6 o(va5 va5Var, bb5 bb5Var) {
        return (yh6) hb5.j(zzb, va5Var, bb5Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new yh6();
        }
        if (i2 == 4) {
            return new wh6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final di6 p() {
        di6 di6Var = this.zzf;
        return di6Var == null ? di6.p() : di6Var;
    }

    public final va5 q() {
        return this.zzg;
    }

    public final boolean u() {
        return this.zzf != null;
    }
}

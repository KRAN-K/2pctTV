package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rd6 extends hb5 {
    private static final rd6 zzb;
    private ee6 zze;
    private dh6 zzf;

    static {
        rd6 rd6Var = new rd6();
        zzb = rd6Var;
        hb5.f(rd6.class, rd6Var);
    }

    public static pd6 m() {
        return (pd6) zzb.h();
    }

    public static rd6 n(va5 va5Var, bb5 bb5Var) {
        return (rd6) hb5.j(zzb, va5Var, bb5Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new rd6();
        }
        if (i2 == 4) {
            return new pd6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final ee6 o() {
        ee6 ee6Var = this.zze;
        return ee6Var == null ? ee6.o() : ee6Var;
    }

    public final dh6 p() {
        dh6 dh6Var = this.zzf;
        return dh6Var == null ? dh6.o() : dh6Var;
    }
}

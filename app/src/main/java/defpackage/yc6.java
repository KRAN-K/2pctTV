package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yc6 extends hb5 {
    private static final yc6 zzb;
    private int zze;
    private va5 zzf = va5.S;
    private hd6 zzg;

    static {
        yc6 yc6Var = new yc6();
        zzb = yc6Var;
        hb5.f(yc6.class, yc6Var);
    }

    public static wc6 n() {
        return (wc6) zzb.h();
    }

    public static yc6 o(va5 va5Var, bb5 bb5Var) {
        return (yc6) hb5.j(zzb, va5Var, bb5Var);
    }

    public static /* synthetic */ void t(yc6 yc6Var, hd6 hd6Var) {
        hd6Var.getClass();
        yc6Var.zzg = hd6Var;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new yc6();
        }
        if (i2 == 4) {
            return new wc6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final hd6 p() {
        hd6 hd6Var = this.zzg;
        return hd6Var == null ? hd6.o() : hd6Var;
    }

    public final va5 q() {
        return this.zzf;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nd6 extends hb5 {
    private static final nd6 zzb;
    private int zze;
    private ae6 zzf;
    private bh6 zzg;

    static {
        nd6 nd6Var = new nd6();
        zzb = nd6Var;
        hb5.f(nd6.class, nd6Var);
    }

    public static kd6 n() {
        return (kd6) zzb.h();
    }

    public static nd6 o(va5 va5Var, bb5 bb5Var) {
        return (nd6) hb5.j(zzb, va5Var, bb5Var);
    }

    public static /* synthetic */ void t(nd6 nd6Var, bh6 bh6Var) {
        bh6Var.getClass();
        nd6Var.zzg = bh6Var;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new nd6();
        }
        if (i2 == 4) {
            return new kd6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final ae6 p() {
        ae6 ae6Var = this.zzf;
        return ae6Var == null ? ae6.o() : ae6Var;
    }

    public final bh6 q() {
        bh6 bh6Var = this.zzg;
        return bh6Var == null ? bh6.o() : bh6Var;
    }
}

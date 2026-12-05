package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ne6 extends hb5 {
    private static final ne6 zzb;
    private int zze;
    private ue6 zzf;
    private va5 zzg = va5.S;

    static {
        ne6 ne6Var = new ne6();
        zzb = ne6Var;
        hb5.f(ne6.class, ne6Var);
    }

    public static le6 n() {
        return (le6) zzb.h();
    }

    public static ne6 o(va5 va5Var, bb5 bb5Var) {
        return (ne6) hb5.j(zzb, va5Var, bb5Var);
    }

    public static /* synthetic */ void s(ne6 ne6Var, ue6 ue6Var) {
        ue6Var.getClass();
        ne6Var.zzf = ue6Var;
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
            return new ne6();
        }
        if (i2 == 4) {
            return new le6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final ue6 p() {
        ue6 ue6Var = this.zzf;
        return ue6Var == null ? ue6.o() : ue6Var;
    }

    public final va5 q() {
        return this.zzg;
    }
}

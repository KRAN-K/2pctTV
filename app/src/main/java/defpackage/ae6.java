package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ae6 extends hb5 {
    private static final ae6 zzb;
    private int zze;
    private ie6 zzf;
    private va5 zzg = va5.S;

    static {
        ae6 ae6Var = new ae6();
        zzb = ae6Var;
        hb5.f(ae6.class, ae6Var);
    }

    public static yd6 n() {
        return (yd6) zzb.h();
    }

    public static ae6 o() {
        return zzb;
    }

    public static /* synthetic */ void s(ae6 ae6Var, ie6 ie6Var) {
        ie6Var.getClass();
        ae6Var.zzf = ie6Var;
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
            return new ae6();
        }
        if (i2 == 4) {
            return new yd6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zze;
    }

    public final ie6 p() {
        ie6 ie6Var = this.zzf;
        return ie6Var == null ? ie6.o() : ie6Var;
    }

    public final va5 q() {
        return this.zzg;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ce5 extends hb5 {
    private static final ce5 zzb;
    private int zze;
    private va5 zzf;
    private va5 zzg;

    static {
        ce5 ce5Var = new ce5();
        zzb = ce5Var;
        hb5.f(ce5.class, ce5Var);
    }

    public ce5() {
        ua5 ua5Var = va5.S;
        this.zzf = ua5Var;
        this.zzg = ua5Var;
    }

    public static xd5 m() {
        return (xd5) zzb.h();
    }

    public static /* synthetic */ void n(ce5 ce5Var, ua5 ua5Var) {
        ce5Var.zze |= 1;
        ce5Var.zzf = ua5Var;
    }

    public static /* synthetic */ void o(ce5 ce5Var, ua5 ua5Var) {
        ce5Var.zze |= 2;
        ce5Var.zzg = ua5Var;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ce5();
        }
        if (i2 == 4) {
            return new xd5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

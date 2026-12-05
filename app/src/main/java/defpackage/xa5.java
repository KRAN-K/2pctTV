package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xa5 extends rl5 {
    private static final xa5 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private kg6 zzg;
    private iz5 zzh;
    private xd6 zzi;
    private q76 zzj;

    static {
        xa5 xa5Var = new xa5();
        zzb = xa5Var;
        rl5.j(xa5.class, xa5Var);
    }

    public static ha5 l() {
        return (ha5) zzb.f();
    }

    public static /* synthetic */ void m(xa5 xa5Var, q76 q76Var) {
        xa5Var.zzj = q76Var;
        xa5Var.zzd |= 8;
    }

    public static /* synthetic */ void n(xa5 xa5Var, da5 da5Var) {
        xa5Var.zzf = da5Var;
        xa5Var.zze = 5;
    }

    public static /* synthetic */ void o(xa5 xa5Var, n36 n36Var) {
        xa5Var.zzf = n36Var;
        xa5Var.zze = 6;
    }

    public static /* synthetic */ void p(xa5 xa5Var, kg6 kg6Var) {
        xa5Var.zzg = kg6Var;
        xa5Var.zzd |= 1;
    }

    public static /* synthetic */ void q(xa5 xa5Var, iz5 iz5Var) {
        xa5Var.zzh = iz5Var;
        xa5Var.zzd |= 2;
    }

    public static /* synthetic */ void r(xa5 xa5Var, xd6 xd6Var) {
        xa5Var.zzi = xd6Var;
        xa5Var.zzd |= 4;
    }

    @Override // defpackage.rl5
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new jp5(zzb, "\u0001\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005<\u0000\u0006<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", "zzh", "zzi", "zzj", da5.class, n36.class});
        }
        if (i2 == 3) {
            return new xa5();
        }
        if (i2 == 4) {
            return new ha5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

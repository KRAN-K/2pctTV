package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mf5 extends hb5 {
    private static final mf5 zzb;
    private int zze;
    private qb5 zzf = oc5.U;
    private va5 zzg = va5.S;
    private int zzh = 1;
    private int zzi = 1;

    static {
        mf5 mf5Var = new mf5();
        zzb = mf5Var;
        hb5.f(mf5.class, mf5Var);
    }

    public static gf5 m() {
        return (gf5) zzb.h();
    }

    public static void n(mf5 mf5Var, ua5 ua5Var) {
        qb5 qb5Var = mf5Var.zzf;
        if (!((ra5) qb5Var).R) {
            mf5Var.zzf = hb5.d(qb5Var);
        }
        mf5Var.zzf.add(ua5Var);
    }

    public static /* synthetic */ void o(mf5 mf5Var, ua5 ua5Var) {
        mf5Var.zze |= 1;
        mf5Var.zzg = ua5Var;
    }

    public static /* synthetic */ void p(mf5 mf5Var) {
        mf5Var.zzi = 2;
        mf5Var.zze |= 4;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003ဌ\u0001\u0004ဌ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh", le5.d, "zzi", le5.b});
        }
        if (i2 == 3) {
            return new mf5();
        }
        if (i2 == 4) {
            return new gf5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

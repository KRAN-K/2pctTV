package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class iz5 extends rl5 {
    private static final iz5 zzb;
    private int zzd;
    private String zze = "";
    private boolean zzf;

    static {
        iz5 iz5Var = new iz5();
        zzb = iz5Var;
        rl5.j(iz5.class, iz5Var);
    }

    public static bx5 l() {
        return (bx5) zzb.f();
    }

    public static /* synthetic */ void m(iz5 iz5Var, String str) {
        str.getClass();
        iz5Var.zzd |= 1;
        iz5Var.zze = str;
    }

    public static /* synthetic */ void n(iz5 iz5Var, boolean z) {
        iz5Var.zzd |= 2;
        iz5Var.zzf = z;
    }

    @Override // defpackage.rl5
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new jp5(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new iz5();
        }
        if (i2 == 4) {
            return new bx5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

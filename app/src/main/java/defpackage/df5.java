package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class df5 extends hb5 {
    private static final df5 zzb;
    private int zze;
    private String zzf = "";

    static {
        df5 df5Var = new df5();
        zzb = df5Var;
        hb5.f(df5.class, df5Var);
    }

    public static ze5 m() {
        return (ze5) zzb.h();
    }

    public static /* synthetic */ void n(df5 df5Var, String str) {
        str.getClass();
        df5Var.zze |= 1;
        df5Var.zzf = str;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new df5();
        }
        if (i2 == 4) {
            return new ze5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

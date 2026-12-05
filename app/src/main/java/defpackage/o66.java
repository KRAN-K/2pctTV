package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class o66 extends xf6 {
    private static final o66 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        o66 o66Var = new o66();
        zzb = o66Var;
        xf6.e(o66.class, o66Var);
    }

    public static m66 l() {
        return (m66) zzb.j();
    }

    public static /* synthetic */ void m(o66 o66Var, String str) {
        str.getClass();
        o66Var.zzd |= 1;
        o66Var.zze = str;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new o66();
        }
        if (i2 == 4) {
            return new m66(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

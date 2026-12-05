package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xd6 extends rl5 {
    private static final xd6 zzb;
    private int zzd;
    private String zze = "";

    static {
        xd6 xd6Var = new xd6();
        zzb = xd6Var;
        rl5.j(xd6.class, xd6Var);
    }

    public static rb6 l() {
        return (rb6) zzb.f();
    }

    public static /* synthetic */ void m(xd6 xd6Var) {
        xd6Var.zzd |= 1;
        xd6Var.zze = "1.0.0";
    }

    @Override // defpackage.rl5
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new jp5(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new xd6();
        }
        if (i2 == 4) {
            return new rb6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

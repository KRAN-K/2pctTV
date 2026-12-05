package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n36 extends rl5 {
    private static final n36 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        n36 n36Var = new n36();
        zzb = n36Var;
        rl5.j(n36.class, n36Var);
    }

    public static h26 l() {
        return (h26) zzb.f();
    }

    public static /* synthetic */ void m(n36 n36Var) {
        n36Var.zze = 1;
        n36Var.zzd = 1 | n36Var.zzd;
    }

    public static /* synthetic */ void n(n36 n36Var, int i) {
        n36Var.zzf = i - 1;
        n36Var.zzd |= 2;
    }

    public static /* synthetic */ void o(n36 n36Var, int i) {
        n36Var.zzg = i - 1;
        n36Var.zzd |= 4;
    }

    @Override // defpackage.rl5
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new jp5(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002", new Object[]{"zzd", "zze", mv5.S, "zzf", oi1.n0, "zzg", rv5.b0});
        }
        if (i2 == 3) {
            return new n36();
        }
        if (i2 == 4) {
            return new h26(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

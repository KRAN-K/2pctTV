package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q76 extends rl5 {
    private static final q76 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        q76 q76Var = new q76();
        zzb = q76Var;
        rl5.j(q76.class, q76Var);
    }

    public static t56 l() {
        return (t56) zzb.f();
    }

    public static /* synthetic */ void m(q76 q76Var, String str) {
        q76Var.zzd |= 2;
        q76Var.zzf = str;
    }

    public static /* synthetic */ void n(q76 q76Var, String str) {
        q76Var.zzd |= 4;
        q76Var.zzg = str;
    }

    public static /* synthetic */ void o(q76 q76Var, int i) {
        q76Var.zze = i - 1;
        q76Var.zzd |= 1;
    }

    @Override // defpackage.rl5
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new jp5(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", jv5.h0, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new q76();
        }
        if (i2 == 4) {
            return new t56(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

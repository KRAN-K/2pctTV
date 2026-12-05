package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n56 extends xf6 {
    private static final n56 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        n56 n56Var = new n56();
        zzb = n56Var;
        xf6.e(n56.class, n56Var);
    }

    public static k56 l() {
        return (k56) zzb.j();
    }

    public static /* synthetic */ void m(n56 n56Var, int i) {
        n56Var.zzd |= 2;
        n56Var.zzf = i;
    }

    public static /* synthetic */ void n(n56 n56Var, int i) {
        n56Var.zze = i - 1;
        n56Var.zzd |= 1;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", jv5.e0, "zzf"});
        }
        if (i2 == 3) {
            return new n56();
        }
        if (i2 == 4) {
            return new k56(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

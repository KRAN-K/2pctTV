package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a56 extends xf6 {
    private static final a56 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        a56 a56Var = new a56();
        zzb = a56Var;
        xf6.e(a56.class, a56Var);
    }

    public static x46 l() {
        return (x46) zzb.j();
    }

    public static /* synthetic */ void m(a56 a56Var, int i) {
        a56Var.zzd |= 2;
        a56Var.zzf = i;
    }

    public static /* synthetic */ void n(a56 a56Var, int i) {
        a56Var.zzd |= 4;
        a56Var.zzg = i;
    }

    public static /* synthetic */ void o(a56 a56Var, boolean z) {
        a56Var.zzd |= 8;
        a56Var.zzh = z;
    }

    public static /* synthetic */ void p(a56 a56Var, int i) {
        a56Var.zze = i - 1;
        a56Var.zzd |= 1;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", rv5.c0, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new a56();
        }
        if (i2 == 4) {
            return new x46(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

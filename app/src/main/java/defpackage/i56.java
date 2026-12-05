package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i56 extends xf6 {
    private static final i56 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        i56 i56Var = new i56();
        zzb = i56Var;
        xf6.e(i56.class, i56Var);
    }

    public static g56 l() {
        return (g56) zzb.j();
    }

    public static /* synthetic */ void m(i56 i56Var, int i) {
        i56Var.zzd |= 2;
        i56Var.zzf = i;
    }

    public static /* synthetic */ void n(i56 i56Var, int i) {
        i56Var.zzd |= 4;
        i56Var.zzg = i;
    }

    public static /* synthetic */ void o(i56 i56Var, int i) {
        i56Var.zzd |= 8;
        i56Var.zzh = i;
    }

    public static /* synthetic */ void p(i56 i56Var, int i) {
        i56Var.zze = i - 1;
        i56Var.zzd |= 1;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", jv5.d0, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new i56();
        }
        if (i2 == 4) {
            return new g56(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

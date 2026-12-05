package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u46 extends xf6 {
    private static final u46 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        u46 u46Var = new u46();
        zzb = u46Var;
        xf6.e(u46.class, u46Var);
    }

    public static s46 l() {
        return (s46) zzb.j();
    }

    public static /* synthetic */ void m(u46 u46Var, int i) {
        u46Var.zzd |= 2;
        u46Var.zzf = i;
    }

    public static /* synthetic */ void n(u46 u46Var, int i) {
        u46Var.zzd |= 4;
        u46Var.zzg = i;
    }

    public static /* synthetic */ void o(u46 u46Var, int i) {
        u46Var.zzd |= 8;
        u46Var.zzh = i;
    }

    public static /* synthetic */ void p(u46 u46Var, int i) {
        u46Var.zzd |= 16;
        u46Var.zzi = i;
    }

    public static /* synthetic */ void q(u46 u46Var, int i) {
        u46Var.zze = i - 1;
        u46Var.zzd |= 1;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", mv5.c0, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new u46();
        }
        if (i2 == 4) {
            return new s46(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

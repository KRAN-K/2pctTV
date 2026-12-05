package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eb6 extends xf6 {
    private static final eb6 zzb;
    private int zzd;
    private int zze;
    private gg6 zzf;
    private gg6 zzg;
    private int zzh;

    static {
        eb6 eb6Var = new eb6();
        zzb = eb6Var;
        xf6.e(eb6.class, eb6Var);
    }

    public eb6() {
        zh6 zh6Var = zh6.U;
        this.zzf = zh6Var;
        this.zzg = zh6Var;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", mv5.e0, "zzf", h96.class, "zzg", h96.class, "zzh"});
        }
        if (i2 == 3) {
            return new eb6();
        }
        if (i2 == 4) {
            return new g96(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

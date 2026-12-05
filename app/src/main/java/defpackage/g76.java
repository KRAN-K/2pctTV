package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g76 extends xf6 {
    private static final g76 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private bg6 zzg;
    private bg6 zzh;
    private gg6 zzi;
    private gg6 zzj;
    private int zzk;

    static {
        g76 g76Var = new g76();
        zzb = g76Var;
        xf6.e(g76.class, g76Var);
    }

    public g76() {
        yf6 yf6Var = yf6.U;
        this.zzg = yf6Var;
        this.zzh = yf6Var;
        zh6 zh6Var = zh6.U;
        this.zzi = zh6Var;
        this.zzj = zh6Var;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", mv5.V, "zzg", "zzh", "zzi", "zzj", "zzk", jv5.U});
        }
        if (i2 == 3) {
            return new g76();
        }
        if (i2 == 4) {
            return new ct5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

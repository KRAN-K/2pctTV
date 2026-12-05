package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class na6 extends xf6 {
    private static final na6 zzb;
    private int zzd;
    private String zze = "";
    private gg6 zzf;
    private gg6 zzg;
    private boolean zzh;

    static {
        na6 na6Var = new na6();
        zzb = na6Var;
        xf6.e(na6.class, na6Var);
    }

    public na6() {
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
            return new ai6(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", n76.class, "zzg", o66.class, "zzh"});
        }
        if (i2 == 3) {
            return new na6();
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

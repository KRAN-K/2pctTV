package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t36 extends xf6 {
    private static final t36 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private gg6 zzi;
    private gg6 zzj;
    private String zzk;

    static {
        t36 t36Var = new t36();
        zzb = t36Var;
        xf6.e(t36.class, t36Var);
    }

    public t36() {
        zh6 zh6Var = zh6.U;
        this.zzi = zh6Var;
        this.zzj = zh6Var;
        this.zzk = "";
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", df6.o0, "zzf", "zzg", jv5.U, "zzh", "zzi", h96.class, "zzj", h96.class, "zzk"});
        }
        if (i2 == 3) {
            return new t36();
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

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w86 extends xf6 {
    private static final w86 zzb;
    private int zzd;
    private long zze;
    private fg6 zzf;
    private fg6 zzg;

    static {
        w86 w86Var = new w86();
        zzb = w86Var;
        xf6.e(w86.class, w86Var);
    }

    public w86() {
        yg6 yg6Var = yg6.U;
        this.zzf = yg6Var;
        this.zzg = yg6Var;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new w86();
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

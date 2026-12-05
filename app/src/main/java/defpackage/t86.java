package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t86 extends xf6 {
    private static final t86 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        t86 t86Var = new t86();
        zzb = t86Var;
        xf6.e(t86.class, t86Var);
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006ဆ\u0005", new Object[]{"zzd", "zze", "zzf", mv5.X, "zzg", "zzh", "zzi", jv5.T, "zzj"});
        }
        if (i2 == 3) {
            return new t86();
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

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x66 extends xf6 {
    private static final x66 zzb;
    private int zzd;
    private boolean zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private t86 zzi;
    private int zzj;
    private boolean zzk;

    static {
        x66 x66Var = new x66();
        zzb = x66Var;
        xf6.e(x66.class, x66Var);
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005ဉ\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", jv5.U, "zzg", rv5.U, "zzh", v01.t0, "zzi", "zzj", mv5.U, "zzk"});
        }
        if (i2 == 3) {
            return new x66();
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

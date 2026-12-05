package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ba6 extends xf6 {
    private static final ba6 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ba6 ba6Var = new ba6();
        zzb = ba6Var;
        xf6.e(ba6.class, ba6Var);
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            mv5 mv5Var = mv5.Z;
            return new ai6(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", mv5Var, "zzf", mv5Var});
        }
        if (i2 == 3) {
            return new ba6();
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

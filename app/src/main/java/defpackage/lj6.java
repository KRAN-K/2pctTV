package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lj6 extends hb5 {
    public static final /* synthetic */ int a = 0;
    private static final lj6 zzb;
    private String zze = "";
    private qb5 zzf = oc5.U;

    static {
        lj6 lj6Var = new lj6();
        zzb = lj6Var;
        hb5.f(lj6.class, lj6Var);
    }

    public static lj6 m() {
        return zzb;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zze", "zzf", ji6.class});
        }
        if (i2 == 3) {
            return new lj6();
        }
        if (i2 == 4) {
            return new ld5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final qb5 n() {
        return this.zzf;
    }
}

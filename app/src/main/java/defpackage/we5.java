package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class we5 extends hb5 {
    private static final we5 zzb;
    private int zze;
    private long zzf;
    private String zzg = "";
    private va5 zzh = va5.S;

    static {
        we5 we5Var = new we5();
        zzb = we5Var;
        hb5.f(we5.class, we5Var);
    }

    public static we5 n() {
        return zzb;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new we5();
        }
        if (i2 == 4) {
            return new ld5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final long m() {
        return this.zzf;
    }

    public final boolean o() {
        return (this.zze & 1) != 0;
    }
}

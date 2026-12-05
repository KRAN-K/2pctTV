package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kj6 extends hb5 {
    private static final kj6 zzb;
    private String zze = "";
    private ii6 zzf;

    static {
        kj6 kj6Var = new kj6();
        zzb = kj6Var;
        hb5.f(kj6.class, kj6Var);
    }

    public static kj6 m() {
        return zzb;
    }

    public static kj6 n(va5 va5Var, bb5 bb5Var) {
        return (kj6) hb5.j(zzb, va5Var, bb5Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new kj6();
        }
        if (i2 == 4) {
            return new ld5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String o() {
        return this.zze;
    }

    public final boolean p() {
        return this.zzf != null;
    }
}

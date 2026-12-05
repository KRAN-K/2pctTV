package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ov5 extends hb5 {
    private static final ov5 zzb;
    private int zze;
    private kz5 zzf;
    private s76 zzg;

    static {
        ov5 ov5Var = new ov5();
        zzb = ov5Var;
        hb5.f(ov5.class, ov5Var);
    }

    public static ov5 m(byte[] bArr, bb5 bb5Var) {
        return (ov5) hb5.k(zzb, bArr, bb5Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ov5();
        }
        if (i2 == 4) {
            return new ld5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final kz5 n() {
        kz5 kz5Var = this.zzf;
        return kz5Var == null ? kz5.m() : kz5Var;
    }

    public final s76 o() {
        s76 s76Var = this.zzg;
        return s76Var == null ? s76.m() : s76Var;
    }

    public final boolean p() {
        return (this.zze & 1) != 0;
    }

    public final boolean q() {
        return (this.zze & 2) != 0;
    }
}

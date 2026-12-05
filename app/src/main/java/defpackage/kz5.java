package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kz5 extends hb5 {
    private static final kz5 zzb;
    private int zze;
    private int zzf = 2;

    static {
        kz5 kz5Var = new kz5();
        zzb = kz5Var;
        hb5.f(kz5.class, kz5Var);
    }

    public static kz5 m() {
        return zzb;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0001\u0001\u0000\u0001\u001b\u001b\u0001\u0000\u0000\u0000\u001bဌ\u0000", new Object[]{"zze", "zzf", le5.f});
        }
        if (i2 == 3) {
            return new kz5();
        }
        if (i2 == 4) {
            return new ld5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int n() {
        int i = this.zzf;
        int i2 = 1;
        if (i != 0) {
            if (i == 1) {
                i2 = 2;
            } else if (i != 2) {
                i2 = 4;
                if (i != 3) {
                    i2 = i != 4 ? 0 : 5;
                }
            } else {
                i2 = 3;
            }
        }
        if (i2 == 0) {
            return 3;
        }
        return i2;
    }
}

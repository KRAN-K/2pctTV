package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vg6 extends hb5 {
    private static final vg6 zzb;
    private int zze;
    private int zzf;
    private va5 zzg = va5.S;

    static {
        vg6 vg6Var = new vg6();
        zzb = vg6Var;
        hb5.f(vg6.class, vg6Var);
    }

    public static tg6 m() {
        return (tg6) zzb.h();
    }

    public static vg6 n() {
        return zzb;
    }

    public static void s(vg6 vg6Var) {
        vg6Var.zze = 2;
    }

    public static void t(vg6 vg6Var) {
        vg6Var.zzf = 3;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new vg6();
        }
        if (i2 == 4) {
            return new tg6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final va5 o() {
        return this.zzg;
    }

    public final int q() {
        int i = this.zze;
        int i2 = 2;
        if (i != 0) {
            if (i == 2) {
                i2 = 4;
            } else if (i == 3) {
                i2 = 5;
            } else if (i != 4) {
                i2 = i != 5 ? 0 : 7;
            } else {
                i2 = 6;
            }
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final int r() {
        int iG = m06.g(this.zzf);
        if (iG == 0) {
            return 1;
        }
        return iG;
    }
}

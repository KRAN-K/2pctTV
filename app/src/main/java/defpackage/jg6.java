package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jg6 extends hb5 {
    private static final jg6 zzb;
    private vg6 zze;
    private ag6 zzf;
    private int zzg;

    static {
        jg6 jg6Var = new jg6();
        zzb = jg6Var;
        hb5.f(jg6.class, jg6Var);
    }

    public static hg6 n() {
        return (hg6) zzb.h();
    }

    public static jg6 o() {
        return zzb;
    }

    public static void t(jg6 jg6Var, int i) {
        if (i == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        jg6Var.zzg = i - 2;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\f", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new jg6();
        }
        if (i2 == 4) {
            return new hg6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final ag6 m() {
        ag6 ag6Var = this.zzf;
        return ag6Var == null ? ag6.n() : ag6Var;
    }

    public final vg6 p() {
        vg6 vg6Var = this.zze;
        return vg6Var == null ? vg6.n() : vg6Var;
    }

    public final int s() {
        int i = this.zzg;
        int i2 = 2;
        if (i != 0) {
            if (i == 1) {
                i2 = 3;
            } else if (i != 2) {
                i2 = i != 3 ? 0 : 5;
            } else {
                i2 = 4;
            }
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xi6 extends hb5 {
    private static final xi6 zzb;
    private String zze = "";
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        xi6 xi6Var = new xi6();
        zzb = xi6Var;
        hb5.f(xi6.class, xi6Var);
    }

    public static vi6 m() {
        return (vi6) zzb.h();
    }

    public static /* synthetic */ void n(xi6 xi6Var, String str) {
        str.getClass();
        xi6Var.zze = str;
    }

    public static void q(xi6 xi6Var, int i) {
        if (i == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        xi6Var.zzf = i - 2;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new xi6();
        }
        if (i2 == 4) {
            return new vi6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

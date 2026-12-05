package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ii6 extends hb5 {
    private static final ii6 zzb;
    private String zze = "";
    private va5 zzf = va5.S;
    private int zzg;

    static {
        ii6 ii6Var = new ii6();
        zzb = ii6Var;
        hb5.f(ii6.class, ii6Var);
    }

    public static hi6 m() {
        return (hi6) zzb.h();
    }

    public static ii6 n() {
        return zzb;
    }

    public static /* synthetic */ void q(ii6 ii6Var, String str) {
        str.getClass();
        ii6Var.zze = str;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ii6();
        }
        if (i2 == 4) {
            return new hi6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final va5 o() {
        return this.zzf;
    }

    public final String p() {
        return this.zze;
    }

    public final int s() {
        int i = this.zzg;
        int i2 = 2;
        if (i != 0) {
            if (i == 1) {
                i2 = 3;
            } else if (i == 2) {
                i2 = 4;
            } else if (i != 3) {
                i2 = i != 4 ? 0 : 6;
            } else {
                i2 = 5;
            }
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }
}

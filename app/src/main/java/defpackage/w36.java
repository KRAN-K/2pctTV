package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w36 extends xf6 {
    private static final w36 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        w36 w36Var = new w36();
        zzb = w36Var;
        xf6.e(w36.class, w36Var);
    }

    public static u36 l() {
        return (u36) zzb.j();
    }

    public static /* synthetic */ void m(w36 w36Var, String str) {
        str.getClass();
        w36Var.zzd |= 1;
        w36Var.zze = str;
    }

    public static /* synthetic */ void n(w36 w36Var, String str) {
        str.getClass();
        w36Var.zzd |= 2;
        w36Var.zzf = str;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new w36();
        }
        if (i2 == 4) {
            return new u36(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

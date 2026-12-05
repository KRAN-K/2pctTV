package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kg6 extends rl5 {
    private static final kg6 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        kg6 kg6Var = new kg6();
        zzb = kg6Var;
        rl5.j(kg6.class, kg6Var);
    }

    public static if6 l() {
        return (if6) zzb.f();
    }

    public static /* synthetic */ void m(kg6 kg6Var, String str) {
        str.getClass();
        kg6Var.zzd |= 1;
        kg6Var.zze = str;
    }

    public static /* synthetic */ void n(kg6 kg6Var, String str) {
        kg6Var.zzd |= 2;
        kg6Var.zzf = str;
    }

    @Override // defpackage.rl5
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new jp5(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new kg6();
        }
        if (i2 == 4) {
            return new if6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gb6 extends xf6 {
    private static final gb6 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private gg6 zzg;
    private gg6 zzh;
    private int zzi;

    static {
        gb6 gb6Var = new gb6();
        zzb = gb6Var;
        xf6.e(gb6.class, gb6Var);
    }

    public gb6() {
        zh6 zh6Var = zh6.U;
        this.zzg = zh6Var;
        this.zzh = zh6Var;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", rv5.e0, "zzf", jv5.f0, "zzg", o66.class, "zzh", o66.class, "zzi", jv5.U});
        }
        if (i2 == 3) {
            return new gb6();
        }
        if (i2 == 4) {
            return new g96(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

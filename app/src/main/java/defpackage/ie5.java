package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ie5 extends hb5 {
    private static final ie5 zzb;
    private int zze;
    private va5 zzf;
    private va5 zzg;
    private va5 zzh;
    private va5 zzi;

    static {
        ie5 ie5Var = new ie5();
        zzb = ie5Var;
        hb5.f(ie5.class, ie5Var);
    }

    public ie5() {
        ua5 ua5Var = va5.S;
        this.zzf = ua5Var;
        this.zzg = ua5Var;
        this.zzh = ua5Var;
        this.zzi = ua5Var;
    }

    public static fe5 m() {
        return (fe5) zzb.h();
    }

    public static ie5 n(byte[] bArr, bb5 bb5Var) {
        return (ie5) hb5.k(zzb, bArr, bb5Var);
    }

    public static /* synthetic */ void s(ie5 ie5Var, ua5 ua5Var) {
        ie5Var.zze |= 1;
        ie5Var.zzf = ua5Var;
    }

    public static /* synthetic */ void t(ie5 ie5Var, ua5 ua5Var) {
        ie5Var.zze |= 2;
        ie5Var.zzg = ua5Var;
    }

    public static /* synthetic */ void u(ie5 ie5Var, ua5 ua5Var) {
        ie5Var.zze |= 4;
        ie5Var.zzh = ua5Var;
    }

    public static /* synthetic */ void v(ie5 ie5Var, ua5 ua5Var) {
        ie5Var.zze |= 8;
        ie5Var.zzi = ua5Var;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ie5();
        }
        if (i2 == 4) {
            return new fe5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final va5 o() {
        return this.zzf;
    }

    public final va5 p() {
        return this.zzg;
    }

    public final va5 q() {
        return this.zzi;
    }

    public final va5 r() {
        return this.zzh;
    }
}

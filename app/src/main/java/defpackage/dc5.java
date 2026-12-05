package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dc5 extends hb5 {
    private static final dc5 zzb;
    private int zze;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private long zzj = -1;
    private long zzk = -1;
    private long zzl = -1;
    private long zzm = -1;

    static {
        dc5 dc5Var = new dc5();
        zzb = dc5Var;
        hb5.f(dc5.class, dc5Var);
    }

    public static lb5 m() {
        return (lb5) zzb.h();
    }

    public static /* synthetic */ void n(dc5 dc5Var, long j) {
        dc5Var.zze |= 1;
        dc5Var.zzf = j;
    }

    public static /* synthetic */ void o(dc5 dc5Var, long j) {
        dc5Var.zze |= 4;
        dc5Var.zzh = j;
    }

    public static /* synthetic */ void p(dc5 dc5Var, long j) {
        dc5Var.zze |= 8;
        dc5Var.zzi = j;
    }

    public static /* synthetic */ void q(dc5 dc5Var, long j) {
        dc5Var.zze |= 16;
        dc5Var.zzj = j;
    }

    public static /* synthetic */ void r(dc5 dc5Var, long j) {
        dc5Var.zze |= 32;
        dc5Var.zzk = j;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new dc5();
        }
        if (i2 == 4) {
            return new lb5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

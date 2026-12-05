package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ya5 extends hb5 {
    private static final ya5 zzb;
    private int zze;
    private long zzu;
    private long zzv;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private long zzj = -1;
    private long zzk = -1;
    private int zzl = 1000;
    private long zzm = -1;
    private long zzn = -1;
    private long zzo = -1;
    private int zzp = 1000;
    private long zzq = -1;
    private long zzr = -1;
    private long zzs = -1;
    private long zzt = -1;
    private long zzw = -1;
    private long zzx = -1;
    private long zzy = -1;
    private long zzz = -1;

    static {
        ya5 ya5Var = new ya5();
        zzb = ya5Var;
        hb5.f(ya5.class, ya5Var);
    }

    public static /* synthetic */ void A(ya5 ya5Var, long j) {
        ya5Var.zze |= 16384;
        ya5Var.zzt = j;
    }

    public static /* synthetic */ void B(ya5 ya5Var, long j) {
        ya5Var.zze |= 32768;
        ya5Var.zzu = j;
    }

    public static /* synthetic */ void C(ya5 ya5Var, long j) {
        ya5Var.zze |= 65536;
        ya5Var.zzv = j;
    }

    public static /* synthetic */ void D(ya5 ya5Var, long j) {
        ya5Var.zze |= 131072;
        ya5Var.zzw = j;
    }

    public static /* synthetic */ void E(ya5 ya5Var, long j) {
        ya5Var.zze |= 262144;
        ya5Var.zzx = j;
    }

    public static /* synthetic */ void F(ya5 ya5Var, int i) {
        ya5Var.zzl = i - 1;
        ya5Var.zze |= 64;
    }

    public static /* synthetic */ void G(ya5 ya5Var, int i) {
        ya5Var.zzp = i - 1;
        ya5Var.zze |= 1024;
    }

    public static ka5 m() {
        return (ka5) zzb.h();
    }

    public static /* synthetic */ void n(ya5 ya5Var, long j) {
        ya5Var.zze |= 1;
        ya5Var.zzf = j;
    }

    public static /* synthetic */ void o(ya5 ya5Var, long j) {
        ya5Var.zze |= 2;
        ya5Var.zzg = j;
    }

    public static /* synthetic */ void p(ya5 ya5Var, long j) {
        ya5Var.zze |= 4;
        ya5Var.zzh = j;
    }

    public static /* synthetic */ void q(ya5 ya5Var, long j) {
        ya5Var.zze |= 8;
        ya5Var.zzi = j;
    }

    public static /* synthetic */ void r(ya5 ya5Var) {
        ya5Var.zze &= -9;
        ya5Var.zzi = -1L;
    }

    public static /* synthetic */ void s(ya5 ya5Var, long j) {
        ya5Var.zze |= 16;
        ya5Var.zzj = j;
    }

    public static /* synthetic */ void t(ya5 ya5Var, long j) {
        ya5Var.zze |= 32;
        ya5Var.zzk = j;
    }

    public static /* synthetic */ void u(ya5 ya5Var, long j) {
        ya5Var.zze |= 128;
        ya5Var.zzm = j;
    }

    public static /* synthetic */ void v(ya5 ya5Var, long j) {
        ya5Var.zze |= 256;
        ya5Var.zzn = j;
    }

    public static /* synthetic */ void w(ya5 ya5Var, long j) {
        ya5Var.zze |= 512;
        ya5Var.zzo = j;
    }

    public static /* synthetic */ void x(ya5 ya5Var, long j) {
        ya5Var.zze |= 2048;
        ya5Var.zzq = j;
    }

    public static /* synthetic */ void y(ya5 ya5Var, long j) {
        ya5Var.zze |= 4096;
        ya5Var.zzr = j;
    }

    public static /* synthetic */ void z(ya5 ya5Var, long j) {
        ya5Var.zze |= 8192;
        ya5Var.zzs = j;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            le5 le5Var = le5.c;
            return new pc5(zzb, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဌ\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000bဌ\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", le5Var, "zzm", "zzn", "zzo", "zzp", le5Var, "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz"});
        }
        if (i2 == 3) {
            return new ya5();
        }
        if (i2 == 4) {
            return new ka5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

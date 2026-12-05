package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b46 extends xf6 {
    private static final b46 zzb;
    private int zzd;
    private o66 zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private ba6 zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        b46 b46Var = new b46();
        zzb = b46Var;
        xf6.e(b46.class, b46Var);
    }

    public static z36 l() {
        return (z36) zzb.j();
    }

    public static z36 m(b46 b46Var) {
        vf6 vf6VarJ = zzb.j();
        xf6 xf6Var = vf6VarJ.R;
        if (!xf6Var.equals(b46Var)) {
            if (!vf6VarJ.S.g()) {
                xf6 xf6Var2 = (xf6) xf6Var.h(4, null);
                xh6.c.a(xf6Var2.getClass()).b(xf6Var2, vf6VarJ.S);
                vf6VarJ.S = xf6Var2;
            }
            xf6 xf6Var3 = vf6VarJ.S;
            xh6.c.a(xf6Var3.getClass()).b(xf6Var3, b46Var);
        }
        return (z36) vf6VarJ;
    }

    public static b46 n() {
        return zzb;
    }

    public static /* synthetic */ void o(b46 b46Var, o66 o66Var) {
        b46Var.zze = o66Var;
        b46Var.zzd |= 1;
    }

    public static /* synthetic */ void p(b46 b46Var, boolean z) {
        b46Var.zzd |= 2;
        b46Var.zzf = z;
    }

    public static /* synthetic */ void q(b46 b46Var, long j) {
        b46Var.zzd |= 4;
        b46Var.zzg = j;
    }

    public static /* synthetic */ void r(b46 b46Var, int i) {
        b46Var.zzd |= 64;
        b46Var.zzk = i;
    }

    public static /* synthetic */ void s(b46 b46Var, int i) {
        b46Var.zzd |= 128;
        b46Var.zzl = i;
    }

    public static /* synthetic */ void t(b46 b46Var, int i) {
        b46Var.zzd |= 1024;
        b46Var.zzo = i;
    }

    public static /* synthetic */ void u(b46 b46Var, boolean z) {
        b46Var.zzd |= 2048;
        b46Var.zzp = z;
    }

    public static /* synthetic */ void v(b46 b46Var, int i) {
        b46Var.zzd |= 4096;
        b46Var.zzq = i;
    }

    public static /* synthetic */ void w(b46 b46Var, int i) {
        b46Var.zzd |= 8192;
        b46Var.zzr = i;
    }

    public static /* synthetic */ void x(b46 b46Var, boolean z) {
        b46Var.zzd |= 16384;
        b46Var.zzs = z;
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", df6.p0, "zzj", v01.s0, "zzk", "zzl", "zzm", "zzn", mv5.U, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new b46();
        }
        if (i2 == 4) {
            return new z36(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tp5 extends hb5 {
    private static final tp5 zzb;
    private int zze;
    private long zzg;
    private long zzk;
    private long zzl;
    private long zzn;
    private int zzr;
    private String zzf = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzm = "";
    private String zzo = "";
    private String zzp = "";
    private qb5 zzq = oc5.U;

    static {
        tp5 tp5Var = new tp5();
        zzb = tp5Var;
        hb5.f(tp5.class, tp5Var);
    }

    public static dg5 m() {
        return (dg5) zzb.h();
    }

    public static /* synthetic */ void n(tp5 tp5Var, long j) {
        tp5Var.zze |= 2;
        tp5Var.zzg = j;
    }

    public static /* synthetic */ void o(tp5 tp5Var, String str) {
        str.getClass();
        tp5Var.zze |= 4;
        tp5Var.zzh = str;
    }

    public static /* synthetic */ void p(tp5 tp5Var, String str) {
        tp5Var.zze |= 8;
        tp5Var.zzi = str;
    }

    public static /* synthetic */ void q(tp5 tp5Var, String str) {
        tp5Var.zze |= 16;
        tp5Var.zzj = str;
    }

    public static /* synthetic */ void r(tp5 tp5Var, String str) {
        str.getClass();
        tp5Var.zze |= 1;
        tp5Var.zzf = str;
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\rဌ\u000b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", tk5.class, "zzr", le5.e});
        }
        if (i2 == 3) {
            return new tp5();
        }
        if (i2 == 4) {
            return new dg5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gi6 extends hb5 {
    private static final gi6 zzb;
    private String zze = "";
    private va5 zzf = va5.S;
    private int zzg;

    static {
        gi6 gi6Var = new gi6();
        zzb = gi6Var;
        hb5.f(gi6.class, gi6Var);
    }

    public static fi6 m() {
        return (fi6) zzb.h();
    }

    public static gi6 o() {
        return zzb;
    }

    public static /* synthetic */ void r(gi6 gi6Var, String str) {
        str.getClass();
        gi6Var.zze = str;
    }

    public static void t(gi6 gi6Var, int i) {
        int i2;
        if (i == 6) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        switch (i) {
            case 1:
                i2 = 0;
                break;
            case 2:
                i2 = 1;
                break;
            case 3:
                i2 = 2;
                break;
            case 4:
                i2 = 3;
                break;
            case 5:
                i2 = 4;
                break;
            case 6:
                i2 = -1;
                break;
            default:
                throw null;
        }
        gi6Var.zzg = i2;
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
            return new gi6();
        }
        if (i2 == 4) {
            return new fi6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0014 A[PHI: r2
  0x0014: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:5:0x0006, B:9:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    public final int n() {
        int i = this.zzg;
        int i2 = 1;
        if (i != 0) {
            int i3 = 2;
            if (i != 1) {
                i2 = 3;
                if (i != 2) {
                    i3 = 4;
                    if (i != 3) {
                        i2 = i != 4 ? 0 : 5;
                    } else {
                        i2 = i3;
                    }
                }
            } else {
                i2 = i3;
            }
        }
        if (i2 == 0) {
            return 6;
        }
        return i2;
    }

    public final va5 p() {
        return this.zzf;
    }

    public final String q() {
        return this.zze;
    }
}

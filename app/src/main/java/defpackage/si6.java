package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class si6 extends hb5 {
    private static final si6 zzb;
    private int zze;
    private qb5 zzf = oc5.U;

    static {
        si6 si6Var = new si6();
        zzb = si6Var;
        hb5.f(si6.class, si6Var);
    }

    public static ki6 o() {
        return (ki6) zzb.h();
    }

    public static si6 p(byte[] bArr, bb5 bb5Var) {
        return (si6) hb5.k(zzb, bArr, bb5Var);
    }

    public static void s(si6 si6Var, qi6 qi6Var) {
        qb5 qb5Var = si6Var.zzf;
        if (!((ra5) qb5Var).R) {
            si6Var.zzf = hb5.d(qb5Var);
        }
        si6Var.zzf.add(qi6Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zze", "zzf", qi6.class});
        }
        if (i2 == 3) {
            return new si6();
        }
        if (i2 == 4) {
            return new ki6(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int m() {
        return this.zzf.size();
    }

    public final int n() {
        return this.zze;
    }

    public final qb5 q() {
        return this.zzf;
    }
}

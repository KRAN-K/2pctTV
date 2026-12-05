package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wf6 extends hb5 {
    private static final wf6 zzb;

    static {
        wf6 wf6Var = new wf6();
        zzb = wf6Var;
        hb5.f(wf6.class, wf6Var);
    }

    public static wf6 m() {
        return zzb;
    }

    public static wf6 n(va5 va5Var, bb5 bb5Var) {
        return (wf6) hb5.j(zzb, va5Var, bb5Var);
    }

    @Override // defpackage.hb5
    public final Object l(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pc5(zzb, "\u0000\u0000", null);
        }
        if (i2 == 3) {
            return new wf6();
        }
        if (i2 == 4) {
            return new ld5(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

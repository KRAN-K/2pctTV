package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k73 extends qb4 {
    public static final Object f = new Object();
    public final tc2 a;
    public final boolean b;
    public final boolean c;
    public final nc2 d;
    public final long e;

    public k73(l73 l73Var) {
        this.a = l73Var.u();
        this.b = l73Var.f0();
        this.c = l73Var.y0();
        this.d = l73Var.R0() ? nc2.f : null;
        this.e = lw4.Q(l73Var.A());
    }

    @Override // defpackage.qb4
    public final int getIndexOfPeriod(Object obj) {
        return f.equals(obj) ? 0 : -1;
    }

    @Override // defpackage.qb4
    public final nb4 getPeriod(int i, nb4 nb4Var, boolean z) {
        nb4Var.getClass();
        d7 d7Var = d7.g;
        Object obj = f;
        nb4Var.g(obj, obj, 0, this.e, 0L, d7Var, false);
        return nb4Var;
    }

    @Override // defpackage.qb4
    public final int getPeriodCount() {
        return 1;
    }

    @Override // defpackage.qb4
    public final Object getUidOfPeriod(int i) {
        return f;
    }

    @Override // defpackage.qb4
    public final pb4 getWindow(int i, pb4 pb4Var, long j) {
        pb4Var.b(f, this.a, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.b, this.c, this.d, 0L, this.e, 0, 0, 0L);
        return pb4Var;
    }

    @Override // defpackage.qb4
    public final int getWindowCount() {
        return 1;
    }
}

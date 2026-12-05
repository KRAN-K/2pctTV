package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v82 extends qb4 {
    public final tc2 a;

    public v82(tc2 tc2Var) {
        this.a = tc2Var;
    }

    @Override // defpackage.qb4
    public final int getIndexOfPeriod(Object obj) {
        return obj == u82.c ? 0 : -1;
    }

    @Override // defpackage.qb4
    public final nb4 getPeriod(int i, nb4 nb4Var, boolean z) {
        nb4Var.g(z ? 0 : null, z ? u82.c : null, 0, -9223372036854775807L, 0L, d7.g, true);
        return nb4Var;
    }

    @Override // defpackage.qb4
    public final int getPeriodCount() {
        return 1;
    }

    @Override // defpackage.qb4
    public final Object getUidOfPeriod(int i) {
        return u82.c;
    }

    @Override // defpackage.qb4
    public final pb4 getWindow(int i, pb4 pb4Var, long j) {
        pb4Var.b(pb4.q, this.a, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
        pb4Var.k = true;
        return pb4Var;
    }

    @Override // defpackage.qb4
    public final int getWindowCount() {
        return 1;
    }
}

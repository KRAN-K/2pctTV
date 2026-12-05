package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ub0 extends zc1 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;

    public ub0(qb4 qb4Var, long j, long j2) throws vb0 {
        super(qb4Var);
        boolean z = false;
        if (qb4Var.getPeriodCount() != 1) {
            throw new vb0(0);
        }
        pb4 window = qb4Var.getWindow(0, new pb4());
        long jMax = Math.max(0L, j);
        if (!window.k && jMax != 0 && !window.h) {
            throw new vb0(1);
        }
        long jMax2 = j2 == Long.MIN_VALUE ? window.m : Math.max(0L, j2);
        long j3 = window.m;
        if (j3 != -9223372036854775807L) {
            jMax2 = jMax2 > j3 ? j3 : jMax2;
            if (jMax > jMax2) {
                throw new vb0(2);
            }
        }
        this.a = jMax;
        this.b = jMax2;
        this.c = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
        if (window.i && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
            z = true;
        }
        this.d = z;
    }

    @Override // defpackage.zc1, defpackage.qb4
    public final nb4 getPeriod(int i, nb4 nb4Var, boolean z) {
        this.timeline.getPeriod(0, nb4Var, z);
        long j = nb4Var.e - this.a;
        long j2 = this.c;
        nb4Var.g(nb4Var.a, nb4Var.b, 0, j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L, j, d7.g, false);
        return nb4Var;
    }

    @Override // defpackage.zc1, defpackage.qb4
    public final pb4 getWindow(int i, pb4 pb4Var, long j) {
        this.timeline.getWindow(0, pb4Var, 0L);
        long j2 = pb4Var.p;
        long j3 = this.a;
        pb4Var.p = j2 + j3;
        pb4Var.m = this.c;
        pb4Var.i = this.d;
        long j4 = pb4Var.l;
        if (j4 != -9223372036854775807L) {
            long jMax = Math.max(j4, j3);
            pb4Var.l = jMax;
            long j5 = this.b;
            if (j5 != -9223372036854775807L) {
                jMax = Math.min(jMax, j5);
            }
            pb4Var.l = jMax - j3;
        }
        long jE0 = lw4.e0(j3);
        long j6 = pb4Var.e;
        if (j6 != -9223372036854775807L) {
            pb4Var.e = j6 + jE0;
        }
        long j7 = pb4Var.f;
        if (j7 != -9223372036854775807L) {
            pb4Var.f = j7 + jE0;
        }
        return pb4Var;
    }
}

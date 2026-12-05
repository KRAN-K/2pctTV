package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vs3 extends zc1 {
    public final /* synthetic */ int a = 2;
    public final Object b;

    public vs3(qb4 qb4Var, tc2 tc2Var) {
        super(qb4Var);
        this.b = tc2Var;
    }

    @Override // defpackage.zc1, defpackage.qb4
    public nb4 getPeriod(int i, nb4 nb4Var, boolean z) {
        switch (this.a) {
            case 0:
                super.getPeriod(i, nb4Var, true);
                ut1 ut1Var = (ut1) this.b;
                d7 d7Var = (d7) ut1Var.get(nb4Var.b);
                d7Var.getClass();
                long j = nb4Var.d;
                long jF = j == -9223372036854775807L ? d7Var.d : r66.f(j, -1, d7Var);
                nb4 nb4Var2 = new nb4();
                long jF2 = 0;
                for (int i2 = 0; i2 < i + 1; i2++) {
                    this.timeline.getPeriod(i2, nb4Var2, true);
                    d7 d7Var2 = (d7) ut1Var.get(nb4Var2.b);
                    d7Var2.getClass();
                    if (i2 == 0) {
                        jF2 = -r66.f(-nb4Var2.e, -1, d7Var2);
                    }
                    if (i2 != i) {
                        jF2 = r66.f(nb4Var2.d, -1, d7Var2) + jF2;
                    }
                }
                nb4Var.g(nb4Var.a, nb4Var.b, nb4Var.c, jF, jF2, d7Var, nb4Var.f);
                return nb4Var;
            case 1:
                this.timeline.getPeriod(i, nb4Var, z);
                long j2 = nb4Var.d;
                if (j2 == -9223372036854775807L) {
                    j2 = ((d7) this.b).d;
                }
                nb4Var.g(nb4Var.a, nb4Var.b, nb4Var.c, j2, nb4Var.e, (d7) this.b, nb4Var.f);
                return nb4Var;
            case 2:
                nb4 period = super.getPeriod(i, nb4Var, z);
                if (getWindow(period.c, (pb4) this.b).a()) {
                    period.g(nb4Var.a, nb4Var.b, nb4Var.c, nb4Var.d, nb4Var.e, d7.g, true);
                    return period;
                }
                period.f = true;
                return period;
            default:
                return super.getPeriod(i, nb4Var, z);
        }
    }

    @Override // defpackage.zc1, defpackage.qb4
    public pb4 getWindow(int i, pb4 pb4Var, long j) {
        switch (this.a) {
            case 0:
                super.getWindow(i, pb4Var, j);
                nb4 nb4Var = new nb4();
                getPeriod(pb4Var.n, nb4Var, true);
                Object obj = nb4Var.b;
                obj.getClass();
                ut1 ut1Var = (ut1) this.b;
                d7 d7Var = (d7) ut1Var.get(obj);
                d7Var.getClass();
                long jF = r66.f(pb4Var.p, -1, d7Var);
                if (pb4Var.m == -9223372036854775807L) {
                    long j2 = d7Var.d;
                    if (j2 != -9223372036854775807L) {
                        pb4Var.m = j2 - jF;
                    }
                } else {
                    nb4 period = super.getPeriod(pb4Var.o, nb4Var, true);
                    long j3 = period.e;
                    d7 d7Var2 = (d7) ut1Var.get(period.b);
                    d7Var2.getClass();
                    nb4 period2 = getPeriod(pb4Var.o, nb4Var);
                    pb4Var.m = period2.e + r66.f(pb4Var.m - j3, -1, d7Var2);
                }
                pb4Var.p = jF;
                return pb4Var;
            case 3:
                super.getWindow(i, pb4Var, j);
                tc2 tc2Var = (tc2) this.b;
                pb4Var.c = tc2Var;
                oc2 oc2Var = tc2Var.b;
                pb4Var.getClass();
                return pb4Var;
            default:
                return super.getWindow(i, pb4Var, j);
        }
    }

    public vs3(qb4 qb4Var, d7 d7Var) {
        super(qb4Var);
        r26.g(qb4Var.getPeriodCount() == 1);
        r26.g(qb4Var.getWindowCount() == 1);
        this.b = d7Var;
    }

    public vs3(qb4 qb4Var) {
        super(qb4Var);
        this.b = new pb4();
    }

    public vs3(qb4 qb4Var, ut1 ut1Var) {
        super(qb4Var);
        r26.g(qb4Var.getWindowCount() == 1);
        nb4 nb4Var = new nb4();
        for (int i = 0; i < qb4Var.getPeriodCount(); i++) {
            qb4Var.getPeriod(i, nb4Var, true);
            Object obj = nb4Var.b;
            obj.getClass();
            r26.g(ut1Var.containsKey(obj));
        }
        this.b = ut1Var;
    }
}

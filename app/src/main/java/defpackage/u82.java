package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u82 extends zc1 {
    public static final Object c = new Object();
    public final Object a;
    public final Object b;

    public u82(qb4 qb4Var, Object obj, Object obj2) {
        super(qb4Var);
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.zc1, defpackage.qb4
    public final int getIndexOfPeriod(Object obj) {
        Object obj2;
        qb4 qb4Var = this.timeline;
        if (c.equals(obj) && (obj2 = this.b) != null) {
            obj = obj2;
        }
        return qb4Var.getIndexOfPeriod(obj);
    }

    @Override // defpackage.zc1, defpackage.qb4
    public final nb4 getPeriod(int i, nb4 nb4Var, boolean z) {
        this.timeline.getPeriod(i, nb4Var, z);
        if (lw4.a(nb4Var.b, this.b) && z) {
            nb4Var.b = c;
        }
        return nb4Var;
    }

    @Override // defpackage.zc1, defpackage.qb4
    public final Object getUidOfPeriod(int i) {
        Object uidOfPeriod = this.timeline.getUidOfPeriod(i);
        return lw4.a(uidOfPeriod, this.b) ? c : uidOfPeriod;
    }

    @Override // defpackage.zc1, defpackage.qb4
    public final pb4 getWindow(int i, pb4 pb4Var, long j) {
        this.timeline.getWindow(i, pb4Var, j);
        if (lw4.a(pb4Var.a, this.a)) {
            pb4Var.a = pb4.q;
        }
        return pb4Var;
    }
}

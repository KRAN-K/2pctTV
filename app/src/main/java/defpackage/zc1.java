package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zc1 extends qb4 {
    protected final qb4 timeline;

    public zc1(qb4 qb4Var) {
        this.timeline = qb4Var;
    }

    @Override // defpackage.qb4
    public int getFirstWindowIndex(boolean z) {
        return this.timeline.getFirstWindowIndex(z);
    }

    @Override // defpackage.qb4
    public int getIndexOfPeriod(Object obj) {
        return this.timeline.getIndexOfPeriod(obj);
    }

    @Override // defpackage.qb4
    public int getLastWindowIndex(boolean z) {
        return this.timeline.getLastWindowIndex(z);
    }

    @Override // defpackage.qb4
    public int getNextWindowIndex(int i, int i2, boolean z) {
        return this.timeline.getNextWindowIndex(i, i2, z);
    }

    @Override // defpackage.qb4
    public nb4 getPeriod(int i, nb4 nb4Var, boolean z) {
        return this.timeline.getPeriod(i, nb4Var, z);
    }

    @Override // defpackage.qb4
    public int getPeriodCount() {
        return this.timeline.getPeriodCount();
    }

    @Override // defpackage.qb4
    public int getPreviousWindowIndex(int i, int i2, boolean z) {
        return this.timeline.getPreviousWindowIndex(i, i2, z);
    }

    @Override // defpackage.qb4
    public Object getUidOfPeriod(int i) {
        return this.timeline.getUidOfPeriod(i);
    }

    @Override // defpackage.qb4
    public pb4 getWindow(int i, pb4 pb4Var, long j) {
        return this.timeline.getWindow(i, pb4Var, j);
    }

    @Override // defpackage.qb4
    public int getWindowCount() {
        return this.timeline.getWindowCount();
    }
}

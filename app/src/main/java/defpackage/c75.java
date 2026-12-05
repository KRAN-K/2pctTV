package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class c75 extends lf0 {
    public final cj2 R;

    public c75(cj2 cj2Var) {
        this.R = cj2Var;
    }

    @Override // defpackage.cj2
    public final qb4 getInitialTimeline() {
        return this.R.getInitialTimeline();
    }

    @Override // defpackage.cj2
    public final tc2 getMediaItem() {
        return this.R.getMediaItem();
    }

    @Override // defpackage.lf0
    public final aj2 getMediaPeriodIdForChildMediaPeriodId(Object obj, aj2 aj2Var) {
        return h(aj2Var);
    }

    @Override // defpackage.lf0
    public final long getMediaTimeForChildMediaTime(Object obj, long j, aj2 aj2Var) {
        return j;
    }

    @Override // defpackage.lf0
    public final int getWindowIndexForChildWindowIndex(Object obj, int i) {
        return i;
    }

    @Override // defpackage.cj2
    public final boolean isSingleWindow() {
        return this.R.isSingleWindow();
    }

    public abstract void l(qb4 qb4Var);

    public void n() {
        prepareChildSource(null, this.R);
    }

    @Override // defpackage.lf0
    public final void onChildSourceInfoRefreshed(Object obj, cj2 cj2Var, qb4 qb4Var) {
        l(qb4Var);
    }

    @Override // defpackage.lf0, defpackage.fs
    public final void prepareSourceInternal(pj4 pj4Var) {
        super.prepareSourceInternal(pj4Var);
        n();
    }

    @Override // defpackage.cj2
    public void updateMediaItem(tc2 tc2Var) {
        this.R.updateMediaItem(tc2Var);
    }

    public aj2 h(aj2 aj2Var) {
        return aj2Var;
    }
}

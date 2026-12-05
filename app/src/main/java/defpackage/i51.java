package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i51 extends j51 {
    public final ub4 T;

    public i51(long j, ub4 ub4Var) {
        super(j);
        this.T = ub4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.T.run();
    }

    @Override // defpackage.j51
    public final String toString() {
        return super.toString() + this.T;
    }
}

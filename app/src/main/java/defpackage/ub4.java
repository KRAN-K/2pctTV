package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ub4 extends qp3 implements Runnable {
    public final long V;

    public ub4(long j, vb4 vb4Var) {
        super(vb4Var, vb4Var.getContext());
        this.V = j;
    }

    @Override // defpackage.nx1
    public final String T() {
        return super.T() + "(timeMillis=" + this.V + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        x86.b(this.T);
        u(new tb4("Timed out waiting for " + this.V + " ms", this));
    }
}

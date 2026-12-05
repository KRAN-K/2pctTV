package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jx1 extends f40 {
    public final nx1 Z;

    public jx1(qj0 qj0Var, nx1 nx1Var) {
        super(1, qj0Var);
        this.Z = nx1Var;
    }

    @Override // defpackage.f40
    public final String A() {
        return "AwaitContinuation";
    }

    @Override // defpackage.f40
    public final Throwable s(nx1 nx1Var) {
        Throwable thC;
        Object objI = this.Z.I();
        if (!(objI instanceof lx1) || (thC = ((lx1) objI).c()) == null) {
            return objI instanceof ie0 ? ((ie0) objI).a : nx1Var.n();
        }
        return thC;
    }
}

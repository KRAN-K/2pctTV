package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nu4 extends qp3 {
    public final ThreadLocal V;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public nu4(qj0 qj0Var, kk0 kk0Var) {
        ou4 ou4Var = ou4.R;
        super(qj0Var, kk0Var.K(ou4Var) == null ? kk0Var.J(ou4Var) : kk0Var);
        this.V = new ThreadLocal();
        if (qj0Var.getContext().K(oi1.W) instanceof mk0) {
            return;
        }
        Object objD = nk5.d(kk0Var, null);
        nk5.c(kk0Var, objD);
        g0(kk0Var, objD);
    }

    public final boolean f0() {
        boolean z = this.threadLocalIsSet && this.V.get() == null;
        this.V.remove();
        return !z;
    }

    public final void g0(kk0 kk0Var, Object obj) {
        this.threadLocalIsSet = true;
        this.V.set(new qw2(kk0Var, obj));
    }

    @Override // defpackage.qp3, defpackage.nx1
    public final void s(Object obj) {
        if (this.threadLocalIsSet) {
            qw2 qw2Var = (qw2) this.V.get();
            if (qw2Var != null) {
                nk5.c((kk0) qw2Var.R, qw2Var.S);
            }
            this.V.remove();
        }
        Object objB = e76.b(obj);
        qj0 qj0Var = this.U;
        kk0 context = qj0Var.getContext();
        Object objD = nk5.d(context, null);
        nu4 nu4VarD = objD != nk5.R ? a86.d(qj0Var, context, objD) : null;
        try {
            this.U.resumeWith(objB);
        } finally {
            if (nu4VarD == null || nu4VarD.f0()) {
                nk5.c(context, objD);
            }
        }
    }
}

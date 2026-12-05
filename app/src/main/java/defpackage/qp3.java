package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class qp3 extends b0 implements uk0 {
    public final qj0 U;

    public qp3(qj0 qj0Var, kk0 kk0Var) {
        super(kk0Var, true);
        this.U = qj0Var;
    }

    @Override // defpackage.nx1
    public final boolean R() {
        return true;
    }

    @Override // defpackage.uk0
    public final uk0 getCallerFrame() {
        qj0 qj0Var = this.U;
        if (qj0Var instanceof uk0) {
            return (uk0) qj0Var;
        }
        return null;
    }

    @Override // defpackage.nx1
    public void p(Object obj) {
        e65.c(e76.b(obj), bv2.d(this.U));
    }

    @Override // defpackage.nx1
    public void s(Object obj) {
        this.U.resumeWith(e76.b(obj));
    }
}

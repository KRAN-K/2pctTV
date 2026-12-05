package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kx1 extends ix1 {
    public final nx1 V;
    public final lx1 W;
    public final b90 X;
    public final Object Y;

    public kx1(nx1 nx1Var, lx1 lx1Var, b90 b90Var, Object obj) {
        this.V = nx1Var;
        this.W = lx1Var;
        this.X = b90Var;
        this.Y = obj;
    }

    @Override // defpackage.sv1
    public final void b(Throwable th) {
        b90 b90VarU = nx1.U(this.X);
        nx1 nx1Var = this.V;
        lx1 lx1Var = this.W;
        Object obj = this.Y;
        if (b90VarU != null) {
            while (qw4.d(b90VarU.V, new kx1(nx1Var, lx1Var, b90VarU, obj), 1) == wq2.R) {
                b90VarU = nx1.U(b90VarU);
                if (b90VarU == null) {
                }
            }
            return;
        }
        nx1Var.p(nx1Var.D(lx1Var, obj));
    }
}

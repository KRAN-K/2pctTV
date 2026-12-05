package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mr0 implements oa2 {
    public final wf2 R;
    public final n71 S;
    public ms T;
    public oa2 U;
    public boolean V = true;
    public boolean W;

    public mr0(n71 n71Var, yb0 yb0Var) {
        this.S = n71Var;
        this.R = new wf2(yb0Var);
    }

    @Override // defpackage.oa2
    public final void b(gz2 gz2Var) {
        oa2 oa2Var = this.U;
        if (oa2Var != null) {
            oa2Var.b(gz2Var);
            gz2Var = this.U.j();
        }
        this.R.b(gz2Var);
    }

    @Override // defpackage.oa2
    public final gz2 j() {
        oa2 oa2Var = this.U;
        return oa2Var != null ? oa2Var.j() : (gz2) this.R.V;
    }

    @Override // defpackage.oa2
    public final long k() {
        if (this.V) {
            return this.R.k();
        }
        oa2 oa2Var = this.U;
        oa2Var.getClass();
        return oa2Var.k();
    }

    @Override // defpackage.oa2
    public final boolean l() {
        if (this.V) {
            this.R.getClass();
            return false;
        }
        oa2 oa2Var = this.U;
        oa2Var.getClass();
        return oa2Var.l();
    }
}

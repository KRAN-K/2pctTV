package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sk4 implements zs4 {
    public final gt4 R;
    public final boolean S;
    public final hy1 T;

    public sk4(hy1 hy1Var, gt4 gt4Var, boolean z) {
        this.T = hy1Var;
        this.R = gt4Var;
        this.S = z;
    }

    @Override // defpackage.zs4
    public final ys4 a(jj jjVar, gt4 gt4Var) {
        gt4 gt4Var2 = this.R;
        if (gt4Var2 == null) {
            gt4Var.getRawType();
            throw null;
        }
        if (gt4Var2.equals(gt4Var) || (this.S && gt4Var2.getType() == gt4Var.getRawType())) {
            return new tk4(this.T, jjVar, gt4Var, this, true);
        }
        return null;
    }
}

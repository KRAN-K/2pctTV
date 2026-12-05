package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vj3 implements z22 {
    public final /* synthetic */ q22 R;
    public final /* synthetic */ yh3 S;
    public final /* synthetic */ sk0 T;
    public final /* synthetic */ q22 U;
    public final /* synthetic */ f40 V;
    public final /* synthetic */ jo2 W;
    public final /* synthetic */ v54 X;

    /* JADX WARN: Multi-variable type inference failed */
    public vj3(q22 q22Var, yh3 yh3Var, sk0 sk0Var, q22 q22Var2, f40 f40Var, jo2 jo2Var, rf1 rf1Var) {
        this.R = q22Var;
        this.S = yh3Var;
        this.T = sk0Var;
        this.U = q22Var2;
        this.V = f40Var;
        this.W = jo2Var;
        this.X = (v54) rf1Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [rf1, v54] */
    @Override // defpackage.z22
    public final void d(d32 d32Var, q22 q22Var) {
        q22 q22Var2 = this.R;
        yh3 yh3Var = this.S;
        if (q22Var == q22Var2) {
            yh3Var.R = l46.c(this.T, null, new q3(this.W, (rf1) this.X, (qj0) null), 3);
            return;
        }
        if (q22Var == this.U) {
            dx1 dx1Var = (dx1) yh3Var.R;
            if (dx1Var != null) {
                dx1Var.d(null);
            }
            yh3Var.R = null;
        }
        if (q22Var == q22.ON_DESTROY) {
            this.V.resumeWith(pu4.a);
        }
    }
}

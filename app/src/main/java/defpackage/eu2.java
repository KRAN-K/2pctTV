package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eu2 implements z22, d40 {
    public final f32 R;
    public final yt2 S;
    public fu2 T;
    public final /* synthetic */ hu2 U;

    public eu2(hu2 hu2Var, f32 f32Var, yt2 yt2Var) {
        xv1.f(yt2Var, "onBackPressedCallback");
        this.U = hu2Var;
        this.R = f32Var;
        this.S = yt2Var;
        f32Var.a(this);
    }

    @Override // defpackage.d40
    public final void cancel() {
        this.R.f(this);
        this.S.b.remove(this);
        fu2 fu2Var = this.T;
        if (fu2Var != null) {
            fu2Var.cancel();
        }
        this.T = null;
    }

    @Override // defpackage.z22
    public final void d(d32 d32Var, q22 q22Var) {
        if (q22Var == q22.ON_START) {
            this.T = this.U.b(this.S);
            return;
        }
        if (q22Var != q22.ON_STOP) {
            if (q22Var == q22.ON_DESTROY) {
                cancel();
            }
        } else {
            fu2 fu2Var = this.T;
            if (fu2Var != null) {
                fu2Var.cancel();
            }
        }
    }
}

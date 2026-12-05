package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w22 implements z22, sk0 {
    public final f32 R;
    public final kk0 S;

    public w22(f32 f32Var, kk0 kk0Var) {
        dx1 dx1Var;
        xv1.f(kk0Var, "coroutineContext");
        this.R = f32Var;
        this.S = kk0Var;
        if (f32Var.d != r22.R || (dx1Var = (dx1) kk0Var.K(df6.Y)) == null) {
            return;
        }
        dx1Var.d(null);
    }

    @Override // defpackage.z22
    public final void d(d32 d32Var, q22 q22Var) {
        f32 f32Var = this.R;
        if (f32Var.d.compareTo(r22.R) <= 0) {
            f32Var.f(this);
            dx1 dx1Var = (dx1) this.S.K(df6.Y);
            if (dx1Var != null) {
                dx1Var.d(null);
            }
        }
    }

    @Override // defpackage.sk0
    public final kk0 g() {
        return this.S;
    }
}

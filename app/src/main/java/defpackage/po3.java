package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class po3 implements z22, AutoCloseable {
    public final String R;
    public final oo3 S;
    public boolean T;

    public po3(String str, oo3 oo3Var) {
        this.R = str;
        this.S = oo3Var;
    }

    public final void a(t65 t65Var, f32 f32Var) {
        xv1.f(t65Var, "registry");
        xv1.f(f32Var, "lifecycle");
        if (this.T) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.T = true;
        f32Var.a(this);
        t65Var.p(this.R, (md1) this.S.a.W);
    }

    @Override // defpackage.z22
    public final void d(d32 d32Var, q22 q22Var) {
        if (q22Var == q22.ON_DESTROY) {
            this.T = false;
            d32Var.e().f(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}

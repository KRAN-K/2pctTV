package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dj2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ fj2 S;
    public final /* synthetic */ gj2 T;
    public final /* synthetic */ r52 U;
    public final /* synthetic */ xc2 V;

    public /* synthetic */ dj2(fj2 fj2Var, gj2 gj2Var, r52 r52Var, xc2 xc2Var, int i) {
        this.R = i;
        this.S = fj2Var;
        this.T = gj2Var;
        this.U = r52Var;
        this.V = xc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                fj2 fj2Var = this.S;
                this.T.f(fj2Var.a, fj2Var.b, this.U, this.V);
                break;
            case 1:
                fj2 fj2Var2 = this.S;
                this.T.i(fj2Var2.a, fj2Var2.b, this.U, this.V);
                break;
            default:
                fj2 fj2Var3 = this.S;
                this.T.g(fj2Var3.a, fj2Var3.b, this.U, this.V);
                break;
        }
    }
}

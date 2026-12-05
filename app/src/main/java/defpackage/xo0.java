package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xo0 implements b52 {
    public final /* synthetic */ int R;
    public final /* synthetic */ u9 S;
    public final /* synthetic */ mc1 T;

    public /* synthetic */ xo0(u9 u9Var, mc1 mc1Var, ko0 ko0Var, int i) {
        this.R = i;
        this.S = u9Var;
        this.T = mc1Var;
    }

    @Override // defpackage.b52
    public final void invoke(Object obj) {
        switch (this.R) {
            case 0:
                ((v9) obj).j(this.S, this.T);
                break;
            default:
                ((v9) obj).g(this.S, this.T);
                break;
        }
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qo0 implements b52 {
    public final /* synthetic */ int R;
    public final /* synthetic */ u9 S;
    public final /* synthetic */ r52 T;
    public final /* synthetic */ xc2 U;

    public /* synthetic */ qo0(u9 u9Var, r52 r52Var, xc2 xc2Var, int i) {
        this.R = i;
        this.S = u9Var;
        this.T = r52Var;
        this.U = xc2Var;
    }

    @Override // defpackage.b52
    public final void invoke(Object obj) {
        switch (this.R) {
            case 0:
                ((v9) obj).e(this.S, this.T, this.U);
                break;
            case 1:
                ((v9) obj).p(this.S, this.T, this.U);
                break;
            default:
                ((v9) obj).m(this.S, this.T, this.U);
                break;
        }
    }
}

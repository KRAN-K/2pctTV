package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ro0 implements b52 {
    public final /* synthetic */ int R;
    public final /* synthetic */ u9 S;
    public final /* synthetic */ Exception T;

    public /* synthetic */ ro0(u9 u9Var, Exception exc, int i) {
        this.R = i;
        this.S = u9Var;
        this.T = exc;
    }

    @Override // defpackage.b52
    public final void invoke(Object obj) {
        switch (this.R) {
            case 0:
                ((v9) obj).i(this.S, this.T);
                break;
            case 1:
                ((v9) obj).a(this.S, this.T);
                break;
            default:
                ((v9) obj).b(this.S, this.T);
                break;
        }
    }
}

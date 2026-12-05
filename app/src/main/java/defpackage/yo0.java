package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yo0 implements b52, ri0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    public /* synthetic */ yo0(int i, int i2) {
        this.R = i2;
        this.S = i;
    }

    @Override // defpackage.ri0
    public void accept(Object obj) {
        switch (this.R) {
            case 2:
                ((l73) obj).h0(this.S);
                break;
            case 3:
                ((l73) obj).L(this.S);
                break;
            case 4:
                ((l73) obj).g(this.S);
                break;
            default:
                ((l73) obj).I0(this.S);
                break;
        }
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        switch (this.R) {
            case 0:
                v9 v9Var = (v9) obj;
                v9Var.getClass();
                v9Var.onPositionDiscontinuity(this.S);
                break;
            default:
                ((qz2) obj).onRepeatModeChanged(this.S);
                break;
        }
    }

    public /* synthetic */ yo0(u9 u9Var, int i, rz2 rz2Var, rz2 rz2Var2) {
        this.R = 0;
        this.S = i;
    }
}

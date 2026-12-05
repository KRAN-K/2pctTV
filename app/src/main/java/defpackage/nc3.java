package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nc3 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ sc3 S;

    public /* synthetic */ nc3(sc3 sc3Var, int i) {
        this.R = i;
        this.S = sc3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                this.S.y0 = true;
                break;
            case 1:
                this.S.u();
                break;
            default:
                sc3 sc3Var = this.S;
                if (!sc3Var.E0) {
                    id2 id2Var = sc3Var.i0;
                    id2Var.getClass();
                    id2Var.s(sc3Var);
                }
                break;
        }
    }
}

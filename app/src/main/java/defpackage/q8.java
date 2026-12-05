package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q8 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ u8 S;
    public final /* synthetic */ t8 T;

    public /* synthetic */ q8(u8 u8Var, t8 t8Var, int i) {
        this.R = i;
        this.S = u8Var;
        this.T = t8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                u8 u8Var = this.S;
                u8Var.U.start(u8Var, u8Var.W, u8Var.X, u8Var.V, this.T);
                break;
            default:
                t8 t8Var = this.T;
                u8 u8Var2 = this.S;
                u8Var2.U.stop(u8Var2, t8Var);
                break;
        }
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tf0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ zy4 S;

    public /* synthetic */ tf0(uf0 uf0Var, zy4 zy4Var, int i) {
        this.R = i;
        this.S = zy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                this.S.getClass();
                break;
            case 1:
                this.S.t();
                break;
            default:
                this.S.d();
                break;
        }
    }

    public /* synthetic */ tf0(uf0 uf0Var, zy4 zy4Var, bz4 bz4Var) {
        this.R = 0;
        this.S = zy4Var;
    }
}

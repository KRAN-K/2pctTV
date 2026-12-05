package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oy0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ qy0 S;
    public final /* synthetic */ ry0 T;

    public /* synthetic */ oy0(qy0 qy0Var, ry0 ry0Var, int i) {
        this.R = i;
        this.S = qy0Var;
        this.T = ry0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                qy0 qy0Var = this.S;
                this.T.o(qy0Var.a, qy0Var.b);
                break;
            case 1:
                qy0 qy0Var2 = this.S;
                this.T.k(qy0Var2.a, qy0Var2.b);
                break;
            default:
                qy0 qy0Var3 = this.S;
                this.T.m(qy0Var3.a, qy0Var3.b);
                break;
        }
    }
}

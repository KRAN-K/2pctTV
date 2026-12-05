package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lh2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ uh2 S;
    public final /* synthetic */ l73 T;

    public /* synthetic */ lh2(uh2 uh2Var, l73 l73Var, int i) {
        this.R = i;
        this.S = uh2Var;
        this.T = l73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                uh2 uh2Var = this.S;
                zg2 zg2Var = uh2Var.l;
                l73 l73Var = this.T;
                zg2Var.b(l73Var.e1());
                uh2Var.j.w(l73Var.q().a(17) ? l73Var.B0() : qb4.EMPTY);
                break;
            default:
                this.S.l.b(this.T.e1());
                break;
        }
    }
}

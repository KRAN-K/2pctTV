package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class of2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ z11 T;

    public /* synthetic */ of2(z11 z11Var, int i, int i2) {
        this.R = i2;
        this.T = z11Var;
        this.S = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                tf2 tf2Var = ((qf2) ((l65) this.T.f).U).t;
                if (tf2Var != null) {
                    tf2Var.j(this.S);
                }
                break;
            default:
                tf2 tf2Var2 = ((qf2) ((l65) this.T.f).U).t;
                if (tf2Var2 != null) {
                    tf2Var2.k(this.S);
                }
                break;
        }
    }
}

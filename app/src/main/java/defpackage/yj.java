package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yj implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ t65 S;
    public final /* synthetic */ Exception T;

    public /* synthetic */ yj(t65 t65Var, Exception exc, int i) {
        this.R = i;
        this.S = t65Var;
        this.T = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        Exception exc = this.T;
        t65 t65Var = this.S;
        switch (i) {
            case 0:
                ck ckVar = (ck) t65Var.T;
                int i2 = lw4.a;
                ap0 ap0Var = ((d71) ckVar).R.j0;
                u9 u9VarP = ap0Var.p();
                ap0Var.q(u9VarP, 1029, new ro0(u9VarP, exc, 1));
                break;
            default:
                ck ckVar2 = (ck) t65Var.T;
                int i3 = lw4.a;
                ap0 ap0Var2 = ((d71) ckVar2).R.j0;
                u9 u9VarP2 = ap0Var2.p();
                ap0Var2.q(u9VarP2, 1014, new ro0(u9VarP2, exc, 2));
                break;
        }
    }
}

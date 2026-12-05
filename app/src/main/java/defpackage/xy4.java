package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xy4 implements Runnable {
    public final /* synthetic */ h93 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ long T;

    public /* synthetic */ xy4(h93 h93Var, Object obj, long j) {
        this.R = h93Var;
        this.S = obj;
        this.T = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d71 d71Var = (d71) this.R.T;
        int i = lw4.a;
        g71 g71Var = d71Var.R;
        ap0 ap0Var = g71Var.j0;
        u9 u9VarP = ap0Var.p();
        Object obj = this.S;
        ap0Var.q(u9VarP, 26, new l7(u9VarP, obj, this.T));
        if (g71Var.J0 == obj) {
            g71Var.d0.e(26, new y61(1));
        }
    }
}

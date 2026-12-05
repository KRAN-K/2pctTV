package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ak implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ Object V;

    public /* synthetic */ ak(Object obj, int i, long j, long j2, int i2) {
        this.R = i2;
        this.V = obj;
        this.S = i;
        this.T = j;
        this.U = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        Object obj = this.V;
        switch (i) {
            case 0:
                ck ckVar = (ck) ((t65) obj).T;
                int i2 = lw4.a;
                ap0 ap0Var = ((d71) ckVar).R.j0;
                u9 u9VarP = ap0Var.p();
                ap0Var.q(u9VarP, 1011, new l7(u9VarP, this.S, this.T, this.U));
                break;
            default:
                ap0 ap0Var2 = ((hr) obj).b;
                jl2 jl2Var = ap0Var2.U;
                u9 u9VarH = ap0Var2.h(((st1) jl2Var.b).isEmpty() ? null : (aj2) ft4.e((st1) jl2Var.b));
                ap0Var2.q(u9VarH, 1006, new to0(u9VarH, this.S, this.T, this.U));
                break;
        }
    }
}

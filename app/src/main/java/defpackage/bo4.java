package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bo4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ lo4 S;

    public /* synthetic */ bo4(lo4 lo4Var, int i) {
        this.R = i;
        this.S = lo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        lo4 lo4Var = this.S;
        switch (i) {
            case 0:
                xv1.f(lo4Var, "this$0");
                lo4Var.W().f();
                break;
            case 1:
                tz3 tz3Var = lo4Var.Y0;
                if ((tz3Var == null || !tz3Var.a()) && !lo4Var.isFinishing()) {
                    lo4Var.g0(false);
                }
                break;
            default:
                int i2 = lo4.j1;
                lo4Var.N(0);
                break;
        }
    }
}

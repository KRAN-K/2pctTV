package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class do4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ lo4 T;
    public final /* synthetic */ int U;

    public /* synthetic */ do4(int i, lo4 lo4Var, int i2, int i3) {
        this.R = i3;
        this.S = i;
        this.T = lo4Var;
        this.U = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                lo4 lo4Var = this.T;
                xv1.f(lo4Var, "this$0");
                lo4.O(lo4Var, this.U, this.S - 1);
                break;
            default:
                lo4 lo4Var2 = this.T;
                xv1.f(lo4Var2, "this$0");
                lo4.S(lo4Var2, this.U, this.S - 1);
                break;
        }
    }
}

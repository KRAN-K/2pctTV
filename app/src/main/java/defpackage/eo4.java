package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eo4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ lo4 S;
    public final /* synthetic */ int T;

    public /* synthetic */ eo4(lo4 lo4Var, int i, int i2) {
        this.R = i2;
        this.S = lo4Var;
        this.T = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                lo4 lo4Var = this.S;
                xv1.f(lo4Var, "this$0");
                lo4.S(lo4Var, this.T, 12);
                break;
            default:
                lo4 lo4Var2 = this.S;
                xv1.f(lo4Var2, "this$0");
                lo4.O(lo4Var2, this.T, 12);
                break;
        }
    }
}

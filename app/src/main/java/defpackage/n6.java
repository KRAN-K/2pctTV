package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n6 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ q6 S;
    public final /* synthetic */ xh3 T;

    public /* synthetic */ n6(q6 q6Var, xh3 xh3Var, int i) {
        this.R = i;
        this.S = q6Var;
        this.T = xh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                q6 q6Var = this.S;
                xv1.f(q6Var, "this$0");
                xh3 xh3Var = this.T;
                xv1.f(xh3Var, "$onScreenSince");
                p6.a(q6Var, xh3Var);
                break;
            case 1:
                q6 q6Var2 = this.S;
                xv1.f(q6Var2, "this$0");
                xh3 xh3Var2 = this.T;
                xv1.f(xh3Var2, "$onScreenSince");
                p6.a(q6Var2, xh3Var2);
                break;
            default:
                q6 q6Var3 = this.S;
                xv1.f(q6Var3, "this$0");
                xh3 xh3Var3 = this.T;
                xv1.f(xh3Var3, "$onScreenSince");
                p6.a(q6Var3, xh3Var3);
                break;
        }
    }
}

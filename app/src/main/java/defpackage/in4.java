package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class in4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ kn4 S;

    public /* synthetic */ in4(kn4 kn4Var, int i) {
        this.R = i;
        this.S = kn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                kn4 kn4Var = this.S;
                xv1.f(kn4Var, "$h");
                kn4Var.b.post(new in4(kn4Var, 1));
                break;
            default:
                kn4 kn4Var2 = this.S;
                xv1.f(kn4Var2, "$h");
                kn4Var2.b.setFocusScrollStrategy(1);
                break;
        }
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j42 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ n42 S;

    public /* synthetic */ j42(n42 n42Var, int i) {
        this.R = i;
        this.S = n42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                dz0 dz0Var = this.S.T;
                if (dz0Var != null) {
                    dz0Var.setListSelectionHidden(true);
                    dz0Var.requestLayout();
                }
                break;
            default:
                n42 n42Var = this.S;
                dz0 dz0Var2 = n42Var.T;
                if (dz0Var2 != null && dz0Var2.isAttachedToWindow() && n42Var.T.getCount() > n42Var.T.getChildCount() && n42Var.T.getChildCount() <= n42Var.d0) {
                    n42Var.q0.setInputMethodMode(2);
                    n42Var.f();
                    break;
                }
                break;
        }
    }
}

package defpackage;

import android.widget.Button;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ev1 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ k9 S;

    public /* synthetic */ ev1(k9 k9Var, int i) {
        this.R = i;
        this.S = k9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                k9 k9Var = this.S;
                xv1.f(k9Var, "$d");
                Button buttonG = k9Var.g(-1);
                if (buttonG != null) {
                    buttonG.setFocusableInTouchMode(true);
                    buttonG.requestFocus();
                }
                break;
            default:
                k9 k9Var2 = this.S;
                xv1.f(k9Var2, "$dialog");
                Button buttonG2 = k9Var2.g(-1);
                if (buttonG2 != null) {
                    buttonG2.requestFocus();
                }
                break;
        }
    }
}

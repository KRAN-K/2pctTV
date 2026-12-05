package defpackage;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class p05 extends bk0 {
    public ka0 R;
    public int S = 0;

    public p05() {
    }

    @Override // defpackage.bk0
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        x(coordinatorLayout, view, i);
        if (this.R == null) {
            ka0 ka0Var = new ka0();
            ka0Var.d = view;
            this.R = ka0Var;
        }
        ka0 ka0Var2 = this.R;
        View view2 = (View) ka0Var2.d;
        ka0Var2.a = view2.getTop();
        ka0Var2.b = view2.getLeft();
        this.R.a();
        int i2 = this.S;
        if (i2 == 0) {
            return true;
        }
        ka0 ka0Var3 = this.R;
        if (ka0Var3.c != i2) {
            ka0Var3.c = i2;
            ka0Var3.a();
        }
        this.S = 0;
        return true;
    }

    public final int w() {
        ka0 ka0Var = this.R;
        if (ka0Var != null) {
            return ka0Var.c;
        }
        return 0;
    }

    public void x(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.q(i, view);
    }

    public p05(int i) {
    }
}

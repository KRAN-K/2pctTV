package defpackage;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l42 implements AbsListView.OnScrollListener {
    public final /* synthetic */ n42 a;

    public l42(n42 n42Var) {
        this.a = n42Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        n42 n42Var = this.a;
        j42 j42Var = n42Var.i0;
        he heVar = n42Var.q0;
        if (i != 1 || heVar.getInputMethodMode() == 2 || heVar.getContentView() == null) {
            return;
        }
        n42Var.m0.removeCallbacks(j42Var);
        j42Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}

package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cd1 extends ac6 {
    public final /* synthetic */ ed1 R;

    public cd1(ed1 ed1Var) {
        this.R = ed1Var;
    }

    @Override // defpackage.ac6
    public final View f(int i) {
        ed1 ed1Var = this.R;
        View view = ed1Var.v0;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + ed1Var + " does not have a view");
    }

    @Override // defpackage.ac6
    public final boolean g() {
        return this.R.v0 != null;
    }
}

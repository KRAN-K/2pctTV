package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class l55 extends k55 {
    public bv1 m;

    public l55(r55 r55Var, WindowInsets windowInsets) {
        super(r55Var, windowInsets);
        this.m = null;
    }

    @Override // defpackage.p55
    public r55 b() {
        return r55.h(null, this.c.consumeStableInsets());
    }

    @Override // defpackage.p55
    public r55 c() {
        return r55.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // defpackage.p55
    public final bv1 h() {
        if (this.m == null) {
            WindowInsets windowInsets = this.c;
            this.m = bv1.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // defpackage.p55
    public boolean m() {
        return this.c.isConsumed();
    }

    @Override // defpackage.p55
    public void r(bv1 bv1Var) {
        this.m = bv1Var;
    }
}

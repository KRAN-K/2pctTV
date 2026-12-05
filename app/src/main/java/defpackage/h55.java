package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class h55 extends j55 {
    public final WindowInsets.Builder c;

    public h55() {
        this.c = n15.b();
    }

    @Override // defpackage.j55
    public r55 b() {
        a();
        r55 r55VarH = r55.h(null, this.c.build());
        r55VarH.a.p(this.b);
        return r55VarH;
    }

    @Override // defpackage.j55
    public void d(bv1 bv1Var) {
        this.c.setMandatorySystemGestureInsets(bv1Var.d());
    }

    @Override // defpackage.j55
    public void e(bv1 bv1Var) {
        this.c.setStableInsets(bv1Var.d());
    }

    @Override // defpackage.j55
    public void f(bv1 bv1Var) {
        this.c.setSystemGestureInsets(bv1Var.d());
    }

    @Override // defpackage.j55
    public void g(bv1 bv1Var) {
        this.c.setSystemWindowInsets(bv1Var.d());
    }

    @Override // defpackage.j55
    public void h(bv1 bv1Var) {
        this.c.setTappableElementInsets(bv1Var.d());
    }

    public h55(r55 r55Var) {
        WindowInsets.Builder builderB;
        super(r55Var);
        WindowInsets windowInsetsG = r55Var.g();
        if (windowInsetsG != null) {
            builderB = n15.c(windowInsetsG);
        } else {
            builderB = n15.b();
        }
        this.c = builderB;
    }
}

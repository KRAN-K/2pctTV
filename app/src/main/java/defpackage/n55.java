package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class n55 extends m55 {
    public bv1 n;
    public bv1 o;
    public bv1 p;

    public n55(r55 r55Var, WindowInsets windowInsets) {
        super(r55Var, windowInsets);
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // defpackage.p55
    public bv1 g() {
        if (this.o == null) {
            this.o = bv1.c(this.c.getMandatorySystemGestureInsets());
        }
        return this.o;
    }

    @Override // defpackage.p55
    public bv1 i() {
        if (this.n == null) {
            this.n = bv1.c(this.c.getSystemGestureInsets());
        }
        return this.n;
    }

    @Override // defpackage.p55
    public bv1 k() {
        if (this.p == null) {
            this.p = bv1.c(this.c.getTappableElementInsets());
        }
        return this.p;
    }

    @Override // defpackage.k55, defpackage.p55
    public r55 l(int i, int i2, int i3, int i4) {
        return r55.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // defpackage.l55, defpackage.p55
    public void r(bv1 bv1Var) {
    }
}

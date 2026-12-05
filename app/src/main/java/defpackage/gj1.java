package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gj1 extends p45 {
    @Override // defpackage.ot0
    public final void a(ot0 ot0Var) {
        tt0 tt0Var = this.h;
        if (tt0Var.c && !tt0Var.j) {
            tt0Var.d((int) ((((tt0) tt0Var.l.get(0)).g * ((fj1) this.b).q0) + 0.5f));
        }
    }

    @Override // defpackage.p45
    public final void d() {
        ii0 ii0Var = this.b;
        fj1 fj1Var = (fj1) ii0Var;
        int i = fj1Var.r0;
        int i2 = fj1Var.s0;
        int i3 = fj1Var.u0;
        tt0 tt0Var = this.h;
        if (i3 == 1) {
            if (i != -1) {
                tt0Var.l.add(ii0Var.T.d.h);
                this.b.T.d.h.k.add(tt0Var);
                tt0Var.f = i;
            } else if (i2 != -1) {
                tt0Var.l.add(ii0Var.T.d.i);
                this.b.T.d.i.k.add(tt0Var);
                tt0Var.f = -i2;
            } else {
                tt0Var.b = true;
                tt0Var.l.add(ii0Var.T.d.i);
                this.b.T.d.i.k.add(tt0Var);
            }
            m(this.b.d.h);
            m(this.b.d.i);
            return;
        }
        if (i != -1) {
            tt0Var.l.add(ii0Var.T.e.h);
            this.b.T.e.h.k.add(tt0Var);
            tt0Var.f = i;
        } else if (i2 != -1) {
            tt0Var.l.add(ii0Var.T.e.i);
            this.b.T.e.i.k.add(tt0Var);
            tt0Var.f = -i2;
        } else {
            tt0Var.b = true;
            tt0Var.l.add(ii0Var.T.e.i);
            this.b.T.e.i.k.add(tt0Var);
        }
        m(this.b.e.h);
        m(this.b.e.i);
    }

    @Override // defpackage.p45
    public final void e() {
        ii0 ii0Var = this.b;
        int i = ((fj1) ii0Var).u0;
        tt0 tt0Var = this.h;
        if (i == 1) {
            ii0Var.Y = tt0Var.g;
        } else {
            ii0Var.Z = tt0Var.g;
        }
    }

    @Override // defpackage.p45
    public final void f() {
        this.h.c();
    }

    @Override // defpackage.p45
    public final boolean k() {
        return false;
    }

    public final void m(tt0 tt0Var) {
        tt0 tt0Var2 = this.h;
        tt0Var2.k.add(tt0Var);
        tt0Var.l.add(tt0Var2);
    }
}

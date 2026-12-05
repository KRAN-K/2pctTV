package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum ai4 extends bi4 {
    public ai4() {
        super("EndTagOpen", 8);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        boolean zM = s80Var.m();
        vf4 vf4Var = bi4.R;
        if (zM) {
            kf4Var.m(this);
            kf4Var.h("</");
            kf4Var.p(vf4Var);
        } else if (s80Var.s()) {
            kf4Var.d(false);
            kf4Var.p(bi4.a0);
        } else {
            if (s80Var.q('>')) {
                kf4Var.n(this);
                kf4Var.a(vf4Var);
                return;
            }
            kf4Var.n(this);
            cf4 cf4Var = kf4Var.o;
            cf4Var.v();
            cf4Var.V = true;
            cf4Var.x('/');
            kf4Var.p(bi4.H0);
        }
    }
}

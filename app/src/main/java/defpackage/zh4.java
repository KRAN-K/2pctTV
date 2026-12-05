package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum zh4 extends bi4 {
    public zh4() {
        super("TagOpen", 7);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cL = s80Var.l();
        if (cL == '!') {
            kf4Var.a(bi4.I0);
            return;
        }
        if (cL == '/') {
            kf4Var.a(bi4.Z);
            return;
        }
        if (cL != '?') {
            if (s80Var.s()) {
                kf4Var.d(true);
                kf4Var.p(bi4.a0);
                return;
            } else {
                kf4Var.n(this);
                kf4Var.f('<');
                kf4Var.p(bi4.R);
                return;
            }
        }
        if (kf4Var.i == 2) {
            kf4Var.a(bi4.J0);
            return;
        }
        cf4 cf4Var = kf4Var.o;
        cf4Var.v();
        cf4Var.V = true;
        kf4Var.p(bi4.H0);
    }
}

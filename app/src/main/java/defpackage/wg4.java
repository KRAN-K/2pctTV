package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum wg4 extends bi4 {
    public wg4() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        if (s80Var.o("--")) {
            kf4Var.o.v();
            kf4Var.p(bi4.K0);
            return;
        }
        if (s80Var.p("DOCTYPE")) {
            kf4Var.p(bi4.Q0);
            return;
        }
        if (s80Var.o("[CDATA[")) {
            kf4Var.e();
            kf4Var.p(bi4.g1);
            return;
        }
        if (kf4Var.i == 2 && s80Var.s()) {
            if4 if4Var = kf4Var.p;
            if4Var.v();
            if4Var.e0 = true;
            kf4Var.l = if4Var;
            kf4Var.p(bi4.a0);
            return;
        }
        kf4Var.n(this);
        cf4 cf4Var = kf4Var.o;
        cf4Var.v();
        cf4Var.V = true;
        kf4Var.p(bi4.H0);
    }
}

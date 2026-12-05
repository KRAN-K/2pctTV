package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum ih4 extends bi4 {
    public ih4() {
        super("AfterDoctypeName", 54);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        boolean zM = s80Var.m();
        vf4 vf4Var = bi4.R;
        if (zM) {
            kf4Var.m(this);
            kf4Var.n.X = true;
            kf4Var.k();
            kf4Var.p(vf4Var);
            return;
        }
        if (s80Var.r('\t', '\n', '\r', '\f', ' ')) {
            s80Var.a();
            return;
        }
        if (s80Var.q('>')) {
            kf4Var.k();
            kf4Var.a(vf4Var);
            return;
        }
        if (s80Var.p("PUBLIC")) {
            kf4Var.n.U = "PUBLIC";
            kf4Var.p(bi4.U0);
        } else if (s80Var.p("SYSTEM")) {
            kf4Var.n.U = "SYSTEM";
            kf4Var.p(bi4.a1);
        } else {
            kf4Var.n(this);
            kf4Var.n.X = true;
            kf4Var.a(bi4.f1);
        }
    }
}

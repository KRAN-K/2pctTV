package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum qh4 extends bi4 {
    public qh4() {
        super("AfterDoctypeSystemKeyword", 61);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cE = s80Var.e();
        if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
            kf4Var.p(bi4.b1);
            return;
        }
        if (cE == '\"') {
            kf4Var.n(this);
            kf4Var.p(bi4.c1);
            return;
        }
        if (cE == '\'') {
            kf4Var.n(this);
            kf4Var.p(bi4.d1);
            return;
        }
        vf4 vf4Var = bi4.R;
        if (cE == '>') {
            kf4Var.n(this);
            kf4Var.n.X = true;
            kf4Var.k();
            kf4Var.p(vf4Var);
            return;
        }
        if (cE != 65535) {
            kf4Var.n(this);
            kf4Var.n.X = true;
            kf4Var.k();
        } else {
            kf4Var.m(this);
            kf4Var.n.X = true;
            kf4Var.k();
            kf4Var.p(vf4Var);
        }
    }
}

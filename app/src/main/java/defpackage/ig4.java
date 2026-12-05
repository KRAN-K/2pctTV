package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum ig4 extends bi4 {
    public ig4() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cE = s80Var.e();
        fg4 fg4Var = bi4.t0;
        if (cE == 0) {
            kf4Var.n(this);
            kf4Var.f((char) 65533);
            kf4Var.p(fg4Var);
            return;
        }
        if (cE == '-') {
            kf4Var.f(cE);
            return;
        }
        if (cE == '<') {
            kf4Var.f(cE);
            kf4Var.p(bi4.w0);
        } else if (cE == '>') {
            kf4Var.f(cE);
            kf4Var.p(bi4.W);
        } else if (cE != 65535) {
            kf4Var.f(cE);
            kf4Var.p(fg4Var);
        } else {
            kf4Var.m(this);
            kf4Var.p(bi4.R);
        }
    }
}

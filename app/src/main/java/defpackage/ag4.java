package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum ag4 extends bi4 {
    public ag4() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        if (s80Var.m()) {
            kf4Var.m(this);
            kf4Var.p(bi4.R);
            return;
        }
        char cE = s80Var.e();
        yf4 yf4Var = bi4.m0;
        if (cE == 0) {
            kf4Var.n(this);
            kf4Var.f((char) 65533);
            kf4Var.p(yf4Var);
        } else {
            if (cE == '-') {
                kf4Var.f(cE);
                return;
            }
            if (cE == '<') {
                kf4Var.p(bi4.p0);
            } else if (cE != '>') {
                kf4Var.f(cE);
                kf4Var.p(yf4Var);
            } else {
                kf4Var.f(cE);
                kf4Var.p(bi4.W);
            }
        }
    }
}

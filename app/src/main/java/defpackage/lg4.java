package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum lg4 extends bi4 {
    public lg4() {
        super("BeforeAttributeName", 33);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cE = s80Var.e();
        mg4 mg4Var = bi4.z0;
        if (cE == 0) {
            s80Var.y();
            kf4Var.n(this);
            kf4Var.l.F();
            kf4Var.p(mg4Var);
            return;
        }
        if (cE != ' ') {
            if (cE != '\"' && cE != '\'') {
                if (cE == '/') {
                    kf4Var.p(bi4.G0);
                    return;
                }
                vf4 vf4Var = bi4.R;
                if (cE == 65535) {
                    kf4Var.m(this);
                    kf4Var.p(vf4Var);
                    return;
                }
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r') {
                    return;
                }
                switch (cE) {
                    case '>':
                        kf4Var.l();
                        kf4Var.p(vf4Var);
                        return;
                    case '?':
                        if (kf4Var.l instanceof if4) {
                            return;
                        }
                        break;
                }
                kf4Var.l.F();
                s80Var.y();
                kf4Var.p(mg4Var);
                return;
            }
            kf4Var.n(this);
            kf4Var.l.F();
            hf4 hf4Var = kf4Var.l;
            hf4Var.B(s80Var.v() - 1, s80Var.v());
            hf4Var.Y.append(cE);
            kf4Var.p(mg4Var);
        }
    }
}

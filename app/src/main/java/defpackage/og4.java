package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum og4 extends bi4 {
    public og4() {
        super("BeforeAttributeValue", 36);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cE = s80Var.e();
        sg4 sg4Var = bi4.E0;
        if (cE == 0) {
            kf4Var.n(this);
            kf4Var.l.x(s80Var.v() - 1, s80Var.v(), (char) 65533);
            kf4Var.p(sg4Var);
            return;
        }
        if (cE != ' ') {
            if (cE == '\"') {
                kf4Var.p(bi4.C0);
                return;
            }
            if (cE != '`') {
                vf4 vf4Var = bi4.R;
                if (cE == 65535) {
                    kf4Var.m(this);
                    kf4Var.l();
                    kf4Var.p(vf4Var);
                    return;
                }
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r') {
                    return;
                }
                if (cE == '&') {
                    s80Var.y();
                    kf4Var.p(sg4Var);
                    return;
                }
                if (cE == '\'') {
                    kf4Var.p(bi4.D0);
                    return;
                }
                switch (cE) {
                    case '<':
                    case '=':
                        break;
                    case '>':
                        kf4Var.n(this);
                        kf4Var.l();
                        kf4Var.p(vf4Var);
                        break;
                    default:
                        s80Var.y();
                        kf4Var.p(sg4Var);
                        break;
                }
                return;
            }
            kf4Var.n(this);
            kf4Var.l.x(s80Var.v() - 1, s80Var.v(), cE);
            kf4Var.p(sg4Var);
        }
    }
}

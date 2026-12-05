package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum sg4 extends bi4 {
    public sg4() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        int iV = s80Var.v();
        String strK = s80Var.k(bi4.i1);
        if (strK.length() > 0) {
            kf4Var.l.y(iV, s80Var.v(), strK);
        }
        int iV2 = s80Var.v();
        char cE = s80Var.e();
        if (cE == 0) {
            kf4Var.n(this);
            kf4Var.l.x(iV2, s80Var.v(), (char) 65533);
            return;
        }
        if (cE != ' ') {
            if (cE != '\"' && cE != '`') {
                vf4 vf4Var = bi4.R;
                if (cE == 65535) {
                    kf4Var.m(this);
                    kf4Var.p(vf4Var);
                    return;
                }
                if (cE != '\t' && cE != '\n' && cE != '\f' && cE != '\r') {
                    if (cE == '&') {
                        int[] iArrC = kf4Var.c('>', true);
                        if (iArrC != null) {
                            kf4Var.l.z(iV2, s80Var.v(), iArrC);
                            return;
                        } else {
                            kf4Var.l.x(iV2, s80Var.v(), '&');
                            return;
                        }
                    }
                    if (cE != '\'') {
                        switch (cE) {
                            case '<':
                            case '=':
                                break;
                            case '>':
                                kf4Var.l();
                                kf4Var.p(vf4Var);
                                break;
                            default:
                                kf4Var.l.x(iV2, s80Var.v(), cE);
                                break;
                        }
                        return;
                    }
                }
            }
            kf4Var.n(this);
            kf4Var.l.x(iV2, s80Var.v(), cE);
            return;
        }
        kf4Var.p(bi4.y0);
    }
}

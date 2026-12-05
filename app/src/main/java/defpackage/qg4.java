package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum qg4 extends bi4 {
    public qg4() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        int iV = s80Var.v();
        String strF = s80Var.f(true);
        if (strF.length() > 0) {
            kf4Var.l.y(iV, s80Var.v(), strF);
        } else {
            kf4Var.l.d0 = true;
        }
        int iV2 = s80Var.v();
        char cE = s80Var.e();
        if (cE == 0) {
            kf4Var.n(this);
            kf4Var.l.x(iV2, s80Var.v(), (char) 65533);
            return;
        }
        if (cE == 65535) {
            kf4Var.m(this);
            kf4Var.p(bi4.R);
            return;
        }
        if (cE != '&') {
            if (cE != '\'') {
                kf4Var.l.x(iV2, s80Var.v(), cE);
                return;
            } else {
                kf4Var.p(bi4.F0);
                return;
            }
        }
        int[] iArrC = kf4Var.c('\'', true);
        if (iArrC != null) {
            kf4Var.l.z(iV2, s80Var.v(), iArrC);
        } else {
            kf4Var.l.x(iV2, s80Var.v(), '&');
        }
    }
}

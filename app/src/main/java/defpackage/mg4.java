package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum mg4 extends bi4 {
    public mg4() {
        super("AttributeName", 34);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        int iV = s80Var.v();
        String strK = s80Var.k(bi4.h1);
        hf4 hf4Var = kf4Var.l;
        int iV2 = s80Var.v();
        hf4Var.getClass();
        String strReplace = strK.replace((char) 0, (char) 65533);
        hf4Var.B(iV, iV2);
        StringBuilder sb = hf4Var.Y;
        if (sb.length() == 0) {
            hf4Var.X = strReplace;
        } else {
            sb.append(strReplace);
        }
        int iV3 = s80Var.v();
        char cE = s80Var.e();
        ng4 ng4Var = bi4.A0;
        if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
            kf4Var.p(ng4Var);
            return;
        }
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
            switch (cE) {
                case '=':
                    kf4Var.p(bi4.B0);
                    return;
                case '>':
                    kf4Var.l();
                    kf4Var.p(vf4Var);
                    return;
                case '?':
                    if (kf4Var.i == 2 && (kf4Var.l instanceof if4)) {
                        kf4Var.p(ng4Var);
                        return;
                    }
                    break;
            }
            hf4 hf4Var2 = kf4Var.l;
            hf4Var2.B(iV3, s80Var.v());
            hf4Var2.Y.append(cE);
            return;
        }
        kf4Var.n(this);
        hf4 hf4Var3 = kf4Var.l;
        hf4Var3.B(iV3, s80Var.v());
        hf4Var3.Y.append(cE);
    }
}

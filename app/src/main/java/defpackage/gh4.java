package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum gh4 extends bi4 {
    public gh4() {
        super("BeforeDoctypeName", 52);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        boolean zS = s80Var.s();
        hh4 hh4Var = bi4.S0;
        if (zS) {
            kf4Var.n.v();
            kf4Var.p(hh4Var);
            return;
        }
        char cE = s80Var.e();
        if (cE == 0) {
            kf4Var.n(this);
            df4 df4Var = kf4Var.n;
            df4Var.v();
            df4Var.T.append((char) 65533);
            kf4Var.p(hh4Var);
            return;
        }
        if (cE != ' ') {
            if (cE == 65535) {
                kf4Var.m(this);
                df4 df4Var2 = kf4Var.n;
                df4Var2.v();
                df4Var2.X = true;
                kf4Var.k();
                kf4Var.p(bi4.R);
                return;
            }
            if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r') {
                return;
            }
            kf4Var.n.v();
            kf4Var.n.T.append(cE);
            kf4Var.p(hh4Var);
        }
    }
}

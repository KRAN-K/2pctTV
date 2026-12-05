package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum fh4 extends bi4 {
    public fh4() {
        super("Doctype", 51);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cE = s80Var.e();
        gh4 gh4Var = bi4.R0;
        if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
            kf4Var.p(gh4Var);
            return;
        }
        if (cE != '>') {
            if (cE != 65535) {
                kf4Var.n(this);
                kf4Var.p(gh4Var);
                return;
            }
            kf4Var.m(this);
        }
        kf4Var.n(this);
        df4 df4Var = kf4Var.n;
        df4Var.v();
        df4Var.X = true;
        kf4Var.k();
        kf4Var.p(bi4.R);
    }
}

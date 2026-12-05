package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum yg4 extends bi4 {
    public yg4() {
        super("CommentStart", 45);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cE = s80Var.e();
        ah4 ah4Var = bi4.M0;
        if (cE == 0) {
            kf4Var.n(this);
            kf4Var.o.x((char) 65533);
            kf4Var.p(ah4Var);
            return;
        }
        if (cE == '-') {
            kf4Var.p(bi4.L0);
            return;
        }
        vf4 vf4Var = bi4.R;
        if (cE == '>') {
            kf4Var.n(this);
            kf4Var.j();
            kf4Var.p(vf4Var);
        } else if (cE != 65535) {
            s80Var.y();
            kf4Var.p(ah4Var);
        } else {
            kf4Var.m(this);
            kf4Var.j();
            kf4Var.p(vf4Var);
        }
    }
}

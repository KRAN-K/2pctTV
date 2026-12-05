package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum dh4 extends bi4 {
    public dh4() {
        super("CommentEnd", 49);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cE = s80Var.e();
        ah4 ah4Var = bi4.M0;
        if (cE == 0) {
            kf4Var.n(this);
            cf4 cf4Var = kf4Var.o;
            cf4Var.y("--");
            cf4Var.x((char) 65533);
            kf4Var.p(ah4Var);
            return;
        }
        if (cE == '!') {
            kf4Var.p(bi4.P0);
            return;
        }
        if (cE == '-') {
            kf4Var.o.x('-');
            return;
        }
        vf4 vf4Var = bi4.R;
        if (cE == '>') {
            kf4Var.j();
            kf4Var.p(vf4Var);
        } else if (cE == 65535) {
            kf4Var.m(this);
            kf4Var.j();
            kf4Var.p(vf4Var);
        } else {
            cf4 cf4Var2 = kf4Var.o;
            cf4Var2.y("--");
            cf4Var2.x(cE);
            kf4Var.p(ah4Var);
        }
    }
}

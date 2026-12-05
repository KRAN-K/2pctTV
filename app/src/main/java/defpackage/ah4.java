package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum ah4 extends bi4 {
    public ah4() {
        super("Comment", 47);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cL = s80Var.l();
        if (cL == 0) {
            kf4Var.n(this);
            s80Var.a();
            kf4Var.o.x((char) 65533);
        } else if (cL == '-') {
            kf4Var.a(bi4.N0);
        } else {
            if (cL != 65535) {
                kf4Var.o.y(s80Var.j('-', 0));
                return;
            }
            kf4Var.m(this);
            kf4Var.j();
            kf4Var.p(bi4.R);
        }
    }
}

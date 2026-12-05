package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum vf4 extends bi4 {
    public vf4() {
        super("Data", 0);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cL = s80Var.l();
        if (cL == 0) {
            kf4Var.n(this);
            kf4Var.f(s80Var.e());
        } else {
            if (cL == '&') {
                kf4Var.a(bi4.S);
                return;
            }
            if (cL == '<') {
                kf4Var.a(bi4.Y);
            } else if (cL != 65535) {
                kf4Var.h(s80Var.g());
            } else {
                kf4Var.g(new ef4());
            }
        }
    }
}

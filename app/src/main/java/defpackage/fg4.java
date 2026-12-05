package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum fg4 extends bi4 {
    public fg4() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cL = s80Var.l();
        if (cL == 0) {
            kf4Var.n(this);
            s80Var.a();
            kf4Var.f((char) 65533);
        } else if (cL == '-') {
            kf4Var.f(cL);
            kf4Var.a(bi4.u0);
        } else if (cL == '<') {
            kf4Var.f(cL);
            kf4Var.a(bi4.w0);
        } else if (cL != 65535) {
            kf4Var.h(s80Var.j('-', '<', 0));
        } else {
            kf4Var.m(this);
            kf4Var.p(bi4.R);
        }
    }
}

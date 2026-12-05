package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum yf4 extends bi4 {
    public yf4() {
        super("ScriptDataEscaped", 21);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        if (s80Var.m()) {
            kf4Var.m(this);
            kf4Var.p(bi4.R);
            return;
        }
        char cL = s80Var.l();
        if (cL == 0) {
            kf4Var.n(this);
            s80Var.a();
            kf4Var.f((char) 65533);
        } else if (cL == '-') {
            kf4Var.f('-');
            kf4Var.a(bi4.n0);
        } else if (cL != '<') {
            kf4Var.h(s80Var.j('-', '<', 0));
        } else {
            kf4Var.a(bi4.p0);
        }
    }
}

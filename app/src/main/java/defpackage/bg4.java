package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum bg4 extends bi4 {
    public bg4() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        if (s80Var.s()) {
            kf4Var.e();
            kf4Var.h.append(s80Var.l());
            kf4Var.h("<");
            kf4Var.f(s80Var.l());
            kf4Var.a(bi4.s0);
            return;
        }
        if (s80Var.q('/')) {
            kf4Var.e();
            kf4Var.a(bi4.q0);
        } else {
            kf4Var.f('<');
            kf4Var.p(bi4.m0);
        }
    }
}

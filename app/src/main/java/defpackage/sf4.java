package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum sf4 extends bi4 {
    public sf4() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char cE = s80Var.e();
        if (cE == '!') {
            kf4Var.h("<!");
            kf4Var.p(bi4.k0);
            return;
        }
        if (cE == '/') {
            kf4Var.e();
            kf4Var.p(bi4.i0);
        } else if (cE != 65535) {
            kf4Var.h("<");
            s80Var.y();
            kf4Var.p(bi4.W);
        } else {
            kf4Var.h("<");
            kf4Var.m(this);
            kf4Var.p(bi4.R);
        }
    }
}

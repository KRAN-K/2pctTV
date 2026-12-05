package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum tf4 extends bi4 {
    public tf4() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        if (s80Var.s()) {
            kf4Var.d(false);
            kf4Var.p(bi4.j0);
        } else {
            kf4Var.h("</");
            kf4Var.p(bi4.W);
        }
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum qf4 extends bi4 {
    public qf4() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        if (s80Var.s()) {
            kf4Var.d(false);
            kf4Var.p(bi4.g0);
        } else {
            kf4Var.h("</");
            kf4Var.p(bi4.V);
        }
    }
}

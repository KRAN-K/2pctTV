package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum cg4 extends bi4 {
    public cg4() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        if (!s80Var.s()) {
            kf4Var.h("</");
            kf4Var.p(bi4.m0);
            return;
        }
        kf4Var.d(false);
        hf4 hf4Var = kf4Var.l;
        char cL = s80Var.l();
        hf4Var.getClass();
        hf4Var.A(String.valueOf(cL));
        kf4Var.h.append(s80Var.l());
        kf4Var.a(bi4.r0);
    }
}

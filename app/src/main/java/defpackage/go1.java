package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum go1 extends oo1 {
    public go1() {
        super("BeforeHtml", 1);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (zhVar.o()) {
            pn1Var.u(this);
            return false;
        }
        if (zhVar.n()) {
            pn1Var.F((cf4) zhVar);
            return true;
        }
        if (oo1.a(zhVar)) {
            pn1Var.D((bf4) zhVar);
            return true;
        }
        boolean zS = zhVar.s();
        ho1 ho1Var = oo1.T;
        if (zS) {
            gf4 gf4Var = (gf4) zhVar;
            if (gf4Var.U.equals("html")) {
                pn1Var.G(gf4Var);
                pn1Var.l = ho1Var;
                return true;
            }
        }
        if (zhVar.r() && a24.d(((ff4) zhVar).U, hi5.e)) {
            pn1Var.k("html");
            pn1Var.l = ho1Var;
            return pn1Var.i(zhVar);
        }
        if (zhVar.r()) {
            pn1Var.u(this);
            return false;
        }
        pn1Var.k("html");
        pn1Var.l = ho1Var;
        return pn1Var.i(zhVar);
    }
}

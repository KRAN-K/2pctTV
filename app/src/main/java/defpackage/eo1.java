package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum eo1 extends oo1 {
    public eo1() {
        super("AfterAfterFrameset", 22);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (zhVar.n()) {
            pn1Var.F((cf4) zhVar);
            return true;
        }
        if (zhVar.o() || oo1.a(zhVar) || (zhVar.s() && ((gf4) zhVar).U.equals("html"))) {
            return oo1.X.d(zhVar, pn1Var);
        }
        if (zhVar.p()) {
            return true;
        }
        if (zhVar.s() && ((gf4) zhVar).U.equals("noframes")) {
            return oo1.U.d(zhVar, pn1Var);
        }
        pn1Var.u(this);
        return false;
    }
}

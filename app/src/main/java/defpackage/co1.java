package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum co1 extends oo1 {
    public co1() {
        super("AfterFrameset", 20);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (oo1.a(zhVar)) {
            pn1Var.D((bf4) zhVar);
            return true;
        }
        if (zhVar.n()) {
            pn1Var.F((cf4) zhVar);
            return true;
        }
        if (zhVar.o()) {
            pn1Var.u(this);
            return false;
        }
        if (zhVar.s() && ((gf4) zhVar).U.equals("html")) {
            return oo1.X.d(zhVar, pn1Var);
        }
        if (zhVar.r() && ((ff4) zhVar).U.equals("html")) {
            pn1Var.l = oo1.n0;
            return true;
        }
        if (zhVar.s() && ((gf4) zhVar).U.equals("noframes")) {
            return oo1.U.d(zhVar, pn1Var);
        }
        if (zhVar.p()) {
            return true;
        }
        pn1Var.u(this);
        return false;
    }
}

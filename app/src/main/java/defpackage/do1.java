package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum do1 extends oo1 {
    public do1() {
        super("AfterAfterBody", 21);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (zhVar.n()) {
            pn1Var.F((cf4) zhVar);
            return true;
        }
        boolean zO = zhVar.o();
        lo1 lo1Var = oo1.X;
        if (zO || (zhVar.s() && ((gf4) zhVar).U.equals("html"))) {
            return lo1Var.d(zhVar, pn1Var);
        }
        if (oo1.a(zhVar)) {
            pn1Var.E((bf4) zhVar, pn1Var.d);
            return true;
        }
        if (zhVar.p()) {
            return true;
        }
        pn1Var.u(this);
        if (!pn1Var.L("body")) {
            pn1Var.e.add(pn1Var.d.e0());
        }
        pn1Var.l = lo1Var;
        return pn1Var.i(zhVar);
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum zn1 extends oo1 {
    public zn1() {
        super("AfterBody", 18);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        c11 c11VarX = pn1Var.x("html");
        boolean zA = oo1.a(zhVar);
        lo1 lo1Var = oo1.X;
        if (zA) {
            if (c11VarX != null) {
                pn1Var.E((bf4) zhVar, c11VarX);
                return true;
            }
            lo1Var.d(zhVar, pn1Var);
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
            return lo1Var.d(zhVar, pn1Var);
        }
        if (zhVar.r() && ((ff4) zhVar).U.equals("html")) {
            pn1Var.l = oo1.m0;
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

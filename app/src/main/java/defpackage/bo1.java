package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum bo1 extends oo1 {
    public bo1() {
        super("InFrameset", 19);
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
        if (!zhVar.s()) {
            if (zhVar.r() && ((ff4) zhVar).U.equals("frameset")) {
                if (pn1Var.b("html")) {
                    pn1Var.u(this);
                    return false;
                }
                pn1Var.h();
                if (!pn1Var.b("frameset")) {
                    pn1Var.l = oo1.l0;
                    return true;
                }
            } else {
                if (!zhVar.p()) {
                    pn1Var.u(this);
                    return false;
                }
                if (!pn1Var.b("html")) {
                    pn1Var.u(this);
                }
            }
            return true;
        }
        gf4 gf4Var = (gf4) zhVar;
        String str = gf4Var.U;
        str.getClass();
        switch (str) {
            case "frameset":
                pn1Var.G(gf4Var);
                return true;
            case "html":
                return oo1.X.d(gf4Var, pn1Var);
            case "frame":
                pn1Var.H(gf4Var);
                return true;
            case "noframes":
                return oo1.U.d(gf4Var, pn1Var);
            default:
                pn1Var.u(this);
                return false;
        }
    }
}

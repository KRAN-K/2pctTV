package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum wn1 extends oo1 {
    public wn1() {
        super("InSelect", 15);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        int iB = t00.B(zhVar.S);
        if (iB == 0) {
            pn1Var.u(this);
            return false;
        }
        io1 io1Var = oo1.U;
        if (iB == 1) {
            gf4 gf4Var = (gf4) zhVar;
            String str = gf4Var.U;
            if (str.equals("html")) {
                return oo1.X.d(gf4Var, pn1Var);
            }
            if (str.equals("option")) {
                if (pn1Var.b("option")) {
                    pn1Var.j("option");
                }
                pn1Var.G(gf4Var);
                return true;
            }
            if (str.equals("optgroup")) {
                if (pn1Var.b("option")) {
                    pn1Var.j("option");
                }
                if (pn1Var.b("optgroup")) {
                    pn1Var.j("optgroup");
                }
                pn1Var.G(gf4Var);
                return true;
            }
            if (str.equals("select")) {
                pn1Var.u(this);
                return pn1Var.j("select");
            }
            if (a24.d(str, hi5.E)) {
                pn1Var.u(this);
                if (!pn1Var.A("select")) {
                    return false;
                }
                pn1Var.j("select");
                return pn1Var.i(gf4Var);
            }
            if (str.equals("script") || str.equals("template")) {
                return io1Var.d(zhVar, pn1Var);
            }
            pn1Var.u(this);
            return false;
        }
        if (iB != 2) {
            if (iB == 3) {
                pn1Var.F((cf4) zhVar);
                return true;
            }
            if (iB != 4) {
                if (iB != 6) {
                    pn1Var.u(this);
                    return false;
                }
                if (!pn1Var.b("html")) {
                    pn1Var.u(this);
                }
                return true;
            }
            bf4 bf4Var = (bf4) zhVar;
            if (bf4Var.T.equals(oo1.p0)) {
                pn1Var.u(this);
                return false;
            }
            pn1Var.D(bf4Var);
            return true;
        }
        String str2 = ((ff4) zhVar).U;
        str2.getClass();
        switch (str2) {
            case "template":
                return io1Var.d(zhVar, pn1Var);
            case "option":
                if (pn1Var.b("option")) {
                    pn1Var.h();
                    return true;
                }
                pn1Var.u(this);
                return true;
            case "select":
                if (!pn1Var.A(str2)) {
                    pn1Var.u(this);
                    return false;
                }
                pn1Var.O(str2);
                pn1Var.U();
                return true;
            case "optgroup":
                if (pn1Var.b("option") && pn1Var.m(pn1Var.a()) != null && pn1Var.m(pn1Var.a()).x("optgroup")) {
                    pn1Var.j("option");
                }
                if (pn1Var.b("optgroup")) {
                    pn1Var.h();
                    return true;
                }
                pn1Var.u(this);
                return true;
            default:
                pn1Var.u(this);
                return false;
        }
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum ko1 extends oo1 {
    public ko1() {
        super("AfterHead", 5);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (oo1.a(zhVar)) {
            pn1Var.D((bf4) zhVar);
        } else if (zhVar.n()) {
            pn1Var.F((cf4) zhVar);
        } else if (zhVar.o()) {
            pn1Var.u(this);
        } else {
            boolean zS = zhVar.s();
            io1 io1Var = oo1.U;
            if (zS) {
                gf4 gf4Var = (gf4) zhVar;
                String str = gf4Var.U;
                boolean zEquals = str.equals("html");
                lo1 lo1Var = oo1.X;
                if (zEquals) {
                    return lo1Var.d(zhVar, pn1Var);
                }
                if (str.equals("body")) {
                    pn1Var.G(gf4Var);
                    pn1Var.u = false;
                    pn1Var.l = lo1Var;
                } else if (str.equals("frameset")) {
                    pn1Var.G(gf4Var);
                    pn1Var.l = oo1.k0;
                } else if (a24.d(str, hi5.g)) {
                    pn1Var.u(this);
                    c11 c11Var = pn1Var.o;
                    pn1Var.e.add(c11Var);
                    io1Var.d(zhVar, pn1Var);
                    pn1Var.T(c11Var);
                } else {
                    if (str.equals("head")) {
                        pn1Var.u(this);
                        return false;
                    }
                    pn1Var.k("body");
                    pn1Var.u = true;
                    pn1Var.i(zhVar);
                }
            } else if (zhVar.r()) {
                String str2 = ((ff4) zhVar).U;
                if (a24.d(str2, hi5.d)) {
                    pn1Var.k("body");
                    pn1Var.u = true;
                    pn1Var.i(zhVar);
                } else {
                    if (!str2.equals("template")) {
                        pn1Var.u(this);
                        return false;
                    }
                    io1Var.d(zhVar, pn1Var);
                }
            } else {
                pn1Var.k("body");
                pn1Var.u = true;
                pn1Var.i(zhVar);
            }
        }
        return true;
    }
}

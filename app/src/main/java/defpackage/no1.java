package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum no1 extends oo1 {
    public no1() {
        super("InTable", 8);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (zhVar.S == 5 && a24.d(pn1Var.a().U.S, hi5.z)) {
            pn1Var.s.clear();
            pn1Var.m = pn1Var.l;
            pn1Var.l = oo1.a0;
            return pn1Var.i(zhVar);
        }
        if (zhVar.n()) {
            pn1Var.F((cf4) zhVar);
            return true;
        }
        if (zhVar.o()) {
            pn1Var.u(this);
            return false;
        }
        boolean zS = zhVar.s();
        io1 io1Var = oo1.U;
        if (!zS) {
            if (!zhVar.r()) {
                if (!zhVar.p()) {
                    e(zhVar, pn1Var);
                    return true;
                }
                if (pn1Var.b("html")) {
                    pn1Var.u(this);
                }
                return true;
            }
            String str = ((ff4) zhVar).U;
            if (str.equals("table")) {
                if (!pn1Var.C(str)) {
                    pn1Var.u(this);
                    return false;
                }
                pn1Var.O("table");
                pn1Var.U();
                return true;
            }
            if (a24.d(str, hi5.y)) {
                pn1Var.u(this);
                return false;
            }
            if (str.equals("template")) {
                io1Var.d(zhVar, pn1Var);
                return true;
            }
            e(zhVar, pn1Var);
            return true;
        }
        gf4 gf4Var = (gf4) zhVar;
        String str2 = gf4Var.U;
        if (str2.equals("caption")) {
            pn1Var.q();
            pn1Var.q.add(null);
            pn1Var.G(gf4Var);
            pn1Var.l = oo1.b0;
            return true;
        }
        if (str2.equals("colgroup")) {
            pn1Var.q();
            pn1Var.G(gf4Var);
            pn1Var.l = oo1.c0;
            return true;
        }
        if (str2.equals("col")) {
            pn1Var.q();
            pn1Var.k("colgroup");
            return pn1Var.i(zhVar);
        }
        if (a24.d(str2, hi5.r)) {
            pn1Var.q();
            pn1Var.G(gf4Var);
            pn1Var.l = oo1.d0;
            return true;
        }
        if (a24.d(str2, hi5.s)) {
            pn1Var.q();
            pn1Var.k("tbody");
            return pn1Var.i(zhVar);
        }
        if (str2.equals("table")) {
            pn1Var.u(this);
            if (pn1Var.C(str2)) {
                pn1Var.O(str2);
                if (pn1Var.U()) {
                    return pn1Var.i(zhVar);
                }
                pn1Var.G(gf4Var);
                return true;
            }
        } else {
            if (a24.d(str2, hi5.t)) {
                return io1Var.d(zhVar, pn1Var);
            }
            if (str2.equals("input")) {
                qi qiVar = gf4Var.W;
                if (qiVar == null || !qiVar.l("type").equalsIgnoreCase("hidden")) {
                    e(zhVar, pn1Var);
                    return true;
                }
                pn1Var.H(gf4Var);
                return true;
            }
            if (!str2.equals("form")) {
                e(zhVar, pn1Var);
                return true;
            }
            pn1Var.u(this);
            if (pn1Var.p == null && !pn1Var.L("template")) {
                pn1Var.J(gf4Var, false, false);
                return true;
            }
        }
        return false;
    }

    public final void e(zh zhVar, pn1 pn1Var) {
        pn1Var.u(this);
        pn1Var.v = true;
        oo1.X.d(zhVar, pn1Var);
        pn1Var.v = false;
    }
}

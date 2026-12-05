package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum io1 extends oo1 {
    public io1() {
        super("InHead", 3);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (oo1.a(zhVar)) {
            pn1Var.D((bf4) zhVar);
            return true;
        }
        int iB = t00.B(zhVar.S);
        if (iB == 0) {
            pn1Var.u(this);
            return false;
        }
        if (iB != 1) {
            if (iB != 2) {
                if (iB != 3) {
                    pn1Var.j("head");
                    return pn1Var.i(zhVar);
                }
                pn1Var.F((cf4) zhVar);
                return true;
            }
            String str = ((ff4) zhVar).U;
            if (str.equals("head")) {
                pn1Var.h();
                pn1Var.l = oo1.W;
                return true;
            }
            if (a24.d(str, hi5.c)) {
                pn1Var.j("head");
                return pn1Var.i(zhVar);
            }
            if (!str.equals("template")) {
                pn1Var.u(this);
                return false;
            }
            if (!pn1Var.L(str)) {
                pn1Var.u(this);
                return true;
            }
            pn1Var.w(true);
            if (!pn1Var.b(str)) {
                pn1Var.u(this);
            }
            pn1Var.O(str);
            pn1Var.o();
            pn1Var.P();
            pn1Var.U();
            return true;
        }
        gf4 gf4Var = (gf4) zhVar;
        String str2 = gf4Var.U;
        if (str2.equals("html")) {
            return oo1.X.d(zhVar, pn1Var);
        }
        if (a24.d(str2, hi5.a)) {
            c11 c11VarH = pn1Var.H(gf4Var);
            if (str2.equals("base") && c11VarH.u("href") && !pn1Var.n) {
                String strE = c11VarH.e("href");
                if (strE.length() != 0) {
                    pn1Var.f = strE;
                    pn1Var.n = true;
                    pn1Var.d.L(strE);
                }
            }
            return true;
        }
        if (str2.equals("meta")) {
            pn1Var.H(gf4Var);
            return true;
        }
        boolean zEquals = str2.equals("title");
        mo1 mo1Var = oo1.Y;
        if (zEquals) {
            pn1Var.c.p(bi4.T);
            pn1Var.m = pn1Var.l;
            pn1Var.l = mo1Var;
            pn1Var.G(gf4Var);
            return true;
        }
        if (a24.d(str2, hi5.b)) {
            oo1.b(gf4Var, pn1Var);
            return true;
        }
        if (str2.equals("noscript")) {
            pn1Var.G(gf4Var);
            pn1Var.l = oo1.V;
            return true;
        }
        if (str2.equals("script")) {
            pn1Var.c.p(bi4.W);
            pn1Var.m = pn1Var.l;
            pn1Var.l = mo1Var;
            pn1Var.G(gf4Var);
            return true;
        }
        if (str2.equals("head")) {
            pn1Var.u(this);
            return false;
        }
        if (!str2.equals("template")) {
            pn1Var.j("head");
            return pn1Var.i(zhVar);
        }
        pn1Var.G(gf4Var);
        pn1Var.q.add(null);
        pn1Var.u = false;
        yn1 yn1Var = oo1.i0;
        pn1Var.l = yn1Var;
        pn1Var.Q(yn1Var);
        return true;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum jo1 extends oo1 {
    public jo1() {
        super("InHeadNoscript", 4);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (zhVar.o()) {
            pn1Var.u(this);
            return true;
        }
        if (zhVar.s() && ((gf4) zhVar).U.equals("html")) {
            return oo1.X.d(zhVar, pn1Var);
        }
        boolean zR = zhVar.r();
        io1 io1Var = oo1.U;
        if (zR && ((ff4) zhVar).U.equals("noscript")) {
            pn1Var.h();
            pn1Var.l = io1Var;
            return true;
        }
        if (oo1.a(zhVar) || zhVar.n() || (zhVar.s() && a24.d(((gf4) zhVar).U, hi5.f))) {
            return io1Var.d(zhVar, pn1Var);
        }
        if (zhVar.r() && ((ff4) zhVar).U.equals("br")) {
            pn1Var.u(this);
            bf4 bf4Var = new bf4(5, 3);
            bf4Var.T = zhVar.toString();
            pn1Var.D(bf4Var);
            return true;
        }
        if ((zhVar.s() && a24.d(((gf4) zhVar).U, hi5.H)) || zhVar.r()) {
            pn1Var.u(this);
            return false;
        }
        pn1Var.u(this);
        bf4 bf4Var2 = new bf4(5, 3);
        bf4Var2.T = zhVar.toString();
        pn1Var.D(bf4Var2);
        return true;
    }
}

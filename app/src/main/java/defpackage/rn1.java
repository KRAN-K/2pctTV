package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum rn1 extends oo1 {
    public rn1() {
        super("InCaption", 10);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        boolean zR = zhVar.r();
        no1 no1Var = oo1.Z;
        if (zR && ((ff4) zhVar).U.equals("caption")) {
            if (!pn1Var.C("caption")) {
                pn1Var.u(this);
                return false;
            }
            pn1Var.w(false);
            if (!pn1Var.b("caption")) {
                pn1Var.u(this);
            }
            pn1Var.O("caption");
            pn1Var.o();
            pn1Var.l = no1Var;
            return true;
        }
        if ((!zhVar.s() || !a24.d(((gf4) zhVar).U, hi5.x)) && (!zhVar.r() || !((ff4) zhVar).U.equals("table"))) {
            if (!zhVar.r() || !a24.d(((ff4) zhVar).U, hi5.I)) {
                return oo1.X.d(zhVar, pn1Var);
            }
            pn1Var.u(this);
            return false;
        }
        if (!pn1Var.C("caption")) {
            pn1Var.u(this);
            return false;
        }
        pn1Var.w(false);
        if (!pn1Var.b("caption")) {
            pn1Var.u(this);
        }
        pn1Var.O("caption");
        pn1Var.o();
        pn1Var.l = no1Var;
        no1Var.d(zhVar, pn1Var);
        return true;
    }
}

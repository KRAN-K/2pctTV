package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum xn1 extends oo1 {
    public xn1() {
        super("InSelectInTable", 16);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        boolean zS = zhVar.s();
        String[] strArr = hi5.F;
        if (zS && a24.d(((gf4) zhVar).U, strArr)) {
            pn1Var.u(this);
            pn1Var.O("select");
            pn1Var.U();
            return pn1Var.i(zhVar);
        }
        if (zhVar.r()) {
            ff4 ff4Var = (ff4) zhVar;
            if (a24.d(ff4Var.U, strArr)) {
                pn1Var.u(this);
                if (!pn1Var.C(ff4Var.U)) {
                    return false;
                }
                pn1Var.O("select");
                pn1Var.U();
                return pn1Var.i(zhVar);
            }
        }
        return oo1.g0.d(zhVar, pn1Var);
    }
}

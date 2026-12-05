package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum yn1 extends oo1 {
    public yn1() {
        super("InTemplate", 17);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        int iB = t00.B(zhVar.S);
        lo1 lo1Var = oo1.X;
        if (iB != 0) {
            io1 io1Var = oo1.U;
            if (iB == 1) {
                String str = ((gf4) zhVar).U;
                if (a24.d(str, hi5.J)) {
                    io1Var.d(zhVar, pn1Var);
                    return true;
                }
                if (a24.d(str, hi5.K)) {
                    pn1Var.P();
                    no1 no1Var = oo1.Z;
                    pn1Var.Q(no1Var);
                    pn1Var.l = no1Var;
                    return pn1Var.i(zhVar);
                }
                if (str.equals("col")) {
                    pn1Var.P();
                    sn1 sn1Var = oo1.c0;
                    pn1Var.Q(sn1Var);
                    pn1Var.l = sn1Var;
                    return pn1Var.i(zhVar);
                }
                if (str.equals(TranslateLanguage.TURKISH)) {
                    pn1Var.P();
                    tn1 tn1Var = oo1.d0;
                    pn1Var.Q(tn1Var);
                    pn1Var.l = tn1Var;
                    return pn1Var.i(zhVar);
                }
                if (!str.equals("td") && !str.equals(TranslateLanguage.THAI)) {
                    pn1Var.P();
                    pn1Var.Q(lo1Var);
                    pn1Var.l = lo1Var;
                    return pn1Var.i(zhVar);
                }
                pn1Var.P();
                un1 un1Var = oo1.e0;
                pn1Var.Q(un1Var);
                pn1Var.l = un1Var;
                return pn1Var.i(zhVar);
            }
            if (iB == 2) {
                if (((ff4) zhVar).U.equals("template")) {
                    io1Var.d(zhVar, pn1Var);
                    return true;
                }
                pn1Var.u(this);
                return false;
            }
            if (iB != 3 && iB != 4) {
                if (iB != 6) {
                    throw new IllegalStateException("Unexpected state: ".concat(cd2.D(zhVar.S)));
                }
                if (pn1Var.L("template")) {
                    pn1Var.u(this);
                    pn1Var.O("template");
                    pn1Var.o();
                    pn1Var.P();
                    pn1Var.U();
                    if (pn1Var.l != oo1.i0 && pn1Var.r.size() < 12) {
                        return pn1Var.i(zhVar);
                    }
                }
                return true;
            }
        }
        lo1Var.d(zhVar, pn1Var);
        return true;
    }
}

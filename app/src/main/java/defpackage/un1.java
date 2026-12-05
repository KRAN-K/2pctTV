package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum un1 extends oo1 {
    public un1() {
        super("InRow", 13);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        boolean zS = zhVar.s();
        no1 no1Var = oo1.Z;
        tn1 tn1Var = oo1.d0;
        if (zS) {
            gf4 gf4Var = (gf4) zhVar;
            String str = gf4Var.U;
            if (a24.d(str, hi5.u)) {
                pn1Var.r();
                pn1Var.G(gf4Var);
                pn1Var.l = oo1.f0;
                pn1Var.q.add(null);
                return true;
            }
            if (!a24.d(str, hi5.C)) {
                return no1Var.d(zhVar, pn1Var);
            }
            if (!pn1Var.C(TranslateLanguage.TURKISH)) {
                pn1Var.u(this);
                return false;
            }
            pn1Var.r();
            pn1Var.h();
            pn1Var.l = tn1Var;
            return pn1Var.i(zhVar);
        }
        if (!zhVar.r()) {
            return no1Var.d(zhVar, pn1Var);
        }
        String str2 = ((ff4) zhVar).U;
        if (str2.equals(TranslateLanguage.TURKISH)) {
            if (!pn1Var.C(str2)) {
                pn1Var.u(this);
                return false;
            }
            pn1Var.r();
            pn1Var.h();
            pn1Var.l = tn1Var;
            return true;
        }
        if (str2.equals("table")) {
            if (!pn1Var.C(TranslateLanguage.TURKISH)) {
                pn1Var.u(this);
                return false;
            }
            pn1Var.r();
            pn1Var.h();
            pn1Var.l = tn1Var;
            return pn1Var.i(zhVar);
        }
        if (!a24.d(str2, hi5.r)) {
            if (!a24.d(str2, hi5.D)) {
                return no1Var.d(zhVar, pn1Var);
            }
            pn1Var.u(this);
            return false;
        }
        if (!pn1Var.C(str2)) {
            pn1Var.u(this);
            return false;
        }
        if (!pn1Var.C(TranslateLanguage.TURKISH)) {
            return false;
        }
        pn1Var.r();
        pn1Var.h();
        pn1Var.l = tn1Var;
        return pn1Var.i(zhVar);
    }
}

package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum tn1 extends oo1 {
    public tn1() {
        super("InTableBody", 12);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        int iB = t00.B(zhVar.S);
        no1 no1Var = oo1.Z;
        if (iB == 1) {
            gf4 gf4Var = (gf4) zhVar;
            String str = gf4Var.U;
            if (str.equals(TranslateLanguage.TURKISH)) {
                pn1Var.p("tbody", "tfoot", "thead", "template");
                pn1Var.G(gf4Var);
                pn1Var.l = oo1.e0;
                return true;
            }
            if (!a24.d(str, hi5.u)) {
                return a24.d(str, hi5.A) ? e(zhVar, pn1Var) : no1Var.d(zhVar, pn1Var);
            }
            pn1Var.u(this);
            pn1Var.k(TranslateLanguage.TURKISH);
            return pn1Var.i(gf4Var);
        }
        if (iB != 2) {
            return no1Var.d(zhVar, pn1Var);
        }
        String str2 = ((ff4) zhVar).U;
        if (!a24.d(str2, hi5.G)) {
            if (str2.equals("table")) {
                return e(zhVar, pn1Var);
            }
            if (!a24.d(str2, hi5.B)) {
                return no1Var.d(zhVar, pn1Var);
            }
            pn1Var.u(this);
            return false;
        }
        if (!pn1Var.C(str2)) {
            pn1Var.u(this);
            return false;
        }
        pn1Var.p("tbody", "tfoot", "thead", "template");
        pn1Var.h();
        pn1Var.l = no1Var;
        return true;
    }

    public final boolean e(zh zhVar, pn1 pn1Var) {
        if (!pn1Var.C("tbody") && !pn1Var.C("thead") && !pn1Var.z("tfoot")) {
            pn1Var.u(this);
            return false;
        }
        pn1Var.p("tbody", "tfoot", "thead", "template");
        pn1Var.j(pn1Var.a().U.S);
        return pn1Var.i(zhVar);
    }
}

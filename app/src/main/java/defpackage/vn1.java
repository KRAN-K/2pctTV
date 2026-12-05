package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum vn1 extends oo1 {
    public vn1() {
        super("InCell", 14);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        boolean zR = zhVar.r();
        lo1 lo1Var = oo1.X;
        if (!zR) {
            if (!zhVar.s() || !a24.d(((gf4) zhVar).U, hi5.x)) {
                return lo1Var.d(zhVar, pn1Var);
            }
            if (!pn1Var.C("td") && !pn1Var.C(TranslateLanguage.THAI)) {
                pn1Var.u(this);
                return false;
            }
            if (pn1Var.C("td")) {
                pn1Var.j("td");
            } else {
                pn1Var.j(TranslateLanguage.THAI);
            }
            return pn1Var.i(zhVar);
        }
        String str = ((ff4) zhVar).U;
        if (!a24.d(str, hi5.u)) {
            if (a24.d(str, hi5.v)) {
                pn1Var.u(this);
                return false;
            }
            if (!a24.d(str, hi5.w)) {
                return lo1Var.d(zhVar, pn1Var);
            }
            if (!pn1Var.C(str)) {
                pn1Var.u(this);
                return false;
            }
            if (pn1Var.C("td")) {
                pn1Var.j("td");
            } else {
                pn1Var.j(TranslateLanguage.THAI);
            }
            return pn1Var.i(zhVar);
        }
        boolean zC = pn1Var.C(str);
        un1 un1Var = oo1.e0;
        if (!zC) {
            pn1Var.u(this);
            pn1Var.l = un1Var;
            return false;
        }
        pn1Var.w(false);
        if (!pn1Var.b(str)) {
            pn1Var.u(this);
        }
        pn1Var.O(str);
        pn1Var.o();
        pn1Var.l = un1Var;
        return true;
    }
}

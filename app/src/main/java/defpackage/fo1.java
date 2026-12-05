package defpackage;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum fo1 extends oo1 {
    public fo1() {
        super("ForeignContent", 23);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        qi qiVar;
        qi qiVar2;
        qi qiVar3;
        c11 c11VarA;
        int iB = t00.B(zhVar.S);
        if (iB == 0) {
            pn1Var.u(this);
            return true;
        }
        if (iB == 1) {
            gf4 gf4Var = (gf4) zhVar;
            if (a24.c(gf4Var.U, hi5.L)) {
                return pn1Var.l.d(zhVar, pn1Var);
            }
            if (gf4Var.U.equals("font") && (((qiVar = gf4Var.W) != null && qiVar.p("color") != -1) || (((qiVar2 = gf4Var.W) != null && qiVar2.p(OptionalModuleUtils.FACE) != -1) || ((qiVar3 = gf4Var.W) != null && qiVar3.p("size") != -1)))) {
                return pn1Var.l.d(zhVar, pn1Var);
            }
            pn1Var.I(gf4Var, pn1Var.a().U.T);
            return true;
        }
        if (iB == 2) {
            ff4 ff4Var = (ff4) zhVar;
            if (ff4Var.U.equals("br") || ff4Var.U.equals("p")) {
                return pn1Var.l.d(zhVar, pn1Var);
            }
            if (ff4Var.U.equals("script") && pn1Var.e.size() != 0 && (c11VarA = pn1Var.a()) != null) {
                w84 w84Var = c11VarA.U;
                if (w84Var.S.equals("script") && w84Var.T.equals("http://www.w3.org/2000/svg")) {
                    pn1Var.h();
                    return true;
                }
            }
            ArrayList arrayList = pn1Var.e;
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("Stack unexpectedly empty");
            }
            int size = arrayList.size() - 1;
            c11 c11Var = (c11) arrayList.get(size);
            if (!c11Var.x(ff4Var.U)) {
                pn1Var.u(this);
            }
            while (size != 0) {
                if (c11Var.x(ff4Var.U)) {
                    String str = c11Var.U.S;
                    for (int size2 = pn1Var.e.size() - 1; size2 >= 0 && !pn1Var.h().x(str); size2--) {
                    }
                    break;
                }
                size--;
                c11Var = (c11) arrayList.get(size);
                if (c11Var.U.T.equals("http://www.w3.org/1999/xhtml")) {
                    return pn1Var.l.d(zhVar, pn1Var);
                }
            }
        } else {
            if (iB == 3) {
                pn1Var.F((cf4) zhVar);
                return true;
            }
            if (iB == 4) {
                bf4 bf4Var = (bf4) zhVar;
                if (bf4Var.T.equals(oo1.p0)) {
                    pn1Var.u(this);
                    return true;
                }
                if (oo1.a(bf4Var)) {
                    pn1Var.D(bf4Var);
                    return true;
                }
                pn1Var.D(bf4Var);
                pn1Var.u = false;
                return true;
            }
            if (iB != 6) {
                throw new IllegalStateException("Unexpected state: ".concat(cd2.D(zhVar.S)));
            }
        }
        return true;
    }
}

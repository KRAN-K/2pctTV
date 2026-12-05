package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum qn1 extends oo1 {
    public qn1() {
        super("InTableText", 9);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (zhVar.S == 5) {
            bf4 bf4Var = (bf4) zhVar;
            if (bf4Var.T.equals(oo1.p0)) {
                pn1Var.u(this);
                return false;
            }
            pn1Var.s.add(bf4Var.clone());
            return true;
        }
        if (pn1Var.s.size() > 0) {
            zh zhVar2 = pn1Var.g;
            ArrayList arrayList = pn1Var.s;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                bf4 bf4Var2 = (bf4) obj;
                pn1Var.g = bf4Var2;
                if (oo1.a(bf4Var2)) {
                    pn1Var.D(bf4Var2);
                } else {
                    pn1Var.u(this);
                    boolean zD = a24.d(pn1Var.a().U.S, hi5.z);
                    lo1 lo1Var = oo1.X;
                    if (zD) {
                        pn1Var.v = true;
                        lo1Var.d(bf4Var2, pn1Var);
                        pn1Var.v = false;
                    } else {
                        lo1Var.d(bf4Var2, pn1Var);
                    }
                }
            }
            pn1Var.g = zhVar2;
            pn1Var.s.clear();
        }
        pn1Var.l = pn1Var.m;
        return pn1Var.i(zhVar);
    }
}

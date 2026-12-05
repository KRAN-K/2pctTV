package defpackage;

import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u41 extends e51 {
    public final /* synthetic */ int a;

    public /* synthetic */ u41(int i) {
        this.a = i;
    }

    @Override // defpackage.e51
    public int a() {
        switch (this.a) {
            case 0:
                return 10;
            case 6:
                return 1;
            case 7:
                return -1;
            case 8:
                return 1;
            default:
                return super.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        f11 f11Var;
        switch (this.a) {
            case 0:
                return true;
            case 1:
                for (rq2 rq2VarT = c11Var2.t(); rq2VarT != null; rq2VarT = rq2VarT.y()) {
                    if (rq2VarT instanceof ha4) {
                        if (!a24.e(((ha4) rq2VarT).M())) {
                            return false;
                        }
                    } else {
                        if (!(rq2VarT instanceof qd0) && !(rq2VarT instanceof g75) && !(rq2VarT instanceof cx0)) {
                            return false;
                        }
                    }
                }
                return true;
            case 2:
                c11 c11Var3 = (c11) c11Var2.R;
                return (c11Var3 == null || (c11Var3 instanceof bx0) || c11Var2 != c11Var3.T()) ? false : true;
            case 3:
                c11 c11Var4 = (c11) c11Var2.R;
                if (c11Var4 != null && !(c11Var4 instanceof bx0)) {
                    int iN = c11Var4.n();
                    c11 c11Var5 = null;
                    for (rq2 rq2VarF = iN == 0 ? null : (rq2) c11Var4.s().get(iN - 1); rq2VarF != null; rq2VarF = rq2VarF.F()) {
                        if (rq2VarF instanceof c11) {
                            c11Var5 = (c11) rq2VarF;
                            if (c11Var2 == c11Var5) {
                                return true;
                            }
                        }
                    }
                    if (c11Var2 == c11Var5) {
                        return true;
                    }
                }
                return false;
            case 4:
                rq2 rq2Var = c11Var2.R;
                c11 c11Var6 = (c11) rq2Var;
                if (c11Var6 == null || (c11Var6 instanceof bx0)) {
                    return false;
                }
                if (rq2Var == null) {
                    f11Var = new f11(0);
                } else {
                    List<c11> listO = ((c11) rq2Var).O();
                    f11 f11Var2 = new f11(listO.size() - 1);
                    for (c11 c11Var7 : listO) {
                        if (c11Var7 != c11Var2) {
                            f11Var2.add(c11Var7);
                        }
                    }
                    f11Var = f11Var2;
                }
                return f11Var.isEmpty();
            case 5:
                c11 c11Var8 = (c11) c11Var2.R;
                if (c11Var8 == null || (c11Var8 instanceof bx0)) {
                    return false;
                }
                int i = 0;
                for (c11 c11VarT = c11Var8.T(); c11VarT != null; c11VarT = c11VarT.W()) {
                    if (c11VarT.U.S.equals(c11Var2.U.S)) {
                        i++;
                    }
                    if (i > 1) {
                        if (i == 1) {
                            return true;
                        }
                        return false;
                    }
                }
                if (i == 1) {
                    return true;
                }
                return false;
            case 6:
                if (c11Var instanceof bx0) {
                    c11Var = c11Var.T();
                }
                return c11Var2 == c11Var;
            case 7:
                if (c11Var2 instanceof fe3) {
                    return true;
                }
                for (rq2 rq2Var2 : (List) c11Var2.W.stream().filter(new y01()).map(new z01(0)).collect(Collectors.collectingAndThen(Collectors.toList(), new z01(1)))) {
                    w84 w84Var = c11Var2.U;
                    String str = w84Var.R;
                    fe3 fe3Var = new fe3(w84.b(str, y06.b(str), w84Var.T, lx2.d), c11Var2.l(), c11Var2.j());
                    rq2Var2.J(fe3Var);
                    fe3Var.M(rq2Var2);
                }
                return false;
            default:
                return c11Var == c11Var2;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "*";
            case 1:
                return ":empty";
            case 2:
                return ":first-child";
            case 3:
                return ":last-child";
            case 4:
                return ":only-child";
            case 5:
                return ":only-of-type";
            case 6:
                return ":root";
            case 7:
                return ":matchText";
            default:
                return "";
        }
    }
}

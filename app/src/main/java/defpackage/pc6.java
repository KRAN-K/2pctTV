package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class pc6 {
    public static o45 a(ii0 ii0Var, int i, ArrayList arrayList, o45 o45Var) {
        int i2;
        int i3 = i == 0 ? ii0Var.n0 : ii0Var.o0;
        if (i3 != -1 && (o45Var == null || i3 != o45Var.b)) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                o45 o45Var2 = (o45) arrayList.get(i4);
                if (o45Var2.b == i3) {
                    if (o45Var != null) {
                        o45Var.c(i, o45Var2);
                        arrayList.remove(o45Var);
                    }
                    o45Var = o45Var2;
                    break;
                }
            }
        } else if (i3 != -1) {
            return o45Var;
        }
        if (o45Var == null) {
            if (ii0Var instanceof xk1) {
                xk1 xk1Var = (xk1) ii0Var;
                int i5 = 0;
                while (true) {
                    if (i5 >= xk1Var.r0) {
                        i2 = -1;
                        break;
                    }
                    ii0 ii0Var2 = xk1Var.q0[i5];
                    if ((i == 0 && (i2 = ii0Var2.n0) != -1) || (i == 1 && (i2 = ii0Var2.o0) != -1)) {
                        break;
                    }
                    i5++;
                }
                if (i2 != -1) {
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        o45 o45Var3 = (o45) arrayList.get(i6);
                        if (o45Var3.b == i2) {
                            o45Var = o45Var3;
                            break;
                        }
                    }
                }
            }
            if (o45Var == null) {
                o45Var = new o45();
                o45Var.a = new ArrayList();
                o45Var.d = null;
                o45Var.e = -1;
                int i7 = o45.f;
                o45.f = i7 + 1;
                o45Var.b = i7;
                o45Var.c = i;
            }
            arrayList.add(o45Var);
        }
        int i8 = o45Var.b;
        ArrayList arrayList2 = o45Var.a;
        if (arrayList2.contains(ii0Var)) {
            return o45Var;
        }
        arrayList2.add(ii0Var);
        if (ii0Var instanceof fj1) {
            fj1 fj1Var = (fj1) ii0Var;
            fj1Var.t0.c(fj1Var.u0 == 0 ? 1 : 0, o45Var, arrayList);
        }
        if (i == 0) {
            ii0Var.n0 = i8;
            ii0Var.I.c(i, o45Var, arrayList);
            ii0Var.K.c(i, o45Var, arrayList);
        } else {
            ii0Var.o0 = i8;
            ii0Var.J.c(i, o45Var, arrayList);
            ii0Var.M.c(i, o45Var, arrayList);
            ii0Var.L.c(i, o45Var, arrayList);
        }
        ii0Var.P.c(i, o45Var, arrayList);
        return o45Var;
    }

    public static boolean b(int i, int i2, int i3, int i4) {
        return (i3 == 1 || i3 == 2 || (i3 == 4 && i != 2)) || (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2));
    }
}

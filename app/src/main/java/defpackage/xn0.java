package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xn0 {
    public final Class a;
    public final List b;
    public final kl3 c;
    public final l83 d;
    public final String e;

    public xn0(Class cls, Class cls2, Class cls3, List list, kl3 kl3Var, l65 l65Var) {
        this.a = cls;
        this.b = list;
        this.c = kl3Var;
        this.d = l65Var;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final al3 a(int i, int i2, wm0 wm0Var, lv2 lv2Var, jf4 jf4Var) {
        al3 al3VarA;
        rj4 rj4Var;
        int iN;
        boolean z;
        boolean z2;
        boolean z3;
        Object om0Var;
        String str;
        l83 l83Var = this.d;
        Object objC = l83Var.c();
        j26.c(objC, "Argument must not be null");
        List list = (List) objC;
        try {
            al3 al3VarB = b(wm0Var, i, i2, lv2Var, list);
            l83Var.a(list);
            wn0 wn0Var = (wn0) jf4Var.T;
            int i3 = jf4Var.S;
            un0 un0Var = wn0Var.R;
            Class<?> cls = al3VarB.get().getClass();
            fl3 fl3VarF = null;
            if (i3 != 4) {
                rj4 rj4VarE = un0Var.e(cls);
                rj4Var = rj4VarE;
                al3VarA = rj4VarE.a(wn0Var.Y, al3VarB, wn0Var.c0, wn0Var.d0);
            } else {
                al3VarA = al3VarB;
                rj4Var = null;
            }
            if (!al3VarB.equals(al3VarA)) {
                al3VarB.b();
            }
            if (((m31) un0Var.c.b.d).f(al3VarA.d()) != null) {
                fl3VarF = ((m31) un0Var.c.b.d).f(al3VarA.d());
                if (fl3VarF == null) {
                    throw new bj3(al3VarA.d());
                }
                iN = fl3VarF.n(wn0Var.f0);
            } else {
                iN = 3;
            }
            fl3 fl3Var = fl3VarF;
            h02 h02Var = wn0Var.k0;
            ArrayList arrayListB = un0Var.b();
            int size = arrayListB.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z = false;
                    break;
                }
                if (((gm2) arrayListB.get(i4)).a.equals(h02Var)) {
                    z = true;
                    break;
                }
                i4++;
            }
            switch (wn0Var.e0.a) {
                default:
                    z2 = true;
                    if (((z || i3 != 3) && i3 != 1) || iN != 2) {
                    }
                case 0:
                case 1:
                    z2 = false;
                    break;
            }
            if (z2) {
                if (fl3Var == null) {
                    throw new bj3(al3VarA.get().getClass());
                }
                int iB = t00.B(iN);
                if (iB == 0) {
                    z3 = true;
                    om0Var = new om0(wn0Var.k0, wn0Var.Z);
                } else {
                    if (iB != 1) {
                        if (iN == 1) {
                            str = "SOURCE";
                        } else if (iN != 2) {
                            str = iN != 3 ? "null" : "NONE";
                        } else {
                            str = "TRANSFORMED";
                        }
                        throw new IllegalArgumentException("Unknown strategy: ".concat(str));
                    }
                    z3 = true;
                    om0Var = new cl3(un0Var.c.a, wn0Var.k0, wn0Var.Z, wn0Var.c0, wn0Var.d0, rj4Var, cls, wn0Var.f0);
                }
                r62 r62Var = (r62) r62.V.c();
                r62Var.U = 0;
                r62Var.T = z3;
                r62Var.S = al3VarA;
                l65 l65Var = wn0Var.W;
                l65Var.S = om0Var;
                l65Var.T = fl3Var;
                l65Var.U = r62Var;
                al3VarA = r62Var;
            }
            return this.c.v(al3VarA, lv2Var);
        } catch (Throwable th) {
            l83Var.a(list);
            throw th;
        }
    }

    public final al3 b(wm0 wm0Var, int i, int i2, lv2 lv2Var, List list) throws sh1 {
        List list2 = this.b;
        int size = list2.size();
        al3 al3VarB = null;
        for (int i3 = 0; i3 < size; i3++) {
            dl3 dl3Var = (dl3) list2.get(i3);
            try {
                if (dl3Var.a(wm0Var.p(), lv2Var)) {
                    al3VarB = dl3Var.b(wm0Var.p(), i, i2, lv2Var);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(dl3Var);
                }
                list.add(e);
            }
            if (al3VarB != null) {
                break;
            }
        }
        if (al3VarB != null) {
            return al3VarB;
        }
        throw new sh1(this.e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}

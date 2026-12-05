package defpackage;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cj1 {
    public final x51 a = x51.T;
    public final int b = 1;
    public final l91 c = s91.R;
    public final HashMap d = new HashMap();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final int g = 2;
    public final int h = 2;
    public final boolean i = true;
    public final boolean j = true;
    public final te4 k = xe4.R;
    public final ue4 l = xe4.S;
    public final LinkedList m = new LinkedList();

    public final jj a() {
        int i;
        at4 at4Var;
        at4 at4Var2;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size + 3);
        arrayList3.addAll(arrayList);
        Collections.reverse(arrayList3);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        Collections.reverse(arrayList4);
        arrayList3.addAll(arrayList4);
        boolean z = dz3.a;
        int i2 = this.g;
        if (i2 != 2 && (i = this.h) != 2) {
            xg xgVar = new xg(zp0.b, i2, i);
            at4 at4Var3 = et4.a;
            at4 at4Var4 = new at4(Date.class, xgVar, 0);
            if (z) {
                cz3 cz3Var = dz3.c;
                cz3Var.getClass();
                at4Var = new at4(cz3Var.a, new xg(cz3Var, i2, i), 0);
                cz3 cz3Var2 = dz3.b;
                cz3Var2.getClass();
                at4Var2 = new at4(cz3Var2.a, new xg(cz3Var2, i2, i), 0);
            } else {
                at4Var = null;
                at4Var2 = null;
            }
            arrayList3.add(at4Var4);
            if (z) {
                arrayList3.add(at4Var);
                arrayList3.add(at4Var2);
            }
        }
        return new jj(this.a, this.c, new HashMap(this.d), this.i, this.j, this.b, new ArrayList(arrayList), new ArrayList(arrayList2), arrayList3, this.k, this.l, new ArrayList(this.m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Class cls, hy1 hy1Var) {
        gt4 gt4Var = gt4.get((Type) cls);
        sk4 sk4Var = new sk4(hy1Var, gt4Var, gt4Var.getType() == gt4Var.getRawType());
        ArrayList arrayList = this.e;
        arrayList.add(sk4Var);
        if (hy1Var instanceof ys4) {
            at4 at4Var = et4.a;
            arrayList.add(new at4(gt4.get((Type) cls), (ys4) hy1Var, 2));
        }
    }
}

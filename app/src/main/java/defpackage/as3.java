package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class as3 extends bs3 {
    public static vr3 b(Iterator it) {
        xv1.f(it, "<this>");
        return new nh0(new zg(it, 4));
    }

    public static uw0 c(vr3 vr3Var, df1 df1Var) {
        xv1.f(df1Var, "selector");
        return new uw0(vr3Var, df1Var, 0);
    }

    public static vr3 d(vr3 vr3Var, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return vr3Var;
        }
        return vr3Var instanceof gz0 ? ((gz0) vr3Var).b(i) : new fz0(vr3Var, i, 0);
    }

    public static na1 e(vr3 vr3Var, df1 df1Var) {
        xv1.f(df1Var, "predicate");
        return new na1(vr3Var, true, df1Var);
    }

    public static na1 f(vr3 vr3Var, df1 df1Var) {
        xv1.f(df1Var, "predicate");
        return new na1(vr3Var, false, df1Var);
    }

    public static Object g(vr3 vr3Var) {
        Iterator it = vr3Var.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static eb1 h(vr3 vr3Var, df1 df1Var) {
        xv1.f(df1Var, "transform");
        return new eb1(vr3Var, df1Var, cs3.R);
    }

    public static vr3 i(Object obj, df1 df1Var) {
        xv1.f(df1Var, "nextFunction");
        return obj == null ? m21.a : new ia1(new a7(obj, 16), df1Var);
    }

    public static String j(vr3 vr3Var, String str, df1 df1Var, int i) {
        if ((i & 32) != 0) {
            df1Var = null;
        }
        xv1.f(vr3Var, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : vr3Var) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            d24.a(sb, obj, df1Var);
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    public static xj4 k(vr3 vr3Var, df1 df1Var) {
        xv1.f(df1Var, "transform");
        return new xj4(vr3Var, df1Var);
    }

    public static na1 l(vr3 vr3Var, df1 df1Var) {
        xv1.f(vr3Var, "<this>");
        xv1.f(df1Var, "transform");
        return f(new xj4(vr3Var, df1Var), p93.c0);
    }

    public static Comparable m(na1 na1Var) {
        ma1 ma1Var = new ma1(na1Var);
        if (!ma1Var.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) ma1Var.next();
        while (ma1Var.hasNext()) {
            Comparable comparable2 = (Comparable) ma1Var.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static vr3 n(vr3 vr3Var, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return m21.a;
        }
        return vr3Var instanceof gz0 ? ((gz0) vr3Var).a(i) : new fz0(vr3Var, i, 1);
    }

    public static List o(vr3 vr3Var) {
        xv1.f(vr3Var, "<this>");
        Iterator it = vr3Var.iterator();
        if (!it.hasNext()) {
            return j21.R;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return v66.p(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static final List p(vr3 vr3Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = vr3Var.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static Set q(vr3 vr3Var) {
        Iterator it = vr3Var.iterator();
        if (!it.hasNext()) {
            return n21.R;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return cu3.h(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }
}

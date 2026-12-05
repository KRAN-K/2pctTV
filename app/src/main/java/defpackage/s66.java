package defpackage;

import java.io.Closeable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class s66 {
    public static final void a(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                pa6.a(th, th2);
            }
        }
    }

    public static boolean b(Object obj, Set set) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static zt3 c(Set set, d93 d93Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof zt3)) {
                return new au3(set2, d93Var);
            }
            zt3 zt3Var = (zt3) set2;
            d93 d93Var2 = zt3Var.S;
            d93Var2.getClass();
            return new au3((SortedSet) zt3Var.R, new e93(Arrays.asList(d93Var2, d93Var)));
        }
        if (!(set instanceof zt3)) {
            set.getClass();
            return new zt3(set, d93Var);
        }
        zt3 zt3Var2 = (zt3) set;
        d93 d93Var3 = zt3Var2.S;
        d93Var3.getClass();
        return new zt3(zt3Var2.R, new e93(Arrays.asList(d93Var3, d93Var)));
    }

    public static int d(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static yt3 e(Set set, wt1 wt1Var) {
        l26.e(set, "set1");
        l26.e(wt1Var, "set2");
        return new yt3(set, wt1Var);
    }
}

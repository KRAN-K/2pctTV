package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cu3 {
    public static xt3 a(xt3 xt3Var) {
        y72 y72Var = xt3Var.R;
        y72Var.b();
        return y72Var.Z > 0 ? xt3Var : xt3.S;
    }

    public static void b(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    public static void c(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(cd2.m(i, str, " cannot be negative but was: "));
        }
    }

    public static LinkedHashSet d(Object obj, Set set) {
        xv1.f(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(q82.c(set.size()));
        boolean z = false;
        for (Object obj2 : set) {
            boolean z2 = true;
            if (!z && xv1.a(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set e(Set set, Set set2) {
        xv1.f(set2, "elements");
        Collection<?> collectionG = oc0.G(set2);
        if (collectionG.isEmpty()) {
            return ic0.B0(set);
        }
        if (!(collectionG instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionG);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!collectionG.contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static LinkedHashSet f(Object obj, Set set) {
        xv1.f(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(q82.c(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    public static LinkedHashSet g(Set set, Iterable iterable) {
        int size;
        xv1.f(set, "<this>");
        xv1.f(iterable, "elements");
        Integer numValueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(q82.c(size));
        linkedHashSet.addAll(set);
        oc0.F(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set h(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        xv1.e(setSingleton, "singleton(...)");
        return setSingleton;
    }

    public static Set i(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return n21.R;
        }
        if (length == 1) {
            return h(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(q82.c(objArr.length));
        yg.B(objArr, linkedHashSet);
        return linkedHashSet;
    }
}

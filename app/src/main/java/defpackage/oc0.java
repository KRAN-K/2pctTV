package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oc0 extends nc0 {
    public static void F(Iterable iterable, Collection collection) {
        xv1.f(collection, "<this>");
        xv1.f(iterable, "elements");
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static final Collection G(Iterable iterable) {
        xv1.f(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : ic0.w0(iterable);
    }

    public static boolean H(List list, df1 df1Var) {
        int i;
        xv1.f(list, "<this>");
        boolean z = false;
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof a02) && !(list instanceof b02)) {
                ft4.i(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Boolean) df1Var.invoke(it.next())).booleanValue()) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        int iU = jc0.u(list);
        if (iU >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                Object obj = list.get(i2);
                if (!((Boolean) df1Var.invoke(obj)).booleanValue()) {
                    if (i != i2) {
                        list.set(i, obj);
                    }
                    i++;
                }
                if (i2 == iU) {
                    break;
                }
                i2++;
            }
        } else {
            i = 0;
        }
        if (i >= list.size()) {
            return false;
        }
        int iU2 = jc0.u(list);
        if (i <= iU2) {
            while (true) {
                list.remove(iU2);
                if (iU2 == i) {
                    break;
                }
                iU2--;
            }
        }
        return true;
    }

    public static Object I(ArrayList arrayList) {
        xv1.f(arrayList, "<this>");
        if (arrayList.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return arrayList.remove(jc0.u(arrayList));
    }
}

package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ic0 extends oc0 {
    public static Set A0(Iterable iterable) {
        xv1.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        t0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set B0(Iterable iterable) {
        xv1.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return cu3.h(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(q82.c(collection.size()));
                t0(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            t0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : cu3.h(linkedHashSet2.iterator().next());
            }
        }
        return n21.R;
    }

    public static Set C0(Set set, Set set2) {
        Set setA0 = A0(set);
        oc0.F(set2, setA0);
        return setA0;
    }

    public static eu1 D0(List list) {
        xv1.f(list, "<this>");
        return new eu1(new a7(list, 3));
    }

    public static ArrayList E0(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        Iterator it2 = arrayList.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(kc0.B(list, 10), kc0.B(arrayList, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList2.add(new qw2(it.next(), it2.next()));
        }
        return arrayList2;
    }

    public static final int J(int i, List list) {
        if (i >= 0 && i <= jc0.u(list)) {
            return jc0.u(list) - i;
        }
        StringBuilder sbL = sc0.l(i, "Element index ", " must be in range [");
        sbL.append(new mv1(0, jc0.u(list), 1));
        sbL.append("].");
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public static final int K(int i, List list) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder sbL = sc0.l(i, "Position index ", " must be in range [");
        sbL.append(new mv1(0, list.size(), 1));
        sbL.append("].");
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public static zg L(Iterable iterable) {
        xv1.f(iterable, "<this>");
        return new zg(iterable, 1);
    }

    public static ArrayList M(Iterable iterable, int i) {
        Iterator it;
        xv1.f(iterable, "<this>");
        a76.a(i, i);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = iterable.iterator();
            xv1.f(it2, "iterator");
            if (it2.hasNext()) {
                yw3 yw3Var = new yw3(i, i, it2, null);
                wr3 wr3Var = new wr3();
                wr3Var.U = bv2.a(wr3Var, wr3Var, yw3Var);
                it = wr3Var;
            } else {
                it = i21.R;
            }
            while (it.hasNext()) {
                arrayList.add((List) it.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i) + (size % i == 0 ? 0 : 1));
        int i2 = 0;
        while (i2 >= 0 && i2 < size) {
            int i3 = size - i2;
            if (i <= i3) {
                i3 = i;
            }
            ArrayList arrayList3 = new ArrayList(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList3.add(list.get(i4 + i2));
            }
            arrayList2.add(arrayList3);
            i2 += i;
        }
        return arrayList2;
    }

    public static boolean N(Iterable iterable, Serializable serializable) {
        int iIndexOf;
        xv1.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(serializable);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(serializable);
        } else {
            int i = 0;
            for (Object obj : iterable) {
                if (i < 0) {
                    jc0.A();
                    throw null;
                }
                if (xv1.a(serializable, obj)) {
                    iIndexOf = i;
                } else {
                    i++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static List O(List list) {
        xv1.f(list, "<this>");
        return w0(A0(list));
    }

    public static List P(Iterable iterable, int i) {
        ArrayList arrayList;
        Object objB0;
        xv1.f(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return w0(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i;
            if (size <= 0) {
                return j21.R;
            }
            if (size == 1) {
                if (iterable instanceof List) {
                    objB0 = b0((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection is empty.");
                    }
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = it.next();
                    }
                    objB0 = next;
                }
                return v66.p(objB0);
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i < size2) {
                        arrayList.add(((List) iterable).get(i));
                        i++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i2 = 0;
        for (Object obj : iterable) {
            if (i2 >= i) {
                arrayList.add(obj);
            } else {
                i2++;
            }
        }
        return jc0.y(arrayList);
    }

    public static List Q(int i, List list) {
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Requested element count ", i, " is less than zero.").toString());
        }
        int size = list.size() - i;
        if (size < 0) {
            size = 0;
        }
        return p0(list, size);
    }

    public static final Object R(int i, Collection collection) {
        xv1.f(collection, "<this>");
        boolean z = collection instanceof List;
        if (z) {
            return ((List) collection).get(i);
        }
        cp cpVar = new cp(i, 1);
        if (z) {
            List list = (List) collection;
            if (i >= 0 && i < list.size()) {
                return list.get(i);
            }
            cpVar.invoke(Integer.valueOf(i));
            throw null;
        }
        if (i < 0) {
            cpVar.invoke(Integer.valueOf(i));
            throw null;
        }
        int i2 = 0;
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i == i2) {
                return obj;
            }
            i2 = i3;
        }
        cpVar.invoke(Integer.valueOf(i));
        throw null;
    }

    public static ArrayList S(Iterable iterable) {
        xv1.f(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object T(Iterable iterable) {
        xv1.f(iterable, "<this>");
        if (iterable instanceof List) {
            return U((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object U(List list) {
        xv1.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object V(List list) {
        xv1.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object W(int i, List list) {
        xv1.f(list, "<this>");
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static Set X(Set set, Set set2) {
        Set setA0 = A0(set);
        setA0.retainAll(oc0.G(set2));
        return setA0;
    }

    public static final void Y(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, df1 df1Var) {
        xv1.f(iterable, "<this>");
        sb.append(charSequence2);
        int i = 0;
        for (Object obj : iterable) {
            i++;
            if (i > 1) {
                sb.append(charSequence);
            }
            d24.a(sb, obj, df1Var);
        }
        sb.append(charSequence3);
    }

    public static String a0(Iterable iterable, String str, String str2, String str3, df1 df1Var, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            df1Var = null;
        }
        xv1.f(iterable, "<this>");
        xv1.f(str5, "prefix");
        StringBuilder sb = new StringBuilder();
        Y(iterable, sb, str4, str5, str6, "...", df1Var);
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    public static Object b0(List list) {
        xv1.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(jc0.u(list));
    }

    public static Object c0(List list) {
        xv1.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable d0(List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Comparable e0(List list) {
        xv1.f(list, "<this>");
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Comparable f0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Comparable g0(List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static List h0(List list, Set set) {
        Collection collectionG = oc0.G(set);
        if (collectionG.isEmpty()) {
            return w0(list);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!collectionG.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ArrayList i0(Iterable iterable, Collection collection) {
        xv1.f(collection, "<this>");
        xv1.f(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            oc0.F(iterable, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList j0(Collection collection, Object obj) {
        xv1.f(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static Object k0(Collection collection) {
        y1 y1Var = of3.R;
        xv1.f(collection, "<this>");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return R(of3.R.c(collection.size()), collection);
    }

    public static Object l0(List list) {
        y1 y1Var = of3.R;
        if (list.isEmpty()) {
            return null;
        }
        return R(of3.R.c(list.size()), list);
    }

    public static List m0(List list) {
        if (list.size() <= 1) {
            return w0(list);
        }
        List listZ0 = z0(list);
        Collections.reverse(listZ0);
        return listZ0;
    }

    public static List n0(List list) {
        xv1.f(list, "<this>");
        if (list.size() <= 1) {
            return w0(list);
        }
        Object[] array = list.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        xv1.f(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return yg.n(array);
    }

    public static List o0(Comparator comparator, Iterable iterable) {
        xv1.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listZ0 = z0(iterable);
            nc0.E(listZ0, comparator);
            return listZ0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return w0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        xv1.f(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return yg.n(array);
    }

    public static List p0(Iterable iterable, int i) {
        xv1.f(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return j21.R;
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return w0(iterable);
            }
            if (i == 1) {
                return v66.p(T(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return jc0.y(arrayList);
    }

    public static List q0(int i, List list) {
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return j21.R;
        }
        int size = list.size();
        if (i >= size) {
            return w0(list);
        }
        if (i == 1) {
            return v66.p(b0(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static boolean[] r0(ArrayList arrayList) {
        xv1.f(arrayList, "<this>");
        boolean[] zArr = new boolean[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zArr[i] = ((Boolean) obj).booleanValue();
            i++;
        }
        return zArr;
    }

    public static byte[] s0(List list) {
        byte[] bArr = new byte[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            bArr[i] = ((Number) it.next()).byteValue();
            i++;
        }
        return bArr;
    }

    public static final void t0(Iterable iterable, AbstractCollection abstractCollection) {
        xv1.f(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static HashSet u0(List list) {
        xv1.f(list, "<this>");
        HashSet hashSet = new HashSet(q82.c(kc0.B(list, 12)));
        t0(list, hashSet);
        return hashSet;
    }

    public static int[] v0(ArrayList arrayList) {
        xv1.f(arrayList, "<this>");
        int[] iArr = new int[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            iArr[i] = ((Number) obj).intValue();
            i++;
        }
        return iArr;
    }

    public static List w0(Iterable iterable) {
        xv1.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return jc0.y(z0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return j21.R;
        }
        if (size != 1) {
            return y0(collection);
        }
        return v66.p(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static long[] x0(List list) {
        long[] jArr = new long[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = ((Number) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    public static ArrayList y0(Collection collection) {
        xv1.f(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final List z0(Iterable iterable) {
        xv1.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return y0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        t0(iterable, arrayList);
        return arrayList;
    }
}

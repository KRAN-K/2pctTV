package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class st1 extends mt1 implements List, RandomAccess {
    public static final qt1 S = new qt1(dj3.V, 0);

    public static dj3 k(int i, Object[] objArr) {
        return i == 0 ? dj3.V : new dj3(objArr, i);
    }

    public static pt1 l() {
        return new pt1(4);
    }

    public static st1 m(Collection collection) {
        if (!(collection instanceof mt1)) {
            Object[] array = collection.toArray();
            z06.a(array.length, array);
            return k(array.length, array);
        }
        st1 st1VarD = ((mt1) collection).d();
        if (!st1VarD.i()) {
            return st1VarD;
        }
        Object[] array2 = st1VarD.toArray(mt1.R);
        return k(array2.length, array2);
    }

    public static dj3 n(Object[] objArr) {
        if (objArr.length == 0) {
            return dj3.V;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        z06.a(objArr2.length, objArr2);
        return k(objArr2.length, objArr2);
    }

    public static dj3 p(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        z06.a(5, objArr);
        return k(5, objArr);
    }

    public static dj3 q(Object obj) {
        Object[] objArr = {obj};
        z06.a(1, objArr);
        return k(1, objArr);
    }

    public static dj3 r(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        z06.a(2, objArr);
        return k(2, objArr);
    }

    public static dj3 s(ov2 ov2Var, AbstractCollection abstractCollection) {
        ov2Var.getClass();
        if (abstractCollection == null) {
            Iterator it = abstractCollection.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            abstractCollection = arrayList;
        }
        Object[] array = abstractCollection.toArray();
        z06.a(array.length, array);
        Arrays.sort(array, ov2Var);
        return k(array.length, array);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.mt1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // defpackage.mt1
    public int e(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && b16.a(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        if (b16.a(get(i), list.get(i))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.mt1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.mt1
    /* JADX INFO: renamed from: j */
    public final uu4 iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final qt1 listIterator(int i) {
        l26.f(i, size());
        return isEmpty() ? S : new qt1(this, i);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public st1 subList(int i, int i2) {
        l26.g(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? dj3.V : new rt1(this, i, i3);
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.mt1
    public final st1 d() {
        return this;
    }
}

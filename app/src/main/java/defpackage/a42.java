package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a42 extends w1 implements RandomAccess, Serializable {
    public static final a42 U;
    public Object[] R;
    public int S;
    public boolean T;

    static {
        a42 a42Var = new a42(0);
        a42Var.T = true;
        U = a42Var;
    }

    public a42(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.R = new Object[i];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        i();
        int i = this.S;
        ((AbstractList) this).modCount++;
        j(i, 1);
        this.R[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        xv1.f(collection, "elements");
        i();
        int size = collection.size();
        g(this.S, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        i();
        l(0, this.S);
    }

    @Override // defpackage.w1
    public final int d() {
        return this.S;
    }

    @Override // defpackage.w1
    public final Object e(int i) {
        i();
        int i2 = this.S;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        return k(i);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.R;
            int i = this.S;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (xv1.a(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void g(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        j(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.R[i + i3] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.S;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        return this.R[i];
    }

    public final void h(int i, Object obj) {
        ((AbstractList) this).modCount++;
        j(i, 1);
        this.R[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.R;
        int i = this.S;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i() {
        if (this.T) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.S; i++) {
            if (xv1.a(this.R[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.S == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i, int i2) {
        int i3 = this.S + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.R;
        if (i3 > objArr.length) {
            int length = objArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i4);
            xv1.e(objArrCopyOf, "copyOf(...)");
            this.R = objArrCopyOf;
        }
        Object[] objArr2 = this.R;
        yg.r(objArr2, i + i2, objArr2, i, this.S);
        this.S += i2;
    }

    public final Object k(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.R;
        Object obj = objArr[i];
        yg.r(objArr, i, objArr, i + 1, this.S);
        Object[] objArr2 = this.R;
        int i2 = this.S - 1;
        xv1.f(objArr2, "<this>");
        objArr2[i2] = null;
        this.S--;
        return obj;
    }

    public final void l(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.R;
        yg.r(objArr, i, objArr, i + i2, this.S);
        Object[] objArr2 = this.R;
        int i3 = this.S;
        si5.b(objArr2, i3 - i2, i3);
        this.S -= i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.S - 1; i >= 0; i--) {
            if (xv1.a(this.R[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final int m(int i, int i2, Collection collection, boolean z) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i + i3;
            if (collection.contains(this.R[i5]) == z) {
                Object[] objArr = this.R;
                i3++;
                objArr[i4 + i] = objArr[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        Object[] objArr2 = this.R;
        yg.r(objArr2, i + i4, objArr2, i2 + i, this.S);
        Object[] objArr3 = this.R;
        int i7 = this.S;
        si5.b(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.S -= i6;
        return i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        i();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            e(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        xv1.f(collection, "elements");
        i();
        return m(0, this.S, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        xv1.f(collection, "elements");
        i();
        return m(0, this.S, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        i();
        int i2 = this.S;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        Object[] objArr = this.R;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        x16.b(i, i2, this.S);
        return new z32(this.R, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        xv1.f(objArr, "array");
        int length = objArr.length;
        int i = this.S;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.R, 0, i, objArr.getClass());
            xv1.e(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        yg.r(this.R, 0, objArr, 0, i);
        int i2 = this.S;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return si5.a(this.R, 0, this.S, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.S;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        return new y32(this, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        xv1.f(collection, "elements");
        i();
        int i2 = this.S;
        if (i >= 0 && i <= i2) {
            int size = collection.size();
            g(i, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        i();
        int i2 = this.S;
        if (i >= 0 && i <= i2) {
            ((AbstractList) this).modCount++;
            j(i, 1);
            this.R[i] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        Object[] objArr = this.R;
        int i = this.S;
        xv1.f(objArr, "<this>");
        o26.a(i, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, 0, i);
        xv1.e(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }
}

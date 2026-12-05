package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z32 extends w1 implements RandomAccess, Serializable {
    public Object[] R;
    public final int S;
    public int T;
    public final z32 U;
    public final a42 V;

    public z32(Object[] objArr, int i, int i2, z32 z32Var, a42 a42Var) {
        xv1.f(objArr, "backing");
        xv1.f(a42Var, "root");
        this.R = objArr;
        this.S = i;
        this.T = i2;
        this.U = z32Var;
        this.V = a42Var;
        ((AbstractList) this).modCount = ((AbstractList) a42Var).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        j();
        i();
        h(this.S + this.T, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        xv1.f(collection, "elements");
        j();
        i();
        int size = collection.size();
        g(this.S + this.T, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        j();
        i();
        l(this.S, this.T);
    }

    @Override // defpackage.w1
    public final int d() {
        i();
        return this.T;
    }

    @Override // defpackage.w1
    public final Object e(int i) {
        j();
        i();
        int i2 = this.T;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        return k(this.S + i);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        i();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.R;
            int i = this.T;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (xv1.a(objArr[this.S + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void g(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        a42 a42Var = this.V;
        z32 z32Var = this.U;
        if (z32Var != null) {
            z32Var.g(i, collection, i2);
        } else {
            a42 a42Var2 = a42.U;
            a42Var.g(i, collection, i2);
        }
        this.R = a42Var.R;
        this.T += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        i();
        int i2 = this.T;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        return this.R[this.S + i];
    }

    public final void h(int i, Object obj) {
        ((AbstractList) this).modCount++;
        a42 a42Var = this.V;
        z32 z32Var = this.U;
        if (z32Var != null) {
            z32Var.h(i, obj);
        } else {
            a42 a42Var2 = a42.U;
            a42Var.h(i, obj);
        }
        this.R = a42Var.R;
        this.T++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        i();
        Object[] objArr = this.R;
        int i = this.T;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.S + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i() {
        if (((AbstractList) this.V).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        i();
        for (int i = 0; i < this.T; i++) {
            if (xv1.a(this.R[this.S + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        i();
        return this.T == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        if (this.V.T) {
            throw new UnsupportedOperationException();
        }
    }

    public final Object k(int i) {
        Object objK;
        ((AbstractList) this).modCount++;
        z32 z32Var = this.U;
        if (z32Var != null) {
            objK = z32Var.k(i);
        } else {
            a42 a42Var = a42.U;
            objK = this.V.k(i);
        }
        this.T--;
        return objK;
    }

    public final void l(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        z32 z32Var = this.U;
        if (z32Var != null) {
            z32Var.l(i, i2);
        } else {
            a42 a42Var = a42.U;
            this.V.l(i, i2);
        }
        this.T -= i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        i();
        for (int i = this.T - 1; i >= 0; i--) {
            if (xv1.a(this.R[this.S + i], obj)) {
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
        int iM;
        z32 z32Var = this.U;
        if (z32Var != null) {
            iM = z32Var.m(i, i2, collection, z);
        } else {
            a42 a42Var = a42.U;
            iM = this.V.m(i, i2, collection, z);
        }
        if (iM > 0) {
            ((AbstractList) this).modCount++;
        }
        this.T -= iM;
        return iM;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        j();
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
        j();
        i();
        return m(this.S, this.T, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        xv1.f(collection, "elements");
        j();
        i();
        return m(this.S, this.T, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        j();
        i();
        int i2 = this.T;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        Object[] objArr = this.R;
        int i3 = this.S;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        x16.b(i, i2, this.T);
        return new z32(this.R, this.S + i, i2 - i, this, this.V);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        xv1.f(objArr, "array");
        i();
        int length = objArr.length;
        int i = this.T;
        int i2 = this.S;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.R, i2, i + i2, objArr.getClass());
            xv1.e(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        yg.r(this.R, 0, objArr, i2, i + i2);
        int i3 = this.T;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        i();
        return si5.a(this.R, this.S, this.T, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        i();
        int i2 = this.T;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        return new y32(this, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        j();
        i();
        int i2 = this.T;
        if (i >= 0 && i <= i2) {
            h(this.S + i, obj);
            return;
        }
        throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        xv1.f(collection, "elements");
        j();
        i();
        int i2 = this.T;
        if (i >= 0 && i <= i2) {
            int size = collection.size();
            g(this.S + i, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        i();
        Object[] objArr = this.R;
        int i = this.T;
        int i2 = this.S;
        int i3 = i + i2;
        xv1.f(objArr, "<this>");
        o26.a(i3, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i2, i3);
        xv1.e(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }
}

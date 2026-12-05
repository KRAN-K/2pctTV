package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kg extends w1 {
    public static final Object[] U = new Object[0];
    public int R;
    public Object[] S;
    public int T;

    public kg() {
        this.S = U;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        int i2 = this.T;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        l();
        g(this.T + 1);
        int iK = k(this.R + i);
        int i3 = this.T;
        if (i < ((i3 + 1) >> 1)) {
            if (iK == 0) {
                Object[] objArr = this.S;
                xv1.f(objArr, "<this>");
                iK = objArr.length;
            }
            int i4 = iK - 1;
            int i5 = this.R;
            if (i5 == 0) {
                Object[] objArr2 = this.S;
                xv1.f(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i5 - 1;
            }
            int i6 = this.R;
            if (i4 >= i6) {
                Object[] objArr3 = this.S;
                objArr3[length] = objArr3[i6];
                yg.r(objArr3, i6, objArr3, i6 + 1, i4 + 1);
            } else {
                Object[] objArr4 = this.S;
                yg.r(objArr4, i6 - 1, objArr4, i6, objArr4.length);
                Object[] objArr5 = this.S;
                objArr5[objArr5.length - 1] = objArr5[0];
                yg.r(objArr5, 0, objArr5, 1, i4 + 1);
            }
            this.S[i4] = obj;
            this.R = length;
        } else {
            int iK2 = k(i3 + this.R);
            if (iK < iK2) {
                Object[] objArr6 = this.S;
                yg.r(objArr6, iK + 1, objArr6, iK, iK2);
            } else {
                Object[] objArr7 = this.S;
                yg.r(objArr7, 1, objArr7, 0, iK2);
                Object[] objArr8 = this.S;
                objArr8[0] = objArr8[objArr8.length - 1];
                yg.r(objArr8, iK + 1, objArr8, iK, objArr8.length - 1);
            }
            this.S[iK] = obj;
        }
        this.T++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        xv1.f(collection, "elements");
        int i2 = this.T;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.T) {
            return addAll(collection);
        }
        l();
        g(collection.size() + this.T);
        int iK = k(this.T + this.R);
        int iK2 = k(this.R + i);
        int size = collection.size();
        if (i >= ((this.T + 1) >> 1)) {
            int i3 = iK2 + size;
            if (iK2 < iK) {
                int i4 = size + iK;
                Object[] objArr = this.S;
                if (i4 <= objArr.length) {
                    yg.r(objArr, i3, objArr, iK2, iK);
                } else if (i3 >= objArr.length) {
                    yg.r(objArr, i3 - objArr.length, objArr, iK2, iK);
                } else {
                    int length = iK - (i4 - objArr.length);
                    yg.r(objArr, 0, objArr, length, iK);
                    Object[] objArr2 = this.S;
                    yg.r(objArr2, i3, objArr2, iK2, length);
                }
            } else {
                Object[] objArr3 = this.S;
                yg.r(objArr3, size, objArr3, 0, iK);
                Object[] objArr4 = this.S;
                if (i3 >= objArr4.length) {
                    yg.r(objArr4, i3 - objArr4.length, objArr4, iK2, objArr4.length);
                } else {
                    yg.r(objArr4, 0, objArr4, objArr4.length - size, objArr4.length);
                    Object[] objArr5 = this.S;
                    yg.r(objArr5, i3, objArr5, iK2, objArr5.length - size);
                }
            }
            f(iK2, collection);
            return true;
        }
        int i5 = this.R;
        int length2 = i5 - size;
        if (iK2 < i5) {
            Object[] objArr6 = this.S;
            yg.r(objArr6, length2, objArr6, i5, objArr6.length);
            if (size >= iK2) {
                Object[] objArr7 = this.S;
                yg.r(objArr7, objArr7.length - size, objArr7, 0, iK2);
            } else {
                Object[] objArr8 = this.S;
                yg.r(objArr8, objArr8.length - size, objArr8, 0, size);
                Object[] objArr9 = this.S;
                yg.r(objArr9, 0, objArr9, size, iK2);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.S;
            yg.r(objArr10, length2, objArr10, i5, iK2);
        } else {
            Object[] objArr11 = this.S;
            length2 += objArr11.length;
            int i6 = iK2 - i5;
            int length3 = objArr11.length - length2;
            if (length3 >= i6) {
                yg.r(objArr11, length2, objArr11, i5, iK2);
            } else {
                yg.r(objArr11, length2, objArr11, i5, i5 + length3);
                Object[] objArr12 = this.S;
                yg.r(objArr12, 0, objArr12, this.R + length3, iK2);
            }
        }
        this.R = length2;
        f(i(iK2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        l();
        g(this.T + 1);
        int length = this.R;
        if (length == 0) {
            Object[] objArr = this.S;
            xv1.f(objArr, "<this>");
            length = objArr.length;
        }
        int i = length - 1;
        this.R = i;
        this.S[i] = obj;
        this.T++;
    }

    public final void addLast(Object obj) {
        l();
        g(d() + 1);
        this.S[k(d() + this.R)] = obj;
        this.T = d() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            l();
            j(this.R, k(d() + this.R));
        }
        this.R = 0;
        this.T = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.w1
    public final int d() {
        return this.T;
    }

    @Override // defpackage.w1
    public final Object e(int i) {
        int i2 = this.T;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        if (i == jc0.u(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        l();
        int iK = k(this.R + i);
        Object[] objArr = this.S;
        Object obj = objArr[iK];
        if (i < (this.T >> 1)) {
            int i3 = this.R;
            if (iK >= i3) {
                yg.r(objArr, i3 + 1, objArr, i3, iK);
            } else {
                yg.r(objArr, 1, objArr, 0, iK);
                Object[] objArr2 = this.S;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i4 = this.R;
                yg.r(objArr2, i4 + 1, objArr2, i4, objArr2.length - 1);
            }
            Object[] objArr3 = this.S;
            int i5 = this.R;
            objArr3[i5] = null;
            this.R = h(i5);
        } else {
            int iK2 = k(jc0.u(this) + this.R);
            if (iK <= iK2) {
                Object[] objArr4 = this.S;
                yg.r(objArr4, iK, objArr4, iK + 1, iK2 + 1);
            } else {
                Object[] objArr5 = this.S;
                yg.r(objArr5, iK, objArr5, iK + 1, objArr5.length);
                Object[] objArr6 = this.S;
                objArr6[objArr6.length - 1] = objArr6[0];
                yg.r(objArr6, 0, objArr6, 1, iK2 + 1);
            }
            this.S[iK2] = null;
        }
        this.T--;
        return obj;
    }

    public final void f(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.S.length;
        while (i < length && it.hasNext()) {
            this.S[i] = it.next();
            i++;
        }
        int i2 = this.R;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.S[i3] = it.next();
        }
        this.T = collection.size() + this.T;
    }

    public final void g(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.S;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == U) {
            if (i < 10) {
                i = 10;
            }
            this.S = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        yg.r(objArr, 0, objArr2, this.R, objArr.length);
        Object[] objArr3 = this.S;
        int length2 = objArr3.length;
        int i3 = this.R;
        yg.r(objArr3, length2 - i3, objArr2, 0, i3);
        this.R = 0;
        this.S = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iD = d();
        if (i < 0 || i >= iD) {
            throw new IndexOutOfBoundsException(t00.k(i, iD, "index: ", ", size: "));
        }
        return this.S[k(this.R + i)];
    }

    public final int h(int i) {
        Object[] objArr = this.S;
        xv1.f(objArr, "<this>");
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final int i(int i) {
        return i < 0 ? i + this.S.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iK = k(d() + this.R);
        int length = this.R;
        if (length < iK) {
            while (length < iK) {
                if (xv1.a(obj, this.S[length])) {
                    i = this.R;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iK) {
            return -1;
        }
        int length2 = this.S.length;
        while (length < length2) {
            if (xv1.a(obj, this.S[length])) {
                i = this.R;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iK; i2++) {
            if (xv1.a(obj, this.S[i2])) {
                length = i2 + this.S.length;
                i = this.R;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return d() == 0;
    }

    public final void j(int i, int i2) {
        if (i < i2) {
            yg.t(i, i2, null, this.S);
            return;
        }
        Object[] objArr = this.S;
        yg.t(i, objArr.length, null, objArr);
        yg.t(0, i2, null, this.S);
    }

    public final int k(int i) {
        Object[] objArr = this.S;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void l() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int iK = k(this.T + this.R);
        int i2 = this.R;
        if (i2 < iK) {
            length = iK - 1;
            if (i2 <= length) {
                while (!xv1.a(obj, this.S[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.R;
                return length - i;
            }
            return -1;
        }
        if (i2 > iK) {
            for (int i3 = iK - 1; -1 < i3; i3--) {
                if (xv1.a(obj, this.S[i3])) {
                    length = i3 + this.S.length;
                    i = this.R;
                    return length - i;
                }
            }
            Object[] objArr = this.S;
            xv1.f(objArr, "<this>");
            length = objArr.length - 1;
            int i4 = this.R;
            if (i4 <= length) {
                while (!xv1.a(obj, this.S[length])) {
                    if (length != i4) {
                        length--;
                    }
                }
                i = this.R;
                return length - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        e(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iK;
        xv1.f(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.S.length != 0) {
            int iK2 = k(d() + this.R);
            int i = this.R;
            if (i < iK2) {
                iK = i;
                while (i < iK2) {
                    Object obj = this.S[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.S[iK] = obj;
                        iK++;
                    }
                    i++;
                }
                yg.t(iK, iK2, null, this.S);
            } else {
                int length = this.S.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.S;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.S[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iK = k(i2);
                for (int i3 = 0; i3 < iK2; i3++) {
                    Object[] objArr2 = this.S;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.S[iK] = obj3;
                        iK = h(iK);
                    }
                }
                z = z2;
            }
            if (z) {
                l();
                this.T = i(iK - this.R);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        l();
        Object[] objArr = this.S;
        int i = this.R;
        Object obj = objArr[i];
        objArr[i] = null;
        this.R = h(i);
        this.T = d() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        l();
        int iK = k(jc0.u(this) + this.R);
        Object[] objArr = this.S;
        Object obj = objArr[iK];
        objArr[iK] = null;
        this.T = d() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        x16.b(i, i2, this.T);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.T) {
            clear();
            return;
        }
        if (i3 == 1) {
            e(i);
            return;
        }
        l();
        if (i < this.T - i2) {
            int iK = k((i - 1) + this.R);
            int iK2 = k((i2 - 1) + this.R);
            while (i > 0) {
                int i4 = iK + 1;
                int iMin = Math.min(i, Math.min(i4, iK2 + 1));
                Object[] objArr = this.S;
                int i5 = iK2 - iMin;
                int i6 = iK - iMin;
                yg.r(objArr, i5 + 1, objArr, i6 + 1, i4);
                iK = i(i6);
                iK2 = i(i5);
                i -= iMin;
            }
            int iK3 = k(this.R + i3);
            j(this.R, iK3);
            this.R = iK3;
        } else {
            int iK4 = k(this.R + i2);
            int iK5 = k(this.R + i);
            int i7 = this.T;
            while (true) {
                i7 -= i2;
                if (i7 <= 0) {
                    break;
                }
                Object[] objArr2 = this.S;
                i2 = Math.min(i7, Math.min(objArr2.length - iK4, objArr2.length - iK5));
                Object[] objArr3 = this.S;
                int i8 = iK4 + i2;
                yg.r(objArr3, iK5, objArr3, iK4, i8);
                iK4 = k(i8);
                iK5 = k(iK5 + i2);
            }
            int iK6 = k(this.T + this.R);
            j(i(iK6 - i3), iK6);
        }
        this.T -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iK;
        xv1.f(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.S.length != 0) {
            int iK2 = k(d() + this.R);
            int i = this.R;
            if (i < iK2) {
                iK = i;
                while (i < iK2) {
                    Object obj = this.S[i];
                    if (collection.contains(obj)) {
                        this.S[iK] = obj;
                        iK++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                yg.t(iK, iK2, null, this.S);
            } else {
                int length = this.S.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.S;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.S[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iK = k(i2);
                for (int i3 = 0; i3 < iK2; i3++) {
                    Object[] objArr2 = this.S;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.S[iK] = obj3;
                        iK = h(iK);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                l();
                this.T = i(iK - this.R);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iD = d();
        if (i < 0 || i >= iD) {
            throw new IndexOutOfBoundsException(t00.k(i, iD, "index: ", ", size: "));
        }
        int iK = k(this.R + i);
        Object[] objArr = this.S;
        Object obj2 = objArr[iK];
        objArr[iK] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[d()]);
    }

    public kg(List list) {
        Object[] array = list.toArray(new Object[0]);
        this.S = array;
        this.T = array.length;
        if (array.length == 0) {
            this.S = U;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        xv1.f(objArr, "array");
        int length = objArr.length;
        int i = this.T;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            xv1.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iK = k(this.T + this.R);
        int i2 = this.R;
        if (i2 < iK) {
            yg.r(this.S, 0, objArr, i2, iK);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.S;
            yg.r(objArr2, 0, objArr, this.R, objArr2.length);
            Object[] objArr3 = this.S;
            yg.r(objArr3, objArr3.length - this.R, objArr, 0, iK);
        }
        int i3 = this.T;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        xv1.f(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        l();
        g(collection.size() + d());
        f(k(d() + this.R), collection);
        return true;
    }
}

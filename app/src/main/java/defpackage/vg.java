package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vg implements Collection, Set {
    public static Object[] U;
    public static int V;
    public static Object[] W;
    public static int X;
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public int[] R;
    public Object[] S;
    public int T;

    public vg(int i) {
        if (i == 0) {
            this.R = ex2.a;
            this.S = ex2.b;
        } else {
            d(i);
        }
        this.T = 0;
    }

    public static void e(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (Z) {
                try {
                    if (X < 10) {
                        objArr[0] = W;
                        objArr[1] = iArr;
                        for (int i2 = i - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        W = objArr;
                        X++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (Y) {
                try {
                    if (V < 10) {
                        objArr[0] = U;
                        objArr[1] = iArr;
                        for (int i3 = i - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        U = objArr;
                        V++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iF;
        int i2 = this.T;
        if (obj == null) {
            iF = g();
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iF = f(iHashCode, obj);
        }
        if (iF >= 0) {
            return false;
        }
        int i3 = ~iF;
        int[] iArr = this.R;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.S;
            d(i4);
            if (i2 != this.T) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.R;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.S, 0, objArr.length);
            }
            e(iArr, objArr, i2);
        }
        if (i3 < i2) {
            int[] iArr3 = this.R;
            int i5 = i3 + 1;
            int i6 = i2 - i3;
            System.arraycopy(iArr3, i3, iArr3, i5, i6);
            Object[] objArr2 = this.S;
            System.arraycopy(objArr2, i3, objArr2, i5, i6);
        }
        int i7 = this.T;
        if (i2 == i7) {
            int[] iArr4 = this.R;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.S[i3] = obj;
                this.T = i7 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.T;
        int i = this.T;
        int[] iArr = this.R;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.S;
            d(size);
            int i2 = this.T;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.R, 0, i2);
                System.arraycopy(objArr, 0, this.S, 0, this.T);
            }
            e(iArr, objArr, this.T);
        }
        if (this.T != i) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.T;
        if (i != 0) {
            int[] iArr = this.R;
            Object[] objArr = this.S;
            this.R = ex2.a;
            this.S = ex2.b;
            this.T = 0;
            e(iArr, objArr, i);
        }
        if (this.T != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? g() : f(obj.hashCode(), obj)) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void d(int i) {
        if (i == 8) {
            synchronized (Z) {
                try {
                    Object[] objArr = W;
                    if (objArr != null) {
                        try {
                            this.S = objArr;
                            W = (Object[]) objArr[0];
                            int[] iArr = (int[]) objArr[1];
                            this.R = iArr;
                            if (iArr != null) {
                                objArr[1] = null;
                                objArr[0] = null;
                                X--;
                                return;
                            }
                        } catch (ClassCastException unused) {
                        }
                        System.out.println("ArraySet Found corrupt ArraySet cache: [0]=" + objArr[0] + " [1]=" + objArr[1]);
                        W = null;
                        X = 0;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i == 4) {
            synchronized (Y) {
                try {
                    Object[] objArr2 = U;
                    if (objArr2 != null) {
                        try {
                            this.S = objArr2;
                            U = (Object[]) objArr2[0];
                            int[] iArr2 = (int[]) objArr2[1];
                            this.R = iArr2;
                            if (iArr2 != null) {
                                objArr2[1] = null;
                                objArr2[0] = null;
                                V--;
                                return;
                            }
                        } catch (ClassCastException unused2) {
                        }
                        System.out.println("ArraySet Found corrupt ArraySet cache: [0]=" + objArr2[0] + " [1]=" + objArr2[1]);
                        U = null;
                        V = 0;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.R = new int[i];
        this.S = new Object[i];
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.T != set.size()) {
                return false;
            }
            for (int i = 0; i < this.T; i++) {
                try {
                    if (!set.contains(this.S[i])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i, Object obj) {
        int i2 = this.T;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iB = ex2.b(i2, i, this.R);
            if (iB < 0 || obj.equals(this.S[iB])) {
                return iB;
            }
            int i3 = iB + 1;
            while (i3 < i2 && this.R[i3] == i) {
                if (obj.equals(this.S[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iB - 1; i4 >= 0 && this.R[i4] == i; i4--) {
                if (obj.equals(this.S[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int g() {
        int i = this.T;
        if (i == 0) {
            return -1;
        }
        try {
            int iB = ex2.b(i, 0, this.R);
            if (iB < 0 || this.S[iB] == null) {
                return iB;
            }
            int i2 = iB + 1;
            while (i2 < i && this.R[i2] == 0) {
                if (this.S[i2] == null) {
                    return i2;
                }
                i2++;
            }
            for (int i3 = iB - 1; i3 >= 0 && this.R[i3] == 0; i3--) {
                if (this.S[i3] == null) {
                    return i3;
                }
            }
            return ~i2;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final void h(int i) {
        int i2 = this.T;
        Object[] objArr = this.S;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return;
        }
        int i3 = i2 - 1;
        int[] iArr = this.R;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                int i5 = i3 - i;
                System.arraycopy(iArr, i4, iArr, i, i5);
                Object[] objArr2 = this.S;
                System.arraycopy(objArr2, i4, objArr2, i, i5);
            }
            this.S[i3] = null;
        } else {
            d(i2 > 8 ? i2 + (i2 >> 1) : 8);
            if (i > 0) {
                System.arraycopy(iArr, 0, this.R, 0, i);
                System.arraycopy(objArr, 0, this.S, 0, i);
            }
            if (i < i3) {
                int i6 = i + 1;
                int i7 = i3 - i;
                System.arraycopy(iArr, i6, this.R, i, i7);
                System.arraycopy(objArr, i6, this.S, i, i7);
            }
        }
        if (i2 != this.T) {
            throw new ConcurrentModificationException();
        }
        this.T = i3;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.R;
        int i = this.T;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.T <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new pg(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iG = obj == null ? g() : f(obj.hashCode(), obj);
        if (iG < 0) {
            return false;
        }
        h(iG);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z = false;
        for (int i = this.T - 1; i >= 0; i--) {
            if (!collection.contains(this.S[i])) {
                h(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.T;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i = this.T;
        Object[] objArr = new Object[i];
        System.arraycopy(this.S, 0, objArr, 0, i);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.T * 14);
        sb.append('{');
        for (int i = 0; i < this.T; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object obj = this.S[i];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.T) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.T);
        }
        System.arraycopy(this.S, 0, objArr, 0, this.T);
        int length = objArr.length;
        int i = this.T;
        if (length > i) {
            objArr[i] = null;
        }
        return objArr;
    }
}

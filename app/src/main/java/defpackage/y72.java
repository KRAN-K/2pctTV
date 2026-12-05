package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y72 implements Map, Serializable, c02 {
    public static final y72 e0;
    public Object[] R;
    public Object[] S;
    public int[] T;
    public int[] U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public z72 a0;
    public a82 b0;
    public z72 c0;
    public boolean d0;

    static {
        y72 y72Var = new y72(0);
        y72Var.d0 = true;
        e0 = y72Var;
    }

    public y72() {
        this(8);
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int iL = l(obj);
            int i = this.V * 2;
            int length = this.U.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.U;
                int i3 = iArr[iL];
                if (i3 <= 0) {
                    int i4 = this.W;
                    Object[] objArr = this.R;
                    if (i4 >= objArr.length) {
                        i(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.W = i5;
                    objArr[i4] = obj;
                    this.T[i4] = iL;
                    iArr[iL] = i5;
                    this.Z++;
                    this.Y++;
                    if (i2 > this.V) {
                        this.V = i2;
                    }
                    return i4;
                }
                if (xv1.a(this.R[i3 - 1], obj)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    m(this.U.length * 2);
                    break;
                }
                iL = iL == 0 ? this.U.length - 1 : iL - 1;
            }
        }
    }

    public final y72 b() {
        c();
        this.d0 = true;
        if (this.Z > 0) {
            return this;
        }
        y72 y72Var = e0;
        xv1.d(y72Var, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return y72Var;
    }

    public final void c() {
        if (this.d0) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.W - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.T;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.U[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        si5.b(this.R, 0, this.W);
        Object[] objArr = this.S;
        if (objArr != null) {
            si5.b(objArr, 0, this.W);
        }
        this.Z = 0;
        this.W = 0;
        this.Y++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return j(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return k(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.S;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.W;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.T;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.R;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.U[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        si5.b(this.R, i3, i);
        if (objArr != null) {
            si5.b(objArr, i3, this.W);
        }
        this.W = i3;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        z72 z72Var = this.c0;
        if (z72Var != null) {
            return z72Var;
        }
        z72 z72Var2 = new z72(this, 0);
        this.c0 = z72Var2;
        return z72Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.Z == map.size() && f(map.entrySet());
    }

    public final boolean f(Collection collection) {
        xv1.f(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!h((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iJ = j(obj);
        if (iJ < 0) {
            return null;
        }
        Object[] objArr = this.S;
        xv1.c(objArr);
        return objArr[iJ];
    }

    public final boolean h(Map.Entry entry) {
        xv1.f(entry, "entry");
        int iJ = j(entry.getKey());
        if (iJ < 0) {
            return false;
        }
        Object[] objArr = this.S;
        xv1.c(objArr);
        return xv1.a(objArr[iJ], entry.getValue());
    }

    @Override // java.util.Map
    public final int hashCode() {
        v72 v72Var = new v72(this, 0);
        int i = 0;
        while (v72Var.hasNext()) {
            int i2 = v72Var.R;
            y72 y72Var = (y72) v72Var.U;
            if (i2 >= y72Var.W) {
                throw new NoSuchElementException();
            }
            v72Var.R = i2 + 1;
            v72Var.S = i2;
            Object obj = y72Var.R[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = y72Var.S;
            xv1.c(objArr);
            Object obj2 = objArr[v72Var.S];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            v72Var.e();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    public final void i(int i) {
        Object[] objArrCopyOf;
        Object[] objArr = this.R;
        int length = objArr.length;
        int i2 = this.W;
        int i3 = length - i2;
        int i4 = i2 - this.Z;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i6);
            xv1.e(objArrCopyOf2, "copyOf(...)");
            this.R = objArrCopyOf2;
            Object[] objArr2 = this.S;
            if (objArr2 != null) {
                objArrCopyOf = Arrays.copyOf(objArr2, i6);
                xv1.e(objArrCopyOf, "copyOf(...)");
            } else {
                objArrCopyOf = null;
            }
            this.S = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.T, i6);
            xv1.e(iArrCopyOf, "copyOf(...)");
            this.T = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.U.length) {
                m(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.Z == 0;
    }

    public final int j(Object obj) {
        int iL = l(obj);
        int i = this.V;
        while (true) {
            int i2 = this.U[iL];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (xv1.a(this.R[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iL = iL == 0 ? this.U.length - 1 : iL - 1;
        }
    }

    public final int k(Object obj) {
        int i = this.W;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.T[i] >= 0) {
                Object[] objArr = this.S;
                xv1.c(objArr);
                if (xv1.a(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        z72 z72Var = this.a0;
        if (z72Var != null) {
            return z72Var;
        }
        z72 z72Var2 = new z72(this, 1);
        this.a0 = z72Var2;
        return z72Var2;
    }

    public final int l(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.X;
    }

    public final void m(int i) {
        int[] iArr;
        this.Y++;
        int i2 = 0;
        if (this.W > this.Z) {
            d(false);
        }
        this.U = new int[i];
        this.X = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.W) {
            int i3 = i2 + 1;
            int iL = l(this.R[i2]);
            int i4 = this.V;
            while (true) {
                iArr = this.U;
                if (iArr[iL] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iL = iL == 0 ? iArr.length - 1 : iL - 1;
            }
            iArr[iL] = i3;
            this.T[i2] = iL;
            i2 = i3;
        }
    }

    public final void n(int i) {
        Object[] objArr = this.R;
        xv1.f(objArr, "<this>");
        objArr[i] = null;
        Object[] objArr2 = this.S;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.T[i];
        int i2 = this.V * 2;
        int length2 = this.U.length / 2;
        if (i2 > length2) {
            i2 = length2;
        }
        int i3 = i2;
        int i4 = 0;
        int i5 = length;
        do {
            length = length == 0 ? this.U.length - 1 : length - 1;
            i4++;
            if (i4 > this.V) {
                this.U[i5] = 0;
            } else {
                int[] iArr = this.U;
                int i6 = iArr[length];
                if (i6 == 0) {
                    iArr[i5] = 0;
                } else {
                    if (i6 < 0) {
                        iArr[i5] = -1;
                    } else {
                        int i7 = i6 - 1;
                        int iL = l(this.R[i7]) - length;
                        int[] iArr2 = this.U;
                        if ((iL & (iArr2.length - 1)) >= i4) {
                            iArr2[i5] = i6;
                            this.T[i7] = i5;
                        }
                        i3--;
                    }
                    i5 = length;
                    i4 = 0;
                    i3--;
                }
            }
            this.T[i] = -1;
            this.Z--;
            this.Y++;
        } while (i3 >= 0);
        this.U[i5] = -1;
        this.T[i] = -1;
        this.Z--;
        this.Y++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.S;
        if (objArr == null) {
            int length = this.R.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.S = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        xv1.f(map, "from");
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        i(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.S;
            if (objArr == null) {
                int length = this.R.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.S = objArr;
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!xv1.a(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iJ = j(obj);
        if (iJ < 0) {
            return null;
        }
        Object[] objArr = this.S;
        xv1.c(objArr);
        Object obj2 = objArr[iJ];
        n(iJ);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.Z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.Z * 3) + 2);
        sb.append("{");
        int i = 0;
        v72 v72Var = new v72(this, 0);
        while (v72Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = v72Var.R;
            y72 y72Var = (y72) v72Var.U;
            if (i2 >= y72Var.W) {
                throw new NoSuchElementException();
            }
            v72Var.R = i2 + 1;
            v72Var.S = i2;
            Object obj = y72Var.R[i2];
            if (obj == y72Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = y72Var.S;
            xv1.c(objArr);
            Object obj2 = objArr[v72Var.S];
            if (obj2 == y72Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            v72Var.e();
            i++;
        }
        sb.append("}");
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        a82 a82Var = this.b0;
        if (a82Var != null) {
            return a82Var;
        }
        a82 a82Var2 = new a82(this);
        this.b0 = a82Var2;
        return a82Var2;
    }

    public y72(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.R = objArr;
        this.S = null;
        this.T = iArr;
        this.U = new int[iHighestOneBit];
        this.V = 2;
        this.W = 0;
        this.X = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}

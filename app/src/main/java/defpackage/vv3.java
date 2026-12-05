package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class vv3 {
    public static Object[] U;
    public static int V;
    public static Object[] W;
    public static int X;
    public int[] R = ex2.a;
    public Object[] S = ex2.b;
    public int T = 0;

    public static void c(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (vv3.class) {
                try {
                    if (X < 10) {
                        objArr[0] = W;
                        objArr[1] = iArr;
                        for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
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
            synchronized (vv3.class) {
                try {
                    if (V < 10) {
                        objArr[0] = U;
                        objArr[1] = iArr;
                        for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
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

    public final void a(int i) {
        if (i == 8) {
            synchronized (vv3.class) {
                try {
                    Object[] objArr = W;
                    if (objArr != null) {
                        this.S = objArr;
                        W = (Object[]) objArr[0];
                        this.R = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        X--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i == 4) {
            synchronized (vv3.class) {
                try {
                    Object[] objArr2 = U;
                    if (objArr2 != null) {
                        this.S = objArr2;
                        U = (Object[]) objArr2[0];
                        this.R = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        V--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.R = new int[i];
        this.S = new Object[i << 1];
    }

    public final void b(int i) {
        int i2 = this.T;
        int[] iArr = this.R;
        if (iArr.length < i) {
            Object[] objArr = this.S;
            a(i);
            if (this.T > 0) {
                System.arraycopy(iArr, 0, this.R, 0, i2);
                System.arraycopy(objArr, 0, this.S, 0, i2 << 1);
            }
            c(iArr, objArr, i2);
        }
        if (this.T != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i = this.T;
        if (i > 0) {
            int[] iArr = this.R;
            Object[] objArr = this.S;
            this.R = ex2.a;
            this.S = ex2.b;
            this.T = 0;
            c(iArr, objArr, i);
        }
        if (this.T > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return f(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return i(obj) >= 0;
    }

    public final int d(int i, Object obj) {
        int i2 = this.T;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iB = ex2.b(i2, i, this.R);
            if (iB < 0 || obj.equals(this.S[iB << 1])) {
                return iB;
            }
            int i3 = iB + 1;
            while (i3 < i2 && this.R[i3] == i) {
                if (obj.equals(this.S[i3 << 1])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iB - 1; i4 >= 0 && this.R[i4] == i; i4--) {
                if (obj.equals(this.S[i4 << 1])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof vv3) {
                vv3 vv3Var = (vv3) obj;
                if (this.T != vv3Var.T) {
                    return false;
                }
                for (int i = 0; i < this.T; i++) {
                    Object objJ = j(i);
                    Object objN = n(i);
                    Object orDefault = vv3Var.getOrDefault(objJ, null);
                    if (objN == null) {
                        if (orDefault != null || !vv3Var.containsKey(objJ)) {
                            return false;
                        }
                    } else if (!objN.equals(orDefault)) {
                        return false;
                    }
                }
                return true;
            }
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.T != map.size()) {
                    return false;
                }
                for (int i2 = 0; i2 < this.T; i2++) {
                    Object objJ2 = j(i2);
                    Object objN2 = n(i2);
                    Object obj2 = map.get(objJ2);
                    if (objN2 == null) {
                        if (obj2 != null || !map.containsKey(objJ2)) {
                            return false;
                        }
                    } else if (!objN2.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
        }
    }

    public final int f(Object obj) {
        return obj == null ? h() : d(obj.hashCode(), obj);
    }

    public final Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iF = f(obj);
        return iF >= 0 ? this.S[(iF << 1) + 1] : obj2;
    }

    public final int h() {
        int i = this.T;
        if (i == 0) {
            return -1;
        }
        try {
            int iB = ex2.b(i, 0, this.R);
            if (iB < 0 || this.S[iB << 1] == null) {
                return iB;
            }
            int i2 = iB + 1;
            while (i2 < i && this.R[i2] == 0) {
                if (this.S[i2 << 1] == null) {
                    return i2;
                }
                i2++;
            }
            for (int i3 = iB - 1; i3 >= 0 && this.R[i3] == 0; i3--) {
                if (this.S[i3 << 1] == null) {
                    return i3;
                }
            }
            return ~i2;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public int hashCode() {
        int[] iArr = this.R;
        Object[] objArr = this.S;
        int i = this.T;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final int i(Object obj) {
        int i = this.T * 2;
        Object[] objArr = this.S;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this.T <= 0;
    }

    public final Object j(int i) {
        return this.S[i << 1];
    }

    public void k(tg tgVar) {
        int i = tgVar.T;
        b(this.T + i);
        if (this.T != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(tgVar.j(i2), tgVar.n(i2));
            }
        } else if (i > 0) {
            System.arraycopy(tgVar.R, 0, this.R, 0, i);
            System.arraycopy(tgVar.S, 0, this.S, 0, i << 1);
            this.T = i;
        }
    }

    public Object l(int i) {
        Object[] objArr = this.S;
        int i2 = i << 1;
        Object obj = objArr[i2 + 1];
        int i3 = this.T;
        if (i3 <= 1) {
            clear();
            return obj;
        }
        int i4 = i3 - 1;
        int[] iArr = this.R;
        if (iArr.length <= 8 || i3 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                int i6 = i4 - i;
                System.arraycopy(iArr, i5, iArr, i, i6);
                Object[] objArr2 = this.S;
                System.arraycopy(objArr2, i5 << 1, objArr2, i2, i6 << 1);
            }
            Object[] objArr3 = this.S;
            int i7 = i4 << 1;
            objArr3[i7] = null;
            objArr3[i7 + 1] = null;
        } else {
            a(i3 > 8 ? i3 + (i3 >> 1) : 8);
            if (i3 != this.T) {
                throw new ConcurrentModificationException();
            }
            if (i > 0) {
                System.arraycopy(iArr, 0, this.R, 0, i);
                System.arraycopy(objArr, 0, this.S, 0, i2);
            }
            if (i < i4) {
                int i8 = i + 1;
                int i9 = i4 - i;
                System.arraycopy(iArr, i8, this.R, i, i9);
                System.arraycopy(objArr, i8 << 1, this.S, i2, i9 << 1);
            }
        }
        if (i3 != this.T) {
            throw new ConcurrentModificationException();
        }
        this.T = i4;
        return obj;
    }

    public Object m(int i, Object obj) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.S;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final Object n(int i) {
        return this.S[(i << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i;
        int iD;
        int i2 = this.T;
        if (obj == null) {
            iD = h();
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iD = d(iHashCode, obj);
        }
        if (iD >= 0) {
            int i3 = (iD << 1) + 1;
            Object[] objArr = this.S;
            Object obj3 = objArr[i3];
            objArr[i3] = obj2;
            return obj3;
        }
        int i4 = ~iD;
        int[] iArr = this.R;
        if (i2 >= iArr.length) {
            int i5 = 8;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i5 = 4;
            }
            Object[] objArr2 = this.S;
            a(i5);
            if (i2 != this.T) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.R;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.S, 0, objArr2.length);
            }
            c(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.R;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.S;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.T - i4) << 1);
        }
        int i7 = this.T;
        if (i2 == i7) {
            int[] iArr4 = this.R;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.S;
                int i8 = i4 << 1;
                objArr4[i8] = obj;
                objArr4[i8 + 1] = obj2;
                this.T = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, null);
        return orDefault == null ? put(obj, obj2) : orDefault;
    }

    public final Object remove(Object obj) {
        int iF = f(obj);
        if (iF >= 0) {
            return l(iF);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iF = f(obj);
        if (iF >= 0) {
            return m(iF, obj2);
        }
        return null;
    }

    public final int size() {
        return this.T;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.T * 28);
        sb.append('{');
        for (int i = 0; i < this.T; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object objJ = j(i);
            if (objJ != this) {
                sb.append(objJ);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objN = n(i);
            if (objN != this) {
                sb.append(objN);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int iF = f(obj);
        if (iF < 0) {
            return false;
        }
        Object objN = n(iF);
        if (obj2 != objN && (obj2 == null || !obj2.equals(objN))) {
            return false;
        }
        l(iF);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iF = f(obj);
        if (iF < 0) {
            return false;
        }
        Object objN = n(iF);
        if (objN != obj2 && (obj2 == null || !obj2.equals(objN))) {
            return false;
        }
        m(iF, obj3);
        return true;
    }
}

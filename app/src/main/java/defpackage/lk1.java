package defpackage;

import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lk1 extends AbstractMap implements st, Serializable {
    public transient Object[] R;
    public transient Object[] S;
    public transient int T;
    public transient int U;
    public transient int[] V;
    public transient int[] W;
    public transient int[] X;
    public transient int[] Y;
    public transient int Z;
    public transient int a0;
    public transient int[] b0;
    public transient int[] c0;
    public transient gk1 d0;
    public transient gk1 e0;
    public transient gk1 f0;
    public transient hk1 g0;

    public static lk1 b() {
        lk1 lk1Var = new lk1();
        cu3.c(16, "expectedSize");
        int iA = xc6.a(16);
        lk1Var.T = 0;
        lk1Var.R = new Object[16];
        lk1Var.S = new Object[16];
        lk1Var.V = c(iA);
        lk1Var.W = c(iA);
        lk1Var.X = c(16);
        lk1Var.Y = c(16);
        lk1Var.Z = -2;
        lk1Var.a0 = -2;
        lk1Var.b0 = c(16);
        lk1Var.c0 = c(16);
        return lk1Var;
    }

    public static int[] c(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    public final int a(int i) {
        return i & (this.V.length - 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill(this.R, 0, this.T, (Object) null);
        Arrays.fill(this.S, 0, this.T, (Object) null);
        Arrays.fill(this.V, -1);
        Arrays.fill(this.W, -1);
        Arrays.fill(this.X, 0, this.T, -1);
        Arrays.fill(this.Y, 0, this.T, -1);
        Arrays.fill(this.b0, 0, this.T, -1);
        Arrays.fill(this.c0, 0, this.T, -1);
        this.T = 0;
        this.Z = -2;
        this.a0 = -2;
        this.U++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return i(xc6.e(obj), obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        return j(xc6.e(obj), obj) != -1;
    }

    public final void d(int i, int i2) {
        l26.c(i != -1);
        int iA = a(i2);
        int[] iArr = this.V;
        int i3 = iArr[iA];
        if (i3 == i) {
            int[] iArr2 = this.X;
            iArr[iA] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.X[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.R[i]);
            }
            if (i3 == i) {
                int[] iArr3 = this.X;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = this.X[i3];
        }
    }

    @Override // defpackage.st
    public final Object e(AdMediaInfo adMediaInfo, Object obj) {
        return m(adMediaInfo, obj, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        gk1 gk1Var = this.f0;
        if (gk1Var != null) {
            return gk1Var;
        }
        gk1 gk1Var2 = new gk1(this, 0);
        this.f0 = gk1Var2;
        return gk1Var2;
    }

    public final void f(int i, int i2) {
        l26.c(i != -1);
        int iA = a(i2);
        int[] iArr = this.W;
        int i3 = iArr[iA];
        if (i3 == i) {
            int[] iArr2 = this.Y;
            iArr[iA] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.Y[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.S[i]);
            }
            if (i3 == i) {
                int[] iArr3 = this.Y;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = this.Y[i3];
        }
    }

    @Override // defpackage.st
    public final st g() {
        hk1 hk1Var = this.g0;
        if (hk1Var != null) {
            return hk1Var;
        }
        hk1 hk1Var2 = new hk1(this);
        this.g0 = hk1Var2;
        return hk1Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        int i = i(xc6.e(obj), obj);
        if (i == -1) {
            return null;
        }
        return this.S[i];
    }

    public final void h(int i) {
        int[] iArr = this.X;
        if (iArr.length < i) {
            int iD = lt1.d(iArr.length, i);
            this.R = Arrays.copyOf(this.R, iD);
            this.S = Arrays.copyOf(this.S, iD);
            int[] iArr2 = this.X;
            int length = iArr2.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr2, iD);
            Arrays.fill(iArrCopyOf, length, iD, -1);
            this.X = iArrCopyOf;
            int[] iArr3 = this.Y;
            int length2 = iArr3.length;
            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, iD);
            Arrays.fill(iArrCopyOf2, length2, iD, -1);
            this.Y = iArrCopyOf2;
            int[] iArr4 = this.b0;
            int length3 = iArr4.length;
            int[] iArrCopyOf3 = Arrays.copyOf(iArr4, iD);
            Arrays.fill(iArrCopyOf3, length3, iD, -1);
            this.b0 = iArrCopyOf3;
            int[] iArr5 = this.c0;
            int length4 = iArr5.length;
            int[] iArrCopyOf4 = Arrays.copyOf(iArr5, iD);
            Arrays.fill(iArrCopyOf4, length4, iD, -1);
            this.c0 = iArrCopyOf4;
        }
        if (this.V.length < i) {
            int iA = xc6.a(i);
            this.V = c(iA);
            this.W = c(iA);
            for (int i2 = 0; i2 < this.T; i2++) {
                int iA2 = a(xc6.e(this.R[i2]));
                int[] iArr6 = this.X;
                int[] iArr7 = this.V;
                iArr6[i2] = iArr7[iA2];
                iArr7[iA2] = i2;
                int iA3 = a(xc6.e(this.S[i2]));
                int[] iArr8 = this.Y;
                int[] iArr9 = this.W;
                iArr8[i2] = iArr9[iA3];
                iArr9[iA3] = i2;
            }
        }
    }

    public final int i(int i, Object obj) {
        int[] iArr = this.V;
        int[] iArr2 = this.X;
        Object[] objArr = this.R;
        for (int i2 = iArr[a(i)]; i2 != -1; i2 = iArr2[i2]) {
            if (b16.a(objArr[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    public final int j(int i, Object obj) {
        int[] iArr = this.W;
        int[] iArr2 = this.Y;
        Object[] objArr = this.S;
        for (int i2 = iArr[a(i)]; i2 != -1; i2 = iArr2[i2]) {
            if (b16.a(objArr[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    public final void k(int i, int i2) {
        l26.c(i != -1);
        int iA = a(i2);
        int[] iArr = this.X;
        int[] iArr2 = this.V;
        iArr[i] = iArr2[iA];
        iArr2[iA] = i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        gk1 gk1Var = this.d0;
        if (gk1Var != null) {
            return gk1Var;
        }
        gk1 gk1Var2 = new gk1(this, 1);
        this.d0 = gk1Var2;
        return gk1Var2;
    }

    public final void l(int i, int i2) {
        l26.c(i != -1);
        int iA = a(i2);
        int[] iArr = this.Y;
        int[] iArr2 = this.W;
        iArr[i] = iArr2[iA];
        iArr2[iA] = i;
    }

    public final Object m(Object obj, Object obj2, boolean z) {
        int iE = xc6.e(obj);
        int i = i(iE, obj);
        if (i != -1) {
            Object obj3 = this.S[i];
            if (b16.a(obj3, obj2)) {
                return obj2;
            }
            s(i, obj2, z);
            return obj3;
        }
        int iE2 = xc6.e(obj2);
        int iJ = j(iE2, obj2);
        if (!z) {
            if (!(iJ == -1)) {
                throw new IllegalArgumentException(m76.b("Value already present: %s", obj2));
            }
        } else if (iJ != -1) {
            q(iJ, iE2);
        }
        h(this.T + 1);
        Object[] objArr = this.R;
        int i2 = this.T;
        objArr[i2] = obj;
        this.S[i2] = obj2;
        k(i2, iE);
        l(this.T, iE2);
        t(this.a0, this.T);
        t(this.T, -2);
        this.T++;
        this.U++;
        return null;
    }

    public final Object n(Object obj, Object obj2, boolean z) {
        int iE = xc6.e(obj);
        int iJ = j(iE, obj);
        if (iJ != -1) {
            Object obj3 = this.R[iJ];
            if (b16.a(obj3, obj2)) {
                return obj2;
            }
            r(iJ, obj2, z);
            return obj3;
        }
        int i = this.a0;
        int iE2 = xc6.e(obj2);
        int i2 = i(iE2, obj2);
        if (!z) {
            if (!(i2 == -1)) {
                throw new IllegalArgumentException(m76.b("Key already present: %s", obj2));
            }
        } else if (i2 != -1) {
            i = this.b0[i2];
            p(i2, iE2);
        }
        h(this.T + 1);
        Object[] objArr = this.R;
        int i3 = this.T;
        objArr[i3] = obj2;
        this.S[i3] = obj;
        k(i3, iE2);
        l(this.T, iE);
        int i4 = i == -2 ? this.Z : this.c0[i];
        t(i, this.T);
        t(this.T, i4);
        this.T++;
        this.U++;
        return null;
    }

    public final void o(int i, int i2, int i3) {
        int i4;
        int i5;
        l26.c(i != -1);
        d(i, i2);
        f(i, i3);
        t(this.b0[i], this.c0[i]);
        int i6 = this.T - 1;
        if (i6 != i) {
            int i7 = this.b0[i6];
            int i8 = this.c0[i6];
            t(i7, i);
            t(i, i8);
            Object[] objArr = this.R;
            Object obj = objArr[i6];
            Object[] objArr2 = this.S;
            Object obj2 = objArr2[i6];
            objArr[i] = obj;
            objArr2[i] = obj2;
            int iA = a(xc6.e(obj));
            int[] iArr = this.V;
            int i9 = iArr[iA];
            if (i9 == i6) {
                iArr[iA] = i;
            } else {
                int i10 = this.X[i9];
                while (true) {
                    i4 = i9;
                    i9 = i10;
                    if (i9 == i6) {
                        break;
                    } else {
                        i10 = this.X[i9];
                    }
                }
                this.X[i4] = i;
            }
            int[] iArr2 = this.X;
            iArr2[i] = iArr2[i6];
            iArr2[i6] = -1;
            int iA2 = a(xc6.e(obj2));
            int[] iArr3 = this.W;
            int i11 = iArr3[iA2];
            if (i11 == i6) {
                iArr3[iA2] = i;
            } else {
                int i12 = this.Y[i11];
                while (true) {
                    i5 = i11;
                    i11 = i12;
                    if (i11 == i6) {
                        break;
                    } else {
                        i12 = this.Y[i11];
                    }
                }
                this.Y[i5] = i;
            }
            int[] iArr4 = this.Y;
            iArr4[i] = iArr4[i6];
            iArr4[i6] = -1;
        }
        Object[] objArr3 = this.R;
        int i13 = this.T;
        objArr3[i13 - 1] = null;
        this.S[i13 - 1] = null;
        this.T = i13 - 1;
        this.U++;
    }

    public final void p(int i, int i2) {
        o(i, i2, xc6.e(this.S[i]));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        return m(obj, obj2, false);
    }

    public final void q(int i, int i2) {
        o(i, xc6.e(this.R[i]), i2);
    }

    public final void r(int i, Object obj, boolean z) {
        int i2;
        l26.c(i != -1);
        int iE = xc6.e(obj);
        int i3 = i(iE, obj);
        int i4 = this.a0;
        if (i3 == -1) {
            i2 = -2;
        } else {
            if (!z) {
                throw new IllegalArgumentException("Key already present in map: " + obj);
            }
            i4 = this.b0[i3];
            i2 = this.c0[i3];
            p(i3, iE);
            if (i == this.T) {
                i = i3;
            }
        }
        if (i4 == i) {
            i4 = this.b0[i];
        } else if (i4 == this.T) {
            i4 = i3;
        }
        if (i2 == i) {
            i3 = this.c0[i];
        } else if (i2 != this.T) {
            i3 = i2;
        }
        t(this.b0[i], this.c0[i]);
        d(i, xc6.e(this.R[i]));
        this.R[i] = obj;
        k(i, xc6.e(obj));
        t(i4, i);
        t(i, i3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        int iE = xc6.e(obj);
        int i = i(iE, obj);
        if (i == -1) {
            return null;
        }
        Object obj2 = this.S[i];
        p(i, iE);
        return obj2;
    }

    public final void s(int i, Object obj, boolean z) {
        l26.c(i != -1);
        int iE = xc6.e(obj);
        int iJ = j(iE, obj);
        if (iJ != -1) {
            if (!z) {
                throw new IllegalArgumentException("Value already present in map: " + obj);
            }
            q(iJ, iE);
            if (i == this.T) {
                i = iJ;
            }
        }
        f(i, xc6.e(this.S[i]));
        this.S[i] = obj;
        l(i, iE);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.T;
    }

    public final void t(int i, int i2) {
        if (i == -2) {
            this.Z = i2;
        } else {
            this.c0[i] = i2;
        }
        if (i2 == -2) {
            this.a0 = i;
        } else {
            this.b0[i2] = i;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        gk1 gk1Var = this.e0;
        if (gk1Var != null) {
            return gk1Var;
        }
        gk1 gk1Var2 = new gk1(this, 2);
        this.e0 = gk1Var2;
        return gk1Var2;
    }
}

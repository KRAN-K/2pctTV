package defpackage;

import androidx.leanback.widget.GridLayoutManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mz3 extends ri1 {
    public ka0 j;
    public int k;
    public Object l;
    public int m;

    @Override // defpackage.ri1
    public final boolean b(int i, boolean z) {
        Object[] objArr = this.a;
        if (this.b.W() == 0 || (!z && c(i))) {
            return false;
        }
        try {
            if (o(i, z)) {
                return true;
            }
            return q(i, z);
        } finally {
            objArr[0] = null;
            this.l = null;
        }
    }

    @Override // defpackage.ri1
    public final int g(int[] iArr, int i, boolean z) {
        int i2;
        int iX = this.b.X(i);
        lz3 lz3VarK = k(i);
        int i3 = lz3VarK.R;
        if (this.c) {
            i2 = i3;
            int i4 = i2;
            int i5 = 1;
            int i6 = iX;
            for (int i7 = i + 1; i5 < this.e && i7 <= this.g; i7++) {
                lz3 lz3VarK2 = k(i7);
                i6 += lz3VarK2.U;
                int i8 = lz3VarK2.R;
                if (i8 != i4) {
                    i5++;
                    if (!z ? i6 >= iX : i6 <= iX) {
                        i4 = i8;
                    } else {
                        iX = i6;
                        i = i7;
                        i2 = i8;
                        i4 = i2;
                    }
                }
            }
        } else {
            int i9 = 1;
            int i10 = i3;
            lz3 lz3VarK3 = lz3VarK;
            int i11 = iX;
            iX = this.b.Y(i) + iX;
            i2 = i10;
            for (int i12 = i - 1; i9 < this.e && i12 >= this.f; i12--) {
                i11 -= lz3VarK3.U;
                lz3VarK3 = k(i12);
                int i13 = lz3VarK3.R;
                if (i13 != i10) {
                    i9++;
                    int iY = this.b.Y(i12) + i11;
                    if (!z ? iY >= iX : iY <= iX) {
                        i10 = i13;
                    } else {
                        iX = iY;
                        i = i12;
                        i2 = i13;
                        i10 = i2;
                    }
                }
            }
        }
        if (iArr != null) {
            iArr[0] = i2;
            iArr[1] = i;
        }
        return iX;
    }

    @Override // defpackage.ri1
    public final int i(int[] iArr, int i, boolean z) {
        int iY;
        int iX = this.b.X(i);
        lz3 lz3VarK = k(i);
        int i2 = lz3VarK.R;
        if (this.c) {
            int i3 = 1;
            iY = iX - this.b.Y(i);
            int i4 = i2;
            for (int i5 = i - 1; i3 < this.e && i5 >= this.f; i5--) {
                iX -= lz3VarK.U;
                lz3VarK = k(i5);
                int i6 = lz3VarK.R;
                if (i6 != i4) {
                    i3++;
                    int iY2 = iX - this.b.Y(i5);
                    if (!z ? iY2 >= iY : iY2 <= iY) {
                        i4 = i6;
                    } else {
                        iY = iY2;
                        i = i5;
                        i2 = i6;
                        i4 = i2;
                    }
                }
            }
        } else {
            int i7 = i2;
            int i8 = i7;
            int i9 = 1;
            int i10 = iX;
            for (int i11 = i + 1; i9 < this.e && i11 <= this.g; i11++) {
                lz3 lz3VarK2 = k(i11);
                i10 += lz3VarK2.U;
                int i12 = lz3VarK2.R;
                if (i12 != i8) {
                    i9++;
                    if (!z ? i10 >= iX : i10 <= iX) {
                        i8 = i12;
                    } else {
                        iX = i10;
                        i = i11;
                        i7 = i12;
                        i8 = i7;
                    }
                }
            }
            iY = iX;
            i2 = i7;
        }
        if (iArr != null) {
            iArr[0] = i2;
            iArr[1] = i;
        }
        return iY;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    @Override // defpackage.ri1
    public final oa0[] j(int i, int i2) {
        for (int i3 = 0; i3 < this.e; i3++) {
            oa0 oa0Var = this.h[i3];
            oa0Var.b = oa0Var.a;
        }
        if (i >= 0) {
            while (i <= i2) {
                oa0 oa0Var2 = this.h[k(i).R];
                if (oa0Var2.e() <= 0) {
                    oa0Var2.a(i);
                    oa0Var2.a(i);
                } else {
                    int i4 = oa0Var2.a;
                    int i5 = oa0Var2.b;
                    if (i4 == i5) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    int[] iArr = oa0Var2.c;
                    int i6 = oa0Var2.d;
                    if (iArr[(i5 - 1) & i6] != i - 1) {
                        oa0Var2.a(i);
                        oa0Var2.a(i);
                    } else {
                        if (i4 == i5) {
                            throw new ArrayIndexOutOfBoundsException();
                        }
                        int i7 = (i5 - 1) & i6;
                        int i8 = iArr[i7];
                        oa0Var2.b = i7;
                        oa0Var2.a(i);
                    }
                }
                i++;
            }
        }
        return this.h;
    }

    @Override // defpackage.ri1
    public final void l(int i) {
        super.l(i);
        ka0 ka0Var = this.j;
        ka0Var.d((s() - i) + 1);
        if (ka0Var.f() == 0) {
            this.k = -1;
        }
    }

    @Override // defpackage.ri1
    public final boolean m(int i, boolean z) {
        Object[] objArr = this.a;
        if (this.b.W() == 0 || (!z && d(i))) {
            return false;
        }
        try {
            if (w(i, z)) {
                return true;
            }
            return y(i, z);
        } finally {
            objArr[0] = null;
            this.l = null;
        }
    }

    public final boolean o(int i, boolean z) {
        int i2;
        int iX;
        int i3;
        ka0 ka0Var = this.j;
        if (ka0Var.f() != 0) {
            int iW = this.b.W();
            int i4 = this.g;
            if (i4 >= 0) {
                i2 = i4 + 1;
                iX = this.b.X(i4);
            } else {
                int i5 = this.i;
                i2 = i5 != -1 ? i5 : 0;
                if (i2 > s() + 1 || i2 < this.k) {
                    ka0Var.e(ka0Var.f());
                    return false;
                }
                if (i2 <= s()) {
                    iX = Integer.MAX_VALUE;
                }
            }
            int iS = s();
            int i6 = i2;
            while (i6 < iW && i6 <= iS) {
                lz3 lz3VarK = k(i6);
                if (iX != Integer.MAX_VALUE) {
                    iX += lz3VarK.U;
                }
                int i7 = iX;
                int i8 = lz3VarK.R;
                qd1 qd1Var = this.b;
                Object[] objArr = this.a;
                int iV = qd1Var.V(i6, true, objArr, false);
                if (iV != lz3VarK.V) {
                    lz3VarK.V = iV;
                    ka0Var.d(iS - i6);
                    i3 = i6;
                } else {
                    i3 = iS;
                }
                this.g = i6;
                if (this.f < 0) {
                    this.f = i6;
                }
                this.b.R(objArr[0], i6, iV, i8, i7);
                if (z || !c(i)) {
                    iX = i7 == Integer.MAX_VALUE ? this.b.X(i6) : i7;
                    if (i8 != this.e - 1 || !z) {
                        i6++;
                        iS = i3;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int p(int i, int i2, int i3) {
        int iX;
        ka0 ka0Var = this.j;
        int i4 = this.g;
        if (i4 >= 0 && (i4 != s() || this.g != i - 1)) {
            throw new IllegalStateException();
        }
        int i5 = this.g;
        if (i5 >= 0) {
            iX = i3 - this.b.X(i5);
        } else if (ka0Var.f() <= 0 || i != s() + 1) {
            iX = 0;
        } else {
            int iS = s();
            while (true) {
                if (iS < this.k) {
                    iS = s();
                    break;
                }
                if (k(iS).R == i2) {
                    break;
                }
                iS--;
            }
            iX = this.c ? (-k(iS).V) - this.d : k(iS).V + this.d;
            for (int i6 = iS + 1; i6 <= s(); i6++) {
                iX -= k(i6).U;
            }
        }
        lz3 lz3Var = new lz3(i2, iX);
        Object[] objArr = (Object[]) ka0Var.d;
        int i7 = ka0Var.b;
        objArr[i7] = lz3Var;
        int i8 = ka0Var.c & (i7 + 1);
        ka0Var.b = i8;
        if (i8 == ka0Var.a) {
            ka0Var.b();
        }
        Object obj = this.l;
        if (obj != null) {
            lz3Var.V = this.m;
            this.l = null;
        } else {
            qd1 qd1Var = this.b;
            Object[] objArr2 = this.a;
            lz3Var.V = qd1Var.V(i, true, objArr2, false);
            obj = objArr2[0];
        }
        Object obj2 = obj;
        if (ka0Var.f() == 1) {
            this.g = i;
            this.f = i;
            this.k = i;
        } else {
            int i9 = this.g;
            if (i9 < 0) {
                this.g = i;
                this.f = i;
            } else {
                this.g = i9 + 1;
            }
        }
        this.b.R(obj2, i, lz3Var.V, i2, i3);
        return lz3Var.V;
    }

    public final boolean q(int i, boolean z) {
        int i2;
        int i3;
        boolean z2;
        int iV;
        int i4;
        int i5;
        int iW = this.b.W();
        int i6 = this.g;
        if (i6 < 0) {
            int i7 = this.i;
            i2 = i7 != -1 ? i7 : 0;
            i3 = (this.j.f() > 0 ? k(s()).R + 1 : i2) % this.e;
            z2 = false;
            iV = 0;
        } else {
            if (i6 < s()) {
                return false;
            }
            int i8 = this.g;
            i2 = i8 + 1;
            i3 = k(i8).R;
            int iR = r(true);
            if (iR < 0) {
                iV = Integer.MIN_VALUE;
                for (int i9 = 0; i9 < this.e; i9++) {
                    iV = this.c ? v(i9) : u(i9);
                    if (iV != Integer.MIN_VALUE) {
                        break;
                    }
                }
            } else {
                iV = this.c ? i(null, iR, false) : g(null, iR, true);
            }
            if (!this.c ? u(i3) >= iV : v(i3) <= iV) {
                i3++;
                if (i3 == this.e) {
                    iV = this.c ? h(false, null) : f(true, null);
                    i3 = 0;
                }
            }
            z2 = true;
        }
        boolean z3 = false;
        while (true) {
            if (i3 < this.e) {
                if (i2 == iW || (!z && c(i))) {
                    break;
                }
                int iV2 = this.c ? v(i3) : u(i3);
                if (iV2 != Integer.MAX_VALUE && iV2 != Integer.MIN_VALUE) {
                    if (this.c) {
                        i5 = this.d;
                        i4 = -i5;
                    } else {
                        i4 = this.d;
                    }
                    iV2 += i4;
                } else if (i3 == 0) {
                    iV2 = this.c ? v(this.e - 1) : u(this.e - 1);
                    if (iV2 != Integer.MAX_VALUE && iV2 != Integer.MIN_VALUE) {
                        if (this.c) {
                            i5 = this.d;
                            i4 = -i5;
                        } else {
                            i4 = this.d;
                        }
                        iV2 += i4;
                    }
                } else {
                    iV2 = this.c ? u(i3 - 1) : v(i3 - 1);
                }
                int i10 = i2 + 1;
                int iP = p(i2, i3, iV2);
                if (z2) {
                    while (true) {
                        if (!this.c) {
                            if (iV2 + iP >= iV) {
                                break;
                            }
                            if (i10 != iW) {
                            }
                            return true;
                        }
                        if (iV2 - iP <= iV) {
                            break;
                        }
                        if (i10 != iW || (!z && c(i))) {
                            return true;
                        }
                        iV2 += this.c ? (-iP) - this.d : iP + this.d;
                        int i11 = i10 + 1;
                        int iP2 = p(i10, i3, iV2);
                        i10 = i11;
                        iP = iP2;
                    }
                } else {
                    z2 = true;
                    iV = this.c ? v(i3) : u(i3);
                }
                i2 = i10;
                i3++;
                z3 = true;
            } else {
                if (z) {
                    break;
                }
                iV = this.c ? h(false, null) : f(true, null);
                i3 = 0;
            }
        }
        return z3;
    }

    public final int r(boolean z) {
        boolean z2 = false;
        if (z) {
            for (int i = this.g; i >= this.f; i--) {
                int i2 = k(i).R;
                if (i2 == 0) {
                    z2 = true;
                } else if (z2 && i2 == this.e - 1) {
                    return i;
                }
            }
            return -1;
        }
        for (int i3 = this.f; i3 <= this.g; i3++) {
            int i4 = k(i3).R;
            if (i4 == this.e - 1) {
                z2 = true;
            } else if (z2 && i4 == 0) {
                return i3;
            }
        }
        return -1;
    }

    public final int s() {
        return (this.j.f() + this.k) - 1;
    }

    @Override // defpackage.ri1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final lz3 k(int i) {
        ka0 ka0Var = this.j;
        int i2 = i - this.k;
        if (i2 < 0 || i2 >= ka0Var.f()) {
            return null;
        }
        if (i2 < 0) {
            ka0Var.getClass();
        } else if (i2 < ka0Var.f()) {
            return (lz3) ((Object[]) ka0Var.d)[ka0Var.c & (ka0Var.a + i2)];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final int u(int i) {
        int i2;
        lz3 lz3VarK;
        int i3 = this.f;
        if (i3 < 0) {
            return Integer.MIN_VALUE;
        }
        if (this.c) {
            int iX = this.b.X(i3);
            if (k(this.f).R == i) {
                return iX;
            }
            int i4 = this.f;
            do {
                i4++;
                if (i4 <= s()) {
                    lz3VarK = k(i4);
                    iX += lz3VarK.U;
                }
            } while (lz3VarK.R != i);
            return iX;
        }
        int iX2 = this.b.X(this.g);
        lz3 lz3VarK2 = k(this.g);
        if (lz3VarK2.R == i) {
            i2 = lz3VarK2.V;
        } else {
            int i5 = this.g;
            do {
                i5--;
                if (i5 >= this.k) {
                    iX2 -= lz3VarK2.U;
                    lz3VarK2 = k(i5);
                }
            } while (lz3VarK2.R != i);
            i2 = lz3VarK2.V;
        }
        return iX2 + i2;
        return Integer.MIN_VALUE;
    }

    public final int v(int i) {
        lz3 lz3VarK;
        int i2;
        int i3 = this.f;
        if (i3 < 0) {
            return Integer.MAX_VALUE;
        }
        if (!this.c) {
            int iX = this.b.X(i3);
            if (k(this.f).R == i) {
                return iX;
            }
            int i4 = this.f;
            do {
                i4++;
                if (i4 <= s()) {
                    lz3VarK = k(i4);
                    iX += lz3VarK.U;
                }
            } while (lz3VarK.R != i);
            return iX;
        }
        int iX2 = this.b.X(this.g);
        lz3 lz3VarK2 = k(this.g);
        if (lz3VarK2.R == i) {
            i2 = lz3VarK2.V;
        } else {
            int i5 = this.g;
            do {
                i5--;
                if (i5 >= this.k) {
                    iX2 -= lz3VarK2.U;
                    lz3VarK2 = k(i5);
                }
            } while (lz3VarK2.R != i);
            i2 = lz3VarK2.V;
        }
        return iX2 - i2;
        return Integer.MAX_VALUE;
    }

    public final boolean w(int i, boolean z) {
        int i2;
        int iX;
        int i3;
        ka0 ka0Var = this.j;
        if (ka0Var.f() != 0) {
            int i4 = this.f;
            if (i4 < 0) {
                int i5 = this.i;
                i2 = i5 != -1 ? i5 : 0;
                if (i2 <= s()) {
                    int i6 = this.k;
                    if (i2 >= i6 - 1) {
                        if (i2 >= i6) {
                            iX = Integer.MAX_VALUE;
                            i3 = 0;
                        }
                    }
                }
                ka0Var.e(ka0Var.f());
                return false;
            }
            iX = this.b.X(i4);
            i3 = k(this.f).U;
            i2 = this.f - 1;
            int iMax = Math.max(((GridLayoutManager) this.b.S).w, this.k);
            for (int i7 = i2; i7 >= iMax; i7--) {
                lz3 lz3VarK = k(i7);
                int i8 = lz3VarK.R;
                qd1 qd1Var = this.b;
                Object[] objArr = this.a;
                int iV = qd1Var.V(i7, false, objArr, false);
                if (iV != lz3VarK.V) {
                    ka0Var.e((i7 + 1) - this.k);
                    this.k = this.f;
                    this.l = objArr[0];
                    this.m = iV;
                    return false;
                }
                this.f = i7;
                if (this.g < 0) {
                    this.g = i7;
                }
                this.b.R(objArr[0], i7, iV, i8, iX - i3);
                if (z || !d(i)) {
                    iX = this.b.X(i7);
                    i3 = lz3VarK.U;
                    if (i8 != 0 || !z) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int x(int i, int i2, int i3) {
        int i4 = this.f;
        if (i4 >= 0 && (i4 != this.k || i4 != i + 1)) {
            throw new IllegalStateException();
        }
        int i5 = this.k;
        lz3 lz3VarK = i5 >= 0 ? k(i5) : null;
        int iX = this.b.X(this.k);
        lz3 lz3Var = new lz3(i2, 0);
        ka0 ka0Var = this.j;
        int i6 = (ka0Var.a - 1) & ka0Var.c;
        ka0Var.a = i6;
        ((Object[]) ka0Var.d)[i6] = lz3Var;
        if (i6 == ka0Var.b) {
            ka0Var.b();
        }
        Object obj = this.l;
        if (obj != null) {
            lz3Var.V = this.m;
            this.l = null;
        } else {
            qd1 qd1Var = this.b;
            Object[] objArr = this.a;
            lz3Var.V = qd1Var.V(i, false, objArr, false);
            obj = objArr[0];
        }
        Object obj2 = obj;
        this.f = i;
        this.k = i;
        if (this.g < 0) {
            this.g = i;
        }
        int i7 = !this.c ? i3 - lz3Var.V : i3 + lz3Var.V;
        if (lz3VarK != null) {
            lz3VarK.U = iX - i7;
        }
        this.b.R(obj2, i, lz3Var.V, i2, i7);
        return lz3Var.V;
    }

    public final boolean y(int i, boolean z) {
        int i2;
        int i3;
        boolean z2;
        int iU;
        int i4;
        int i5;
        int i6 = this.f;
        if (i6 < 0) {
            int i7 = this.i;
            i2 = i7 != -1 ? i7 : 0;
            i3 = (this.j.f() > 0 ? (k(this.k).R + this.e) - 1 : i2) % this.e;
            z2 = false;
            iU = 0;
        } else {
            if (i6 > this.k) {
                return false;
            }
            i2 = i6 - 1;
            i3 = k(i6).R;
            int iR = r(false);
            if (iR < 0) {
                i3--;
                iU = Integer.MAX_VALUE;
                for (int i8 = this.e - 1; i8 >= 0; i8--) {
                    iU = this.c ? u(i8) : v(i8);
                    if (iU != Integer.MAX_VALUE) {
                        break;
                    }
                }
            } else {
                iU = this.c ? g(null, iR, true) : i(null, iR, false);
            }
            if (!this.c ? v(i3) <= iU : u(i3) >= iU) {
                i3--;
                if (i3 < 0) {
                    i3 = this.e - 1;
                    iU = this.c ? f(true, null) : h(false, null);
                }
            }
            z2 = true;
        }
        boolean z3 = false;
        while (true) {
            if (i3 >= 0) {
                if (i2 < 0 || (!z && d(i))) {
                    break;
                }
                int iU2 = this.c ? u(i3) : v(i3);
                if (iU2 != Integer.MAX_VALUE && iU2 != Integer.MIN_VALUE) {
                    if (this.c) {
                        i5 = this.d;
                    } else {
                        i4 = this.d;
                        i5 = -i4;
                    }
                    iU2 += i5;
                } else if (i3 == this.e - 1) {
                    iU2 = this.c ? u(0) : v(0);
                    if (iU2 != Integer.MAX_VALUE && iU2 != Integer.MIN_VALUE) {
                        if (this.c) {
                            i5 = this.d;
                        } else {
                            i4 = this.d;
                            i5 = -i4;
                        }
                        iU2 += i5;
                    }
                } else {
                    iU2 = this.c ? v(i3 + 1) : u(i3 + 1);
                }
                int i9 = i2 - 1;
                int iX = x(i2, i3, iU2);
                if (z2) {
                    while (true) {
                        if (!this.c) {
                            if (iU2 - iX <= iU) {
                                break;
                            }
                            if (i9 >= 0) {
                            }
                            return true;
                        }
                        if (iU2 + iX >= iU) {
                            break;
                        }
                        if (i9 >= 0 || (!z && d(i))) {
                            return true;
                        }
                        iU2 += this.c ? iX + this.d : (-iX) - this.d;
                        int i10 = i9 - 1;
                        int iX2 = x(i9, i3, iU2);
                        i9 = i10;
                        iX = iX2;
                    }
                } else {
                    z2 = true;
                    iU = this.c ? u(i3) : v(i3);
                }
                i2 = i9;
                i3--;
                z3 = true;
            } else {
                if (z) {
                    break;
                }
                iU = this.c ? f(true, null) : h(false, null);
                i3 = this.e - 1;
            }
        }
        return z3;
    }
}

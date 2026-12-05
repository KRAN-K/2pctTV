package defpackage;

import androidx.leanback.widget.GridLayoutManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bw3 extends ri1 {
    public final z62 j = new z62(0, false);

    public bw3() {
        n(1);
    }

    @Override // defpackage.ri1
    public final boolean b(int i, boolean z) {
        int iMin;
        int iY;
        if (this.b.W() == 0 || (!z && c(i))) {
            return false;
        }
        int i2 = this.g;
        if (i2 >= 0) {
            iMin = i2 + 1;
        } else {
            int i3 = this.i;
            iMin = i3 != -1 ? Math.min(i3, this.b.W() - 1) : 0;
        }
        int i4 = iMin;
        boolean z2 = false;
        while (i4 < this.b.W()) {
            qd1 qd1Var = this.b;
            Object[] objArr = this.a;
            int iV = qd1Var.V(i4, true, objArr, false);
            if (this.f < 0 || this.g < 0) {
                iY = this.c ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                this.f = i4;
                this.g = i4;
            } else {
                if (this.c) {
                    int i5 = i4 - 1;
                    iY = (this.b.X(i5) - this.b.Y(i5)) - this.d;
                } else {
                    int i6 = i4 - 1;
                    iY = this.d + this.b.Y(i6) + this.b.X(i6);
                }
                this.g = i4;
            }
            this.b.R(objArr[0], i4, iV, 0, iY);
            if (z || c(i)) {
                return true;
            }
            i4++;
            z2 = true;
        }
        return z2;
    }

    @Override // defpackage.ri1
    public final void e(int i, int i2, oa0 oa0Var) {
        int iO;
        int iX;
        if (!this.c ? i2 < 0 : i2 > 0) {
            if (this.g == this.b.W() - 1) {
                return;
            }
            int i3 = this.g;
            if (i3 >= 0) {
                iO = i3 + 1;
            } else {
                int i4 = this.i;
                iO = i4 != -1 ? Math.min(i4, this.b.W() - 1) : 0;
            }
            int iY = this.b.Y(this.g) + this.d;
            int iX2 = this.b.X(this.g);
            if (this.c) {
                iY = -iY;
            }
            iX = iY + iX2;
        } else {
            if (this.f == 0) {
                return;
            }
            iO = o();
            iX = this.b.X(this.f) + (this.c ? this.d : -this.d);
        }
        oa0Var.b(iO, Math.abs(iX - i));
    }

    @Override // defpackage.ri1
    public final int g(int[] iArr, int i, boolean z) {
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = i;
        }
        if (this.c) {
            return this.b.X(i);
        }
        return this.b.Y(i) + this.b.X(i);
    }

    @Override // defpackage.ri1
    public final int i(int[] iArr, int i, boolean z) {
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = i;
        }
        return this.c ? this.b.X(i) - this.b.Y(i) : this.b.X(i);
    }

    @Override // defpackage.ri1
    public final oa0[] j(int i, int i2) {
        oa0 oa0Var = this.h[0];
        oa0Var.b = oa0Var.a;
        oa0Var.a(i);
        this.h[0].a(i2);
        return this.h;
    }

    @Override // defpackage.ri1
    public final z62 k(int i) {
        return this.j;
    }

    @Override // defpackage.ri1
    public final boolean m(int i, boolean z) {
        int iX;
        if (this.b.W() == 0 || (!z && d(i))) {
            return false;
        }
        int i2 = ((GridLayoutManager) this.b.S).w;
        boolean z2 = false;
        for (int iO = o(); iO >= i2; iO--) {
            qd1 qd1Var = this.b;
            Object[] objArr = this.a;
            int iV = qd1Var.V(iO, false, objArr, false);
            if (this.f < 0 || this.g < 0) {
                iX = this.c ? Integer.MIN_VALUE : Integer.MAX_VALUE;
                this.f = iO;
                this.g = iO;
            } else {
                iX = this.c ? this.b.X(iO + 1) + this.d + iV : (this.b.X(iO + 1) - this.d) - iV;
                this.f = iO;
            }
            this.b.R(objArr[0], iO, iV, 0, iX);
            z2 = true;
            if (z || d(i)) {
                break;
            }
        }
        return z2;
    }

    public final int o() {
        int i = this.f;
        if (i >= 0) {
            return i - 1;
        }
        int i2 = this.i;
        return i2 != -1 ? Math.min(i2, this.b.W() - 1) : this.b.W() - 1;
    }
}

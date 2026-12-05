package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import defpackage.cd2;
import defpackage.dh3;
import defpackage.k71;
import defpackage.l32;
import defpackage.m32;
import defpackage.mh3;
import defpackage.oa0;
import defpackage.sc0;
import defpackage.ui1;
import defpackage.v06;
import defpackage.zz4;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final v06 K;
    public final Rect L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new v06(9);
        this.L = new Rect();
        F1(e.O(context, attributeSet, i, i2).b);
    }

    public final int A1(int i, int i2) {
        if (this.p != 1 || !l1()) {
            int[] iArr = this.G;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.G;
        int i3 = this.F;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public final int B1(int i, mh3 mh3Var, f fVar) {
        boolean z = mh3Var.g;
        v06 v06Var = this.K;
        if (!z) {
            int i2 = this.F;
            v06Var.getClass();
            return v06.p(i, i2);
        }
        int iB = fVar.b(i);
        if (iB == -1) {
            return 0;
        }
        int i3 = this.F;
        v06Var.getClass();
        return v06.p(iB, i3);
    }

    public final int C1(int i, mh3 mh3Var, f fVar) {
        boolean z = mh3Var.g;
        v06 v06Var = this.K;
        if (!z) {
            int i2 = this.F;
            v06Var.getClass();
            return i % i2;
        }
        int i3 = this.J.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int iB = fVar.b(i);
        if (iB == -1) {
            return 0;
        }
        int i4 = this.F;
        v06Var.getClass();
        return iB % i4;
    }

    public final int D1(int i, mh3 mh3Var, f fVar) {
        boolean z = mh3Var.g;
        v06 v06Var = this.K;
        if (!z) {
            v06Var.getClass();
            return 1;
        }
        int i2 = this.I.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (fVar.b(i) == -1) {
            return 1;
        }
        v06Var.getClass();
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int E0(int i, mh3 mh3Var, f fVar) {
        G1();
        z1();
        return super.E0(i, mh3Var, fVar);
    }

    public final void E1(View view, int i, boolean z) {
        int iY;
        int iY2;
        ui1 ui1Var = (ui1) view.getLayoutParams();
        Rect rect = ui1Var.b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) ui1Var).topMargin + ((ViewGroup.MarginLayoutParams) ui1Var).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) ui1Var).leftMargin + ((ViewGroup.MarginLayoutParams) ui1Var).rightMargin;
        int iA1 = A1(ui1Var.e, ui1Var.f);
        if (this.p == 1) {
            iY2 = e.y(iA1, i, i3, ((ViewGroup.MarginLayoutParams) ui1Var).width, false);
            iY = e.y(this.r.l(), this.m, i2, ((ViewGroup.MarginLayoutParams) ui1Var).height, true);
        } else {
            int iY3 = e.y(iA1, i, i2, ((ViewGroup.MarginLayoutParams) ui1Var).height, false);
            int iY4 = e.y(this.r.l(), this.l, i3, ((ViewGroup.MarginLayoutParams) ui1Var).width, true);
            iY = iY3;
            iY2 = iY4;
        }
        dh3 dh3Var = (dh3) view.getLayoutParams();
        if (z ? O0(view, iY2, iY, dh3Var) : M0(view, iY2, iY, dh3Var)) {
            view.measure(iY2, iY);
        }
    }

    public final void F1(int i) {
        if (i == this.F) {
            return;
        }
        this.E = true;
        if (i < 1) {
            throw new IllegalArgumentException(cd2.l(i, "Span count should be at least 1. Provided "));
        }
        this.F = i;
        this.K.r();
        C0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int G0(int i, mh3 mh3Var, f fVar) {
        G1();
        z1();
        return super.G0(i, mh3Var, fVar);
    }

    public final void G1() {
        int iJ;
        int iM;
        if (this.p == 1) {
            iJ = this.n - L();
            iM = K();
        } else {
            iJ = this.o - J();
            iM = M();
        }
        y1(iJ - iM);
    }

    @Override // androidx.recyclerview.widget.e
    public final void J0(int i, int i2, Rect rect) {
        int iH;
        int iH2;
        if (this.G == null) {
            super.J0(i, i2, rect);
        }
        int iL = L() + K();
        int iJ = J() + M();
        if (this.p == 1) {
            int iHeight = rect.height() + iJ;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = zz4.a;
            iH2 = e.h(i2, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            iH = e.h(i, iArr[iArr.length - 1] + iL, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iL;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = zz4.a;
            iH = e.h(i, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            iH2 = e.h(i2, iArr2[iArr2.length - 1] + iJ, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iH, iH2);
    }

    @Override // androidx.recyclerview.widget.e
    public final int P(f fVar, mh3 mh3Var) {
        if (this.p == 0) {
            return this.F;
        }
        if (mh3Var.b() < 1) {
            return 0;
        }
        return B1(mh3Var.b() - 1, mh3Var, fVar) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final boolean R0() {
        return this.z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void T0(mh3 mh3Var, m32 m32Var, oa0 oa0Var) {
        int i;
        int i2 = this.F;
        for (int i3 = 0; i3 < this.F && (i = m32Var.d) >= 0 && i < mh3Var.b() && i2 > 0; i3++) {
            oa0Var.b(m32Var.d, Math.max(0, m32Var.g));
            this.K.getClass();
            i2--;
            m32Var.d += m32Var.e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c9, code lost:
    
        if (r13 == (r2 > r15)) goto L49;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View b0(android.view.View r23, int r24, androidx.recyclerview.widget.f r25, defpackage.mh3 r26) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.b0(android.view.View, int, androidx.recyclerview.widget.f, mh3):android.view.View");
    }

    @Override // androidx.recyclerview.widget.e
    public final void d0(f fVar, mh3 mh3Var, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.d0(fVar, mh3Var, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setClassName(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.e
    public final void f0(f fVar, mh3 mh3Var, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ui1)) {
            e0(view, accessibilityNodeInfoCompat);
            return;
        }
        ui1 ui1Var = (ui1) layoutParams;
        int iB1 = B1(ui1Var.a.getLayoutPosition(), mh3Var, fVar);
        if (this.p == 0) {
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(ui1Var.e, ui1Var.f, iB1, 1, false, false));
        } else {
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(iB1, 1, ui1Var.e, ui1Var.f, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean g(dh3 dh3Var) {
        return dh3Var instanceof ui1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View g1(f fVar, mh3 mh3Var, boolean z, boolean z2) {
        int i;
        int iX;
        int iX2 = x();
        int i2 = 1;
        if (z2) {
            iX = x() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iX2;
            iX = 0;
        }
        int iB = mh3Var.b();
        Y0();
        int iK = this.r.k();
        int iG = this.r.g();
        View view = null;
        View view2 = null;
        while (iX != i) {
            View viewW = w(iX);
            int iN = e.N(viewW);
            if (iN >= 0 && iN < iB && C1(iN, mh3Var, fVar) == 0) {
                if (((dh3) viewW.getLayoutParams()).a.isRemoved()) {
                    if (view2 == null) {
                        view2 = viewW;
                    }
                } else {
                    if (this.r.e(viewW) < iG && this.r.b(viewW) >= iK) {
                        return viewW;
                    }
                    if (view == null) {
                        view = viewW;
                    }
                }
            }
            iX += i2;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.e
    public final void h0(int i, int i2) {
        v06 v06Var = this.K;
        v06Var.r();
        ((SparseIntArray) v06Var.T).clear();
    }

    @Override // androidx.recyclerview.widget.e
    public final void i0() {
        v06 v06Var = this.K;
        v06Var.r();
        ((SparseIntArray) v06Var.T).clear();
    }

    @Override // androidx.recyclerview.widget.e
    public final void j0(int i, int i2) {
        v06 v06Var = this.K;
        v06Var.r();
        ((SparseIntArray) v06Var.T).clear();
    }

    @Override // androidx.recyclerview.widget.e
    public final void k0(int i, int i2) {
        v06 v06Var = this.K;
        v06Var.r();
        ((SparseIntArray) v06Var.T).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int l(mh3 mh3Var) {
        return V0(mh3Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int m(mh3 mh3Var) {
        return W0(mh3Var);
    }

    @Override // androidx.recyclerview.widget.e
    public final void m0(int i, RecyclerView recyclerView, int i2) {
        v06 v06Var = this.K;
        v06Var.r();
        ((SparseIntArray) v06Var.T).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void m1(f fVar, mh3 mh3Var, m32 m32Var, l32 l32Var) {
        int i;
        int i2;
        int i3;
        int iD;
        int iK;
        int iD2;
        int iY;
        int iY2;
        boolean z;
        int i4;
        View viewB;
        int iJ = this.r.j();
        boolean z2 = iJ != 1073741824;
        int i5 = x() > 0 ? this.G[this.F] : 0;
        if (z2) {
            G1();
        }
        boolean z3 = m32Var.e == 1;
        int iC1 = this.F;
        if (!z3) {
            iC1 = C1(m32Var.d, mh3Var, fVar) + D1(m32Var.d, mh3Var, fVar);
        }
        int i6 = 0;
        while (i6 < this.F && (i4 = m32Var.d) >= 0 && i4 < mh3Var.b() && iC1 > 0) {
            int i7 = m32Var.d;
            int iD1 = D1(i7, mh3Var, fVar);
            if (iD1 > this.F) {
                throw new IllegalArgumentException(sc0.h(sc0.k(i7, iD1, "Item at position ", " requires ", " spans but GridLayoutManager has only "), this.F, " spans."));
            }
            iC1 -= iD1;
            if (iC1 < 0 || (viewB = m32Var.b(fVar)) == null) {
                break;
            }
            this.H[i6] = viewB;
            i6++;
        }
        if (i6 == 0) {
            l32Var.b = true;
            return;
        }
        if (z3) {
            i3 = 1;
            i2 = i6;
            i = 0;
        } else {
            i = i6 - 1;
            i2 = -1;
            i3 = -1;
        }
        int i8 = 0;
        while (i != i2) {
            View view = this.H[i];
            ui1 ui1Var = (ui1) view.getLayoutParams();
            int iD3 = D1(e.N(view), mh3Var, fVar);
            ui1Var.f = iD3;
            ui1Var.e = i8;
            i8 += iD3;
            i += i3;
        }
        float f = 0.0f;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            View view2 = this.H[i10];
            if (m32Var.k != null) {
                z = false;
                if (z3) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z3) {
                z = false;
                b(view2, -1, false);
            } else {
                z = false;
                b(view2, 0, false);
            }
            d(view2, this.L);
            E1(view2, iJ, z);
            int iC = this.r.c(view2);
            if (iC > i9) {
                i9 = iC;
            }
            float fD = (this.r.d(view2) * 1.0f) / ((ui1) view2.getLayoutParams()).f;
            if (fD > f) {
                f = fD;
            }
        }
        if (z2) {
            y1(Math.max(Math.round(f * this.F), i5));
            i9 = 0;
            for (int i11 = 0; i11 < i6; i11++) {
                View view3 = this.H[i11];
                E1(view3, 1073741824, true);
                int iC2 = this.r.c(view3);
                if (iC2 > i9) {
                    i9 = iC2;
                }
            }
        }
        for (int i12 = 0; i12 < i6; i12++) {
            View view4 = this.H[i12];
            if (this.r.c(view4) != i9) {
                ui1 ui1Var2 = (ui1) view4.getLayoutParams();
                Rect rect = ui1Var2.b;
                int i13 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) ui1Var2).topMargin + ((ViewGroup.MarginLayoutParams) ui1Var2).bottomMargin;
                int i14 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) ui1Var2).leftMargin + ((ViewGroup.MarginLayoutParams) ui1Var2).rightMargin;
                int iA1 = A1(ui1Var2.e, ui1Var2.f);
                if (this.p == 1) {
                    iY2 = e.y(iA1, 1073741824, i14, ((ViewGroup.MarginLayoutParams) ui1Var2).width, false);
                    iY = View.MeasureSpec.makeMeasureSpec(i9 - i13, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - i14, 1073741824);
                    iY = e.y(iA1, 1073741824, i13, ((ViewGroup.MarginLayoutParams) ui1Var2).height, false);
                    iY2 = iMakeMeasureSpec;
                }
                if (O0(view4, iY2, iY, (dh3) view4.getLayoutParams())) {
                    view4.measure(iY2, iY);
                }
            }
        }
        int iM = 0;
        l32Var.a = i9;
        if (this.p != 1) {
            if (m32Var.f == -1) {
                int i15 = m32Var.b;
                iK = i15 - i9;
                iD = i15;
            } else {
                int i16 = m32Var.b;
                iD = i16 + i9;
                iK = i16;
            }
            iD2 = iM;
        } else if (m32Var.f == -1) {
            iD2 = m32Var.b;
            iM = iD2 - i9;
            iK = 0;
            iD = 0;
        } else {
            int i17 = m32Var.b;
            iD = 0;
            iM = i17;
            iD2 = i17 + i9;
            iK = 0;
        }
        for (int i18 = 0; i18 < i6; i18++) {
            View view5 = this.H[i18];
            ui1 ui1Var3 = (ui1) view5.getLayoutParams();
            if (this.p != 1) {
                iM = M() + this.G[ui1Var3.e];
                iD2 = this.r.d(view5) + iM;
            } else if (l1()) {
                int iK2 = K() + this.G[this.F - ui1Var3.e];
                iD = iK2;
                iK = iK2 - this.r.d(view5);
            } else {
                iK = K() + this.G[ui1Var3.e];
                iD = this.r.d(view5) + iK;
            }
            e.U(view5, iK, iM, iD, iD2);
            if (ui1Var3.a.isRemoved() || ui1Var3.a.isUpdated()) {
                l32Var.c = true;
            }
            l32Var.d = view5.hasFocusable() | l32Var.d;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public void n0(f fVar, mh3 mh3Var) {
        boolean z = mh3Var.g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z) {
            int iX = x();
            for (int i = 0; i < iX; i++) {
                ui1 ui1Var = (ui1) w(i).getLayoutParams();
                int layoutPosition = ui1Var.a.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, ui1Var.f);
                sparseIntArray.put(layoutPosition, ui1Var.e);
            }
        }
        super.n0(fVar, mh3Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void n1(f fVar, mh3 mh3Var, k71 k71Var, int i) {
        G1();
        if (mh3Var.b() > 0 && !mh3Var.g) {
            boolean z = i == 1;
            int iC1 = C1(k71Var.b, mh3Var, fVar);
            if (z) {
                while (iC1 > 0) {
                    int i2 = k71Var.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    k71Var.b = i3;
                    iC1 = C1(i3, mh3Var, fVar);
                }
            } else {
                int iB = mh3Var.b() - 1;
                int i4 = k71Var.b;
                while (i4 < iB) {
                    int i5 = i4 + 1;
                    int iC2 = C1(i5, mh3Var, fVar);
                    if (iC2 <= iC1) {
                        break;
                    }
                    i4 = i5;
                    iC1 = iC2;
                }
                k71Var.b = i4;
            }
        }
        z1();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int o(mh3 mh3Var) {
        return V0(mh3Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final void o0(mh3 mh3Var) {
        super.o0(mh3Var);
        this.E = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int p(mh3 mh3Var) {
        return W0(mh3Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final dh3 t() {
        return this.p == 0 ? new ui1(-2, -1) : new ui1(-1, -2);
    }

    @Override // androidx.recyclerview.widget.e
    public final dh3 u(Context context, AttributeSet attributeSet) {
        ui1 ui1Var = new ui1(context, attributeSet);
        ui1Var.e = -1;
        ui1Var.f = 0;
        return ui1Var;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void u1(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.u1(false);
    }

    @Override // androidx.recyclerview.widget.e
    public final dh3 v(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ui1 ui1Var = new ui1((ViewGroup.MarginLayoutParams) layoutParams);
            ui1Var.e = -1;
            ui1Var.f = 0;
            return ui1Var;
        }
        ui1 ui1Var2 = new ui1(layoutParams);
        ui1Var2.e = -1;
        ui1Var2.f = 0;
        return ui1Var2;
    }

    public final void y1(int i) {
        int i2;
        int[] iArr = this.G;
        int i3 = this.F;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.G = iArr;
    }

    @Override // androidx.recyclerview.widget.e
    public final int z(f fVar, mh3 mh3Var) {
        if (this.p == 1) {
            return this.F;
        }
        if (mh3Var.b() < 1) {
            return 0;
        }
        return B1(mh3Var.b() - 1, mh3Var, fVar) + 1;
    }

    public final void z1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    public GridLayoutManager(int i, int i2) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new v06(9);
        this.L = new Rect();
        F1(i);
    }

    public GridLayoutManager(int i) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new v06(9);
        this.L = new Rect();
        F1(i);
    }
}

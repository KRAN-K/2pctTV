package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.cd2;
import defpackage.ch3;
import defpackage.dh3;
import defpackage.g66;
import defpackage.j11;
import defpackage.k71;
import defpackage.l32;
import defpackage.lh3;
import defpackage.m32;
import defpackage.mh3;
import defpackage.n32;
import defpackage.o32;
import defpackage.oa0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends e implements lh3 {
    public final k71 A;
    public final l32 B;
    public int C;
    public final int[] D;
    public int p;
    public m32 q;
    public j11 r;
    public boolean s;
    public final boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public int x;
    public int y;
    public n32 z;

    public LinearLayoutManager(int i) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new k71();
        this.B = new l32();
        this.C = 2;
        this.D = new int[2];
        t1(i);
        c(null);
        if (this.t) {
            this.t = false;
            C0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public int E0(int i, mh3 mh3Var, f fVar) {
        if (this.p == 1) {
            return 0;
        }
        return r1(i, mh3Var, fVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final void F0(int i) {
        this.x = i;
        this.y = Integer.MIN_VALUE;
        n32 n32Var = this.z;
        if (n32Var != null) {
            n32Var.R = -1;
        }
        C0();
    }

    @Override // androidx.recyclerview.widget.e
    public int G0(int i, mh3 mh3Var, f fVar) {
        if (this.p == 0) {
            return 0;
        }
        return r1(i, mh3Var, fVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean N0() {
        if (this.m != 1073741824 && this.l != 1073741824) {
            int iX = x();
            for (int i = 0; i < iX; i++) {
                ViewGroup.LayoutParams layoutParams = w(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.e
    public void P0(RecyclerView recyclerView, int i) {
        o32 o32Var = new o32(recyclerView.getContext());
        o32Var.a = i;
        Q0(o32Var);
    }

    @Override // androidx.recyclerview.widget.e
    public boolean R0() {
        return this.z == null && this.s == this.v;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean S() {
        return true;
    }

    public void S0(mh3 mh3Var, int[] iArr) {
        int i;
        int iL = mh3Var.a != -1 ? this.r.l() : 0;
        if (this.q.f == -1) {
            i = 0;
        } else {
            i = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i;
    }

    public void T0(mh3 mh3Var, m32 m32Var, oa0 oa0Var) {
        int i = m32Var.d;
        if (i < 0 || i >= mh3Var.b()) {
            return;
        }
        oa0Var.b(i, Math.max(0, m32Var.g));
    }

    public final int U0(mh3 mh3Var) {
        if (x() == 0) {
            return 0;
        }
        Y0();
        j11 j11Var = this.r;
        boolean z = !this.w;
        return g66.a(mh3Var, j11Var, b1(z), a1(z), this, this.w);
    }

    public final int V0(mh3 mh3Var) {
        if (x() == 0) {
            return 0;
        }
        Y0();
        j11 j11Var = this.r;
        boolean z = !this.w;
        return g66.b(mh3Var, j11Var, b1(z), a1(z), this, this.w, this.u);
    }

    public final int W0(mh3 mh3Var) {
        if (x() == 0) {
            return 0;
        }
        Y0();
        j11 j11Var = this.r;
        boolean z = !this.w;
        return g66.c(mh3Var, j11Var, b1(z), a1(z), this, this.w);
    }

    public final int X0(int i) {
        if (i == 1) {
            return (this.p != 1 && l1()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.p != 1 && l1()) ? -1 : 1;
        }
        if (i == 17) {
            return this.p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public final void Y0() {
        if (this.q == null) {
            m32 m32Var = new m32();
            m32Var.a = true;
            m32Var.h = 0;
            m32Var.i = 0;
            m32Var.k = null;
            this.q = m32Var;
        }
    }

    public final int Z0(f fVar, m32 m32Var, mh3 mh3Var, boolean z) {
        int i;
        int i2 = m32Var.c;
        int i3 = m32Var.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                m32Var.g = i3 + i2;
            }
            o1(fVar, m32Var);
        }
        int i4 = m32Var.c + m32Var.h;
        while (true) {
            if ((!m32Var.l && i4 <= 0) || (i = m32Var.d) < 0 || i >= mh3Var.b()) {
                break;
            }
            l32 l32Var = this.B;
            l32Var.a = 0;
            l32Var.b = false;
            l32Var.c = false;
            l32Var.d = false;
            m1(fVar, mh3Var, m32Var, l32Var);
            if (!l32Var.b) {
                int i5 = m32Var.b;
                int i6 = l32Var.a;
                m32Var.b = (m32Var.f * i6) + i5;
                if (!l32Var.c || m32Var.k != null || !mh3Var.g) {
                    m32Var.c -= i6;
                    i4 -= i6;
                }
                int i7 = m32Var.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    m32Var.g = i8;
                    int i9 = m32Var.c;
                    if (i9 < 0) {
                        m32Var.g = i8 + i9;
                    }
                    o1(fVar, m32Var);
                }
                if (z && l32Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - m32Var.c;
    }

    @Override // defpackage.lh3
    public final PointF a(int i) {
        if (x() == 0) {
            return null;
        }
        int i2 = (i < e.N(w(0))) != this.u ? -1 : 1;
        return this.p == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final View a1(boolean z) {
        return this.u ? f1(0, x(), z, true) : f1(x() - 1, -1, z, true);
    }

    @Override // androidx.recyclerview.widget.e
    public View b0(View view, int i, f fVar, mh3 mh3Var) {
        int iX0;
        View viewE1;
        q1();
        if (x() != 0 && (iX0 = X0(i)) != Integer.MIN_VALUE) {
            Y0();
            v1(iX0, (int) (this.r.l() * 0.33333334f), false, mh3Var);
            m32 m32Var = this.q;
            m32Var.g = Integer.MIN_VALUE;
            m32Var.a = false;
            Z0(fVar, m32Var, mh3Var, true);
            if (iX0 == -1) {
                viewE1 = this.u ? e1(x() - 1, -1) : e1(0, x());
            } else {
                viewE1 = this.u ? e1(0, x()) : e1(x() - 1, -1);
            }
            View viewK1 = iX0 == -1 ? k1() : j1();
            if (!viewK1.hasFocusable()) {
                return viewE1;
            }
            if (viewE1 != null) {
                return viewK1;
            }
        }
        return null;
    }

    public final View b1(boolean z) {
        return this.u ? f1(x() - 1, -1, z, true) : f1(0, x(), z, true);
    }

    @Override // androidx.recyclerview.widget.e
    public final void c(String str) {
        if (this.z == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void c0(AccessibilityEvent accessibilityEvent) {
        super.c0(accessibilityEvent);
        if (x() > 0) {
            accessibilityEvent.setFromIndex(c1());
            accessibilityEvent.setToIndex(d1());
        }
    }

    public final int c1() {
        View viewF1 = f1(0, x(), false, true);
        if (viewF1 == null) {
            return -1;
        }
        return e.N(viewF1);
    }

    public final int d1() {
        View viewF1 = f1(x() - 1, -1, false, true);
        if (viewF1 == null) {
            return -1;
        }
        return e.N(viewF1);
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean e() {
        return this.p == 0;
    }

    public final View e1(int i, int i2) {
        int i3;
        int i4;
        Y0();
        if (i2 <= i && i2 >= i) {
            return w(i);
        }
        if (this.r.e(w(i)) < this.r.k()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.p == 0 ? this.c.B(i, i2, i3, i4) : this.d.B(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean f() {
        return this.p == 1;
    }

    public final View f1(int i, int i2, boolean z, boolean z2) {
        Y0();
        int i3 = z ? 24579 : 320;
        int i4 = z2 ? 320 : 0;
        return this.p == 0 ? this.c.B(i, i2, i3, i4) : this.d.B(i, i2, i3, i4);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    public View g1(f fVar, mh3 mh3Var, boolean z, boolean z2) {
        int i;
        int iX;
        int i2;
        Y0();
        int iX2 = x();
        if (z2) {
            iX = x() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iX2;
            iX = 0;
            i2 = 1;
        }
        int iB = mh3Var.b();
        int iK = this.r.k();
        int iG = this.r.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iX != i) {
            View viewW = w(iX);
            int iN = e.N(viewW);
            int iE = this.r.e(viewW);
            int iB2 = this.r.b(viewW);
            if (iN >= 0 && iN < iB) {
                if (!((dh3) viewW.getLayoutParams()).a.isRemoved()) {
                    boolean z3 = iB2 <= iK && iE < iK;
                    boolean z4 = iE >= iG && iB2 > iG;
                    if (!z3 && !z4) {
                        return viewW;
                    }
                    if (z) {
                        if (z4) {
                            view2 = viewW;
                        } else if (view == null) {
                            view = viewW;
                        }
                    } else if (z3) {
                        view2 = viewW;
                    } else if (view == null) {
                        view = viewW;
                    }
                } else if (view3 == null) {
                    view3 = viewW;
                }
            }
            iX += i2;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    public final int h1(int i, f fVar, mh3 mh3Var, boolean z) {
        int iG;
        int iG2 = this.r.g() - i;
        if (iG2 <= 0) {
            return 0;
        }
        int i2 = -r1(-iG2, mh3Var, fVar);
        int i3 = i + i2;
        if (!z || (iG = this.r.g() - i3) <= 0) {
            return i2;
        }
        this.r.o(iG);
        return iG + i2;
    }

    @Override // androidx.recyclerview.widget.e
    public final void i(int i, int i2, mh3 mh3Var, oa0 oa0Var) {
        if (this.p != 0) {
            i = i2;
        }
        if (x() == 0 || i == 0) {
            return;
        }
        Y0();
        v1(i > 0 ? 1 : -1, Math.abs(i), true, mh3Var);
        T0(mh3Var, this.q, oa0Var);
    }

    public final int i1(int i, f fVar, mh3 mh3Var, boolean z) {
        int iK;
        int iK2 = i - this.r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i2 = -r1(iK2, mh3Var, fVar);
        int i3 = i + i2;
        if (!z || (iK = i3 - this.r.k()) <= 0) {
            return i2;
        }
        this.r.o(-iK);
        return i2 - iK;
    }

    @Override // androidx.recyclerview.widget.e
    public final void j(int i, oa0 oa0Var) {
        boolean z;
        int i2;
        n32 n32Var = this.z;
        if (n32Var == null || (i2 = n32Var.R) < 0) {
            q1();
            z = this.u;
            i2 = this.x;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = n32Var.T;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.C && i2 >= 0 && i2 < i; i4++) {
            oa0Var.b(i2, 0);
            i2 += i3;
        }
    }

    public final View j1() {
        return w(this.u ? 0 : x() - 1);
    }

    @Override // androidx.recyclerview.widget.e
    public final int k(mh3 mh3Var) {
        return U0(mh3Var);
    }

    public final View k1() {
        return w(this.u ? x() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.e
    public int l(mh3 mh3Var) {
        return V0(mh3Var);
    }

    public final boolean l1() {
        return I() == 1;
    }

    @Override // androidx.recyclerview.widget.e
    public int m(mh3 mh3Var) {
        return W0(mh3Var);
    }

    public void m1(f fVar, mh3 mh3Var, m32 m32Var, l32 l32Var) {
        int iK;
        int i;
        int i2;
        int iD;
        View viewB = m32Var.b(fVar);
        if (viewB == null) {
            l32Var.b = true;
            return;
        }
        dh3 dh3Var = (dh3) viewB.getLayoutParams();
        if (m32Var.k == null) {
            if (this.u == (m32Var.f == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (this.u == (m32Var.f == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        dh3 dh3Var2 = (dh3) viewB.getLayoutParams();
        Rect rectO = this.b.O(viewB);
        int i3 = rectO.left + rectO.right;
        int i4 = rectO.top + rectO.bottom;
        int iY = e.y(this.n, this.l, L() + K() + ((ViewGroup.MarginLayoutParams) dh3Var2).leftMargin + ((ViewGroup.MarginLayoutParams) dh3Var2).rightMargin + i3, ((ViewGroup.MarginLayoutParams) dh3Var2).width, e());
        int iY2 = e.y(this.o, this.m, J() + M() + ((ViewGroup.MarginLayoutParams) dh3Var2).topMargin + ((ViewGroup.MarginLayoutParams) dh3Var2).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) dh3Var2).height, f());
        if (M0(viewB, iY, iY2, dh3Var2)) {
            viewB.measure(iY, iY2);
        }
        l32Var.a = this.r.c(viewB);
        if (this.p == 1) {
            if (l1()) {
                iD = this.n - L();
                iK = iD - this.r.d(viewB);
            } else {
                iK = K();
                iD = this.r.d(viewB) + iK;
            }
            if (m32Var.f == -1) {
                i = m32Var.b;
                i2 = i - l32Var.a;
            } else {
                i2 = m32Var.b;
                i = l32Var.a + i2;
            }
        } else {
            int iM = M();
            int iD2 = this.r.d(viewB) + iM;
            if (m32Var.f == -1) {
                int i5 = m32Var.b;
                int i6 = i5 - l32Var.a;
                iD = i5;
                i = iD2;
                iK = i6;
                i2 = iM;
            } else {
                int i7 = m32Var.b;
                int i8 = l32Var.a + i7;
                iK = i7;
                i = iD2;
                i2 = iM;
                iD = i8;
            }
        }
        e.U(viewB, iK, i2, iD, i);
        if (dh3Var.a.isRemoved() || dh3Var.a.isUpdated()) {
            l32Var.c = true;
        }
        l32Var.d = viewB.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.e
    public final int n(mh3 mh3Var) {
        return U0(mh3Var);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:122:0x0213 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x0217  */
    /* JADX WARN: Code duplicated, block: B:126:0x021a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x021e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0221 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x0223  */
    /* JADX WARN: Code duplicated, block: B:133:0x0227  */
    /* JADX WARN: Code duplicated, block: B:135:0x022b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0232  */
    /* JADX WARN: Code duplicated, block: B:138:0x0238  */
    /* JADX WARN: Code duplicated, block: B:95:0x0194  */
    @Override // androidx.recyclerview.widget.e
    public void n0(f fVar, mh3 mh3Var) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z;
        boolean z2;
        View viewG1;
        int iE;
        int iB2;
        int iK;
        int iG;
        boolean z3;
        boolean z4;
        dh3 dh3Var;
        int i;
        int iE2;
        int i2;
        int i3;
        List list;
        int i4;
        int i5;
        int iH1;
        int i6;
        View viewS;
        int iE3;
        int iG2;
        int i7;
        int i8 = -1;
        if (!(this.z == null && this.x == -1) && mh3Var.b() == 0) {
            v0(fVar);
            return;
        }
        n32 n32Var = this.z;
        if (n32Var != null && (i7 = n32Var.R) >= 0) {
            this.x = i7;
        }
        Y0();
        this.q.a = false;
        q1();
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || ((ArrayList) this.a.V).contains(focusedChild)) {
            focusedChild = null;
        }
        k71 k71Var = this.A;
        if (!k71Var.e || this.x != -1 || this.z != null) {
            k71Var.g();
            k71Var.d = this.u ^ this.v;
            if (mh3Var.g || (i = this.x) == -1) {
                if (x() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || ((ArrayList) this.a.V).contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        dh3Var = (dh3) focusedChild2.getLayoutParams();
                        if (!dh3Var.a.isRemoved() || dh3Var.a.getLayoutPosition() < 0 || dh3Var.a.getLayoutPosition() >= mh3Var.b()) {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2 || (viewG1 = g1(fVar, mh3Var, k71Var.d, z2)) == null) {
                                k71Var.b();
                                if (this.v) {
                                    iB = mh3Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                k71Var.b = iB;
                            } else {
                                k71Var.c(e.N(viewG1), viewG1);
                                if (!mh3Var.g && R0()) {
                                    iE = this.r.e(viewG1);
                                    iB2 = this.r.b(viewG1);
                                    iK = this.r.k();
                                    iG = this.r.g();
                                    if (iB2 <= iK || iE >= iK) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    if (iE >= iG || iB2 <= iG) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    if (z3 || z4) {
                                        if (k71Var.d) {
                                            iK = iG;
                                        }
                                        k71Var.c = iK;
                                    }
                                }
                            }
                        } else {
                            k71Var.d(e.N(focusedChild2), focusedChild2);
                        }
                    } else {
                        z = this.s;
                        z2 = this.v;
                        if (z == z2) {
                            k71Var.b();
                            if (this.v) {
                                iB = mh3Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            k71Var.b = iB;
                        } else {
                            k71Var.c(e.N(viewG1), viewG1);
                            if (!mh3Var.g) {
                                iE = this.r.e(viewG1);
                                iB2 = this.r.b(viewG1);
                                iK = this.r.k();
                                iG = this.r.g();
                                if (iB2 <= iK) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (iE >= iG) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (z3) {
                                    if (k71Var.d) {
                                        iK = iG;
                                    }
                                    k71Var.c = iK;
                                } else {
                                    if (k71Var.d) {
                                        iK = iG;
                                    }
                                    k71Var.c = iK;
                                }
                            }
                        }
                    }
                } else {
                    k71Var.b();
                    if (this.v) {
                        iB = mh3Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    k71Var.b = iB;
                }
            } else if (i < 0 || i >= mh3Var.b()) {
                this.x = -1;
                this.y = Integer.MIN_VALUE;
                if (x() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        dh3Var = (dh3) focusedChild2.getLayoutParams();
                        if (dh3Var.a.isRemoved()) {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2) {
                                k71Var.b();
                                if (this.v) {
                                    iB = mh3Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                k71Var.b = iB;
                            } else {
                                k71Var.c(e.N(viewG1), viewG1);
                                if (!mh3Var.g) {
                                    iE = this.r.e(viewG1);
                                    iB2 = this.r.b(viewG1);
                                    iK = this.r.k();
                                    iG = this.r.g();
                                    if (iB2 <= iK) {
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                    }
                                    if (iE >= iG) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z3) {
                                        if (k71Var.d) {
                                            iK = iG;
                                        }
                                        k71Var.c = iK;
                                    } else {
                                        if (k71Var.d) {
                                            iK = iG;
                                        }
                                        k71Var.c = iK;
                                    }
                                }
                            }
                        } else {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2) {
                                k71Var.b();
                                if (this.v) {
                                    iB = mh3Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                k71Var.b = iB;
                            } else {
                                k71Var.c(e.N(viewG1), viewG1);
                                if (!mh3Var.g) {
                                    iE = this.r.e(viewG1);
                                    iB2 = this.r.b(viewG1);
                                    iK = this.r.k();
                                    iG = this.r.g();
                                    if (iB2 <= iK) {
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                    }
                                    if (iE >= iG) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z3) {
                                        if (k71Var.d) {
                                            iK = iG;
                                        }
                                        k71Var.c = iK;
                                    } else {
                                        if (k71Var.d) {
                                            iK = iG;
                                        }
                                        k71Var.c = iK;
                                    }
                                }
                            }
                        }
                    } else {
                        z = this.s;
                        z2 = this.v;
                        if (z == z2) {
                            k71Var.b();
                            if (this.v) {
                                iB = mh3Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            k71Var.b = iB;
                        } else {
                            k71Var.c(e.N(viewG1), viewG1);
                            if (!mh3Var.g) {
                                iE = this.r.e(viewG1);
                                iB2 = this.r.b(viewG1);
                                iK = this.r.k();
                                iG = this.r.g();
                                if (iB2 <= iK) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (iE >= iG) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (z3) {
                                    if (k71Var.d) {
                                        iK = iG;
                                    }
                                    k71Var.c = iK;
                                } else {
                                    if (k71Var.d) {
                                        iK = iG;
                                    }
                                    k71Var.c = iK;
                                }
                            }
                        }
                    }
                } else {
                    k71Var.b();
                    if (this.v) {
                        iB = mh3Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    k71Var.b = iB;
                }
            } else {
                int i9 = this.x;
                k71Var.b = i9;
                n32 n32Var2 = this.z;
                if (n32Var2 != null && n32Var2.R >= 0) {
                    boolean z5 = n32Var2.T;
                    k71Var.d = z5;
                    if (z5) {
                        k71Var.c = this.r.g() - this.z.S;
                    } else {
                        k71Var.c = this.r.k() + this.z.S;
                    }
                } else if (this.y == Integer.MIN_VALUE) {
                    View viewS2 = s(i9);
                    if (viewS2 == null) {
                        if (x() > 0) {
                            k71Var.d = (this.x < e.N(w(0))) == this.u;
                        }
                        k71Var.b();
                    } else if (this.r.c(viewS2) > this.r.l()) {
                        k71Var.b();
                    } else if (this.r.e(viewS2) - this.r.k() < 0) {
                        k71Var.c = this.r.k();
                        k71Var.d = false;
                    } else if (this.r.g() - this.r.b(viewS2) < 0) {
                        k71Var.c = this.r.g();
                        k71Var.d = true;
                    } else {
                        if (k71Var.d) {
                            int iB3 = this.r.b(viewS2);
                            j11 j11Var = this.r;
                            iE2 = (Integer.MIN_VALUE == j11Var.a ? 0 : j11Var.l() - j11Var.a) + iB3;
                        } else {
                            iE2 = this.r.e(viewS2);
                        }
                        k71Var.c = iE2;
                    }
                } else {
                    boolean z6 = this.u;
                    k71Var.d = z6;
                    if (z6) {
                        k71Var.c = this.r.g() - this.y;
                    } else {
                        k71Var.c = this.r.k() + this.y;
                    }
                }
            }
            k71Var.e = true;
        } else if (focusedChild != null && (this.r.e(focusedChild) >= this.r.g() || this.r.b(focusedChild) <= this.r.k())) {
            k71Var.d(e.N(focusedChild), focusedChild);
        }
        m32 m32Var = this.q;
        m32Var.f = m32Var.j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        S0(mh3Var, iArr);
        int iK2 = this.r.k() + Math.max(0, iArr[0]);
        int iH = this.r.h() + Math.max(0, iArr[1]);
        if (mh3Var.g && (i6 = this.x) != -1 && this.y != Integer.MIN_VALUE && (viewS = s(i6)) != null) {
            if (this.u) {
                iG2 = this.r.g() - this.r.b(viewS);
                iE3 = this.y;
            } else {
                iE3 = this.r.e(viewS) - this.r.k();
                iG2 = this.y;
            }
            int i10 = iG2 - iE3;
            if (i10 > 0) {
                iK2 += i10;
            } else {
                iH -= i10;
            }
        }
        if (!k71Var.d ? !this.u : this.u) {
            i8 = 1;
        }
        n1(fVar, mh3Var, k71Var, i8);
        q(fVar);
        this.q.l = this.r.i() == 0 && this.r.f() == 0;
        this.q.getClass();
        this.q.i = 0;
        if (k71Var.d) {
            x1(k71Var.b, k71Var.c);
            m32 m32Var2 = this.q;
            m32Var2.h = iK2;
            Z0(fVar, m32Var2, mh3Var, false);
            m32 m32Var3 = this.q;
            i3 = m32Var3.b;
            int i11 = m32Var3.d;
            int i12 = m32Var3.c;
            if (i12 > 0) {
                iH += i12;
            }
            w1(k71Var.b, k71Var.c);
            m32 m32Var4 = this.q;
            m32Var4.h = iH;
            m32Var4.d += m32Var4.e;
            Z0(fVar, m32Var4, mh3Var, false);
            m32 m32Var5 = this.q;
            i2 = m32Var5.b;
            int i13 = m32Var5.c;
            if (i13 > 0) {
                x1(i11, i3);
                m32 m32Var6 = this.q;
                m32Var6.h = i13;
                Z0(fVar, m32Var6, mh3Var, false);
                i3 = this.q.b;
            }
        } else {
            w1(k71Var.b, k71Var.c);
            m32 m32Var7 = this.q;
            m32Var7.h = iH;
            Z0(fVar, m32Var7, mh3Var, false);
            m32 m32Var8 = this.q;
            i2 = m32Var8.b;
            int i14 = m32Var8.d;
            int i15 = m32Var8.c;
            if (i15 > 0) {
                iK2 += i15;
            }
            x1(k71Var.b, k71Var.c);
            m32 m32Var9 = this.q;
            m32Var9.h = iK2;
            m32Var9.d += m32Var9.e;
            Z0(fVar, m32Var9, mh3Var, false);
            m32 m32Var10 = this.q;
            int i16 = m32Var10.b;
            int i17 = m32Var10.c;
            if (i17 > 0) {
                w1(i14, i2);
                m32 m32Var11 = this.q;
                m32Var11.h = i17;
                Z0(fVar, m32Var11, mh3Var, false);
                i2 = this.q.b;
            }
            i3 = i16;
        }
        if (x() > 0) {
            if (this.u ^ this.v) {
                int iH2 = h1(i2, fVar, mh3Var, true);
                i4 = i3 + iH2;
                i5 = i2 + iH2;
                iH1 = i1(i4, fVar, mh3Var, false);
            } else {
                int iI1 = i1(i3, fVar, mh3Var, true);
                i4 = i3 + iI1;
                i5 = i2 + iI1;
                iH1 = h1(i5, fVar, mh3Var, false);
            }
            i3 = i4 + iH1;
            i2 = i5 + iH1;
        }
        if (mh3Var.k && x() != 0 && !mh3Var.g && R0()) {
            List list2 = fVar.d;
            int size = list2.size();
            int iN = e.N(w(0));
            int iC = 0;
            int iC2 = 0;
            for (int i18 = 0; i18 < size; i18++) {
                g gVar = (g) list2.get(i18);
                if (!gVar.isRemoved()) {
                    if ((gVar.getLayoutPosition() < iN) != this.u) {
                        iC += this.r.c(gVar.itemView);
                    } else {
                        iC2 += this.r.c(gVar.itemView);
                    }
                }
            }
            this.q.k = list2;
            if (iC > 0) {
                x1(e.N(k1()), i3);
                m32 m32Var12 = this.q;
                m32Var12.h = iC;
                m32Var12.c = 0;
                m32Var12.a(null);
                Z0(fVar, this.q, mh3Var, false);
            }
            if (iC2 > 0) {
                w1(e.N(j1()), i2);
                m32 m32Var13 = this.q;
                m32Var13.h = iC2;
                m32Var13.c = 0;
                list = null;
                m32Var13.a(null);
                Z0(fVar, this.q, mh3Var, false);
            } else {
                list = null;
            }
            this.q.k = list;
        }
        if (mh3Var.g) {
            k71Var.g();
        } else {
            j11 j11Var2 = this.r;
            j11Var2.a = j11Var2.l();
        }
        this.s = this.v;
    }

    @Override // androidx.recyclerview.widget.e
    public int o(mh3 mh3Var) {
        return V0(mh3Var);
    }

    @Override // androidx.recyclerview.widget.e
    public void o0(mh3 mh3Var) {
        this.z = null;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.A.g();
    }

    public final void o1(f fVar, m32 m32Var) {
        if (!m32Var.a || m32Var.l) {
            return;
        }
        int i = m32Var.g;
        int i2 = m32Var.i;
        if (m32Var.f == -1) {
            int iX = x();
            if (i < 0) {
                return;
            }
            int iF = (this.r.f() - i) + i2;
            if (this.u) {
                for (int i3 = 0; i3 < iX; i3++) {
                    View viewW = w(i3);
                    if (this.r.e(viewW) < iF || this.r.n(viewW) < iF) {
                        p1(fVar, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iX - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewW2 = w(i5);
                if (this.r.e(viewW2) < iF || this.r.n(viewW2) < iF) {
                    p1(fVar, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iX2 = x();
        if (!this.u) {
            for (int i7 = 0; i7 < iX2; i7++) {
                View viewW3 = w(i7);
                if (this.r.b(viewW3) > i6 || this.r.m(viewW3) > i6) {
                    p1(fVar, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iX2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewW4 = w(i9);
            if (this.r.b(viewW4) > i6 || this.r.m(viewW4) > i6) {
                p1(fVar, i8, i9);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.e
    public int p(mh3 mh3Var) {
        return W0(mh3Var);
    }

    public final void p1(f fVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                y0(i, fVar);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                y0(i3, fVar);
            }
        }
    }

    public final void q1() {
        if (this.p == 1 || !l1()) {
            this.u = this.t;
        } else {
            this.u = !this.t;
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void r0(Parcelable parcelable) {
        if (parcelable instanceof n32) {
            n32 n32Var = (n32) parcelable;
            this.z = n32Var;
            if (this.x != -1) {
                n32Var.R = -1;
            }
            C0();
        }
    }

    public final int r1(int i, mh3 mh3Var, f fVar) {
        if (x() != 0 && i != 0) {
            Y0();
            this.q.a = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            v1(i2, iAbs, true, mh3Var);
            m32 m32Var = this.q;
            int iZ0 = Z0(fVar, m32Var, mh3Var, false) + m32Var.g;
            if (iZ0 >= 0) {
                if (iAbs > iZ0) {
                    i = i2 * iZ0;
                }
                this.r.o(-i);
                this.q.j = i;
                return i;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.e
    public final View s(int i) {
        int iX = x();
        if (iX == 0) {
            return null;
        }
        int iN = i - e.N(w(0));
        if (iN >= 0 && iN < iX) {
            View viewW = w(iN);
            if (e.N(viewW) == i) {
                return viewW;
            }
        }
        return super.s(i);
    }

    @Override // androidx.recyclerview.widget.e
    public final Parcelable s0() {
        n32 n32Var = this.z;
        if (n32Var != null) {
            n32 n32Var2 = new n32();
            n32Var2.R = n32Var.R;
            n32Var2.S = n32Var.S;
            n32Var2.T = n32Var.T;
            return n32Var2;
        }
        n32 n32Var3 = new n32();
        if (x() <= 0) {
            n32Var3.R = -1;
            return n32Var3;
        }
        Y0();
        boolean z = this.s ^ this.u;
        n32Var3.T = z;
        if (z) {
            View viewJ1 = j1();
            n32Var3.S = this.r.g() - this.r.b(viewJ1);
            n32Var3.R = e.N(viewJ1);
            return n32Var3;
        }
        View viewK1 = k1();
        n32Var3.R = e.N(viewK1);
        n32Var3.S = this.r.e(viewK1) - this.r.k();
        return n32Var3;
    }

    public final void s1(int i, int i2) {
        this.x = i;
        this.y = i2;
        n32 n32Var = this.z;
        if (n32Var != null) {
            n32Var.R = -1;
        }
        C0();
    }

    @Override // androidx.recyclerview.widget.e
    public dh3 t() {
        return new dh3(-2, -2);
    }

    public final void t1(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(cd2.l(i, "invalid orientation:"));
        }
        c(null);
        if (i != this.p || this.r == null) {
            j11 j11VarA = j11.a(this, i);
            this.r = j11VarA;
            this.A.f = j11VarA;
            this.p = i;
            C0();
        }
    }

    public void u1(boolean z) {
        c(null);
        if (this.v == z) {
            return;
        }
        this.v = z;
        C0();
    }

    public final void v1(int i, int i2, boolean z, mh3 mh3Var) {
        int iK;
        this.q.l = this.r.i() == 0 && this.r.f() == 0;
        this.q.f = i;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        S0(mh3Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        m32 m32Var = this.q;
        int i3 = z2 ? iMax2 : iMax;
        m32Var.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        m32Var.i = iMax;
        if (z2) {
            m32Var.h = this.r.h() + i3;
            View viewJ1 = j1();
            m32 m32Var2 = this.q;
            m32Var2.e = this.u ? -1 : 1;
            int iN = e.N(viewJ1);
            m32 m32Var3 = this.q;
            m32Var2.d = iN + m32Var3.e;
            m32Var3.b = this.r.b(viewJ1);
            iK = this.r.b(viewJ1) - this.r.g();
        } else {
            View viewK1 = k1();
            m32 m32Var4 = this.q;
            m32Var4.h = this.r.k() + m32Var4.h;
            m32 m32Var5 = this.q;
            m32Var5.e = this.u ? 1 : -1;
            int iN2 = e.N(viewK1);
            m32 m32Var6 = this.q;
            m32Var5.d = iN2 + m32Var6.e;
            m32Var6.b = this.r.e(viewK1);
            iK = (-this.r.e(viewK1)) + this.r.k();
        }
        m32 m32Var7 = this.q;
        m32Var7.c = i2;
        if (z) {
            m32Var7.c = i2 - iK;
        }
        m32Var7.g = iK;
    }

    public final void w1(int i, int i2) {
        this.q.c = this.r.g() - i2;
        m32 m32Var = this.q;
        m32Var.e = this.u ? -1 : 1;
        m32Var.d = i;
        m32Var.f = 1;
        m32Var.b = i2;
        m32Var.g = Integer.MIN_VALUE;
    }

    public final void x1(int i, int i2) {
        this.q.c = i2 - this.r.k();
        m32 m32Var = this.q;
        m32Var.d = i;
        m32Var.e = this.u ? 1 : -1;
        m32Var.f = -1;
        m32Var.b = i2;
        m32Var.g = Integer.MIN_VALUE;
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new k71();
        this.B = new l32();
        this.C = 2;
        this.D = new int[2];
        ch3 ch3VarO = e.O(context, attributeSet, i, i2);
        t1(ch3VarO.a);
        boolean z = ch3VarO.c;
        c(null);
        if (z != this.t) {
            this.t = z;
            C0();
        }
        u1(ch3VarO.d);
    }

    @Override // androidx.recyclerview.widget.e
    public final void a0(RecyclerView recyclerView) {
    }

    public void n1(f fVar, mh3 mh3Var, k71 k71Var, int i) {
    }
}

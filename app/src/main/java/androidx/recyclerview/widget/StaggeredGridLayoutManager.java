package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.ch3;
import defpackage.dh3;
import defpackage.g66;
import defpackage.j11;
import defpackage.k65;
import defpackage.lh3;
import defpackage.mh3;
import defpackage.nz3;
import defpackage.o32;
import defpackage.oa0;
import defpackage.oz3;
import defpackage.pz3;
import defpackage.qz3;
import defpackage.rz3;
import defpackage.s4;
import defpackage.t00;
import defpackage.v12;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends e implements lh3 {
    public final k65 B;
    public final int C;
    public boolean D;
    public boolean E;
    public qz3 F;
    public final Rect G;
    public final nz3 H;
    public final boolean I;
    public int[] J;
    public final s4 K;
    public final int p;
    public final rz3[] q;
    public final j11 r;
    public final j11 s;
    public final int t;
    public int u;
    public final v12 v;
    public boolean w;
    public final BitSet y;
    public boolean x = false;
    public int z = -1;
    public int A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = -1;
        this.w = false;
        k65 k65Var = new k65(15, (char) 0);
        this.B = k65Var;
        this.C = 2;
        this.G = new Rect();
        this.H = new nz3(this);
        this.I = true;
        this.K = new s4(this, 25);
        ch3 ch3VarO = e.O(context, attributeSet, i, i2);
        int i3 = ch3VarO.a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i3 != this.t) {
            this.t = i3;
            j11 j11Var = this.r;
            this.r = this.s;
            this.s = j11Var;
            C0();
        }
        int i4 = ch3VarO.b;
        c(null);
        if (i4 != this.p) {
            k65Var.i();
            C0();
            this.p = i4;
            this.y = new BitSet(this.p);
            this.q = new rz3[this.p];
            for (int i5 = 0; i5 < this.p; i5++) {
                this.q[i5] = new rz3(this, i5);
            }
            C0();
        }
        boolean z = ch3VarO.c;
        c(null);
        qz3 qz3Var = this.F;
        if (qz3Var != null && qz3Var.Y != z) {
            qz3Var.Y = z;
        }
        this.w = z;
        C0();
        v12 v12Var = new v12();
        v12Var.a = true;
        v12Var.f = 0;
        v12Var.g = 0;
        this.v = v12Var;
        this.r = j11.a(this, this.t);
        this.s = j11.a(this, 1 - this.t);
    }

    public static int s1(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.e
    public final int E0(int i, mh3 mh3Var, f fVar) {
        return o1(i, mh3Var, fVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final void F0(int i) {
        qz3 qz3Var = this.F;
        if (qz3Var != null && qz3Var.R != i) {
            qz3Var.U = null;
            qz3Var.T = 0;
            qz3Var.R = -1;
            qz3Var.S = -1;
        }
        this.z = i;
        this.A = Integer.MIN_VALUE;
        C0();
    }

    @Override // androidx.recyclerview.widget.e
    public final int G0(int i, mh3 mh3Var, f fVar) {
        return o1(i, mh3Var, fVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final void J0(int i, int i2, Rect rect) {
        int iH;
        int iH2;
        int iL = L() + K();
        int iJ = J() + M();
        int i3 = this.t;
        int i4 = this.p;
        if (i3 == 1) {
            int iHeight = rect.height() + iJ;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = zz4.a;
            iH2 = e.h(i2, iHeight, recyclerView.getMinimumHeight());
            iH = e.h(i, (this.u * i4) + iL, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iL;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = zz4.a;
            iH = e.h(i, iWidth, recyclerView2.getMinimumWidth());
            iH2 = e.h(i2, (this.u * i4) + iJ, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iH, iH2);
    }

    @Override // androidx.recyclerview.widget.e
    public final void P0(RecyclerView recyclerView, int i) {
        o32 o32Var = new o32(recyclerView.getContext());
        o32Var.a = i;
        Q0(o32Var);
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean R0() {
        return this.F == null;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean S() {
        return this.C != 0;
    }

    public final boolean S0() {
        int iZ0;
        if (x() != 0 && this.C != 0 && this.g) {
            if (this.x) {
                iZ0 = a1();
                Z0();
            } else {
                iZ0 = Z0();
                a1();
            }
            if (iZ0 == 0 && e1() != null) {
                this.B.i();
                this.f = true;
                C0();
                return true;
            }
        }
        return false;
    }

    public final int T0(mh3 mh3Var) {
        if (x() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return g66.b(mh3Var, this.r, W0(z), V0(z), this, this.I, this.x);
    }

    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    public final int U0(f fVar, v12 v12Var, mh3 mh3Var) {
        rz3 rz3Var;
        ?? r8;
        int iH;
        int iC;
        int iK;
        int iC2;
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 1;
        this.y.set(0, this.p, true);
        v12 v12Var2 = this.v;
        int i6 = v12Var2.i ? v12Var.e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : v12Var.e == 1 ? v12Var.g + v12Var.b : v12Var.f - v12Var.b;
        int i7 = v12Var.e;
        for (int i8 = 0; i8 < this.p; i8++) {
            if (!this.q[i8].a.isEmpty()) {
                r1(this.q[i8], i7, i6);
            }
        }
        int iG = this.x ? this.r.g() : this.r.k();
        boolean z = false;
        while (true) {
            int i9 = v12Var.c;
            if (i9 < 0 || i9 >= mh3Var.b() || (!v12Var2.i && this.y.isEmpty())) {
                break;
            }
            View viewD = fVar.d(v12Var.c);
            v12Var.c += v12Var.d;
            oz3 oz3Var = (oz3) viewD.getLayoutParams();
            int layoutPosition = oz3Var.a.getLayoutPosition();
            k65 k65Var = this.B;
            int[] iArr = (int[]) k65Var.S;
            int i10 = (iArr == null || layoutPosition >= iArr.length) ? -1 : iArr[layoutPosition];
            if (i10 == -1) {
                if (i1(v12Var.e)) {
                    i3 = this.p - i5;
                    i2 = -1;
                    i = -1;
                } else {
                    i = i5;
                    i2 = this.p;
                    i3 = i4;
                }
                rz3 rz3Var2 = null;
                if (v12Var.e == i5) {
                    int iK2 = this.r.k();
                    int i11 = Integer.MAX_VALUE;
                    while (i3 != i2) {
                        rz3 rz3Var3 = this.q[i3];
                        int iF = rz3Var3.f(iK2);
                        if (iF < i11) {
                            i11 = iF;
                            rz3Var2 = rz3Var3;
                        }
                        i3 += i;
                    }
                } else {
                    int iG2 = this.r.g();
                    int i12 = Integer.MIN_VALUE;
                    while (i3 != i2) {
                        rz3 rz3Var4 = this.q[i3];
                        int iH2 = rz3Var4.h(iG2);
                        if (iH2 > i12) {
                            rz3Var2 = rz3Var4;
                            i12 = iH2;
                        }
                        i3 += i;
                    }
                }
                rz3Var = rz3Var2;
                k65Var.A(layoutPosition);
                ((int[]) k65Var.S)[layoutPosition] = rz3Var.e;
            } else {
                rz3Var = this.q[i10];
            }
            oz3Var.e = rz3Var;
            if (v12Var.e == 1) {
                r8 = 0;
                b(viewD, -1, false);
            } else {
                r8 = 0;
                b(viewD, 0, false);
            }
            if (this.t == 1) {
                g1(viewD, e.y(this.u, this.l, r8, ((ViewGroup.MarginLayoutParams) oz3Var).width, r8), e.y(this.o, this.m, J() + M(), ((ViewGroup.MarginLayoutParams) oz3Var).height, true));
            } else {
                g1(viewD, e.y(this.n, this.l, L() + K(), ((ViewGroup.MarginLayoutParams) oz3Var).width, true), e.y(this.u, this.m, 0, ((ViewGroup.MarginLayoutParams) oz3Var).height, false));
            }
            if (v12Var.e == 1) {
                iC = rz3Var.f(iG);
                iH = this.r.c(viewD) + iC;
            } else {
                iH = rz3Var.h(iG);
                iC = iH - this.r.c(viewD);
            }
            if (v12Var.e == 1) {
                rz3 rz3Var5 = oz3Var.e;
                rz3Var5.getClass();
                oz3 oz3Var2 = (oz3) viewD.getLayoutParams();
                oz3Var2.e = rz3Var5;
                ArrayList arrayList = rz3Var5.a;
                arrayList.add(viewD);
                rz3Var5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    rz3Var5.b = Integer.MIN_VALUE;
                }
                if (oz3Var2.a.isRemoved() || oz3Var2.a.isUpdated()) {
                    rz3Var5.d = rz3Var5.f.r.c(viewD) + rz3Var5.d;
                }
            } else {
                rz3 rz3Var6 = oz3Var.e;
                rz3Var6.getClass();
                oz3 oz3Var3 = (oz3) viewD.getLayoutParams();
                oz3Var3.e = rz3Var6;
                ArrayList arrayList2 = rz3Var6.a;
                arrayList2.add(0, viewD);
                rz3Var6.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    rz3Var6.c = Integer.MIN_VALUE;
                }
                if (oz3Var3.a.isRemoved() || oz3Var3.a.isUpdated()) {
                    rz3Var6.d = rz3Var6.f.r.c(viewD) + rz3Var6.d;
                }
            }
            if (f1() && this.t == 1) {
                iC2 = this.s.g() - (((this.p - 1) - rz3Var.e) * this.u);
                iK = iC2 - this.s.c(viewD);
            } else {
                iK = this.s.k() + (rz3Var.e * this.u);
                iC2 = this.s.c(viewD) + iK;
            }
            if (this.t == 1) {
                e.U(viewD, iK, iC, iC2, iH);
            } else {
                e.U(viewD, iC, iK, iH, iC2);
            }
            r1(rz3Var, v12Var2.e, i6);
            k1(fVar, v12Var2);
            if (v12Var2.h && viewD.hasFocusable()) {
                this.y.set(rz3Var.e, false);
            }
            i5 = 1;
            z = true;
            i4 = 0;
        }
        if (!z) {
            k1(fVar, v12Var2);
        }
        int iK3 = v12Var2.e == -1 ? this.r.k() - c1(this.r.k()) : b1(this.r.g()) - this.r.g();
        if (iK3 > 0) {
            return Math.min(v12Var.b, iK3);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.e
    public final void V(int i) {
        super.V(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            rz3 rz3Var = this.q[i2];
            int i3 = rz3Var.b;
            if (i3 != Integer.MIN_VALUE) {
                rz3Var.b = i3 + i;
            }
            int i4 = rz3Var.c;
            if (i4 != Integer.MIN_VALUE) {
                rz3Var.c = i4 + i;
            }
        }
    }

    public final View V0(boolean z) {
        int iK = this.r.k();
        int iG = this.r.g();
        View view = null;
        for (int iX = x() - 1; iX >= 0; iX--) {
            View viewW = w(iX);
            int iE = this.r.e(viewW);
            int iB = this.r.b(viewW);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z) {
                    return viewW;
                }
                if (view == null) {
                    view = viewW;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.e
    public final void W(int i) {
        super.W(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            rz3 rz3Var = this.q[i2];
            int i3 = rz3Var.b;
            if (i3 != Integer.MIN_VALUE) {
                rz3Var.b = i3 + i;
            }
            int i4 = rz3Var.c;
            if (i4 != Integer.MIN_VALUE) {
                rz3Var.c = i4 + i;
            }
        }
    }

    public final View W0(boolean z) {
        int iK = this.r.k();
        int iG = this.r.g();
        int iX = x();
        View view = null;
        for (int i = 0; i < iX; i++) {
            View viewW = w(i);
            int iE = this.r.e(viewW);
            if (this.r.b(viewW) > iK && iE < iG) {
                if (iE >= iK || !z) {
                    return viewW;
                }
                if (view == null) {
                    view = viewW;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.e
    public final void X(c cVar) {
        this.B.i();
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
    }

    public final void X0(f fVar, mh3 mh3Var, boolean z) {
        int iG;
        int iB1 = b1(Integer.MIN_VALUE);
        if (iB1 != Integer.MIN_VALUE && (iG = this.r.g() - iB1) > 0) {
            int i = iG - (-o1(-iG, mh3Var, fVar));
            if (!z || i <= 0) {
                return;
            }
            this.r.o(i);
        }
    }

    public final void Y0(f fVar, mh3 mh3Var, boolean z) {
        int iK;
        int iC1 = c1(Integer.MAX_VALUE);
        if (iC1 != Integer.MAX_VALUE && (iK = iC1 - this.r.k()) > 0) {
            int iO1 = iK - o1(iK, mh3Var, fVar);
            if (!z || iO1 <= 0) {
                return;
            }
            this.r.o(-iO1);
        }
    }

    public final int Z0() {
        if (x() == 0) {
            return 0;
        }
        return e.N(w(0));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // defpackage.lh3
    public final PointF a(int i) {
        int i2 = -1;
        if (x() != 0) {
            if ((i < Z0()) == this.x) {
                i2 = 1;
            }
        } else if (this.x) {
            i2 = 1;
        }
        PointF pointF = new PointF();
        if (i2 == 0) {
            return null;
        }
        if (this.t == 0) {
            pointF.x = i2;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i2;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.e
    public final void a0(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
        recyclerView.requestLayout();
    }

    public final int a1() {
        int iX = x();
        if (iX == 0) {
            return 0;
        }
        return e.N(w(iX - 1));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0032  */
    /* JADX WARN: Code duplicated, block: B:29:0x003d  */
    @Override // androidx.recyclerview.widget.e
    public final View b0(View view, int i, f fVar, mh3 mh3Var) {
        View viewR;
        int i2;
        if (x() == 0 || (viewR = r(view)) == null) {
            return null;
        }
        n1();
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i == 66 ? this.t == 0 : !(i != 130 || this.t != 1)) {
                            i2 = 1;
                        }
                    } else if (this.t == 1) {
                        i2 = -1;
                    }
                    i2 = Integer.MIN_VALUE;
                } else if (this.t == 0) {
                    i2 = -1;
                } else {
                    i2 = Integer.MIN_VALUE;
                }
            } else if (this.t != 1 && f1()) {
                i2 = -1;
            } else {
                i2 = 1;
            }
        } else if (this.t != 1 && f1()) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        oz3 oz3Var = (oz3) viewR.getLayoutParams();
        oz3Var.getClass();
        rz3 rz3Var = oz3Var.e;
        int iA1 = i2 == 1 ? a1() : Z0();
        q1(iA1, mh3Var);
        p1(i2);
        v12 v12Var = this.v;
        v12Var.c = v12Var.d + iA1;
        v12Var.b = (int) (this.r.l() * 0.33333334f);
        v12Var.h = true;
        v12Var.a = false;
        U0(fVar, v12Var, mh3Var);
        this.D = this.x;
        View viewG = rz3Var.g(iA1, i2);
        if (viewG != null && viewG != viewR) {
            return viewG;
        }
        if (i1(i2)) {
            for (int i3 = this.p - 1; i3 >= 0; i3--) {
                View viewG2 = this.q[i3].g(iA1, i2);
                if (viewG2 != null && viewG2 != viewR) {
                    return viewG2;
                }
            }
        } else {
            for (int i4 = 0; i4 < this.p; i4++) {
                View viewG3 = this.q[i4].g(iA1, i2);
                if (viewG3 != null && viewG3 != viewR) {
                    return viewG3;
                }
            }
        }
        boolean z = (this.w ^ true) == (i2 == -1);
        View viewS = s(z ? rz3Var.c() : rz3Var.d());
        if (viewS != null && viewS != viewR) {
            return viewS;
        }
        if (!i1(i2)) {
            for (int i5 = 0; i5 < this.p; i5++) {
                View viewS2 = s(z ? this.q[i5].c() : this.q[i5].d());
                if (viewS2 != null && viewS2 != viewR) {
                    return viewS2;
                }
            }
            return null;
        }
        for (int i6 = this.p - 1; i6 >= 0; i6--) {
            if (i6 != rz3Var.e) {
                View viewS3 = s(z ? this.q[i6].c() : this.q[i6].d());
                if (viewS3 != null && viewS3 != viewR) {
                    return viewS3;
                }
            }
        }
        return null;
    }

    public final int b1(int i) {
        int iF = this.q[0].f(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iF2 = this.q[i2].f(i);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    @Override // androidx.recyclerview.widget.e
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void c0(AccessibilityEvent accessibilityEvent) {
        super.c0(accessibilityEvent);
        if (x() > 0) {
            View viewW0 = W0(false);
            View viewV0 = V0(false);
            if (viewW0 == null || viewV0 == null) {
                return;
            }
            int iN = e.N(viewW0);
            int iN2 = e.N(viewV0);
            if (iN < iN2) {
                accessibilityEvent.setFromIndex(iN);
                accessibilityEvent.setToIndex(iN2);
            } else {
                accessibilityEvent.setFromIndex(iN2);
                accessibilityEvent.setToIndex(iN);
            }
        }
    }

    public final int c1(int i) {
        int iH = this.q[0].h(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iH2 = this.q[i2].h(i);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0039  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050 A[LOOP:0: B:25:0x003f->B:29:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053 A[EDGE_INSN: B:30:0x0053->B:31:0x0054 BREAK  A[LOOP:0: B:25:0x003f->B:29:0x0050]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077 A[LOOP:1: B:34:0x0066->B:38:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0054 A[EDGE_INSN: B:64:0x0054->B:31:0x0054 BREAK  A[LOOP:0: B:25:0x003f->B:29:0x0050], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x007b A[EDGE_INSN: B:66:0x007b->B:40:0x007b BREAK  A[LOOP:1: B:34:0x0066->B:38:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public final void d1(int i, int i2, int i3) {
        int i4;
        int i5;
        k65 k65Var;
        int[] iArr;
        int iA1;
        ArrayList arrayList;
        pz3 pz3Var;
        int size;
        int i6;
        int i7;
        int size2;
        int iA2 = this.x ? a1() : Z0();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            k65Var = this.B;
            iArr = (int[]) k65Var.S;
            if (iArr != null && i5 < iArr.length) {
                arrayList = (ArrayList) k65Var.T;
                if (arrayList != null) {
                    if (arrayList == null) {
                        size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 >= 0) {
                                pz3Var = null;
                                break;
                            }
                            pz3Var = (pz3) ((ArrayList) k65Var.T).get(size2);
                            if (pz3Var.R == i5) {
                                break;
                            } else {
                                size2--;
                            }
                        }
                    } else {
                        pz3Var = null;
                        break;
                    }
                    if (pz3Var != null) {
                        ((ArrayList) k65Var.T).remove(pz3Var);
                    }
                    size = ((ArrayList) k65Var.T).size();
                    i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            i6 = -1;
                            break;
                        } else if (((pz3) ((ArrayList) k65Var.T).get(i6)).R >= i5) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    if (i6 != -1) {
                        pz3 pz3Var2 = (pz3) ((ArrayList) k65Var.T).get(i6);
                        ((ArrayList) k65Var.T).remove(i6);
                        i7 = pz3Var2.R;
                    } else {
                        i7 = -1;
                    }
                } else {
                    i7 = -1;
                }
                if (i7 == -1) {
                    int[] iArr2 = (int[]) k65Var.S;
                    Arrays.fill(iArr2, i5, iArr2.length, -1);
                    int length = ((int[]) k65Var.S).length;
                } else {
                    Arrays.fill((int[]) k65Var.S, i5, Math.min(i7 + 1, ((int[]) k65Var.S).length), -1);
                }
            }
            if (i3 != 1) {
                k65Var.E(i, i2);
            } else if (i3 != 2) {
                k65Var.F(i, i2);
            } else if (i3 == 8) {
                k65Var.F(i, 1);
                k65Var.E(i2, 1);
            }
            if (i4 <= iA2) {
                return;
            }
            if (this.x) {
                iA1 = Z0();
            } else {
                iA1 = a1();
            }
            if (i5 <= iA1) {
                C0();
            }
        }
        i4 = i + i2;
        i5 = i;
        k65Var = this.B;
        iArr = (int[]) k65Var.S;
        if (iArr != null) {
            arrayList = (ArrayList) k65Var.T;
            if (arrayList != null) {
                if (arrayList == null) {
                    size2 = arrayList.size() - 1;
                    while (true) {
                        if (size2 >= 0) {
                            pz3Var = null;
                            break;
                        }
                        pz3Var = (pz3) ((ArrayList) k65Var.T).get(size2);
                        if (pz3Var.R == i5) {
                            break;
                            break;
                        }
                        size2--;
                    }
                } else {
                    pz3Var = null;
                    break;
                }
                if (pz3Var != null) {
                    ((ArrayList) k65Var.T).remove(pz3Var);
                }
                size = ((ArrayList) k65Var.T).size();
                i6 = 0;
                while (true) {
                    if (i6 < size) {
                        i6 = -1;
                        break;
                    } else {
                        if (((pz3) ((ArrayList) k65Var.T).get(i6)).R >= i5) {
                            break;
                            break;
                        }
                        i6++;
                    }
                }
                if (i6 != -1) {
                    pz3 pz3Var3 = (pz3) ((ArrayList) k65Var.T).get(i6);
                    ((ArrayList) k65Var.T).remove(i6);
                    i7 = pz3Var3.R;
                } else {
                    i7 = -1;
                }
            } else {
                i7 = -1;
            }
            if (i7 == -1) {
                int[] iArr3 = (int[]) k65Var.S;
                Arrays.fill(iArr3, i5, iArr3.length, -1);
                int length2 = ((int[]) k65Var.S).length;
            } else {
                Arrays.fill((int[]) k65Var.S, i5, Math.min(i7 + 1, ((int[]) k65Var.S).length), -1);
            }
        }
        if (i3 != 1) {
            k65Var.E(i, i2);
        } else if (i3 != 2) {
            k65Var.F(i, i2);
        } else if (i3 == 8) {
            k65Var.F(i, 1);
            k65Var.E(i2, 1);
        }
        if (i4 <= iA2) {
            return;
        }
        if (this.x) {
            iA1 = Z0();
        } else {
            iA1 = a1();
        }
        if (i5 <= iA1) {
            C0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean e() {
        return this.t == 0;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002c A[SYNTHETIC] */
    public final View e1() {
        boolean z;
        boolean z2;
        int iX = x();
        int i = iX - 1;
        BitSet bitSet = new BitSet(this.p);
        bitSet.set(0, this.p, true);
        byte b = (this.t == 1 && f1()) ? (byte) 1 : (byte) -1;
        if (this.x) {
            iX = -1;
        } else {
            i = 0;
        }
        int i2 = i < iX ? 1 : -1;
        while (i != iX) {
            View viewW = w(i);
            oz3 oz3Var = (oz3) viewW.getLayoutParams();
            if (bitSet.get(oz3Var.e.e)) {
                rz3 rz3Var = oz3Var.e;
                if (this.x) {
                    int i3 = rz3Var.c;
                    if (i3 == Integer.MIN_VALUE) {
                        rz3Var.a();
                        i3 = rz3Var.c;
                    }
                    if (i3 < this.r.g()) {
                        ((oz3) ((View) t00.h(1, rz3Var.a)).getLayoutParams()).getClass();
                        return viewW;
                    }
                } else {
                    int i4 = rz3Var.b;
                    ArrayList arrayList = rz3Var.a;
                    if (i4 == Integer.MIN_VALUE) {
                        View view = (View) arrayList.get(0);
                        oz3 oz3Var2 = (oz3) view.getLayoutParams();
                        rz3Var.b = rz3Var.f.r.e(view);
                        oz3Var2.getClass();
                        i4 = rz3Var.b;
                    }
                    if (i4 > this.r.k()) {
                        ((oz3) ((View) arrayList.get(0)).getLayoutParams()).getClass();
                        return viewW;
                    }
                }
                bitSet.clear(oz3Var.e.e);
            }
            i += i2;
            if (i != iX) {
                View viewW2 = w(i);
                if (this.x) {
                    int iB = this.r.b(viewW);
                    int iB2 = this.r.b(viewW2);
                    if (iB >= iB2) {
                        if (iB == iB2) {
                            if (oz3Var.e.e - ((oz3) viewW2.getLayoutParams()).e.e < 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (b < 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z != z2) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return viewW;
                }
                int iE = this.r.e(viewW);
                int iE2 = this.r.e(viewW2);
                if (iE <= iE2) {
                    if (iE == iE2) {
                        if (oz3Var.e.e - ((oz3) viewW2.getLayoutParams()).e.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                        }
                    } else {
                        continue;
                    }
                }
                return viewW;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean f() {
        return this.t == 1;
    }

    public final boolean f1() {
        return I() == 1;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean g(dh3 dh3Var) {
        return dh3Var instanceof oz3;
    }

    public final void g1(View view, int i, int i2) {
        Rect rect = this.G;
        d(view, rect);
        oz3 oz3Var = (oz3) view.getLayoutParams();
        int iS1 = s1(i, ((ViewGroup.MarginLayoutParams) oz3Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) oz3Var).rightMargin + rect.right);
        int iS2 = s1(i2, ((ViewGroup.MarginLayoutParams) oz3Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) oz3Var).bottomMargin + rect.bottom);
        if (M0(view, iS1, iS2, oz3Var)) {
            view.measure(iS1, iS2);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void h0(int i, int i2) {
        d1(i, i2, 1);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:133:0x0209  */
    /* JADX WARN: Code duplicated, block: B:254:0x0417  */
    /* JADX WARN: Code duplicated, block: B:265:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x01fc A[SYNTHETIC] */
    public final void h1(f fVar, mh3 mh3Var, boolean z) {
        boolean z2;
        qz3 qz3Var;
        int iX;
        int i;
        int iN;
        int iN2;
        int iX2;
        int i2;
        boolean z3;
        qz3 qz3Var2 = this.F;
        nz3 nz3Var = this.H;
        if (!(qz3Var2 == null && this.z == -1) && mh3Var.b() == 0) {
            v0(fVar);
            nz3Var.a();
            return;
        }
        boolean z4 = nz3Var.e;
        StaggeredGridLayoutManager staggeredGridLayoutManager = nz3Var.g;
        boolean z5 = (z4 && this.z == -1 && this.F == null) ? false : true;
        k65 k65Var = this.B;
        if (z5) {
            nz3Var.a();
            qz3 qz3Var3 = this.F;
            if (qz3Var3 != null) {
                int i3 = qz3Var3.T;
                if (i3 > 0) {
                    if (i3 == this.p) {
                        for (int i4 = 0; i4 < this.p; i4++) {
                            this.q[i4].b();
                            qz3 qz3Var4 = this.F;
                            int iG = qz3Var4.U[i4];
                            if (iG != Integer.MIN_VALUE) {
                                iG += qz3Var4.Z ? this.r.g() : this.r.k();
                            }
                            rz3 rz3Var = this.q[i4];
                            rz3Var.b = iG;
                            rz3Var.c = iG;
                        }
                    } else {
                        qz3Var3.U = null;
                        qz3Var3.T = 0;
                        qz3Var3.V = 0;
                        qz3Var3.W = null;
                        qz3Var3.X = null;
                        qz3Var3.R = qz3Var3.S;
                    }
                }
                qz3 qz3Var5 = this.F;
                this.E = qz3Var5.a0;
                boolean z6 = qz3Var5.Y;
                c(null);
                qz3 qz3Var6 = this.F;
                if (qz3Var6 != null && qz3Var6.Y != z6) {
                    qz3Var6.Y = z6;
                }
                this.w = z6;
                C0();
                n1();
                qz3 qz3Var7 = this.F;
                int i5 = qz3Var7.R;
                if (i5 != -1) {
                    this.z = i5;
                    nz3Var.c = qz3Var7.Z;
                } else {
                    nz3Var.c = this.x;
                }
                if (qz3Var7.V > 1) {
                    k65Var.S = qz3Var7.W;
                    k65Var.T = qz3Var7.X;
                }
            } else {
                n1();
                nz3Var.c = this.x;
            }
            if (mh3Var.g || (i2 = this.z) == -1) {
                if (this.D) {
                    int iB = mh3Var.b();
                    iX2 = x() - 1;
                    while (true) {
                        if (iX2 < 0) {
                            iN2 = 0;
                            break;
                        }
                        iN2 = e.N(w(iX2));
                        if (iN2 < 0 && iN2 < iB) {
                            break;
                        } else {
                            iX2--;
                        }
                    }
                } else {
                    int iB2 = mh3Var.b();
                    iX = x();
                    i = 0;
                    while (true) {
                        if (i >= iX) {
                            iN2 = 0;
                            break;
                        }
                        iN = e.N(w(i));
                        if (iN < 0 && iN < iB2) {
                            iN2 = iN;
                            break;
                        }
                        i++;
                    }
                }
                nz3Var.a = iN2;
                nz3Var.b = Integer.MIN_VALUE;
            } else if (i2 < 0 || i2 >= mh3Var.b()) {
                this.z = -1;
                this.A = Integer.MIN_VALUE;
                if (this.D) {
                    int iB3 = mh3Var.b();
                    iX2 = x() - 1;
                    while (true) {
                        if (iX2 < 0) {
                            iN2 = 0;
                            break;
                        } else {
                            iN2 = e.N(w(iX2));
                            if (iN2 < 0) {
                            }
                            iX2--;
                        }
                    }
                } else {
                    int iB4 = mh3Var.b();
                    iX = x();
                    i = 0;
                    while (true) {
                        if (i >= iX) {
                            iN2 = 0;
                            break;
                        } else {
                            iN = e.N(w(i));
                            if (iN < 0) {
                            }
                            i++;
                        }
                    }
                }
                nz3Var.a = iN2;
                nz3Var.b = Integer.MIN_VALUE;
            } else {
                qz3 qz3Var8 = this.F;
                if (qz3Var8 == null || qz3Var8.R == -1 || qz3Var8.T < 1) {
                    View viewS = s(this.z);
                    if (viewS != null) {
                        nz3Var.a = this.x ? a1() : Z0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (nz3Var.c) {
                                nz3Var.b = (this.r.g() - this.A) - this.r.b(viewS);
                            } else {
                                nz3Var.b = (this.r.k() + this.A) - this.r.e(viewS);
                            }
                        } else if (this.r.c(viewS) > this.r.l()) {
                            nz3Var.b = nz3Var.c ? this.r.g() : this.r.k();
                        } else {
                            int iE = this.r.e(viewS) - this.r.k();
                            if (iE < 0) {
                                nz3Var.b = -iE;
                            } else {
                                int iG2 = this.r.g() - this.r.b(viewS);
                                if (iG2 < 0) {
                                    nz3Var.b = iG2;
                                } else {
                                    nz3Var.b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i6 = this.z;
                        nz3Var.a = i6;
                        int i7 = this.A;
                        if (i7 == Integer.MIN_VALUE) {
                            if (x() != 0) {
                                if ((i6 < Z0()) != this.x) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                            } else if (this.x) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            nz3Var.c = z3;
                            nz3Var.b = z3 ? staggeredGridLayoutManager.r.g() : staggeredGridLayoutManager.r.k();
                        } else if (nz3Var.c) {
                            nz3Var.b = staggeredGridLayoutManager.r.g() - i7;
                        } else {
                            nz3Var.b = staggeredGridLayoutManager.r.k() + i7;
                        }
                        nz3Var.d = true;
                    }
                } else {
                    nz3Var.b = Integer.MIN_VALUE;
                    nz3Var.a = this.z;
                }
            }
            nz3Var.e = true;
        }
        if (this.F == null && this.z == -1 && (nz3Var.c != this.D || f1() != this.E)) {
            k65Var.i();
            nz3Var.d = true;
        }
        if (x() > 0 && ((qz3Var = this.F) == null || qz3Var.T < 1)) {
            if (nz3Var.d) {
                for (int i8 = 0; i8 < this.p; i8++) {
                    this.q[i8].b();
                    int i9 = nz3Var.b;
                    if (i9 != Integer.MIN_VALUE) {
                        rz3 rz3Var2 = this.q[i8];
                        rz3Var2.b = i9;
                        rz3Var2.c = i9;
                    }
                }
            } else if (z5 || nz3Var.f == null) {
                for (int i10 = 0; i10 < this.p; i10++) {
                    rz3 rz3Var3 = this.q[i10];
                    boolean z7 = this.x;
                    int i11 = nz3Var.b;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = rz3Var3.f;
                    int iF = z7 ? rz3Var3.f(Integer.MIN_VALUE) : rz3Var3.h(Integer.MIN_VALUE);
                    rz3Var3.b();
                    if (iF != Integer.MIN_VALUE && ((!z7 || iF >= staggeredGridLayoutManager2.r.g()) && (z7 || iF <= staggeredGridLayoutManager2.r.k()))) {
                        if (i11 != Integer.MIN_VALUE) {
                            iF += i11;
                        }
                        rz3Var3.c = iF;
                        rz3Var3.b = iF;
                    }
                }
                rz3[] rz3VarArr = this.q;
                int length = rz3VarArr.length;
                int[] iArr = nz3Var.f;
                if (iArr == null || iArr.length < length) {
                    nz3Var.f = new int[staggeredGridLayoutManager.q.length];
                }
                for (int i12 = 0; i12 < length; i12++) {
                    nz3Var.f[i12] = rz3VarArr[i12].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i13 = 0; i13 < this.p; i13++) {
                    rz3 rz3Var4 = this.q[i13];
                    rz3Var4.b();
                    int i14 = nz3Var.f[i13];
                    rz3Var4.b = i14;
                    rz3Var4.c = i14;
                }
            }
        }
        q(fVar);
        v12 v12Var = this.v;
        v12Var.a = false;
        int iL = this.s.l();
        this.u = iL / this.p;
        View.MeasureSpec.makeMeasureSpec(iL, this.s.i());
        q1(nz3Var.a, mh3Var);
        if (nz3Var.c) {
            p1(-1);
            U0(fVar, v12Var, mh3Var);
            p1(1);
            v12Var.c = nz3Var.a + v12Var.d;
            U0(fVar, v12Var, mh3Var);
        } else {
            p1(1);
            U0(fVar, v12Var, mh3Var);
            p1(-1);
            v12Var.c = nz3Var.a + v12Var.d;
            U0(fVar, v12Var, mh3Var);
        }
        if (this.s.i() != 1073741824) {
            int iX3 = x();
            float fMax = 0.0f;
            for (int i15 = 0; i15 < iX3; i15++) {
                View viewW = w(i15);
                float fC = this.s.c(viewW);
                if (fC >= fMax) {
                    ((oz3) viewW.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i16 = this.u;
            int iRound = Math.round(fMax * this.p);
            if (this.s.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.s.l());
            }
            this.u = iRound / this.p;
            View.MeasureSpec.makeMeasureSpec(iRound, this.s.i());
            if (this.u != i16) {
                for (int i17 = 0; i17 < iX3; i17++) {
                    View viewW2 = w(i17);
                    oz3 oz3Var = (oz3) viewW2.getLayoutParams();
                    oz3Var.getClass();
                    if (f1() && this.t == 1) {
                        int i18 = -((this.p - 1) - oz3Var.e.e);
                        viewW2.offsetLeftAndRight((this.u * i18) - (i18 * i16));
                    } else {
                        int i19 = oz3Var.e.e;
                        int i20 = this.u * i19;
                        int i21 = i19 * i16;
                        if (this.t == 1) {
                            viewW2.offsetLeftAndRight(i20 - i21);
                        } else {
                            viewW2.offsetTopAndBottom(i20 - i21);
                        }
                    }
                }
            }
        }
        if (x() > 0) {
            if (this.x) {
                X0(fVar, mh3Var, true);
                Y0(fVar, mh3Var, false);
            } else {
                Y0(fVar, mh3Var, true);
                X0(fVar, mh3Var, false);
            }
        }
        if (z && !mh3Var.g && this.C != 0 && x() > 0 && e1() != null) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            z2 = S0();
        }
        if (mh3Var.g) {
            nz3Var.a();
        }
        this.D = nz3Var.c;
        this.E = f1();
        if (z2) {
            nz3Var.a();
            h1(fVar, mh3Var, false);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void i(int i, int i2, mh3 mh3Var, oa0 oa0Var) {
        v12 v12Var;
        int iF;
        int iH;
        if (this.t != 0) {
            i = i2;
        }
        if (x() == 0 || i == 0) {
            return;
        }
        j1(i, mh3Var);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.p) {
            this.J = new int[this.p];
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = this.p;
            v12Var = this.v;
            if (i3 >= i5) {
                break;
            }
            if (v12Var.d == -1) {
                iF = v12Var.f;
                iH = this.q[i3].h(iF);
            } else {
                iF = this.q[i3].f(v12Var.g);
                iH = v12Var.g;
            }
            int i6 = iF - iH;
            if (i6 >= 0) {
                this.J[i4] = i6;
                i4++;
            }
            i3++;
        }
        Arrays.sort(this.J, 0, i4);
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = v12Var.c;
            if (i8 < 0 || i8 >= mh3Var.b()) {
                return;
            }
            oa0Var.b(v12Var.c, this.J[i7]);
            v12Var.c += v12Var.d;
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void i0() {
        this.B.i();
        C0();
    }

    public final boolean i1(int i) {
        if (this.t == 0) {
            return (i == -1) != this.x;
        }
        return ((i == -1) == this.x) == f1();
    }

    @Override // androidx.recyclerview.widget.e
    public final void j0(int i, int i2) {
        d1(i, i2, 8);
    }

    public final void j1(int i, mh3 mh3Var) {
        int iZ0;
        int i2;
        if (i > 0) {
            iZ0 = a1();
            i2 = 1;
        } else {
            iZ0 = Z0();
            i2 = -1;
        }
        v12 v12Var = this.v;
        v12Var.a = true;
        q1(iZ0, mh3Var);
        p1(i2);
        v12Var.c = iZ0 + v12Var.d;
        v12Var.b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.e
    public final int k(mh3 mh3Var) {
        if (x() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return g66.a(mh3Var, this.r, W0(z), V0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.e
    public final void k0(int i, int i2) {
        d1(i, i2, 2);
    }

    public final void k1(f fVar, v12 v12Var) {
        int iMin;
        if (!v12Var.a || v12Var.i) {
            return;
        }
        if (v12Var.b == 0) {
            if (v12Var.e == -1) {
                l1(v12Var.g, fVar);
                return;
            } else {
                m1(v12Var.f, fVar);
                return;
            }
        }
        int i = 1;
        if (v12Var.e == -1) {
            int i2 = v12Var.f;
            int iH = this.q[0].h(i2);
            while (i < this.p) {
                int iH2 = this.q[i].h(i2);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i++;
            }
            int i3 = i2 - iH;
            l1(i3 < 0 ? v12Var.g : v12Var.g - Math.min(i3, v12Var.b), fVar);
            return;
        }
        int i4 = v12Var.g;
        int iF = this.q[0].f(i4);
        while (i < this.p) {
            int iF2 = this.q[i].f(i4);
            if (iF2 < iF) {
                iF = iF2;
            }
            i++;
        }
        int i5 = iF - v12Var.g;
        if (i5 < 0) {
            iMin = v12Var.f;
        } else {
            iMin = Math.min(i5, v12Var.b) + v12Var.f;
        }
        m1(iMin, fVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int l(mh3 mh3Var) {
        return T0(mh3Var);
    }

    public final void l1(int i, f fVar) {
        for (int iX = x() - 1; iX >= 0; iX--) {
            View viewW = w(iX);
            if (this.r.e(viewW) < i || this.r.n(viewW) < i) {
                return;
            }
            oz3 oz3Var = (oz3) viewW.getLayoutParams();
            oz3Var.getClass();
            if (oz3Var.e.a.size() == 1) {
                return;
            }
            rz3 rz3Var = oz3Var.e;
            ArrayList arrayList = rz3Var.a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            oz3 oz3Var2 = (oz3) view.getLayoutParams();
            oz3Var2.e = null;
            if (oz3Var2.a.isRemoved() || oz3Var2.a.isUpdated()) {
                rz3Var.d -= rz3Var.f.r.c(view);
            }
            if (size == 1) {
                rz3Var.b = Integer.MIN_VALUE;
            }
            rz3Var.c = Integer.MIN_VALUE;
            x0(viewW, fVar);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final int m(mh3 mh3Var) {
        if (x() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return g66.c(mh3Var, this.r, W0(z), V0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.e
    public final void m0(int i, RecyclerView recyclerView, int i2) {
        d1(i, i2, 4);
    }

    public final void m1(int i, f fVar) {
        while (x() > 0) {
            View viewW = w(0);
            if (this.r.b(viewW) > i || this.r.m(viewW) > i) {
                return;
            }
            oz3 oz3Var = (oz3) viewW.getLayoutParams();
            oz3Var.getClass();
            if (oz3Var.e.a.size() == 1) {
                return;
            }
            rz3 rz3Var = oz3Var.e;
            ArrayList arrayList = rz3Var.a;
            View view = (View) arrayList.remove(0);
            oz3 oz3Var2 = (oz3) view.getLayoutParams();
            oz3Var2.e = null;
            if (arrayList.size() == 0) {
                rz3Var.c = Integer.MIN_VALUE;
            }
            if (oz3Var2.a.isRemoved() || oz3Var2.a.isUpdated()) {
                rz3Var.d -= rz3Var.f.r.c(view);
            }
            rz3Var.b = Integer.MIN_VALUE;
            x0(viewW, fVar);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final int n(mh3 mh3Var) {
        if (x() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return g66.a(mh3Var, this.r, W0(z), V0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.e
    public final void n0(f fVar, mh3 mh3Var) {
        h1(fVar, mh3Var, true);
    }

    public final void n1() {
        if (this.t == 1 || !f1()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final int o(mh3 mh3Var) {
        return T0(mh3Var);
    }

    @Override // androidx.recyclerview.widget.e
    public final void o0(mh3 mh3Var) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    public final int o1(int i, mh3 mh3Var, f fVar) {
        if (x() == 0 || i == 0) {
            return 0;
        }
        j1(i, mh3Var);
        v12 v12Var = this.v;
        int iU0 = U0(fVar, v12Var, mh3Var);
        if (v12Var.b >= iU0) {
            i = i < 0 ? -iU0 : iU0;
        }
        this.r.o(-i);
        this.D = this.x;
        v12Var.b = 0;
        k1(fVar, v12Var);
        return i;
    }

    @Override // androidx.recyclerview.widget.e
    public final int p(mh3 mh3Var) {
        if (x() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return g66.c(mh3Var, this.r, W0(z), V0(z), this, this.I);
    }

    public final void p1(int i) {
        v12 v12Var = this.v;
        v12Var.e = i;
        v12Var.d = this.x != (i == -1) ? -1 : 1;
    }

    public final void q1(int i, mh3 mh3Var) {
        int iL;
        int iL2;
        int i2;
        v12 v12Var = this.v;
        boolean z = false;
        v12Var.b = 0;
        v12Var.c = i;
        o32 o32Var = this.e;
        if (o32Var == null || !o32Var.e || (i2 = mh3Var.a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.x == (i2 < i)) {
                iL = this.r.l();
                iL2 = 0;
            } else {
                iL2 = this.r.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.b0) {
            v12Var.g = this.r.f() + iL;
            v12Var.f = -iL2;
        } else {
            v12Var.f = this.r.k() - iL2;
            v12Var.g = this.r.g() + iL;
        }
        v12Var.h = false;
        v12Var.a = true;
        if (this.r.i() == 0 && this.r.f() == 0) {
            z = true;
        }
        v12Var.i = z;
    }

    @Override // androidx.recyclerview.widget.e
    public final void r0(Parcelable parcelable) {
        if (parcelable instanceof qz3) {
            qz3 qz3Var = (qz3) parcelable;
            this.F = qz3Var;
            if (this.z != -1) {
                qz3Var.R = -1;
                qz3Var.S = -1;
                qz3Var.U = null;
                qz3Var.T = 0;
                qz3Var.V = 0;
                qz3Var.W = null;
                qz3Var.X = null;
            }
            C0();
        }
    }

    public final void r1(rz3 rz3Var, int i, int i2) {
        int i3 = rz3Var.d;
        int i4 = rz3Var.e;
        if (i != -1) {
            int i5 = rz3Var.c;
            if (i5 == Integer.MIN_VALUE) {
                rz3Var.a();
                i5 = rz3Var.c;
            }
            if (i5 - i3 >= i2) {
                this.y.set(i4, false);
                return;
            }
            return;
        }
        int i6 = rz3Var.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) rz3Var.a.get(0);
            oz3 oz3Var = (oz3) view.getLayoutParams();
            rz3Var.b = rz3Var.f.r.e(view);
            oz3Var.getClass();
            i6 = rz3Var.b;
        }
        if (i6 + i3 <= i2) {
            this.y.set(i4, false);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final Parcelable s0() {
        int iH;
        int iK;
        int[] iArr;
        qz3 qz3Var = this.F;
        if (qz3Var != null) {
            qz3 qz3Var2 = new qz3();
            qz3Var2.T = qz3Var.T;
            qz3Var2.R = qz3Var.R;
            qz3Var2.S = qz3Var.S;
            qz3Var2.U = qz3Var.U;
            qz3Var2.V = qz3Var.V;
            qz3Var2.W = qz3Var.W;
            qz3Var2.Y = qz3Var.Y;
            qz3Var2.Z = qz3Var.Z;
            qz3Var2.a0 = qz3Var.a0;
            qz3Var2.X = qz3Var.X;
            return qz3Var2;
        }
        qz3 qz3Var3 = new qz3();
        qz3Var3.Y = this.w;
        qz3Var3.Z = this.D;
        qz3Var3.a0 = this.E;
        k65 k65Var = this.B;
        if (k65Var == null || (iArr = (int[]) k65Var.S) == null) {
            qz3Var3.V = 0;
        } else {
            qz3Var3.W = iArr;
            qz3Var3.V = iArr.length;
            qz3Var3.X = (ArrayList) k65Var.T;
        }
        if (x() <= 0) {
            qz3Var3.R = -1;
            qz3Var3.S = -1;
            qz3Var3.T = 0;
            return qz3Var3;
        }
        qz3Var3.R = this.D ? a1() : Z0();
        View viewV0 = this.x ? V0(true) : W0(true);
        qz3Var3.S = viewV0 != null ? e.N(viewV0) : -1;
        int i = this.p;
        qz3Var3.T = i;
        qz3Var3.U = new int[i];
        for (int i2 = 0; i2 < this.p; i2++) {
            if (this.D) {
                iH = this.q[i2].f(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iK = this.r.g();
                    iH -= iK;
                }
            } else {
                iH = this.q[i2].h(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iK = this.r.k();
                    iH -= iK;
                }
            }
            qz3Var3.U[i2] = iH;
        }
        return qz3Var3;
    }

    @Override // androidx.recyclerview.widget.e
    public final dh3 t() {
        return this.t == 0 ? new oz3(-2, -1) : new oz3(-1, -2);
    }

    @Override // androidx.recyclerview.widget.e
    public final void t0(int i) {
        if (i == 0) {
            S0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final dh3 u(Context context, AttributeSet attributeSet) {
        return new oz3(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.e
    public final dh3 v(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new oz3((ViewGroup.MarginLayoutParams) layoutParams) : new oz3(layoutParams);
    }
}

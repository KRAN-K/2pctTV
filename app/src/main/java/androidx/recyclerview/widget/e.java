package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import defpackage.b11;
import defpackage.c90;
import defpackage.ch3;
import defpackage.dh3;
import defpackage.h05;
import defpackage.hz4;
import defpackage.k65;
import defpackage.kj4;
import defpackage.mh3;
import defpackage.o32;
import defpackage.oa0;
import defpackage.ph3;
import defpackage.qd1;
import defpackage.t00;
import defpackage.vv3;
import defpackage.we3;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public kj4 a;
    public RecyclerView b;
    public final k65 c;
    public final k65 d;
    public o32 e;
    public boolean f;
    public boolean g;
    public final boolean h;
    public boolean i;
    public int j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;

    public e() {
        qd1 qd1Var = new qd1(this, 24);
        b11 b11Var = new b11(this, 24);
        this.c = new k65((hz4) qd1Var);
        this.d = new k65((hz4) b11Var);
        this.f = false;
        this.g = false;
        this.h = true;
        this.i = true;
    }

    public static int D(View view) {
        Rect rect = ((dh3) view.getLayoutParams()).b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public static int E(View view) {
        Rect rect = ((dh3) view.getLayoutParams()).b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int N(View view) {
        return ((dh3) view.getLayoutParams()).a.getLayoutPosition();
    }

    public static ch3 O(Context context, AttributeSet attributeSet, int i, int i2) {
        ch3 ch3Var = new ch3();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, we3.a, i, i2);
        ch3Var.a = typedArrayObtainStyledAttributes.getInt(0, 1);
        ch3Var.b = typedArrayObtainStyledAttributes.getInt(10, 1);
        ch3Var.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        ch3Var.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return ch3Var;
    }

    public static boolean T(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void U(View view, int i, int i2, int i3, int i4) {
        dh3 dh3Var = (dh3) view.getLayoutParams();
        Rect rect = dh3Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) dh3Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) dh3Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) dh3Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) dh3Var).bottomMargin);
    }

    public static int h(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i2, i3) : size;
        }
        return Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int y(int i, int i2, int i3, int i4, boolean z) {
        int iMax = Math.max(0, i - i3);
        if (z) {
            if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                i2 = 0;
                i4 = 0;
            } else {
                i4 = iMax;
            }
        } else if (i4 >= 0) {
            i2 = 1073741824;
        } else if (i4 == -1) {
            i4 = iMax;
        } else if (i4 != -2) {
            i2 = 0;
            i4 = 0;
        } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
            i4 = iMax;
            i2 = Integer.MIN_VALUE;
        } else {
            i4 = iMax;
            i2 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public int A(View view) {
        return view.getBottom() + ((dh3) view.getLayoutParams()).b.bottom;
    }

    public boolean A0(RecyclerView recyclerView, View view, Rect rect, boolean z) {
        return B0(recyclerView, view, rect, z, false);
    }

    public void B(View view, Rect rect) {
        boolean z = RecyclerView.t1;
        dh3 dh3Var = (dh3) view.getLayoutParams();
        Rect rect2 = dh3Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) dh3Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) dh3Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) dh3Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) dh3Var).bottomMargin);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    public boolean B0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iK = K();
        int iM = M();
        int iL = this.n - L();
        int iJ = this.o - J();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i = left - iK;
        int iMin = Math.min(0, i);
        int i2 = top - iM;
        int iMin2 = Math.min(0, i2);
        int i3 = iWidth - iL;
        int iMax = Math.max(0, i3);
        int iMax2 = Math.max(0, iHeight - iJ);
        if (I() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i3);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i2, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i4 = iArr[0];
        int i5 = iArr[1];
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int iK2 = K();
                int iM2 = M();
                int iL2 = this.n - L();
                int iJ2 = this.o - J();
                Rect rect2 = this.b.d0;
                B(focusedChild, rect2);
                if (rect2.left - i4 < iL2 && rect2.right - i4 > iK2 && rect2.top - i5 < iJ2 && rect2.bottom - i5 > iM2) {
                    if (i4 == 0) {
                    }
                    if (z) {
                        recyclerView.scrollBy(i4, i5);
                        return true;
                    }
                    recyclerView.k0(i4, i5);
                    return true;
                }
            }
        } else if (i4 == 0 || i5 != 0) {
            if (z) {
                recyclerView.scrollBy(i4, i5);
                return true;
            }
            recyclerView.k0(i4, i5);
            return true;
        }
        return false;
    }

    public int C(View view) {
        return view.getLeft() - ((dh3) view.getLayoutParams()).b.left;
    }

    public final void C0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public final void D0(f fVar, int i, View view) {
        g gVarN = RecyclerView.N(view);
        if (gVarN.shouldIgnore()) {
            if (RecyclerView.u1) {
                gVarN.toString();
            }
        } else if (gVarN.isInvalid() && !gVarN.isRemoved() && !this.b.g0.hasStableIds()) {
            z0(i);
            fVar.j(gVarN);
        } else {
            w(i);
            this.a.q(i);
            fVar.k(view);
            this.b.a0.t(gVarN);
        }
    }

    public abstract int E0(int i, mh3 mh3Var, f fVar);

    public int F(View view) {
        return view.getRight() + ((dh3) view.getLayoutParams()).b.right;
    }

    public abstract void F0(int i);

    public int G(View view) {
        return view.getTop() - ((dh3) view.getLayoutParams()).b.top;
    }

    public abstract int G0(int i, mh3 mh3Var, f fVar);

    public final int H() {
        RecyclerView recyclerView = this.b;
        c adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    public final void H0(RecyclerView recyclerView) {
        I0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public final int I() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = zz4.a;
        return recyclerView.getLayoutDirection();
    }

    public final void I0(int i, int i2) {
        this.n = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.l = mode;
        if (mode == 0 && !RecyclerView.x1) {
            this.n = 0;
        }
        this.o = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.m = mode2;
        if (mode2 != 0 || RecyclerView.x1) {
            return;
        }
        this.o = 0;
    }

    public final int J() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public void J0(int i, int i2, Rect rect) {
        int iL = L() + K() + rect.width();
        int iJ = J() + M() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = zz4.a;
        this.b.setMeasuredDimension(h(i, iL, recyclerView.getMinimumWidth()), h(i2, iJ, this.b.getMinimumHeight()));
    }

    public final int K() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final void K0(int i, int i2) {
        int iX = x();
        if (iX == 0) {
            this.b.q(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iX; i7++) {
            View viewW = w(i7);
            Rect rect = this.b.d0;
            B(viewW, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.d0.set(i6, i4, i3, i5);
        J0(i, i2, this.b.d0);
    }

    public final int L() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final void L0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.a = null;
            this.n = 0;
            this.o = 0;
        } else {
            this.b = recyclerView;
            this.a = recyclerView.W;
            this.n = recyclerView.getWidth();
            this.o = recyclerView.getHeight();
        }
        this.l = 1073741824;
        this.m = 1073741824;
    }

    public final int M() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public final boolean M0(View view, int i, int i2, dh3 dh3Var) {
        return (!view.isLayoutRequested() && this.h && T(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) dh3Var).width) && T(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) dh3Var).height)) ? false : true;
    }

    public boolean N0() {
        return false;
    }

    public final boolean O0(View view, int i, int i2, dh3 dh3Var) {
        return (this.h && T(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) dh3Var).width) && T(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) dh3Var).height)) ? false : true;
    }

    public int P(f fVar, mh3 mh3Var) {
        return -1;
    }

    public abstract void P0(RecyclerView recyclerView, int i);

    public final void Q(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((dh3) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.f0;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public void Q0(o32 o32Var) {
        o32 o32Var2 = this.e;
        if (o32Var2 != null && o32Var != o32Var2 && o32Var2.e) {
            o32Var2.j();
        }
        this.e = o32Var;
        RecyclerView recyclerView = this.b;
        ph3 ph3Var = recyclerView.W0;
        ph3Var.X.removeCallbacks(ph3Var);
        ph3Var.T.abortAnimation();
        o32Var.b = recyclerView;
        o32Var.c = this;
        int i = o32Var.a;
        if (i == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.Z0.a = i;
        o32Var.e = true;
        o32Var.d = true;
        o32Var.f = recyclerView.h0.s(i);
        o32Var.b.W0.b();
    }

    public final boolean R() {
        RecyclerView recyclerView = this.b;
        return recyclerView != null && recyclerView.hasFocus();
    }

    public boolean R0() {
        return this instanceof androidx.leanback.widget.GridLayoutManager;
    }

    public boolean S() {
        return false;
    }

    public void V(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iX = recyclerView.W.x();
            for (int i2 = 0; i2 < iX; i2++) {
                recyclerView.W.w(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void W(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iX = recyclerView.W.x();
            for (int i2 = 0; i2 < iX; i2++) {
                recyclerView.W.w(i2).offsetTopAndBottom(i);
            }
        }
    }

    public boolean Y(RecyclerView recyclerView, ArrayList arrayList, int i, int i2) {
        return false;
    }

    public final void b(View view, int i, boolean z) {
        g gVarN = RecyclerView.N(view);
        if (z || gVarN.isRemoved()) {
            vv3 vv3Var = (vv3) this.b.a0.S;
            h05 h05VarA = (h05) vv3Var.getOrDefault(gVarN, null);
            if (h05VarA == null) {
                h05VarA = h05.a();
                vv3Var.put(gVarN, h05VarA);
            }
            h05VarA.a |= 1;
        } else {
            this.b.a0.t(gVarN);
        }
        dh3 dh3Var = (dh3) view.getLayoutParams();
        if (gVarN.wasReturnedFromScrap() || gVarN.isScrap()) {
            if (gVarN.isScrap()) {
                gVarN.unScrap();
            } else {
                gVarN.clearReturnedFromScrapFlag();
            }
            this.a.f(view, i, view.getLayoutParams(), false);
        } else {
            if (view.getParent() == this.b) {
                int iD = this.a.D(view);
                if (i == -1) {
                    i = this.a.x();
                }
                if (iD == -1) {
                    StringBuilder sb = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                    sb.append(this.b.indexOfChild(view));
                    throw new IllegalStateException(t00.n(this.b, sb));
                }
                if (iD != i) {
                    e eVar = this.b.h0;
                    View viewW = eVar.w(iD);
                    if (viewW == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iD + eVar.b.toString());
                    }
                    eVar.w(iD);
                    eVar.a.q(iD);
                    dh3 dh3Var2 = (dh3) viewW.getLayoutParams();
                    g gVarN2 = RecyclerView.N(viewW);
                    if (gVarN2.isRemoved()) {
                        vv3 vv3Var2 = (vv3) eVar.b.a0.S;
                        h05 h05VarA2 = (h05) vv3Var2.getOrDefault(gVarN2, null);
                        if (h05VarA2 == null) {
                            h05VarA2 = h05.a();
                            vv3Var2.put(gVarN2, h05VarA2);
                        }
                        h05VarA2.a = 1 | h05VarA2.a;
                    } else {
                        eVar.b.a0.t(gVarN2);
                    }
                    eVar.a.f(viewW, i, dh3Var2, gVarN2.isRemoved());
                }
            } else {
                this.a.d(view, i, false);
                dh3Var.c = true;
                o32 o32Var = this.e;
                if (o32Var != null && o32Var.e) {
                    o32Var.b.getClass();
                    g gVarN3 = RecyclerView.N(view);
                    if ((gVarN3 != null ? gVarN3.getLayoutPosition() : -1) == o32Var.a) {
                        o32Var.f = view;
                    }
                }
            }
        }
        if (dh3Var.d) {
            if (RecyclerView.u1) {
                Objects.toString(dh3Var.a);
            }
            gVarN.itemView.invalidate();
            dh3Var.d = false;
        }
    }

    public View b0(View view, int i, f fVar, mh3 mh3Var) {
        return null;
    }

    public void c(String str) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.k(str);
        }
    }

    public void c0(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.b;
        f fVar = recyclerView.T;
        if (accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        c cVar = this.b.g0;
        if (cVar != null) {
            accessibilityEvent.setItemCount(cVar.getItemCount());
        }
    }

    public final void d(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.O(view));
        }
    }

    public void d0(f fVar, mh3 mh3Var, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            accessibilityNodeInfoCompat.addAction(8192);
            accessibilityNodeInfoCompat.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            accessibilityNodeInfoCompat.addAction(4096);
            accessibilityNodeInfoCompat.setScrollable(true);
        }
        accessibilityNodeInfoCompat.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(P(fVar, mh3Var), z(fVar, mh3Var), false, 0));
    }

    public abstract boolean e();

    public final void e0(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        g gVarN = RecyclerView.N(view);
        if (gVarN == null || gVarN.isRemoved()) {
            return;
        }
        kj4 kj4Var = this.a;
        if (((ArrayList) kj4Var.V).contains(gVarN.itemView)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        f0(recyclerView.T, recyclerView.Z0, view, accessibilityNodeInfoCompat);
    }

    public abstract boolean f();

    public boolean g(dh3 dh3Var) {
        return dh3Var != null;
    }

    public View g0(int i, View view) {
        return null;
    }

    public int k(mh3 mh3Var) {
        return 0;
    }

    public int l(mh3 mh3Var) {
        return 0;
    }

    public int m(mh3 mh3Var) {
        return 0;
    }

    public void m0(int i, RecyclerView recyclerView, int i2) {
        l0(i, i2);
    }

    public int n(mh3 mh3Var) {
        return 0;
    }

    public abstract void n0(f fVar, mh3 mh3Var);

    public int o(mh3 mh3Var) {
        return 0;
    }

    public abstract void o0(mh3 mh3Var);

    public int p(mh3 mh3Var) {
        return 0;
    }

    public void p0(f fVar, mh3 mh3Var, int i, int i2) {
        this.b.q(i, i2);
    }

    public final void q(f fVar) {
        for (int iX = x() - 1; iX >= 0; iX--) {
            D0(fVar, iX, w(iX));
        }
    }

    public boolean q0(RecyclerView recyclerView, View view, View view2) {
        o32 o32Var = this.e;
        return (o32Var != null && o32Var.e) || recyclerView.R();
    }

    public final View r(View view) {
        View viewE;
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || (viewE = recyclerView.E(view)) == null || ((ArrayList) this.a.V).contains(viewE)) {
            return null;
        }
        return viewE;
    }

    public View s(int i) {
        int iX = x();
        for (int i2 = 0; i2 < iX; i2++) {
            View viewW = w(i2);
            g gVarN = RecyclerView.N(viewW);
            if (gVarN != null && gVarN.getLayoutPosition() == i && !gVarN.shouldIgnore() && (this.b.Z0.g || !gVarN.isRemoved())) {
                return viewW;
            }
        }
        return null;
    }

    public Parcelable s0() {
        return null;
    }

    public abstract dh3 t();

    public dh3 u(Context context, AttributeSet attributeSet) {
        return new dh3(context, attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062 A[PHI: r3
  0x0062: PHI (r3v8 int) = (r3v5 int), (r3v11 int) binds: [B:28:0x007e, B:20:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean u0(f fVar, mh3 mh3Var, int i, Bundle bundle) {
        int iM;
        int iK;
        if (this.b != null) {
            int iHeight = this.o;
            int iWidth = this.n;
            Rect rect = new Rect();
            if (this.b.getMatrix().isIdentity() && this.b.getGlobalVisibleRect(rect)) {
                iHeight = rect.height();
                iWidth = rect.width();
            }
            if (i == 4096) {
                iM = this.b.canScrollVertically(1) ? (iHeight - M()) - J() : 0;
                if (this.b.canScrollHorizontally(1)) {
                    iK = (iWidth - K()) - L();
                } else {
                    iK = 0;
                }
            } else if (i != 8192) {
                iM = 0;
                iK = 0;
            } else {
                iM = this.b.canScrollVertically(-1) ? -((iHeight - M()) - J()) : 0;
                if (this.b.canScrollHorizontally(-1)) {
                    iK = -((iWidth - K()) - L());
                } else {
                    iK = 0;
                }
            }
            if (iM != 0 || iK != 0) {
                this.b.m0(iK, iM, true);
                return true;
            }
        }
        return false;
    }

    public dh3 v(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof dh3) {
            return new dh3((dh3) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new dh3((ViewGroup.MarginLayoutParams) layoutParams) : new dh3(layoutParams);
    }

    public void v0(f fVar) {
        for (int iX = x() - 1; iX >= 0; iX--) {
            if (!RecyclerView.N(w(iX)).shouldIgnore()) {
                y0(iX, fVar);
            }
        }
    }

    public final View w(int i) {
        kj4 kj4Var = this.a;
        if (kj4Var != null) {
            return kj4Var.w(i);
        }
        return null;
    }

    public final void w0(f fVar) {
        ArrayList arrayList = fVar.a;
        int size = arrayList.size();
        for (int i = size - 1; i >= 0; i--) {
            View view = ((g) arrayList.get(i)).itemView;
            g gVarN = RecyclerView.N(view);
            if (!gVarN.shouldIgnore()) {
                gVarN.setIsRecyclable(false);
                if (gVarN.isTmpDetached()) {
                    this.b.removeDetachedView(view, false);
                }
                d dVar = this.b.H0;
                if (dVar != null) {
                    dVar.d(gVarN);
                }
                gVarN.setIsRecyclable(true);
                g gVarN2 = RecyclerView.N(view);
                gVarN2.mScrapContainer = null;
                gVarN2.mInChangeScrap = false;
                gVarN2.clearReturnedFromScrapFlag();
                fVar.j(gVarN2);
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = fVar.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public final int x() {
        kj4 kj4Var = this.a;
        if (kj4Var != null) {
            return kj4Var.x();
        }
        return 0;
    }

    public final void x0(View view, f fVar) {
        kj4 kj4Var = this.a;
        b11 b11Var = (b11) kj4Var.T;
        int i = kj4Var.S;
        if (i == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            kj4Var.S = 1;
            kj4Var.W = view;
            int iIndexOfChild = ((RecyclerView) b11Var.S).indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (((c90) kj4Var.U).E(iIndexOfChild)) {
                    kj4Var.O(view);
                }
                b11Var.L(iIndexOfChild);
            }
            kj4Var.S = 0;
            kj4Var.W = null;
            fVar.i(view);
        } catch (Throwable th) {
            kj4Var.S = 0;
            kj4Var.W = null;
            throw th;
        }
    }

    public final void y0(int i, f fVar) {
        View viewW = w(i);
        z0(i);
        fVar.i(viewW);
    }

    public int z(f fVar, mh3 mh3Var) {
        return -1;
    }

    public final void z0(int i) {
        if (w(i) != null) {
            kj4 kj4Var = this.a;
            b11 b11Var = (b11) kj4Var.T;
            int i2 = kj4Var.S;
            if (i2 == 1) {
                throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
            }
            if (i2 == 2) {
                throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
            }
            try {
                int iY = kj4Var.y(i);
                View childAt = ((RecyclerView) b11Var.S).getChildAt(iY);
                if (childAt != null) {
                    kj4Var.S = 1;
                    kj4Var.W = childAt;
                    if (((c90) kj4Var.U).E(iY)) {
                        kj4Var.O(childAt);
                    }
                    b11Var.L(iY);
                }
            } finally {
                kj4Var.S = 0;
                kj4Var.W = null;
            }
        }
    }

    public void i0() {
    }

    public void X(c cVar) {
    }

    public void Z(RecyclerView recyclerView) {
    }

    public void a0(RecyclerView recyclerView) {
    }

    public void r0(Parcelable parcelable) {
    }

    public void t0(int i) {
    }

    public void h0(int i, int i2) {
    }

    public void j(int i, oa0 oa0Var) {
    }

    public void j0(int i, int i2) {
    }

    public void k0(int i, int i2) {
    }

    public void l0(int i, int i2) {
    }

    public void f0(f fVar, mh3 mh3Var, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
    }

    public void i(int i, int i2, mh3 mh3Var, oa0 oa0Var) {
    }
}

package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import defpackage.a05;
import defpackage.ah3;
import defpackage.b11;
import defpackage.bh3;
import defpackage.c90;
import defpackage.ca6;
import defpackage.cw;
import defpackage.d05;
import defpackage.d26;
import defpackage.d91;
import defpackage.dh3;
import defpackage.eh3;
import defpackage.fh3;
import defpackage.gh3;
import defpackage.gr0;
import defpackage.h05;
import defpackage.h72;
import defpackage.h8;
import defpackage.hh3;
import defpackage.i8;
import defpackage.ih3;
import defpackage.jc0;
import defpackage.jh3;
import defpackage.k83;
import defpackage.kj4;
import defpackage.mh3;
import defpackage.nh3;
import defpackage.nz4;
import defpackage.o32;
import defpackage.oa0;
import defpackage.oh3;
import defpackage.ph3;
import defpackage.qd1;
import defpackage.qz4;
import defpackage.rh3;
import defpackage.ru0;
import defpackage.s05;
import defpackage.t00;
import defpackage.t65;
import defpackage.ug3;
import defpackage.vg3;
import defpackage.vv3;
import defpackage.we3;
import defpackage.wi4;
import defpackage.yp2;
import defpackage.ze1;
import defpackage.zg3;
import defpackage.zp2;
import defpackage.zz4;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements yp2 {
    public static final Class[] A1;
    public static final vg3 B1;
    public static final nh3 C1;
    public static boolean t1 = false;
    public static boolean u1 = false;
    public static final int[] v1 = {R.attr.nestedScrollingEnabled};
    public static final float w1 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean x1 = true;
    public static final boolean y1 = true;
    public static final boolean z1 = true;
    public int A0;
    public int B0;
    public ah3 C0;
    public EdgeEffect D0;
    public EdgeEffect E0;
    public EdgeEffect F0;
    public EdgeEffect G0;
    public d H0;
    public int I0;
    public int J0;
    public VelocityTracker K0;
    public int L0;
    public int M0;
    public int N0;
    public int O0;
    public int P0;
    public eh3 Q0;
    public final float R;
    public final int R0;
    public final cw S;
    public final int S0;
    public final f T;
    public final float T0;
    public jh3 U;
    public final float U0;
    public final i8 V;
    public boolean V0;
    public final kj4 W;
    public final ph3 W0;
    public a X0;
    public final oa0 Y0;
    public final mh3 Z0;
    public final t65 a0;
    public fh3 a1;
    public boolean b0;
    public ArrayList b1;
    public final ug3 c0;
    public boolean c1;
    public final Rect d0;
    public boolean d1;
    public final Rect e0;
    public final ze1 e1;
    public final RectF f0;
    public boolean f1;
    public c g0;
    public rh3 g1;
    public e h0;
    public zg3 h1;
    public ih3 i0;
    public final int[] i1;
    public final ArrayList j0;
    public zp2 j1;
    public final ArrayList k0;
    public final int[] k1;
    public final ArrayList l0;
    public final int[] l1;
    public d91 m0;
    public final int[] m1;
    public boolean n0;
    public final ArrayList n1;
    public boolean o0;
    public final ug3 o1;
    public boolean p0;
    public boolean p1;
    public int q0;
    public int q1;
    public boolean r0;
    public int r1;
    public boolean s0;
    public final qd1 s1;
    public boolean t0;
    public int u0;
    public boolean v0;
    public final AccessibilityManager w0;
    public ArrayList x0;
    public boolean y0;
    public boolean z0;

    static {
        Class cls = Integer.TYPE;
        A1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        B1 = new vg3(0);
        C1 = new nh3();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, org.clipbox.player.R.attr.recyclerViewStyle);
    }

    public static RecyclerView H(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewH = H(viewGroup.getChildAt(i));
            if (recyclerViewH != null) {
                return recyclerViewH;
            }
        }
        return null;
    }

    public static int L(View view) {
        g gVarN = N(view);
        if (gVarN != null) {
            return gVarN.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    public static g N(View view) {
        if (view == null) {
            return null;
        }
        return ((dh3) view.getLayoutParams()).a;
    }

    private zp2 getScrollingChildHelper() {
        if (this.j1 == null) {
            this.j1 = new zp2(this);
        }
        return this.j1;
    }

    public static void l(g gVar) {
        WeakReference<RecyclerView> weakReference = gVar.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == gVar.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            gVar.mNestedRecyclerView = null;
        }
    }

    public static int o(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && ca6.a(edgeEffect) != 0.0f) {
            int iRound = Math.round(ca6.b(edgeEffect, ((-i) * 4.0f) / i2, 0.5f) * ((-i2) / 4.0f));
            if (iRound != i) {
                edgeEffect.finish();
            }
            return i - iRound;
        }
        if (i >= 0 || edgeEffect2 == null || ca6.a(edgeEffect2) == 0.0f) {
            return i;
        }
        float f = i2;
        int iRound2 = Math.round(ca6.b(edgeEffect2, (i * 4.0f) / f, 0.5f) * (f / 4.0f));
        if (iRound2 != i) {
            edgeEffect2.finish();
        }
        return i - iRound2;
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        t1 = z;
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        u1 = z;
    }

    public final void A() {
        if (this.F0 != null) {
            return;
        }
        ((nh3) this.C0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.F0 = edgeEffect;
        if (this.b0) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void B() {
        if (this.E0 != null) {
            return;
        }
        ((nh3) this.C0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.E0 = edgeEffect;
        if (this.b0) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String C() {
        return " " + super.toString() + ", adapter:" + this.g0 + ", layout:" + this.h0 + ", context:" + getContext();
    }

    public final void D(mh3 mh3Var) {
        if (getScrollState() != 2) {
            mh3Var.o = 0;
            mh3Var.p = 0;
        } else {
            OverScroller overScroller = this.W0.T;
            mh3Var.o = overScroller.getFinalX() - overScroller.getCurrX();
            mh3Var.p = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    public final View E(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[SYNTHETIC] */
    public final boolean F(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.l0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            d91 d91Var = (d91) arrayList.get(i);
            int i2 = d91Var.v;
            if (i2 == 1) {
                boolean zE = d91Var.e(motionEvent.getX(), motionEvent.getY());
                boolean zD = d91Var.d(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (zE || zD)) {
                    if (zD) {
                        d91Var.w = 1;
                        d91Var.p = (int) motionEvent.getX();
                    } else if (zE) {
                        d91Var.w = 2;
                        d91Var.m = (int) motionEvent.getY();
                    }
                    d91Var.g(2);
                    if (action != 3) {
                        this.m0 = d91Var;
                        return true;
                    }
                }
            } else if (i2 != 2) {
                continue;
            } else if (action != 3) {
                this.m0 = d91Var;
                return true;
            }
        }
        return false;
    }

    public final void G(int[] iArr) {
        int iX = this.W.x();
        if (iX == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iX; i3++) {
            g gVarN = N(this.W.w(i3));
            if (!gVarN.shouldIgnore()) {
                int layoutPosition = gVarN.getLayoutPosition();
                if (layoutPosition < i) {
                    i = layoutPosition;
                }
                if (layoutPosition > i2) {
                    i2 = layoutPosition;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final g I(int i) {
        g gVar = null;
        if (this.y0) {
            return null;
        }
        int iB = this.W.B();
        for (int i2 = 0; i2 < iB; i2++) {
            g gVarN = N(this.W.A(i2));
            if (gVarN != null && !gVarN.isRemoved() && J(gVarN) == i) {
                if (!((ArrayList) this.W.V).contains(gVarN.itemView)) {
                    return gVarN;
                }
                gVar = gVarN;
            }
        }
        return gVar;
    }

    public final int J(g gVar) {
        if (gVar.hasAnyOfTheFlags(524) || !gVar.isBound()) {
            return -1;
        }
        int i = gVar.mPosition;
        ArrayList arrayList = (ArrayList) this.V.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            h8 h8Var = (h8) arrayList.get(i2);
            int i3 = h8Var.a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = h8Var.b;
                    if (i4 <= i) {
                        int i5 = h8Var.d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = h8Var.b;
                    if (i6 == i) {
                        i = h8Var.d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (h8Var.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (h8Var.b <= i) {
                i += h8Var.d;
            }
        }
        return i;
    }

    public final long K(g gVar) {
        return this.g0.hasStableIds() ? gVar.getItemId() : gVar.mPosition;
    }

    public final g M(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return N(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect O(View view) {
        dh3 dh3Var = (dh3) view.getLayoutParams();
        boolean z = dh3Var.c;
        Rect rect = dh3Var.b;
        if (z) {
            mh3 mh3Var = this.Z0;
            if (!mh3Var.g || (!dh3Var.a.isUpdated() && !dh3Var.a.isInvalid())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.k0;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Rect rect2 = this.d0;
                    rect2.set(0, 0, 0, 0);
                    ((bh3) arrayList.get(i)).a(rect2, view, this, mh3Var);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                dh3Var.c = false;
                return rect;
            }
        }
        return rect;
    }

    public final boolean P() {
        return !this.p0 || this.y0 || this.V.k();
    }

    public boolean Q() {
        return isChildrenDrawingOrderEnabled();
    }

    public final boolean R() {
        return this.A0 > 0;
    }

    public final void S(int i) {
        if (this.h0 == null) {
            return;
        }
        setScrollState(2);
        this.h0.F0(i);
        awakenScrollBars();
    }

    public final void T() {
        int iB = this.W.B();
        for (int i = 0; i < iB; i++) {
            ((dh3) this.W.A(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = this.T.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            dh3 dh3Var = (dh3) ((g) arrayList.get(i2)).itemView.getLayoutParams();
            if (dh3Var != null) {
                dh3Var.c = true;
            }
        }
    }

    public final void U(int i, int i2, boolean z) {
        int i3 = i + i2;
        int iB = this.W.B();
        for (int i4 = 0; i4 < iB; i4++) {
            g gVarN = N(this.W.A(i4));
            if (gVarN != null && !gVarN.shouldIgnore()) {
                int i5 = gVarN.mPosition;
                mh3 mh3Var = this.Z0;
                if (i5 >= i3) {
                    if (u1) {
                        gVarN.toString();
                    }
                    gVarN.offsetPosition(-i2, z);
                    mh3Var.f = true;
                } else if (i5 >= i) {
                    if (u1) {
                        gVarN.toString();
                    }
                    gVarN.flagRemovedAndOffsetPosition(i - 1, -i2, z);
                    mh3Var.f = true;
                }
            }
        }
        f fVar = this.T;
        ArrayList arrayList = fVar.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g gVar = (g) arrayList.get(size);
            if (gVar != null) {
                int i6 = gVar.mPosition;
                if (i6 >= i3) {
                    if (u1) {
                        gVar.toString();
                    }
                    gVar.offsetPosition(-i2, z);
                } else if (i6 >= i) {
                    gVar.addFlags(8);
                    fVar.h(size);
                }
            }
        }
        requestLayout();
    }

    public final void V() {
        this.A0++;
    }

    public final void W(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.A0 - 1;
        this.A0 = i2;
        if (i2 < 1) {
            if (t1 && i2 < 0) {
                throw new IllegalStateException(t00.n(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
            }
            this.A0 = 0;
            if (z) {
                int i3 = this.u0;
                this.u0 = 0;
                if (i3 != 0 && (accessibilityManager = this.w0) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    AccessibilityEventCompat.setContentChangeTypes(accessibilityEventObtain, i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.n1;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    g gVar = (g) arrayList.get(size);
                    if (gVar.itemView.getParent() == this && !gVar.shouldIgnore() && (i = gVar.mPendingAccessibilityState) != -1) {
                        View view = gVar.itemView;
                        WeakHashMap weakHashMap = zz4.a;
                        view.setImportantForAccessibility(i);
                        gVar.mPendingAccessibilityState = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void X(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.J0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.J0 = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.N0 = x;
            this.L0 = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.O0 = y;
            this.M0 = y;
        }
    }

    public final void Y() {
        if (this.f1 || !this.n0) {
            return;
        }
        WeakHashMap weakHashMap = zz4.a;
        postOnAnimation(this.o1);
        this.f1 = true;
    }

    public final void Z() {
        boolean z;
        boolean z2 = false;
        if (this.y0) {
            i8 i8Var = this.V;
            i8Var.r((ArrayList) i8Var.c);
            i8Var.r((ArrayList) i8Var.d);
            i8Var.a = 0;
            if (this.z0) {
                this.h0.i0();
            }
        }
        if (this.H0 == null || !this.h0.R0()) {
            this.V.d();
        } else {
            this.V.q();
        }
        boolean z3 = this.c1 || this.d1;
        boolean z4 = this.p0 && this.H0 != null && ((z = this.y0) || z3 || this.h0.f) && (!z || this.g0.hasStableIds());
        mh3 mh3Var = this.Z0;
        mh3Var.j = z4;
        if (z4 && z3 && !this.y0 && this.H0 != null && this.h0.R0()) {
            z2 = true;
        }
        mh3Var.k = z2;
    }

    public final void a0(boolean z) {
        this.z0 = z | this.z0;
        this.y0 = true;
        int iB = this.W.B();
        for (int i = 0; i < iB; i++) {
            g gVarN = N(this.W.A(i));
            if (gVarN != null && !gVarN.shouldIgnore()) {
                gVarN.addFlags(6);
            }
        }
        T();
        f fVar = this.T;
        ArrayList arrayList = fVar.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = (g) arrayList.get(i2);
            if (gVar != null) {
                gVar.addFlags(6);
                gVar.addChangePayload(null);
            }
        }
        c cVar = fVar.h.g0;
        if (cVar == null || !cVar.hasStableIds()) {
            fVar.g();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        e eVar = this.h0;
        if (eVar == null || !eVar.Y(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    public final void b0(g gVar, ru0 ru0Var) {
        gVar.setFlags(0, 8192);
        boolean z = this.Z0.h;
        t65 t65Var = this.a0;
        if (z && gVar.isUpdated() && !gVar.isRemoved() && !gVar.shouldIgnore()) {
            ((h72) t65Var.T).e(gVar, K(gVar));
        }
        vv3 vv3Var = (vv3) t65Var.S;
        h05 h05VarA = (h05) vv3Var.getOrDefault(gVar, null);
        if (h05VarA == null) {
            h05VarA = h05.a();
            vv3Var.put(gVar, h05VarA);
        }
        h05VarA.b = ru0Var;
        h05VarA.a |= 4;
    }

    public final int c0(float f, int i) {
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect = this.D0;
        float f2 = 0.0f;
        if (edgeEffect == null || ca6.a(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.F0;
            if (edgeEffect2 != null && ca6.a(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.F0.onRelease();
                } else {
                    float fB = ca6.b(this.F0, width, height);
                    if (ca6.a(this.F0) == 0.0f) {
                        this.F0.onRelease();
                    }
                    f2 = fB;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.D0.onRelease();
            } else {
                float f3 = -ca6.b(this.D0, -width, 1.0f - height);
                if (ca6.a(this.D0) == 0.0f) {
                    this.D0.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getWidth());
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof dh3) && this.h0.g((dh3) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        e eVar = this.h0;
        if (eVar != null && eVar.e()) {
            return this.h0.k(this.Z0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        e eVar = this.h0;
        if (eVar != null && eVar.e()) {
            return this.h0.l(this.Z0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        e eVar = this.h0;
        if (eVar != null && eVar.e()) {
            return this.h0.m(this.Z0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        e eVar = this.h0;
        if (eVar != null && eVar.f()) {
            return this.h0.n(this.Z0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        e eVar = this.h0;
        if (eVar != null && eVar.f()) {
            return this.h0.o(this.Z0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        e eVar = this.h0;
        if (eVar != null && eVar.f()) {
            return this.h0.p(this.Z0);
        }
        return 0;
    }

    public final int d0(float f, int i) {
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect = this.E0;
        float f2 = 0.0f;
        if (edgeEffect == null || ca6.a(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.G0;
            if (edgeEffect2 != null && ca6.a(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.G0.onRelease();
                } else {
                    float fB = ca6.b(this.G0, height, 1.0f - width);
                    if (ca6.a(this.G0) == 0.0f) {
                        this.G0.onRelease();
                    }
                    f2 = fB;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.E0.onRelease();
            } else {
                float f3 = -ca6.b(this.E0, -height, width);
                if (ca6.a(this.E0) == 0.0f) {
                    this.E0.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getHeight());
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.k0;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((bh3) arrayList.get(i)).c(canvas, this);
        }
        EdgeEffect edgeEffect = this.D0;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.b0 ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.D0;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.E0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.b0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.E0;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.F0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.b0 ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.F0;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.G0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.b0) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.G0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.H0 == null || arrayList.size() <= 0 || !this.H0.f()) ? z : true) {
            WeakHashMap weakHashMap = zz4.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.d0;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof dh3) {
            dh3 dh3Var = (dh3) layoutParams;
            if (!dh3Var.c) {
                Rect rect2 = dh3Var.b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.h0.B0(this, view, this.d0, !this.p0, view2 == null);
    }

    public final void f0() {
        VelocityTracker velocityTracker = this.K0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        q0(0);
        EdgeEffect edgeEffect = this.D0;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.D0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.E0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.E0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.F0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.F0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.G0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.G0.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = zz4.a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0167  */
    /* JADX WARN: Code duplicated, block: B:140:0x0197 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:141:0x0198  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        View viewB0;
        int i2;
        byte b;
        boolean z;
        View viewG0 = this.h0.g0(i, view);
        if (viewG0 != null) {
            return viewG0;
        }
        boolean z2 = true;
        boolean z3 = (this.g0 == null || this.h0 == null || R() || this.s0) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        mh3 mh3Var = this.Z0;
        f fVar = this.T;
        if (z3 && (i == 2 || i == 1)) {
            if (this.h0.f()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? 130 : 33) == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z && this.h0.e()) {
                z = focusFinder.findNextFocus(this, view, (this.h0.I() == 1) ^ (i == 2) ? 66 : 17) == null;
            }
            if (z) {
                p();
                if (E(view) != null) {
                    o0();
                    this.h0.b0(view, i, fVar, mh3Var);
                    p0(false);
                }
                return null;
            }
            viewB0 = focusFinder.findNextFocus(this, view, i);
            if (viewB0 == null) {
            }
            if (viewB0 != null) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (z2) {
                return viewB0;
            }
            return super.focusSearch(view, i);
        }
        View viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
        if (viewFindNextFocus == null && z3) {
            p();
            if (E(view) != null) {
                o0();
                viewB0 = this.h0.b0(view, i, fVar, mh3Var);
                p0(false);
            }
            return null;
        }
        viewB0 = viewFindNextFocus;
        if (viewB0 == null && !viewB0.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i);
            }
            e0(viewB0, null);
            return view;
        }
        if (viewB0 != null || viewB0 == this || viewB0 == view) {
            z2 = false;
        } else if (E(viewB0) == null) {
            z2 = false;
        } else if (view != null && E(view) != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.d0;
            rect.set(0, 0, width, height);
            int width2 = viewB0.getWidth();
            int height2 = viewB0.getHeight();
            Rect rect2 = this.e0;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewB0, rect2);
            int i3 = this.h0.I() == 1 ? -1 : 1;
            int i4 = rect.left;
            int i5 = rect2.left;
            if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
                i2 = 1;
            } else {
                int i6 = rect.right;
                int i7 = rect2.right;
                i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
            }
            int i8 = rect.top;
            int i9 = rect2.top;
            if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
                b = 1;
            } else {
                int i10 = rect.bottom;
                int i11 = rect2.bottom;
                b = ((i10 > i11 || i8 >= i11) && i8 > i9) ? (byte) -1 : (byte) 0;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 17) {
                        if (i != 33) {
                            if (i != 66) {
                                if (i != 130) {
                                    StringBuilder sb = new StringBuilder("Invalid direction: ");
                                    sb.append(i);
                                    throw new IllegalArgumentException(t00.n(this, sb));
                                }
                                if (b <= 0) {
                                    z2 = false;
                                }
                            } else if (i2 <= 0) {
                                z2 = false;
                            }
                        } else if (b >= 0) {
                            z2 = false;
                        }
                    } else if (i2 >= 0) {
                        z2 = false;
                    }
                } else if (b <= 0 && (b != 0 || i2 * i3 <= 0)) {
                    z2 = false;
                }
            } else if (b >= 0 && (b != 0 || i2 * i3 >= 0)) {
                z2 = false;
            }
        }
        if (z2) {
            return viewB0;
        }
        return super.focusSearch(view, i);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc A[DONT_INVERT, PHI: r7
  0x00fc: PHI (r7v10 boolean) = (r7v8 boolean), (r7v11 boolean) binds: [B:34:0x00e3, B:32:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:41:0x0106  */
    public final boolean g0(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        p();
        c cVar = this.g0;
        int[] iArr = this.m1;
        if (cVar != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            h0(i, i2, iArr);
            i4 = iArr[0];
            i5 = iArr[1];
            i6 = i - i4;
            i7 = i2 - i5;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.k0.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        w(i4, i5, i6, i7, this.k1, i3, iArr);
        int i8 = iArr[0];
        int i9 = i6 - i8;
        int i10 = iArr[1];
        int i11 = i7 - i10;
        boolean z3 = (i8 == 0 && i10 == 0) ? false : true;
        int i12 = this.N0;
        int[] iArr2 = this.k1;
        int i13 = iArr2[0];
        this.N0 = i12 - i13;
        int i14 = this.O0;
        int i15 = iArr2[1];
        this.O0 = i14 - i15;
        int[] iArr3 = this.l1;
        iArr3[0] = iArr3[0] + i13;
        iArr3[1] = iArr3[1] + i15;
        if (getOverScrollMode() != 2) {
            if (motionEvent == null || (motionEvent.getSource() & 8194) == 8194) {
                z = true;
            } else {
                float x = motionEvent.getX();
                float f = i9;
                float y = motionEvent.getY();
                float f2 = i11;
                if (f < 0.0f) {
                    z();
                    z = true;
                    ca6.b(this.D0, (-f) / getWidth(), 1.0f - (y / getHeight()));
                } else {
                    z = true;
                    if (f > 0.0f) {
                        A();
                        ca6.b(this.F0, f / getWidth(), y / getHeight());
                    } else {
                        z2 = false;
                    }
                    if (f2 < 0.0f) {
                        B();
                        ca6.b(this.E0, (-f2) / getHeight(), x / getWidth());
                    } else if (f2 > 0.0f) {
                        y();
                        ca6.b(this.G0, f2 / getHeight(), 1.0f - (x / getWidth()));
                    } else if (z2 || f != 0.0f || f2 != 0.0f) {
                        WeakHashMap weakHashMap = zz4.a;
                        postInvalidateOnAnimation();
                    }
                    z2 = z;
                    if (z2) {
                        WeakHashMap weakHashMap2 = zz4.a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap weakHashMap3 = zz4.a;
                        postInvalidateOnAnimation();
                    }
                }
                z2 = z;
                if (f2 < 0.0f) {
                    B();
                    ca6.b(this.E0, (-f2) / getHeight(), x / getWidth());
                } else if (f2 > 0.0f) {
                    y();
                    ca6.b(this.G0, f2 / getHeight(), 1.0f - (x / getWidth()));
                } else if (z2) {
                    WeakHashMap weakHashMap4 = zz4.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap5 = zz4.a;
                    postInvalidateOnAnimation();
                }
                z2 = z;
                if (z2) {
                    WeakHashMap weakHashMap6 = zz4.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap7 = zz4.a;
                    postInvalidateOnAnimation();
                }
            }
            n(i, i2);
        } else {
            z = true;
        }
        if (i4 != 0 || i5 != 0) {
            x(i4, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (!z3 && i4 == 0 && i5 == 0) {
            return false;
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        e eVar = this.h0;
        if (eVar != null) {
            return eVar.t();
        }
        throw new IllegalStateException(t00.n(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        e eVar = this.h0;
        if (eVar != null) {
            return eVar.u(getContext(), attributeSet);
        }
        throw new IllegalStateException(t00.n(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public c getAdapter() {
        return this.g0;
    }

    @Override // android.view.View
    public int getBaseline() {
        e eVar = this.h0;
        if (eVar == null) {
            return super.getBaseline();
        }
        eVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        zg3 zg3Var = this.h1;
        return zg3Var == null ? super.getChildDrawingOrder(i, i2) : zg3Var.c(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.b0;
    }

    public rh3 getCompatAccessibilityDelegate() {
        return this.g1;
    }

    public ah3 getEdgeEffectFactory() {
        return this.C0;
    }

    public d getItemAnimator() {
        return this.H0;
    }

    public int getItemDecorationCount() {
        return this.k0.size();
    }

    public e getLayoutManager() {
        return this.h0;
    }

    public int getMaxFlingVelocity() {
        return this.S0;
    }

    public int getMinFlingVelocity() {
        return this.R0;
    }

    public long getNanoTime() {
        if (z1) {
            return System.nanoTime();
        }
        return 0L;
    }

    public eh3 getOnFlingListener() {
        return this.Q0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.V0;
    }

    public hh3 getRecycledViewPool() {
        return this.T.c();
    }

    public int getScrollState() {
        return this.I0;
    }

    public final void h(g gVar) {
        View view = gVar.itemView;
        boolean z = view.getParent() == this;
        this.T.m(M(view));
        if (gVar.isTmpDetached()) {
            this.W.f(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            this.W.d(view, -1, true);
            return;
        }
        kj4 kj4Var = this.W;
        int iIndexOfChild = ((RecyclerView) ((b11) kj4Var.T).S).indexOfChild(view);
        if (iIndexOfChild >= 0) {
            ((c90) kj4Var.U).G(iIndexOfChild);
            kj4Var.C(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void h0(int i, int i2, int[] iArr) {
        g gVar;
        o0();
        V();
        int i3 = wi4.a;
        Trace.beginSection("RV Scroll");
        mh3 mh3Var = this.Z0;
        D(mh3Var);
        f fVar = this.T;
        int iE0 = i != 0 ? this.h0.E0(i, mh3Var, fVar) : 0;
        int iG0 = i2 != 0 ? this.h0.G0(i2, mh3Var, fVar) : 0;
        Trace.endSection();
        kj4 kj4Var = this.W;
        int iX = kj4Var.x();
        for (int i4 = 0; i4 < iX; i4++) {
            View viewW = kj4Var.w(i4);
            g gVarM = M(viewW);
            if (gVarM != null && (gVar = gVarM.mShadowingHolder) != null) {
                View view = gVar.itemView;
                int left = viewW.getLeft();
                int top = viewW.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        W(true);
        p0(false);
        if (iArr != null) {
            iArr[0] = iE0;
            iArr[1] = iG0;
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(bh3 bh3Var) {
        e eVar = this.h0;
        if (eVar != null) {
            eVar.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.k0;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(bh3Var);
        T();
        requestLayout();
    }

    public void i0(int i) {
        if (this.s0) {
            return;
        }
        r0();
        e eVar = this.h0;
        if (eVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            eVar.F0(i);
            awakenScrollBars();
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.n0;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.s0;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void j(fh3 fh3Var) {
        if (this.b1 == null) {
            this.b1 = new ArrayList();
        }
        this.b1.add(fh3Var);
    }

    public final boolean j0(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        float fA = ca6.a(edgeEffect) * i2;
        float fAbs = Math.abs(-i) * 0.35f;
        float f = this.R * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d = w1;
        return ((float) (Math.exp((d / (d - 1.0d)) * dLog) * ((double) f))) < fA;
    }

    public final void k(String str) {
        if (R()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(t00.n(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.B0 > 0) {
            new IllegalStateException(t00.n(this, new StringBuilder("")));
        }
    }

    public void k0(int i, int i2) {
        l0(i, i2);
    }

    public void l0(int i, int i2) {
        m0(i, i2, false);
    }

    public final void m() {
        int iB = this.W.B();
        for (int i = 0; i < iB; i++) {
            g gVarN = N(this.W.A(i));
            if (!gVarN.shouldIgnore()) {
                gVarN.clearOldPosition();
            }
        }
        f fVar = this.T;
        ArrayList arrayList = fVar.a;
        ArrayList arrayList2 = fVar.c;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((g) arrayList2.get(i2)).clearOldPosition();
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((g) arrayList.get(i3)).clearOldPosition();
        }
        ArrayList arrayList3 = fVar.b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ((g) fVar.b.get(i4)).clearOldPosition();
            }
        }
    }

    public final void m0(int i, int i2, boolean z) {
        e eVar = this.h0;
        if (eVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.s0) {
            return;
        }
        if (!eVar.e()) {
            i = 0;
        }
        if (!this.h0.f()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            getScrollingChildHelper().g(i3, 1);
        }
        this.W0.c(i, i2, Integer.MIN_VALUE, null);
    }

    public final void n(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.D0;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.D0.onRelease();
            zIsFinished = this.D0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.F0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.F0.onRelease();
            zIsFinished |= this.F0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.E0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.E0.onRelease();
            zIsFinished |= this.E0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.G0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.G0.onRelease();
            zIsFinished |= this.G0.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = zz4.a;
            postInvalidateOnAnimation();
        }
    }

    public void n0(int i) {
        if (this.s0) {
            return;
        }
        e eVar = this.h0;
        if (eVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            eVar.P0(this, i);
        }
    }

    public final void o0() {
        int i = this.q0 + 1;
        this.q0 = i;
        if (i != 1 || this.s0) {
            return;
        }
        this.r0 = false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.A0 = 0;
        this.n0 = true;
        this.p0 = this.p0 && !isLayoutRequested();
        this.T.e();
        e eVar = this.h0;
        if (eVar != null) {
            eVar.g = true;
            eVar.Z(this);
        }
        this.f1 = false;
        if (z1) {
            ThreadLocal threadLocal = a.V;
            a aVar = (a) threadLocal.get();
            this.X0 = aVar;
            if (aVar == null) {
                a aVar2 = new a();
                aVar2.R = new ArrayList();
                aVar2.U = new ArrayList();
                this.X0 = aVar2;
                WeakHashMap weakHashMap = zz4.a;
                Display display = getDisplay();
                if (isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                a aVar3 = this.X0;
                aVar3.T = (long) (1.0E9f / refreshRate);
                threadLocal.set(aVar3);
            }
            ArrayList arrayList = this.X0.R;
            if (t1 && arrayList.contains(this)) {
                throw new IllegalStateException("RecyclerView already present in worker list!");
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        a aVar;
        super.onDetachedFromWindow();
        d dVar = this.H0;
        if (dVar != null) {
            dVar.e();
        }
        r0();
        int i = 0;
        this.n0 = false;
        e eVar = this.h0;
        if (eVar != null) {
            eVar.g = false;
            eVar.a0(this);
        }
        this.n1.clear();
        removeCallbacks(this.o1);
        this.a0.getClass();
        while (h05.d.c() != null) {
        }
        f fVar = this.T;
        ArrayList arrayList = fVar.c;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            d26.a(((g) arrayList.get(i2)).itemView);
        }
        fVar.f(fVar.h.g0, false);
        while (i < getChildCount()) {
            int i3 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            k83 k83Var = (k83) childAt.getTag(org.clipbox.player.R.id.pooling_container_listener_holder_tag);
            if (k83Var == null) {
                k83Var = new k83();
                childAt.setTag(org.clipbox.player.R.id.pooling_container_listener_holder_tag, k83Var);
            }
            ArrayList arrayList2 = k83Var.a;
            int iU = jc0.u(arrayList2);
            if (-1 < iU) {
                arrayList2.get(iU).getClass();
                throw new ClassCastException();
            }
            i = i3;
        }
        if (!z1 || (aVar = this.X0) == null) {
            return;
        }
        boolean zRemove = aVar.R.remove(this);
        if (t1 && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
        this.X0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.k0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((bh3) arrayList.get(i)).b(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.h0 != null && !this.s0 && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.h0.f() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.h0.e() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & AccessibilityEventCompat.TYPE_WINDOWS_CHANGED) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.h0.f()) {
                    f = -axisValue2;
                } else if (this.h0.e()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f = 0.0f;
                axisValue = 0.0f;
            }
            if (f != 0.0f || axisValue != 0.0f) {
                int i = (int) (axisValue * this.T0);
                int i2 = (int) (f * this.U0);
                e eVar = this.h0;
                if (eVar == null) {
                    Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    return false;
                }
                if (!this.s0) {
                    int[] iArr = this.m1;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean zE = eVar.e();
                    boolean zF = this.h0.f();
                    int i3 = zF ? (zE ? 1 : 0) | 2 : zE ? 1 : 0;
                    float y = motionEvent.getY();
                    float x = motionEvent.getX();
                    int iC0 = i - c0(y, i);
                    int iD0 = i2 - d0(x, i2);
                    getScrollingChildHelper().g(i3, 1);
                    if (v(zE ? iC0 : 0, zF ? iD0 : 0, 1, this.m1, this.k1)) {
                        iC0 -= iArr[0];
                        iD0 -= iArr[1];
                    }
                    g0(zE ? iC0 : 0, zF ? iD0 : 0, motionEvent, 1);
                    a aVar = this.X0;
                    if (aVar != null && (iC0 != 0 || iD0 != 0)) {
                        aVar.a(iC0, this, iD0);
                    }
                    q0(1);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (!this.s0) {
            this.m0 = null;
            if (F(motionEvent)) {
                f0();
                setScrollState(0);
                return true;
            }
            e eVar = this.h0;
            if (eVar != null) {
                boolean zE = eVar.e();
                boolean zF = this.h0.f();
                if (this.K0 == null) {
                    this.K0 = VelocityTracker.obtain();
                }
                this.K0.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    this.J0 = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.N0 = x;
                    this.L0 = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.O0 = y;
                    this.M0 = y;
                    EdgeEffect edgeEffect = this.D0;
                    if (edgeEffect == null || ca6.a(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                        z = false;
                    } else {
                        ca6.b(this.D0, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                        z = true;
                    }
                    EdgeEffect edgeEffect2 = this.F0;
                    boolean z3 = z;
                    if (edgeEffect2 != null) {
                        z3 = z;
                        if (ca6.a(edgeEffect2) != 0.0f) {
                            z3 = z;
                            if (!canScrollHorizontally(1)) {
                                ca6.b(this.F0, 0.0f, motionEvent.getY() / getHeight());
                                z3 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect3 = this.E0;
                    boolean z4 = z3;
                    if (edgeEffect3 != null) {
                        z4 = z3;
                        if (ca6.a(edgeEffect3) != 0.0f) {
                            z4 = z3;
                            if (!canScrollVertically(-1)) {
                                ca6.b(this.E0, 0.0f, motionEvent.getX() / getWidth());
                                z4 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect4 = this.G0;
                    boolean z5 = z4;
                    if (edgeEffect4 != null) {
                        z5 = z4;
                        if (ca6.a(edgeEffect4) != 0.0f) {
                            z5 = z4;
                            if (!canScrollVertically(1)) {
                                ca6.b(this.G0, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                                z5 = true;
                            }
                        }
                    }
                    if (z5 || this.I0 == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        q0(1);
                    }
                    int[] iArr = this.l1;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i = zE;
                    if (zF) {
                        i = (zE ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i, 0);
                } else if (actionMasked == 1) {
                    this.K0.clear();
                    q0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.J0);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.J0 + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.I0 != 1) {
                        int i2 = x2 - this.L0;
                        int i3 = y2 - this.M0;
                        if (!zE || Math.abs(i2) <= this.P0) {
                            z2 = false;
                        } else {
                            this.N0 = x2;
                            z2 = true;
                        }
                        if (zF && Math.abs(i3) > this.P0) {
                            this.O0 = y2;
                            z2 = true;
                        }
                        if (z2) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    f0();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.J0 = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.N0 = x3;
                    this.L0 = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.O0 = y3;
                    this.M0 = y3;
                } else if (actionMasked == 6) {
                    X(motionEvent);
                }
                if (this.I0 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = wi4.a;
        Trace.beginSection("RV OnLayout");
        s();
        Trace.endSection();
        this.p0 = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        e eVar = this.h0;
        if (eVar == null) {
            q(i, i2);
            return;
        }
        boolean zS = eVar.S();
        f fVar = this.T;
        boolean z = false;
        mh3 mh3Var = this.Z0;
        if (zS) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.h0.p0(fVar, mh3Var, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.p1 = z;
            if (z || this.g0 == null) {
                return;
            }
            if (mh3Var.d == 1) {
                t();
            }
            this.h0.I0(i, i2);
            mh3Var.i = true;
            u();
            this.h0.K0(i, i2);
            if (this.h0.N0()) {
                this.h0.I0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                mh3Var.i = true;
                u();
                this.h0.K0(i, i2);
            }
            this.q1 = getMeasuredWidth();
            this.r1 = getMeasuredHeight();
            return;
        }
        if (this.o0) {
            this.h0.p0(fVar, mh3Var, i, i2);
            return;
        }
        if (this.v0) {
            o0();
            V();
            Z();
            W(true);
            if (mh3Var.k) {
                mh3Var.g = true;
            } else {
                this.V.d();
                mh3Var.g = false;
            }
            this.v0 = false;
            p0(false);
        } else if (mh3Var.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        c cVar = this.g0;
        if (cVar != null) {
            mh3Var.e = cVar.getItemCount();
        } else {
            mh3Var.e = 0;
        }
        o0();
        this.h0.p0(fVar, mh3Var, i, i2);
        p0(false);
        mh3Var.g = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (R()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof jh3)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        jh3 jh3Var = (jh3) parcelable;
        this.U = jh3Var;
        super.onRestoreInstanceState(jh3Var.R);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        jh3 jh3Var = new jh3(super.onSaveInstanceState());
        jh3 jh3Var2 = this.U;
        if (jh3Var2 != null) {
            jh3Var.T = jh3Var2.T;
            return jh3Var;
        }
        e eVar = this.h0;
        if (eVar != null) {
            jh3Var.T = eVar.s0();
            return jh3Var;
        }
        jh3Var.T = null;
        return jh3Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.G0 = null;
        this.E0 = null;
        this.F0 = null;
        this.D0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:180:0x0348  */
    /* JADX WARN: Code duplicated, block: B:198:0x038a  */
    /* JADX WARN: Code duplicated, block: B:237:0x0412  */
    /* JADX WARN: Code duplicated, block: B:300:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:302:0x04de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:303:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:304:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f8 A[PHI: r1
  0x01f8: PHI (r1v61 int) = (r1v45 int), (r1v65 int) binds: [B:90:0x01e1, B:94:0x01f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x03ac, code lost:
    
        if (r3 == 0) goto L306;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v34, types: [androidx.recyclerview.widget.e] */
    /* JADX WARN: Type inference failed for: r1v17, types: [zp2] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r2v4, types: [zp2] */
    /* JADX WARN: Type inference failed for: r3v16, types: [nw2] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v20, types: [int] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instruction units count: 1342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        if (!this.p0 || this.y0) {
            int i = wi4.a;
            Trace.beginSection("RV FullInvalidate");
            s();
            Trace.endSection();
            return;
        }
        i8 i8Var = this.V;
        if (i8Var.k()) {
            int i2 = i8Var.a;
            if ((i2 & 4) == 0 || (i2 & 11) != 0) {
                if (i8Var.k()) {
                    int i3 = wi4.a;
                    Trace.beginSection("RV FullInvalidate");
                    s();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = wi4.a;
            Trace.beginSection("RV PartialInvalidate");
            o0();
            V();
            i8Var.q();
            if (!this.r0) {
                kj4 kj4Var = this.W;
                int iX = kj4Var.x();
                for (int i5 = 0; i5 < iX; i5++) {
                    g gVarN = N(kj4Var.w(i5));
                    if (gVarN != null && !gVarN.shouldIgnore() && gVarN.isUpdated()) {
                        s();
                    }
                }
                i8Var.c();
            }
            p0(true);
            W(true);
            Trace.endSection();
        }
    }

    public final void p0(boolean z) {
        if (this.q0 < 1) {
            if (t1) {
                throw new IllegalStateException(t00.n(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
            this.q0 = 1;
        }
        if (!z && !this.s0) {
            this.r0 = false;
        }
        if (this.q0 == 1) {
            if (z && this.r0 && !this.s0 && this.h0 != null && this.g0 != null) {
                s();
            }
            if (!this.s0) {
                this.r0 = false;
            }
        }
        this.q0--;
    }

    public final void q(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = zz4.a;
        setMeasuredDimension(e.h(i, paddingRight, getMinimumWidth()), e.h(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void q0(int i) {
        getScrollingChildHelper().h(i);
    }

    public final void r(View view) {
        g gVarN = N(view);
        c cVar = this.g0;
        if (cVar != null && gVarN != null) {
            cVar.onViewDetachedFromWindow(gVarN);
        }
        ArrayList arrayList = this.x0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((s05) this.x0.get(size)).getClass();
            }
        }
    }

    public final void r0() {
        o32 o32Var;
        setScrollState(0);
        ph3 ph3Var = this.W0;
        ph3Var.X.removeCallbacks(ph3Var);
        ph3Var.T.abortAnimation();
        e eVar = this.h0;
        if (eVar == null || (o32Var = eVar.e) == null) {
            return;
        }
        o32Var.j();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        g gVarN = N(view);
        if (gVarN != null) {
            if (gVarN.isTmpDetached()) {
                gVarN.clearTmpDetachFlag();
            } else if (!gVarN.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(gVarN);
                throw new IllegalArgumentException(t00.n(this, sb));
            }
        } else if (t1) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            throw new IllegalArgumentException(t00.n(this, sb2));
        }
        view.clearAnimation();
        r(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (!this.h0.q0(this, view, view2) && view2 != null) {
            e0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.h0.A0(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.l0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((d91) arrayList.get(i)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.q0 != 0 || this.s0) {
            this.r0 = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:165:0x034f  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:189:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:195:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:197:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:199:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:202:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:205:0x03db  */
    /* JADX WARN: Code duplicated, block: B:208:0x03e6 A[LOOP:4: B:201:0x03d2->B:208:0x03e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:211:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:214:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:217:0x0405 A[LOOP:5: B:210:0x03f1->B:217:0x0405, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:219:0x040a  */
    /* JADX WARN: Code duplicated, block: B:249:0x03e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x03e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x03e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x0408 A[EDGE_INSN: B:253:0x0408->B:218:0x0408 BREAK  A[LOOP:5: B:210:0x03f1->B:217:0x0405], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0402 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [androidx.recyclerview.widget.g] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [int] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void s() {
        boolean z;
        ?? r11;
        int i;
        int iB;
        int i2;
        int iMin;
        g gVarI;
        g gVarI2;
        int i3;
        View viewFindViewById;
        ru0 ru0Var;
        ?? r3;
        boolean zG;
        boolean z2;
        if (this.g0 == null) {
            return;
        }
        if (this.h0 == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        mh3 mh3Var = this.Z0;
        boolean z3 = false;
        mh3Var.i = false;
        boolean z4 = true;
        boolean z5 = this.p1 && !(this.q1 == getWidth() && this.r1 == getHeight());
        this.q1 = 0;
        this.r1 = 0;
        this.p1 = false;
        if (mh3Var.d == 1) {
            t();
            this.h0.H0(this);
            u();
        } else {
            i8 i8Var = this.V;
            if ((((ArrayList) i8Var.d).isEmpty() || ((ArrayList) i8Var.c).isEmpty()) && !z5 && this.h0.n == getWidth() && this.h0.o == getHeight()) {
                this.h0.H0(this);
            } else {
                this.h0.H0(this);
                u();
            }
        }
        mh3Var.a(4);
        o0();
        V();
        mh3Var.d = 1;
        boolean z6 = mh3Var.j;
        View view = null;
        Long l = null;
        f fVar = this.T;
        t65 t65Var = this.a0;
        if (z6) {
            int iX = this.W.x() - 1;
            while (iX >= 0) {
                g gVarN = N(this.W.w(iX));
                if (gVarN.shouldIgnore()) {
                    z2 = z4;
                } else {
                    long jK = K(gVarN);
                    this.H0.getClass();
                    ru0 ru0Var2 = new ru0();
                    ru0Var2.b(gVarN);
                    h72 h72Var = (h72) t65Var.T;
                    vv3 vv3Var = (vv3) t65Var.S;
                    g gVar = (g) h72Var.c(jK, l);
                    if (gVar == null || gVar.shouldIgnore()) {
                        z2 = z4;
                        t65Var.f(gVarN, ru0Var2);
                    } else {
                        z2 = z4;
                        h05 h05Var = (h05) vv3Var.getOrDefault(gVar, l);
                        boolean z7 = (h05Var == null || (h05Var.a & 1) == 0) ? false : z2;
                        h05 h05Var2 = (h05) vv3Var.getOrDefault(gVarN, l);
                        boolean z8 = (h05Var2 == null || (h05Var2.a & 1) == 0) ? false : z2;
                        if (z7 && gVar == gVarN) {
                            t65Var.f(gVarN, ru0Var2);
                        } else {
                            ru0 ru0VarN = t65Var.n(gVar, 4);
                            t65Var.f(gVarN, ru0Var2);
                            ru0 ru0VarN2 = t65Var.n(gVarN, 8);
                            if (ru0VarN == null) {
                                int iX2 = this.W.x();
                                for (int i4 = 0; i4 < iX2; i4++) {
                                    g gVarN2 = N(this.W.w(i4));
                                    if (gVarN2 != gVarN && K(gVarN2) == jK) {
                                        c cVar = this.g0;
                                        if (cVar == null || !cVar.hasStableIds()) {
                                            StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb.append(gVarN2);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(gVarN);
                                            throw new IllegalStateException(t00.n(this, sb));
                                        }
                                        StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb2.append(gVarN2);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(gVarN);
                                        throw new IllegalStateException(t00.n(this, sb2));
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + gVar + " cannot be found but it is necessary for " + gVarN + C());
                            } else {
                                gVar.setIsRecyclable(false);
                                if (z7) {
                                    h(gVar);
                                }
                                if (gVar != gVarN) {
                                    if (z8) {
                                        h(gVarN);
                                    }
                                    gVar.mShadowedHolder = gVarN;
                                    h(gVar);
                                    fVar.m(gVar);
                                    gVarN.setIsRecyclable(false);
                                    gVarN.mShadowingHolder = gVar;
                                }
                                if (this.H0.a(gVar, gVarN, ru0VarN, ru0VarN2)) {
                                    Y();
                                }
                            }
                        }
                    }
                }
                iX--;
                z4 = z2;
                l = null;
            }
            z = z4;
            vv3 vv3Var2 = (vv3) t65Var.S;
            int i5 = vv3Var2.T - 1;
            while (i5 >= 0) {
                g gVar2 = (g) vv3Var2.j(i5);
                h05 h05Var3 = (h05) vv3Var2.l(i5);
                int i6 = h05Var3.a;
                int i7 = i6 & 3;
                qd1 qd1Var = this.s1;
                if (i7 == 3) {
                    RecyclerView recyclerView = (RecyclerView) qd1Var.S;
                    recyclerView.h0.x0(gVar2.itemView, recyclerView.T);
                    r3 = z3;
                } else if ((i6 & 1) != 0) {
                    ru0 ru0Var3 = h05Var3.b;
                    if (ru0Var3 == null) {
                        RecyclerView recyclerView2 = (RecyclerView) qd1Var.S;
                        recyclerView2.h0.x0(gVar2.itemView, recyclerView2.T);
                        r3 = z3;
                    } else {
                        qd1Var.d0(gVar2, ru0Var3, h05Var3.c);
                        r3 = z3;
                    }
                } else if ((i6 & 14) == 14) {
                    qd1Var.c0(gVar2, h05Var3.b, h05Var3.c);
                    r3 = z3;
                } else {
                    if ((i6 & 12) == 12) {
                        ru0 ru0Var4 = h05Var3.b;
                        ru0 ru0Var5 = h05Var3.c;
                        qd1Var.getClass();
                        gVar2.setIsRecyclable(z3);
                        RecyclerView recyclerView3 = (RecyclerView) qd1Var.S;
                        if (!recyclerView3.y0) {
                            gr0 gr0Var = (gr0) recyclerView3.H0;
                            gr0Var.getClass();
                            int i8 = ru0Var4.a;
                            int i9 = ru0Var5.a;
                            if (i8 == i9 && ru0Var4.b == ru0Var5.b) {
                                gr0Var.c(gVar2);
                                zG = false;
                            } else {
                                zG = gr0Var.g(gVar2, i8, ru0Var4.b, i9, ru0Var5.b);
                            }
                            if (zG) {
                                recyclerView3.Y();
                            }
                        } else if (recyclerView3.H0.a(gVar2, gVar2, ru0Var4, ru0Var5)) {
                            recyclerView3.Y();
                        }
                        r3 = 0;
                    } else {
                        if ((i6 & 4) != 0) {
                            ru0Var = null;
                            qd1Var.d0(gVar2, h05Var3.b, null);
                        } else {
                            ru0Var = null;
                            if ((i6 & 8) != 0) {
                                qd1Var.c0(gVar2, h05Var3.b, h05Var3.c);
                            }
                        }
                        r3 = 0;
                    }
                    h05Var3.a = r3;
                    h05Var3.b = ru0Var;
                    h05Var3.c = ru0Var;
                    h05.d.a(h05Var3);
                    i5--;
                    z3 = false;
                }
                ru0Var = null;
                h05Var3.a = r3;
                h05Var3.b = ru0Var;
                h05Var3.c = ru0Var;
                h05.d.a(h05Var3);
                i5--;
                z3 = false;
            }
            view = null;
        } else {
            z = true;
        }
        this.h0.w0(fVar);
        mh3Var.b = mh3Var.e;
        this.y0 = false;
        this.z0 = false;
        mh3Var.j = false;
        mh3Var.k = false;
        this.h0.f = false;
        ArrayList arrayList = fVar.b;
        if (arrayList != null) {
            arrayList.clear();
        }
        e eVar = this.h0;
        if (eVar.k) {
            eVar.j = 0;
            eVar.k = false;
            fVar.n();
        }
        this.h0.o0(mh3Var);
        boolean z9 = z;
        W(z9);
        p0(false);
        ((vv3) t65Var.S).clear();
        ((h72) t65Var.T).a();
        int[] iArr = this.i1;
        int i10 = iArr[0];
        int i11 = iArr[z9 ? 1 : 0];
        G(iArr);
        if ((iArr[0] == i10 && iArr[z9 ? 1 : 0] == i11) ? false : true) {
            x(0, 0);
        }
        if (this.V0 && this.g0 != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                if (mh3Var.m == -1) {
                    r11 = view;
                } else {
                    r11 = view;
                }
                if (r11 != 0) {
                    if (this.W.x() > 0) {
                        int i12 = mh3Var.l;
                        if (i12 != -1) {
                        }
                        iB = mh3Var.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                gVarI2 = I(i2);
                                if (gVarI2 != null) {
                                    if (gVarI2.itemView.hasFocusable()) {
                                        view = gVarI2.itemView;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            for (iMin = Math.min(iB, i) - 1; iMin >= 0; iMin--) {
                                gVarI = I(iMin);
                                if (gVarI == null) {
                                    break;
                                    break;
                                } else {
                                    if (gVarI.itemView.hasFocusable()) {
                                        view = gVarI.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (((ArrayList) this.W.V).contains(r11.itemView)) {
                    if (this.W.x() > 0) {
                        int i13 = mh3Var.l;
                        if (i13 != -1) {
                        }
                        iB = mh3Var.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                gVarI2 = I(i2);
                                if (gVarI2 != null) {
                                    if (gVarI2.itemView.hasFocusable()) {
                                        view = gVarI2.itemView;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                gVarI = I(iMin);
                                if (gVarI == null) {
                                    break;
                                    break;
                                } else {
                                    if (gVarI.itemView.hasFocusable()) {
                                        view = gVarI.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (this.W.x() > 0) {
                    int i14 = mh3Var.l;
                    if (i14 != -1) {
                    }
                    iB = mh3Var.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            gVarI2 = I(i2);
                            if (gVarI2 != null) {
                                if (gVarI2.itemView.hasFocusable()) {
                                    view = gVarI2.itemView;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            gVarI = I(iMin);
                            if (gVarI == null) {
                                break;
                                break;
                            } else {
                                if (gVarI.itemView.hasFocusable()) {
                                    view = gVarI.itemView;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (view != null) {
                    i3 = mh3Var.n;
                    if (i3 != -1) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            } else if (((ArrayList) this.W.V).contains(getFocusedChild())) {
                if (mh3Var.m == -1 && this.g0.hasStableIds()) {
                    long j = mh3Var.m;
                    c cVar2 = this.g0;
                    if (cVar2 == null || !cVar2.hasStableIds()) {
                        r11 = view;
                    } else {
                        int iB2 = this.W.B();
                        int i15 = 0;
                        r11 = view;
                        while (i15 < iB2) {
                            g gVarN3 = N(this.W.A(i15));
                            if (gVarN3 != null && !gVarN3.isRemoved() && gVarN3.getItemId() == j) {
                                if (!((ArrayList) this.W.V).contains(gVarN3.itemView)) {
                                    r11 = gVarN3;
                                    break;
                                }
                                r11 = gVarN3;
                            }
                            i15++;
                            r11 = r11;
                        }
                    }
                } else {
                    r11 = view;
                }
                if (r11 != 0) {
                    if (this.W.x() > 0) {
                        int i16 = mh3Var.l;
                        if (i16 != -1) {
                        }
                        iB = mh3Var.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                gVarI2 = I(i2);
                                if (gVarI2 != null) {
                                    if (gVarI2.itemView.hasFocusable()) {
                                        view = gVarI2.itemView;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                gVarI = I(iMin);
                                if (gVarI == null) {
                                    break;
                                    break;
                                } else {
                                    if (gVarI.itemView.hasFocusable()) {
                                        view = gVarI.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (((ArrayList) this.W.V).contains(r11.itemView) && r11.itemView.hasFocusable()) {
                    view = r11.itemView;
                } else if (this.W.x() > 0) {
                    int i17 = mh3Var.l;
                    i = i17 != -1 ? i17 : 0;
                    iB = mh3Var.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            gVarI2 = I(i2);
                            if (gVarI2 != null) {
                                if (gVarI2.itemView.hasFocusable()) {
                                    view = gVarI2.itemView;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            gVarI = I(iMin);
                            if (gVarI == null) {
                                break;
                            }
                            if (gVarI.itemView.hasFocusable()) {
                                view = gVarI.itemView;
                                break;
                            }
                        }
                    }
                }
                if (view != null) {
                    i3 = mh3Var.n;
                    if (i3 != -1 && (viewFindViewById = view.findViewById(i3)) != null && viewFindViewById.isFocusable()) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            }
        }
        mh3Var.m = -1L;
        mh3Var.l = -1;
        mh3Var.n = -1;
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        e eVar = this.h0;
        if (eVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.s0) {
            return;
        }
        boolean zE = eVar.e();
        boolean zF = this.h0.f();
        if (zE || zF) {
            if (!zE) {
                i = 0;
            }
            if (!zF) {
                i2 = 0;
            }
            g0(i, i2, null, 0);
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!R()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? AccessibilityEventCompat.getContentChangeTypes(accessibilityEvent) : 0;
            this.u0 |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(rh3 rh3Var) {
        this.g1 = rh3Var;
        zz4.m(this, rh3Var);
    }

    public void setAdapter(c cVar) {
        setLayoutFrozen(false);
        c cVar2 = this.g0;
        cw cwVar = this.S;
        if (cVar2 != null) {
            cVar2.unregisterAdapterDataObserver(cwVar);
            this.g0.onDetachedFromRecyclerView(this);
        }
        d dVar = this.H0;
        if (dVar != null) {
            dVar.e();
        }
        e eVar = this.h0;
        f fVar = this.T;
        if (eVar != null) {
            eVar.v0(fVar);
            this.h0.w0(fVar);
        }
        fVar.a.clear();
        fVar.g();
        i8 i8Var = this.V;
        i8Var.r((ArrayList) i8Var.c);
        i8Var.r((ArrayList) i8Var.d);
        i8Var.a = 0;
        c cVar3 = this.g0;
        this.g0 = cVar;
        if (cVar != null) {
            cVar.registerAdapterDataObserver(cwVar);
            cVar.onAttachedToRecyclerView(this);
        }
        e eVar2 = this.h0;
        if (eVar2 != null) {
            eVar2.X(cVar3);
        }
        c cVar4 = this.g0;
        fVar.a.clear();
        fVar.g();
        fVar.f(cVar3, true);
        hh3 hh3VarC = fVar.c();
        if (cVar3 != null) {
            hh3VarC.b--;
        }
        if (hh3VarC.b == 0) {
            SparseArray sparseArray = hh3VarC.a;
            for (int i = 0; i < sparseArray.size(); i++) {
                gh3 gh3Var = (gh3) sparseArray.valueAt(i);
                ArrayList arrayList = gh3Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    d26.a(((g) obj).itemView);
                }
                gh3Var.a.clear();
            }
        }
        if (cVar4 != null) {
            hh3VarC.b++;
        }
        fVar.e();
        this.Z0.f = true;
        a0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(zg3 zg3Var) {
        if (zg3Var == this.h1) {
            return;
        }
        this.h1 = zg3Var;
        setChildrenDrawingOrderEnabled(zg3Var != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.b0) {
            this.G0 = null;
            this.E0 = null;
            this.F0 = null;
            this.D0 = null;
        }
        this.b0 = z;
        super.setClipToPadding(z);
        if (this.p0) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(ah3 ah3Var) {
        ah3Var.getClass();
        this.C0 = ah3Var;
        this.G0 = null;
        this.E0 = null;
        this.F0 = null;
        this.D0 = null;
    }

    public void setHasFixedSize(boolean z) {
        this.o0 = z;
    }

    public void setItemAnimator(d dVar) {
        d dVar2 = this.H0;
        if (dVar2 != null) {
            dVar2.e();
            this.H0.a = null;
        }
        this.H0 = dVar;
        if (dVar != null) {
            dVar.a = this.e1;
        }
    }

    public void setItemViewCacheSize(int i) {
        f fVar = this.T;
        fVar.e = i;
        fVar.n();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(e eVar) {
        if (eVar == this.h0) {
            return;
        }
        r0();
        e eVar2 = this.h0;
        f fVar = this.T;
        if (eVar2 != null) {
            d dVar = this.H0;
            if (dVar != null) {
                dVar.e();
            }
            this.h0.v0(fVar);
            this.h0.w0(fVar);
            fVar.a.clear();
            fVar.g();
            if (this.n0) {
                e eVar3 = this.h0;
                eVar3.g = false;
                eVar3.a0(this);
            }
            this.h0.L0(null);
            this.h0 = null;
        } else {
            fVar.a.clear();
            fVar.g();
        }
        kj4 kj4Var = this.W;
        RecyclerView recyclerView = (RecyclerView) ((b11) kj4Var.T).S;
        ((c90) kj4Var.U).F();
        ArrayList arrayList = (ArrayList) kj4Var.V;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g gVarN = N((View) arrayList.get(size));
            if (gVarN != null) {
                gVarN.onLeftHiddenState(recyclerView);
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.r(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.h0 = eVar;
        if (eVar != null) {
            if (eVar.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(eVar);
                sb.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(t00.n(eVar.b, sb));
            }
            eVar.L0(this);
            if (this.n0) {
                e eVar4 = this.h0;
                eVar4.g = true;
                eVar4.Z(this);
            }
        }
        fVar.n();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        zp2 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = zz4.a;
            nz4.z(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(eh3 eh3Var) {
        this.Q0 = eh3Var;
    }

    @Deprecated
    public void setOnScrollListener(fh3 fh3Var) {
        this.a1 = fh3Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.V0 = z;
    }

    public void setRecycledViewPool(hh3 hh3Var) {
        f fVar = this.T;
        RecyclerView recyclerView = fVar.h;
        fVar.f(recyclerView.g0, false);
        hh3 hh3Var2 = fVar.g;
        if (hh3Var2 != null) {
            hh3Var2.b--;
        }
        fVar.g = hh3Var;
        if (hh3Var != null && recyclerView.getAdapter() != null) {
            fVar.g.b++;
        }
        fVar.e();
    }

    @Deprecated
    public void setRecyclerListener(ih3 ih3Var) {
        this.i0 = ih3Var;
    }

    public void setScrollState(int i) {
        o32 o32Var;
        if (i == this.I0) {
            return;
        }
        if (u1) {
            new Exception();
        }
        this.I0 = i;
        if (i != 2) {
            ph3 ph3Var = this.W0;
            ph3Var.X.removeCallbacks(ph3Var);
            ph3Var.T.abortAnimation();
            e eVar = this.h0;
            if (eVar != null && (o32Var = eVar.e) != null) {
                o32Var.j();
            }
        }
        e eVar2 = this.h0;
        if (eVar2 != null) {
            eVar2.t0(i);
        }
        fh3 fh3Var = this.a1;
        if (fh3Var != null) {
            fh3Var.a(this, i);
        }
        ArrayList arrayList = this.b1;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((fh3) this.b1.get(size)).a(this, i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 1) {
            this.P0 = viewConfiguration.getScaledTouchSlop();
        } else {
            this.P0 = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public void setViewCacheExtension(oh3 oh3Var) {
        this.T.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.s0) {
            k("Do not suppressLayout in layout or scroll");
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.s0 = true;
                this.t0 = true;
                r0();
                return;
            }
            this.s0 = false;
            if (this.r0 && this.h0 != null && this.g0 != null) {
                requestLayout();
            }
            this.r0 = false;
        }
    }

    public final void t() {
        View viewE;
        h05 h05Var;
        mh3 mh3Var = this.Z0;
        mh3Var.a(1);
        D(mh3Var);
        mh3Var.i = false;
        o0();
        t65 t65Var = this.a0;
        vv3 vv3Var = (vv3) t65Var.S;
        vv3 vv3Var2 = (vv3) t65Var.S;
        vv3Var.clear();
        h72 h72Var = (h72) t65Var.T;
        h72Var.a();
        V();
        Z();
        View focusedChild = (this.V0 && hasFocus() && this.g0 != null) ? getFocusedChild() : null;
        g gVarM = (focusedChild == null || (viewE = E(focusedChild)) == null) ? null : M(viewE);
        if (gVarM == null) {
            mh3Var.m = -1L;
            mh3Var.l = -1;
            mh3Var.n = -1;
        } else {
            mh3Var.m = this.g0.hasStableIds() ? gVarM.getItemId() : -1L;
            mh3Var.l = this.y0 ? -1 : gVarM.isRemoved() ? gVarM.mOldPosition : gVarM.getAbsoluteAdapterPosition();
            View focusedChild2 = gVarM.itemView;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            mh3Var.n = id;
        }
        mh3Var.h = mh3Var.j && this.d1;
        this.d1 = false;
        this.c1 = false;
        mh3Var.g = mh3Var.k;
        mh3Var.e = this.g0.getItemCount();
        G(this.i1);
        if (mh3Var.j) {
            int iX = this.W.x();
            for (int i = 0; i < iX; i++) {
                g gVarN = N(this.W.w(i));
                if (!gVarN.shouldIgnore() && (!gVarN.isInvalid() || this.g0.hasStableIds())) {
                    d dVar = this.H0;
                    d.b(gVarN);
                    gVarN.getUnmodifiedPayloads();
                    dVar.getClass();
                    ru0 ru0Var = new ru0();
                    ru0Var.b(gVarN);
                    h05 h05VarA = (h05) vv3Var2.getOrDefault(gVarN, null);
                    if (h05VarA == null) {
                        h05VarA = h05.a();
                        vv3Var2.put(gVarN, h05VarA);
                    }
                    h05VarA.b = ru0Var;
                    h05VarA.a |= 4;
                    if (mh3Var.h && gVarN.isUpdated() && !gVarN.isRemoved() && !gVarN.shouldIgnore() && !gVarN.isInvalid()) {
                        h72Var.e(gVarN, K(gVarN));
                    }
                }
            }
        }
        if (mh3Var.k) {
            int iB = this.W.B();
            for (int i2 = 0; i2 < iB; i2++) {
                g gVarN2 = N(this.W.A(i2));
                if (t1 && gVarN2.mPosition == -1 && !gVarN2.isRemoved()) {
                    throw new IllegalStateException(t00.n(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
                }
                if (!gVarN2.shouldIgnore()) {
                    gVarN2.saveOldPosition();
                }
            }
            boolean z = mh3Var.f;
            mh3Var.f = false;
            this.h0.n0(this.T, mh3Var);
            mh3Var.f = z;
            for (int i3 = 0; i3 < this.W.x(); i3++) {
                g gVarN3 = N(this.W.w(i3));
                if (!gVarN3.shouldIgnore() && ((h05Var = (h05) vv3Var2.getOrDefault(gVarN3, null)) == null || (h05Var.a & 4) == 0)) {
                    d.b(gVarN3);
                    boolean zHasAnyOfTheFlags = gVarN3.hasAnyOfTheFlags(8192);
                    d dVar2 = this.H0;
                    gVarN3.getUnmodifiedPayloads();
                    dVar2.getClass();
                    ru0 ru0Var2 = new ru0();
                    ru0Var2.b(gVarN3);
                    if (zHasAnyOfTheFlags) {
                        b0(gVarN3, ru0Var2);
                    } else {
                        h05 h05VarA2 = (h05) vv3Var2.getOrDefault(gVarN3, null);
                        if (h05VarA2 == null) {
                            h05VarA2 = h05.a();
                            vv3Var2.put(gVarN3, h05VarA2);
                        }
                        h05VarA2.a |= 2;
                        h05VarA2.b = ru0Var2;
                    }
                }
            }
            m();
        } else {
            m();
        }
        W(true);
        p0(false);
        mh3Var.d = 2;
    }

    public final void u() {
        o0();
        V();
        mh3 mh3Var = this.Z0;
        mh3Var.a(6);
        this.V.d();
        mh3Var.e = this.g0.getItemCount();
        mh3Var.c = 0;
        if (this.U != null && this.g0.canRestoreState()) {
            Parcelable parcelable = this.U.T;
            if (parcelable != null) {
                this.h0.r0(parcelable);
            }
            this.U = null;
        }
        mh3Var.g = false;
        this.h0.n0(this.T, mh3Var);
        mh3Var.f = false;
        mh3Var.j = mh3Var.j && this.H0 != null;
        mh3Var.d = 4;
        W(true);
        p0(false);
    }

    public final boolean v(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    public final void w(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final void x(int i, int i2) {
        this.B0++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        fh3 fh3Var = this.a1;
        if (fh3Var != null) {
            fh3Var.b(i, this, i2);
        }
        ArrayList arrayList = this.b1;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((fh3) this.b1.get(size)).b(i, this, i2);
            }
        }
        this.B0--;
    }

    public final void y() {
        if (this.G0 != null) {
            return;
        }
        ((nh3) this.C0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.G0 = edgeEffect;
        if (this.b0) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void z() {
        if (this.D0 != null) {
            return;
        }
        ((nh3) this.C0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.D0 = edgeEffect;
        if (this.b0) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        float fA;
        int i2;
        Constructor constructor;
        super(context, attributeSet, i);
        int i3 = 1;
        this.S = new cw(this, i3);
        this.T = new f(this);
        this.a0 = new t65(17);
        this.c0 = new ug3(this, 0);
        this.d0 = new Rect();
        this.e0 = new Rect();
        this.f0 = new RectF();
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.q0 = 0;
        this.y0 = false;
        this.z0 = false;
        this.A0 = 0;
        this.B0 = 0;
        this.C0 = C1;
        gr0 gr0Var = new gr0();
        Object[] objArr = null;
        gr0Var.a = null;
        gr0Var.b = new ArrayList();
        gr0Var.c = 120L;
        gr0Var.d = 120L;
        gr0Var.e = 250L;
        gr0Var.f = 250L;
        gr0Var.g = true;
        gr0Var.h = new ArrayList();
        gr0Var.i = new ArrayList();
        gr0Var.j = new ArrayList();
        gr0Var.k = new ArrayList();
        gr0Var.l = new ArrayList();
        gr0Var.m = new ArrayList();
        gr0Var.n = new ArrayList();
        gr0Var.o = new ArrayList();
        gr0Var.p = new ArrayList();
        gr0Var.q = new ArrayList();
        gr0Var.r = new ArrayList();
        this.H0 = gr0Var;
        this.I0 = 0;
        this.J0 = -1;
        this.T0 = Float.MIN_VALUE;
        this.U0 = Float.MIN_VALUE;
        this.V0 = true;
        this.W0 = new ph3(this);
        this.Y0 = z1 ? new oa0() : null;
        mh3 mh3Var = new mh3();
        mh3Var.a = -1;
        mh3Var.b = 0;
        mh3Var.c = 0;
        mh3Var.d = 1;
        mh3Var.e = 0;
        mh3Var.f = false;
        mh3Var.g = false;
        mh3Var.h = false;
        mh3Var.i = false;
        mh3Var.j = false;
        mh3Var.k = false;
        this.Z0 = mh3Var;
        this.c1 = false;
        this.d1 = false;
        ze1 ze1Var = new ze1(this, 15);
        this.e1 = ze1Var;
        this.f1 = false;
        this.i1 = new int[2];
        this.k1 = new int[2];
        this.l1 = new int[2];
        this.m1 = new int[2];
        this.n1 = new ArrayList();
        this.o1 = new ug3(this, i3);
        this.q1 = 0;
        this.r1 = 0;
        int i4 = 23;
        this.s1 = new qd1(this, i4);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.P0 = viewConfiguration.getScaledTouchSlop();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            Method method = d05.a;
            fA = a05.a(viewConfiguration);
        } else {
            fA = d05.a(viewConfiguration, context);
        }
        this.T0 = fA;
        this.U0 = i5 >= 26 ? a05.b(viewConfiguration) : d05.a(viewConfiguration, context);
        this.R0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.S0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.R = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.H0.a = ze1Var;
        this.V = new i8(new b(this));
        this.W = new kj4(new b11(this, i4));
        WeakHashMap weakHashMap = zz4.a;
        if ((i5 >= 26 ? qz4.c(this) : 0) == 0 && i5 >= 26) {
            qz4.m(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.w0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new rh3(this));
        int[] iArr = we3.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        zz4.l(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.b0 = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException(t00.n(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
            }
            Resources resources = getContext().getResources();
            i2 = 4;
            new d91(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(org.clipbox.player.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(org.clipbox.player.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(org.clipbox.player.R.dimen.fastscroll_margin));
        } else {
            i2 = 4;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(e.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(A1);
                        Object[] objArr2 = new Object[i2];
                        objArr2[0] = context;
                        objArr2[i3] = attributeSet;
                        objArr2[2] = Integer.valueOf(i);
                        objArr2[3] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e2);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((e) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e3);
                } catch (ClassNotFoundException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e4);
                } catch (IllegalAccessException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e5);
                } catch (InstantiationException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e6);
                } catch (InvocationTargetException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e7);
                }
            }
        }
        int[] iArr2 = v1;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        zz4.l(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
        setTag(org.clipbox.player.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        e eVar = this.h0;
        if (eVar != null) {
            return eVar.v(layoutParams);
        }
        throw new IllegalStateException(t00.n(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
    }
}

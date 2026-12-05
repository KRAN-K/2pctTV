package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import defpackage.a4;
import defpackage.aq2;
import defpackage.b4;
import defpackage.bq2;
import defpackage.bv1;
import defpackage.ei4;
import defpackage.g15;
import defpackage.g55;
import defpackage.h55;
import defpackage.i55;
import defpackage.j55;
import defpackage.k4;
import defpackage.l26;
import defpackage.li4;
import defpackage.lo0;
import defpackage.lz4;
import defpackage.mo0;
import defpackage.nz4;
import defpackage.p55;
import defpackage.pk2;
import defpackage.r55;
import defpackage.ru0;
import defpackage.x3;
import defpackage.x45;
import defpackage.y3;
import defpackage.z3;
import defpackage.zj2;
import defpackage.zz4;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements lo0, aq2, bq2 {
    public static final int[] w0 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final r55 x0;
    public static final Rect y0;
    public int R;
    public int S;
    public ContentFrameLayout T;
    public ActionBarContainer U;
    public mo0 V;
    public Drawable W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public int e0;
    public int f0;
    public final Rect g0;
    public final Rect h0;
    public final Rect i0;
    public final Rect j0;
    public r55 k0;
    public r55 l0;
    public r55 m0;
    public r55 n0;
    public z3 o0;
    public OverScroller p0;
    public ViewPropertyAnimator q0;
    public final x3 r0;
    public final y3 s0;
    public final y3 t0;
    public final ru0 u0;
    public final b4 v0;

    static {
        j55 h55Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            h55Var = new i55();
        } else {
            h55Var = i >= 29 ? new h55() : new g55();
        }
        h55Var.g(bv1.b(0, 1, 0, 1));
        x0 = h55Var.b();
        y0 = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.S = 0;
        this.g0 = new Rect();
        this.h0 = new Rect();
        this.i0 = new Rect();
        this.j0 = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        r55 r55Var = r55.b;
        this.k0 = r55Var;
        this.l0 = r55Var;
        this.m0 = r55Var;
        this.n0 = r55Var;
        this.r0 = new x3(this, 0);
        this.s0 = new y3(this, 0);
        this.t0 = new y3(this, 1);
        i(context);
        this.u0 = new ru0();
        b4 b4Var = new b4(context);
        b4Var.setWillNotDraw(true);
        this.v0 = b4Var;
        addView(b4Var);
    }

    public static boolean g(View view, Rect rect, boolean z) {
        boolean z2;
        a4 a4Var = (a4) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) a4Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) a4Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) a4Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) a4Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) a4Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) a4Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) a4Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) a4Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // defpackage.aq2
    public final void a(int i, View view) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // defpackage.bq2
    public final void b(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        c(view, i, i2, i3, i4, i5);
    }

    @Override // defpackage.aq2
    public final void c(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a4;
    }

    @Override // defpackage.aq2
    public final boolean d(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.W != null) {
            if (this.U.getVisibility() == 0) {
                translationY = (int) (this.U.getTranslationY() + this.U.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.W.setBounds(0, translationY, getWidth(), this.W.getIntrinsicHeight() + translationY);
            this.W.draw(canvas);
        }
    }

    @Override // defpackage.aq2
    public final void e(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a4(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a4(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.U;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        ru0 ru0Var = this.u0;
        return ru0Var.b | ru0Var.a;
    }

    public CharSequence getTitle() {
        k();
        return ((li4) this.V).a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.s0);
        removeCallbacks(this.t0);
        ViewPropertyAnimator viewPropertyAnimator = this.q0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(w0);
        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.W = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.p0 = new OverScroller(context);
    }

    public final void j(int i) {
        k();
        if (i == 2) {
            this.V.getClass();
        } else if (i == 5) {
            this.V.getClass();
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        mo0 wrapper;
        if (this.T == null) {
            this.T = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.U = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof mo0) {
                wrapper = (mo0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.V = wrapper;
        }
    }

    public final void l(Menu menu, pk2 pk2Var) {
        k();
        li4 li4Var = (li4) this.V;
        Toolbar toolbar = li4Var.a;
        if (li4Var.m == null) {
            k4 k4Var = new k4(toolbar.getContext());
            li4Var.m = k4Var;
            k4Var.Z = R.id.action_menu_presenter;
        }
        k4 k4Var2 = li4Var.m;
        k4Var2.V = pk2Var;
        zj2 zj2Var = (zj2) menu;
        if (zj2Var == null && toolbar.R == null) {
            return;
        }
        toolbar.f();
        zj2 zj2Var2 = toolbar.R.j0;
        if (zj2Var2 == zj2Var) {
            return;
        }
        if (zj2Var2 != null) {
            zj2Var2.r(toolbar.F0);
            zj2Var2.r(toolbar.G0);
        }
        if (toolbar.G0 == null) {
            toolbar.G0 = new ei4(toolbar);
        }
        k4Var2.i0 = true;
        if (zj2Var != null) {
            zj2Var.b(k4Var2, toolbar.d0);
            zj2Var.b(toolbar.G0, toolbar.d0);
        } else {
            k4Var2.l(toolbar.d0, null);
            toolbar.G0.l(toolbar.d0, null);
            k4Var2.j();
            toolbar.G0.j();
        }
        toolbar.R.setPopupTheme(toolbar.e0);
        toolbar.R.setPresenter(k4Var2);
        toolbar.F0 = k4Var2;
        toolbar.w();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        r55 r55VarH = r55.h(this, windowInsets);
        boolean zG = g(this.U, new Rect(r55VarH.b(), r55VarH.d(), r55VarH.c(), r55VarH.a()), false);
        WeakHashMap weakHashMap = zz4.a;
        Rect rect = this.g0;
        nz4.b(this, r55VarH, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        p55 p55Var = r55VarH.a;
        r55 r55VarL = p55Var.l(i, i2, i3, i4);
        this.k0 = r55VarL;
        boolean z = true;
        if (!this.l0.equals(r55VarL)) {
            this.l0 = this.k0;
            zG = true;
        }
        Rect rect2 = this.h0;
        if (rect2.equals(rect)) {
            z = zG;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return p55Var.a().a.c().a.b().g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = zz4.a;
        lz4.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                a4 a4Var = (a4) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) a4Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) a4Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00df  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        r55 r55Var;
        int i3;
        j55 g55Var;
        k();
        measureChildWithMargins(this.U, i, 0, i2, 0);
        a4 a4Var = (a4) this.U.getLayoutParams();
        int iMax = Math.max(0, this.U.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) a4Var).leftMargin + ((ViewGroup.MarginLayoutParams) a4Var).rightMargin);
        int iMax2 = Math.max(0, this.U.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) a4Var).topMargin + ((ViewGroup.MarginLayoutParams) a4Var).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.U.getMeasuredState());
        WeakHashMap weakHashMap = zz4.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.R;
            if (this.b0 && this.U.getTabContainer() != null) {
                measuredHeight += this.R;
            }
        } else {
            measuredHeight = this.U.getVisibility() != 8 ? this.U.getMeasuredHeight() : 0;
        }
        Rect rect = this.g0;
        Rect rect2 = this.i0;
        rect2.set(rect);
        this.m0 = this.k0;
        if (this.a0 || z) {
            bv1 bv1VarB = bv1.b(this.m0.b(), this.m0.d() + measuredHeight, this.m0.c(), this.m0.a());
            r55Var = this.m0;
            i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                g55Var = new i55(r55Var);
            } else if (i3 >= 29) {
                g55Var = new h55(r55Var);
            } else {
                g55Var = new g55(r55Var);
            }
            g55Var.g(bv1VarB);
            this.m0 = g55Var.b();
        } else {
            b4 b4Var = this.v0;
            r55 r55Var2 = x0;
            Rect rect3 = this.j0;
            nz4.b(b4Var, r55Var2, rect3);
            if (rect3.equals(y0)) {
                bv1 bv1VarB2 = bv1.b(this.m0.b(), this.m0.d() + measuredHeight, this.m0.c(), this.m0.a());
                r55Var = this.m0;
                i3 = Build.VERSION.SDK_INT;
                if (i3 >= 30) {
                    g55Var = new i55(r55Var);
                } else if (i3 >= 29) {
                    g55Var = new h55(r55Var);
                } else {
                    g55Var = new g55(r55Var);
                }
                g55Var.g(bv1VarB2);
                this.m0 = g55Var.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.m0 = this.m0.a.l(0, measuredHeight, 0, 0);
            }
        }
        g(this.T, rect2, true);
        if (!this.n0.equals(this.m0)) {
            r55 r55Var3 = this.m0;
            this.n0 = r55Var3;
            zz4.b(this.T, r55Var3);
        }
        measureChildWithMargins(this.T, i, 0, i2, 0);
        a4 a4Var2 = (a4) this.T.getLayoutParams();
        int iMax3 = Math.max(iMax, this.T.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) a4Var2).leftMargin + ((ViewGroup.MarginLayoutParams) a4Var2).rightMargin);
        int iMax4 = Math.max(iMax2, this.T.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) a4Var2).topMargin + ((ViewGroup.MarginLayoutParams) a4Var2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.T.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.c0 || !z) {
            return false;
        }
        this.p0.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.p0.getFinalY() > this.U.getHeight()) {
            h();
            this.t0.run();
        } else {
            h();
            this.s0.run();
        }
        this.d0 = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.e0 + i2;
        this.e0 = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        x45 x45Var;
        g15 g15Var;
        this.u0.a = i;
        this.e0 = getActionBarHideOffset();
        h();
        z3 z3Var = this.o0;
        if (z3Var == null || (g15Var = (x45Var = (x45) z3Var).s) == null) {
            return;
        }
        g15Var.a();
        x45Var.s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.U.getVisibility() != 0) {
            return false;
        }
        return this.c0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.c0 || this.d0) {
            return;
        }
        if (this.e0 <= this.U.getHeight()) {
            h();
            postDelayed(this.s0, 600L);
        } else {
            h();
            postDelayed(this.t0, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.f0 ^ i;
        this.f0 = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        z3 z3Var = this.o0;
        if (z3Var != null) {
            x45 x45Var = (x45) z3Var;
            x45Var.o = !z2;
            if (z || !z2) {
                if (x45Var.p) {
                    x45Var.p = false;
                    x45Var.v(true);
                }
            } else if (!x45Var.p) {
                x45Var.p = true;
                x45Var.v(true);
            }
        }
        if ((i2 & 256) == 0 || this.o0 == null) {
            return;
        }
        WeakHashMap weakHashMap = zz4.a;
        lz4.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.S = i;
        z3 z3Var = this.o0;
        if (z3Var != null) {
            ((x45) z3Var).n = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        h();
        this.U.setTranslationY(-Math.max(0, Math.min(i, this.U.getHeight())));
    }

    public void setActionBarVisibilityCallback(z3 z3Var) {
        this.o0 = z3Var;
        if (getWindowToken() != null) {
            ((x45) this.o0).n = this.S;
            int i = this.f0;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = zz4.a;
                lz4.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.b0 = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.c0) {
            this.c0 = z;
            if (z) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        k();
        li4 li4Var = (li4) this.V;
        li4Var.d = i != 0 ? l26.h(li4Var.a.getContext(), i) : null;
        li4Var.c();
    }

    public void setLogo(int i) {
        k();
        li4 li4Var = (li4) this.V;
        li4Var.e = i != 0 ? l26.h(li4Var.a.getContext(), i) : null;
        li4Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.a0 = z;
    }

    @Override // defpackage.lo0
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((li4) this.V).k = callback;
    }

    @Override // defpackage.lo0
    public void setWindowTitle(CharSequence charSequence) {
        k();
        li4 li4Var = (li4) this.V;
        if (li4Var.g) {
            return;
        }
        Toolbar toolbar = li4Var.a;
        li4Var.h = charSequence;
        if ((li4Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (li4Var.g) {
                zz4.n(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a4(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        li4 li4Var = (li4) this.V;
        li4Var.d = drawable;
        li4Var.c();
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // defpackage.aq2
    public final void f(View view, int i, int i2, int[] iArr, int i3) {
    }
}

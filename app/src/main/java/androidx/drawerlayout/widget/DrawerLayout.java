package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import defpackage.ay0;
import defpackage.bv1;
import defpackage.by0;
import defpackage.cy0;
import defpackage.dp0;
import defpackage.dy0;
import defpackage.e05;
import defpackage.fy0;
import defpackage.gj0;
import defpackage.hf3;
import defpackage.l7;
import defpackage.nz4;
import defpackage.oz4;
import defpackage.r55;
import defpackage.wo0;
import defpackage.yx0;
import defpackage.zx0;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    public static final boolean B0;
    public static final boolean C0;
    public static final boolean D0;
    public final ay0 R;
    public float S;
    public final int T;
    public int U;
    public float V;
    public final Paint W;
    public final e05 a0;
    public final e05 b0;
    public final fy0 c0;
    public final fy0 d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public OnBackInvokedCallback h0;
    public OnBackInvokedDispatcher i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public boolean n0;
    public by0 o0;
    public ArrayList p0;
    public float q0;
    public float r0;
    public Drawable s0;
    public r55 t0;
    public boolean u0;
    public final ArrayList v0;
    public Rect w0;
    public Matrix x0;
    public final l7 y0;
    public static final int[] z0 = {R.attr.colorPrimaryDark};
    public static final int[] A0 = {R.attr.layout_gravity};

    static {
        int i = Build.VERSION.SDK_INT;
        B0 = true;
        C0 = true;
        D0 = i >= 29;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, org.clipbox.player.R.attr.drawerLayoutStyle);
        this.R = new ay0(0);
        this.U = -1728053248;
        this.W = new Paint();
        this.g0 = true;
        this.j0 = 3;
        this.k0 = 3;
        this.l0 = 3;
        this.m0 = 3;
        this.y0 = new l7(this, 13);
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.T = (int) ((64.0f * f) + 0.5f);
        float f2 = f * 400.0f;
        fy0 fy0Var = new fy0(this, 3);
        this.c0 = fy0Var;
        fy0 fy0Var2 = new fy0(this, 5);
        this.d0 = fy0Var2;
        e05 e05Var = new e05(getContext(), this, fy0Var);
        e05Var.b = (int) (e05Var.b * 1.0f);
        this.a0 = e05Var;
        e05Var.q = 1;
        e05Var.n = f2;
        fy0Var.b = e05Var;
        e05 e05Var2 = new e05(getContext(), this, fy0Var2);
        e05Var2.b = (int) (1.0f * e05Var2.b);
        this.b0 = e05Var2;
        e05Var2.q = 2;
        e05Var2.n = f2;
        fy0Var2.b = e05Var2;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = zz4.a;
        setImportantForAccessibility(1);
        zz4.m(this, new yx0(this));
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            nz4.u(this, new wo0(27));
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(z0);
            try {
                this.s0 = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, hf3.a, org.clipbox.player.R.attr.drawerLayoutStyle, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(0)) {
                this.S = typedArrayObtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.S = getResources().getDimension(org.clipbox.player.R.dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.v0 = new ArrayList();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public static String j(int i) {
        if ((i & 3) == 3) {
            return "LEFT";
        }
        return (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    public static boolean k(View view) {
        WeakHashMap weakHashMap = zz4.a;
        return (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) ? false : true;
    }

    public static boolean l(View view) {
        return ((cy0) view.getLayoutParams()).a == 0;
    }

    public static boolean m(View view) {
        if (n(view)) {
            return (((cy0) view.getLayoutParams()).d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public static boolean n(View view) {
        int i = ((cy0) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = zz4.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final void a(by0 by0Var) {
        if (this.p0 == null) {
            this.p0 = new ArrayList();
        }
        this.p0.add(by0Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ArrayList arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i3 = 0;
        boolean z = false;
        while (true) {
            arrayList2 = this.v0;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (!n(childAt)) {
                arrayList2.add(childAt);
            } else if (m(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
            i3++;
        }
        if (!z) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) arrayList2.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        View childAt;
        super.addView(view, i, layoutParams);
        int childCount = getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                childAt = null;
                break;
            }
            childAt = getChildAt(i2);
            if ((((cy0) childAt.getLayoutParams()).d & 1) == 1) {
                break;
            } else {
                i2++;
            }
        }
        if (childAt != null || n(view)) {
            WeakHashMap weakHashMap = zz4.a;
            view.setImportantForAccessibility(4);
        } else {
            WeakHashMap weakHashMap2 = zz4.a;
            view.setImportantForAccessibility(1);
        }
        if (B0) {
            return;
        }
        zz4.m(view, this.R);
    }

    public final boolean b(int i, View view) {
        return (i(view) & i) == i;
    }

    public final void c(View view, boolean z) {
        if (!n(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        cy0 cy0Var = (cy0) view.getLayoutParams();
        if (this.g0) {
            cy0Var.b = 0.0f;
            cy0Var.d = 0;
        } else if (z) {
            cy0Var.d |= 4;
            if (b(3, view)) {
                this.a0.s(view, -view.getWidth(), view.getTop());
            } else {
                this.b0.s(view, getWidth(), view.getTop());
            }
        } else {
            float f = ((cy0) view.getLayoutParams()).b;
            float width = view.getWidth();
            int i = ((int) (width * 0.0f)) - ((int) (f * width));
            if (!b(3, view)) {
                i = -i;
            }
            view.offsetLeftAndRight(i);
            q(view, 0.0f);
            u(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof cy0) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            fMax = Math.max(fMax, ((cy0) getChildAt(i).getLayoutParams()).b);
        }
        this.V = fMax;
        boolean zG = this.a0.g();
        boolean zG2 = this.b0.g();
        if (zG || zG2) {
            WeakHashMap weakHashMap = zz4.a;
            postInvalidateOnAnimation();
        }
    }

    public final void d(boolean z) {
        View viewF = f(8388611);
        if (viewF != null) {
            c(viewF, z);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + j(8388611));
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.V <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (this.w0 == null) {
                this.w0 = new Rect();
            }
            childAt.getHitRect(this.w0);
            if (this.w0.contains((int) x, (int) y) && !l(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.x0 == null) {
                            this.x0 = new Matrix();
                        }
                        matrix.invert(this.x0);
                        motionEventObtain.transform(this.x0);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Drawable background;
        int height = getHeight();
        boolean zL = l(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i = 0;
        if (zL) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && n(childAt) && childAt.getHeight() >= height) {
                    if (b(3, childAt)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f = this.V;
        if (f > 0.0f && zL) {
            int i4 = this.U;
            Paint paint = this.W;
            paint.setColor((((int) ((((-16777216) & i4) >>> 24) * f)) << 24) | (i4 & 16777215));
            canvas.drawRect(i, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public final void e(boolean z) {
        int childCount = getChildCount();
        boolean zS = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            cy0 cy0Var = (cy0) childAt.getLayoutParams();
            if (n(childAt) && (!z || cy0Var.c)) {
                zS |= b(3, childAt) ? this.a0.s(childAt, -childAt.getWidth(), childAt.getTop()) : this.b0.s(childAt, getWidth(), childAt.getTop());
                cy0Var.c = false;
            }
        }
        fy0 fy0Var = this.c0;
        fy0Var.d.removeCallbacks(fy0Var.c);
        fy0 fy0Var2 = this.d0;
        fy0Var2.d.removeCallbacks(fy0Var2.c);
        if (zS) {
            invalidate();
        }
    }

    public final View f(int i) {
        WeakHashMap weakHashMap = zz4.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((i(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public final View g() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (n(childAt)) {
                if (!n(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((cy0) childAt.getLayoutParams()).b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        cy0 cy0Var = new cy0(-1, -1);
        cy0Var.a = 0;
        return cy0Var;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof cy0) {
            cy0 cy0Var = (cy0) layoutParams;
            cy0 cy0Var2 = new cy0(cy0Var);
            cy0Var2.a = 0;
            cy0Var2.a = cy0Var.a;
            return cy0Var2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            cy0 cy0Var3 = new cy0((ViewGroup.MarginLayoutParams) layoutParams);
            cy0Var3.a = 0;
            return cy0Var3;
        }
        cy0 cy0Var4 = new cy0(layoutParams);
        cy0Var4.a = 0;
        return cy0Var4;
    }

    public float getDrawerElevation() {
        if (C0) {
            return this.S;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.s0;
    }

    public final int h(View view) {
        if (!n(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i = ((cy0) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = zz4.a;
        int layoutDirection = getLayoutDirection();
        if (i == 3) {
            int i2 = this.j0;
            if (i2 != 3) {
                return i2;
            }
            int i3 = layoutDirection == 0 ? this.l0 : this.m0;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        }
        if (i == 5) {
            int i4 = this.k0;
            if (i4 != 3) {
                return i4;
            }
            int i5 = layoutDirection == 0 ? this.m0 : this.l0;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        }
        if (i == 8388611) {
            int i6 = this.l0;
            if (i6 != 3) {
                return i6;
            }
            int i7 = layoutDirection == 0 ? this.j0 : this.k0;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i != 8388613) {
            return 0;
        }
        int i8 = this.m0;
        if (i8 != 3) {
            return i8;
        }
        int i9 = layoutDirection == 0 ? this.k0 : this.j0;
        if (i9 != 3) {
            return i9;
        }
        return 0;
    }

    public final int i(View view) {
        int i = ((cy0) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = zz4.a;
        return Gravity.getAbsoluteGravity(i, getLayoutDirection());
    }

    public final void o(View view) {
        if (!n(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        cy0 cy0Var = (cy0) view.getLayoutParams();
        if (this.g0) {
            cy0Var.b = 1.0f;
            cy0Var.d = 1;
            t(view, true);
            s(view);
            r();
        } else {
            cy0Var.d |= 2;
            if (b(3, view)) {
                this.a0.s(view, 0, view.getTop());
            } else {
                this.b0.s(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g0 = true;
        r();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g0 = true;
        r();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.u0 || this.s0 == null) {
            return;
        }
        r55 r55Var = this.t0;
        int iD = r55Var != null ? r55Var.d() : 0;
        if (iD > 0) {
            this.s0.setBounds(0, 0, getWidth(), iD);
            this.s0.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        e05 e05Var = this.a0;
        boolean zR = e05Var.r(motionEvent) | this.b0.r(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                e(true);
                this.n0 = false;
            } else if (actionMasked == 2) {
                int length = e05Var.d.length;
                for (int i = 0; i < length; i++) {
                    if ((e05Var.k & (1 << i)) != 0) {
                        float f = e05Var.f[i] - e05Var.d[i];
                        float f2 = e05Var.g[i] - e05Var.e[i];
                        float f3 = (f2 * f2) + (f * f);
                        int i2 = e05Var.b;
                        if (f3 > i2 * i2) {
                            fy0 fy0Var = this.c0;
                            fy0Var.d.removeCallbacks(fy0Var.c);
                            fy0 fy0Var2 = this.d0;
                            fy0Var2.d.removeCallbacks(fy0Var2.c);
                            break;
                        }
                    }
                }
            } else if (actionMasked == 3) {
                e(true);
                this.n0 = false;
            }
            z = false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.q0 = x;
            this.r0 = y;
            z = this.V > 0.0f && (viewH = e05Var.h((int) x, (int) y)) != null && l(viewH);
            this.n0 = false;
        }
        if (!zR && !z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (!((cy0) getChildAt(i3).getLayoutParams()).c) {
                }
            }
            if (!this.n0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || g() == null) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View viewG = g();
        if (viewG != null && h(viewG) == 0) {
            e(false);
        }
        return viewG != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        boolean z2 = true;
        this.f0 = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                cy0 cy0Var = (cy0) childAt.getLayoutParams();
                if (l(childAt)) {
                    int i8 = ((ViewGroup.MarginLayoutParams) cy0Var).leftMargin;
                    childAt.layout(i8, ((ViewGroup.MarginLayoutParams) cy0Var).topMargin, childAt.getMeasuredWidth() + i8, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cy0Var).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b(3, childAt)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (cy0Var.b * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        int i9 = i6 - ((int) (cy0Var.b * f3));
                        f = (i6 - i9) / f3;
                        i5 = i9;
                    }
                    boolean z3 = f != cy0Var.b ? z2 : false;
                    int i10 = cy0Var.a & 112;
                    if (i10 == 16) {
                        int i11 = i4 - i2;
                        int i12 = (i11 - measuredHeight) / 2;
                        int i13 = ((ViewGroup.MarginLayoutParams) cy0Var).topMargin;
                        if (i12 < i13) {
                            i12 = i13;
                        } else {
                            int i14 = i12 + measuredHeight;
                            int i15 = i11 - ((ViewGroup.MarginLayoutParams) cy0Var).bottomMargin;
                            if (i14 > i15) {
                                i12 = i15 - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i12, measuredWidth + i5, measuredHeight + i12);
                    } else if (i10 != 80) {
                        int i16 = ((ViewGroup.MarginLayoutParams) cy0Var).topMargin;
                        childAt.layout(i5, i16, measuredWidth + i5, measuredHeight + i16);
                    } else {
                        int i17 = i4 - i2;
                        childAt.layout(i5, (i17 - ((ViewGroup.MarginLayoutParams) cy0Var).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i17 - ((ViewGroup.MarginLayoutParams) cy0Var).bottomMargin);
                    }
                    if (z3) {
                        q(childAt, f);
                    }
                    int i18 = cy0Var.b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i18) {
                        childAt.setVisibility(i18);
                    }
                }
            }
            i7++;
            z2 = true;
        }
        if (D0) {
            WeakHashMap weakHashMap = zz4.a;
            r55 r55VarA = oz4.a(this);
            if (r55VarA != null) {
                bv1 bv1VarI = r55VarA.a.i();
                e05 e05Var = this.a0;
                e05Var.o = Math.max(e05Var.p, bv1VarI.a);
                e05 e05Var2 = this.b0;
                e05Var2.o = Math.max(e05Var2.p, bv1VarI.c);
            }
        }
        this.f0 = false;
        this.g0 = false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        if (this.t0 != null) {
            WeakHashMap weakHashMap = zz4.a;
            if (getFitsSystemWindows()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        WeakHashMap weakHashMap2 = zz4.a;
        int layoutDirection = getLayoutDirection();
        int childCount = getChildCount();
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                cy0 cy0Var = (cy0) childAt.getLayoutParams();
                if (z) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(cy0Var.a, layoutDirection);
                    if (childAt.getFitsSystemWindows()) {
                        r55 r55VarF = this.t0;
                        if (absoluteGravity == 3) {
                            r55VarF = r55VarF.f(r55VarF.b(), r55VarF.d(), 0, r55VarF.a());
                        } else if (absoluteGravity == 5) {
                            r55VarF = r55VarF.f(0, r55VarF.d(), r55VarF.c(), r55VarF.a());
                        }
                        zz4.b(childAt, r55VarF);
                    } else {
                        r55 r55VarF2 = this.t0;
                        if (absoluteGravity == 3) {
                            r55VarF2 = r55VarF2.f(r55VarF2.b(), r55VarF2.d(), 0, r55VarF2.a());
                        } else if (absoluteGravity == 5) {
                            r55VarF2 = r55VarF2.f(0, r55VarF2.d(), r55VarF2.c(), r55VarF2.a());
                        }
                        ((ViewGroup.MarginLayoutParams) cy0Var).leftMargin = r55VarF2.b();
                        ((ViewGroup.MarginLayoutParams) cy0Var).topMargin = r55VarF2.d();
                        ((ViewGroup.MarginLayoutParams) cy0Var).rightMargin = r55VarF2.c();
                        ((ViewGroup.MarginLayoutParams) cy0Var).bottomMargin = r55VarF2.a();
                    }
                }
                if (l(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) cy0Var).leftMargin) - ((ViewGroup.MarginLayoutParams) cy0Var).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) cy0Var).topMargin) - ((ViewGroup.MarginLayoutParams) cy0Var).bottomMargin, 1073741824));
                } else {
                    if (!n(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i3 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (C0) {
                        float fI = nz4.i(childAt);
                        float f = this.S;
                        if (fI != f) {
                            nz4.s(childAt, f);
                        }
                    }
                    int i4 = i(childAt) & 7;
                    boolean z4 = i4 == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + j(i4) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, this.T + ((ViewGroup.MarginLayoutParams) cy0Var).leftMargin + ((ViewGroup.MarginLayoutParams) cy0Var).rightMargin, ((ViewGroup.MarginLayoutParams) cy0Var).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) cy0Var).topMargin + ((ViewGroup.MarginLayoutParams) cy0Var).bottomMargin, ((ViewGroup.MarginLayoutParams) cy0Var).height));
                }
            }
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View viewF;
        if (!(parcelable instanceof dy0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        dy0 dy0Var = (dy0) parcelable;
        super.onRestoreInstanceState(dy0Var.R);
        int i = dy0Var.T;
        if (i != 0 && (viewF = f(i)) != null) {
            o(viewF);
        }
        int i2 = dy0Var.U;
        if (i2 != 3) {
            p(i2, 3);
        }
        int i3 = dy0Var.V;
        if (i3 != 3) {
            p(i3, 5);
        }
        int i4 = dy0Var.W;
        if (i4 != 3) {
            p(i4, 8388611);
        }
        int i5 = dy0Var.X;
        if (i5 != 3) {
            p(i5, 8388613);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (C0) {
            return;
        }
        WeakHashMap weakHashMap = zz4.a;
        getLayoutDirection();
        getLayoutDirection();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        dy0 dy0Var = new dy0(super.onSaveInstanceState());
        dy0Var.T = 0;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            cy0 cy0Var = (cy0) getChildAt(i).getLayoutParams();
            int i2 = cy0Var.d;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                dy0Var.T = cy0Var.a;
                break;
            }
        }
        dy0Var.U = this.j0;
        dy0Var.V = this.k0;
        dy0Var.W = this.l0;
        dy0Var.X = this.m0;
        return dy0Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        e05 e05Var = this.a0;
        e05Var.k(motionEvent);
        this.b0.k(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.q0 = x;
            this.r0 = y;
            this.n0 = false;
            return true;
        }
        if (action != 1) {
            if (action != 3) {
                return true;
            }
            e(true);
            this.n0 = false;
            return true;
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        View viewH = e05Var.h((int) x2, (int) y2);
        if (viewH != null && l(viewH)) {
            float f = x2 - this.q0;
            float f2 = y2 - this.r0;
            int i = e05Var.b;
            if ((f2 * f2) + (f * f) < i * i) {
                int childCount = getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= childCount) {
                        childAt = null;
                        break;
                    }
                    childAt = getChildAt(i2);
                    if ((((cy0) childAt.getLayoutParams()).d & 1) == 1) {
                        break;
                    }
                    i2++;
                }
                z = childAt == null || h(childAt) == 2;
            }
        }
        e(z);
        return true;
    }

    public final void p(int i, int i2) {
        View viewF;
        WeakHashMap weakHashMap = zz4.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        if (i2 == 3) {
            this.j0 = i;
        } else if (i2 == 5) {
            this.k0 = i;
        } else if (i2 == 8388611) {
            this.l0 = i;
        } else if (i2 == 8388613) {
            this.m0 = i;
        }
        if (i != 0) {
            (absoluteGravity == 3 ? this.a0 : this.b0).a();
        }
        if (i != 1) {
            if (i == 2 && (viewF = f(absoluteGravity)) != null) {
                o(viewF);
                return;
            }
            return;
        }
        View viewF2 = f(absoluteGravity);
        if (viewF2 != null) {
            c(viewF2, true);
        }
    }

    public final void q(View view, float f) {
        cy0 cy0Var = (cy0) view.getLayoutParams();
        if (f == cy0Var.b) {
            return;
        }
        cy0Var.b = f;
        ArrayList arrayList = this.p0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((by0) this.p0.get(size)).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public final void r() {
        boolean z;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            View viewG = g();
            OnBackInvokedDispatcher onBackInvokedDispatcherA = zx0.a(this);
            if (viewG == null || onBackInvokedDispatcherA == null || h(viewG) != 0) {
                z = false;
            } else {
                WeakHashMap weakHashMap = zz4.a;
                if (isAttachedToWindow()) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z && this.i0 == null) {
                if (this.h0 == null) {
                    this.h0 = zx0.b(new dp0(this, 10));
                }
                zx0.c(onBackInvokedDispatcherA, this.h0);
                this.i0 = onBackInvokedDispatcherA;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.i0) == null) {
                return;
            }
            zx0.d(onBackInvokedDispatcher, this.h0);
            this.i0 = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            e(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f0) {
            return;
        }
        super.requestLayout();
    }

    public final void s(View view) {
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS;
        zz4.j(accessibilityActionCompat.getId(), view);
        zz4.h(0, view);
        if (!m(view) || h(view) == 2) {
            return;
        }
        zz4.k(view, accessibilityActionCompat, this.y0);
    }

    public void setDrawerElevation(float f) {
        this.S = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (n(childAt)) {
                float f2 = this.S;
                WeakHashMap weakHashMap = zz4.a;
                nz4.s(childAt, f2);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(by0 by0Var) {
        ArrayList arrayList;
        by0 by0Var2 = this.o0;
        if (by0Var2 != null && (arrayList = this.p0) != null) {
            arrayList.remove(by0Var2);
        }
        if (by0Var != null) {
            a(by0Var);
        }
        this.o0 = by0Var;
    }

    public void setDrawerLockMode(int i) {
        p(i, 3);
        p(i, 5);
    }

    public void setScrimColor(int i) {
        this.U = i;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.s0 = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.s0 = new ColorDrawable(i);
        invalidate();
    }

    public final void t(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || n(childAt)) && !(z && childAt == view)) {
                WeakHashMap weakHashMap = zz4.a;
                childAt.setImportantForAccessibility(4);
            } else {
                WeakHashMap weakHashMap2 = zz4.a;
                childAt.setImportantForAccessibility(1);
            }
        }
    }

    public final void u(int i, View view) {
        int i2;
        View rootView;
        int i3 = this.a0.a;
        int i4 = this.b0.a;
        if (i3 == 1 || i4 == 1) {
            i2 = 1;
        } else {
            i2 = 2;
            if (i3 != 2 && i4 != 2) {
                i2 = 0;
            }
        }
        if (view != null && i == 0) {
            float f = ((cy0) view.getLayoutParams()).b;
            if (f == 0.0f) {
                cy0 cy0Var = (cy0) view.getLayoutParams();
                if ((cy0Var.d & 1) == 1) {
                    cy0Var.d = 0;
                    ArrayList arrayList = this.p0;
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            ((by0) this.p0.get(size)).b(view);
                        }
                    }
                    t(view, false);
                    s(view);
                    r();
                    if (hasWindowFocus() && (rootView = getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f == 1.0f) {
                cy0 cy0Var2 = (cy0) view.getLayoutParams();
                if ((cy0Var2.d & 1) == 0) {
                    cy0Var2.d = 1;
                    ArrayList arrayList2 = this.p0;
                    if (arrayList2 != null) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            ((by0) this.p0.get(size2)).a(view);
                        }
                    }
                    t(view, true);
                    s(view);
                    r();
                    if (hasWindowFocus()) {
                        sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i2 != this.e0) {
            this.e0 = i2;
            ArrayList arrayList3 = this.p0;
            if (arrayList3 != null) {
                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                    ((by0) this.p0.get(size3)).c(i2);
                }
            }
        }
    }

    public void setStatusBarBackground(int i) {
        this.s0 = i != 0 ? gj0.b(getContext(), i) : null;
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        cy0 cy0Var = new cy0(context, attributeSet);
        cy0Var.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A0);
        cy0Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return cy0Var;
    }
}

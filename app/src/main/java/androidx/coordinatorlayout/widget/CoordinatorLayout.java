package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ak0;
import defpackage.aq2;
import defpackage.be2;
import defpackage.bk0;
import defpackage.bq2;
import defpackage.ck0;
import defpackage.dk0;
import defpackage.ek0;
import defpackage.ff3;
import defpackage.fk0;
import defpackage.g05;
import defpackage.gj0;
import defpackage.lz4;
import defpackage.n83;
import defpackage.nx0;
import defpackage.nz4;
import defpackage.r55;
import defpackage.r74;
import defpackage.ru0;
import defpackage.vv3;
import defpackage.w4;
import defpackage.xw;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements aq2, bq2 {
    public static final String n0;
    public static final Class[] o0;
    public static final ThreadLocal p0;
    public static final be2 q0;
    public static final n83 r0;
    public final ArrayList R;
    public final r74 S;
    public final ArrayList T;
    public final ArrayList U;
    public final int[] V;
    public final int[] W;
    public boolean a0;
    public boolean b0;
    public final int[] c0;
    public View d0;
    public View e0;
    public xw f0;
    public boolean g0;
    public r55 h0;
    public boolean i0;
    public Drawable j0;
    public ViewGroup.OnHierarchyChangeListener k0;
    public w4 l0;
    public final ru0 m0;

    static {
        Package r1 = CoordinatorLayout.class.getPackage();
        n0 = r1 != null ? r1.getName() : null;
        q0 = new be2(13);
        o0 = new Class[]{Context.class, AttributeSet.class};
        p0 = new ThreadLocal();
        r0 = new n83(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.R = new ArrayList();
        this.S = new r74(13);
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.V = new int[2];
        this.W = new int[2];
        this.m0 = new ru0();
        int[] iArr = ff3.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.c0 = intArray;
            float f = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i = 0; i < length; i++) {
                int[] iArr2 = this.c0;
                iArr2[i] = (int) (iArr2[i] * f);
            }
        }
        this.j0 = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        x();
        super.setOnHierarchyChangeListener(new dk0(this));
        WeakHashMap weakHashMap = zz4.a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect g() {
        Rect rect = (Rect) r0.c();
        return rect == null ? new Rect() : rect;
    }

    public static void l(int i, Rect rect, Rect rect2, ek0 ek0Var, int i2, int i3) {
        int iWidth;
        int iHeight;
        int i4 = ek0Var.c;
        if (i4 == 0) {
            i4 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = ek0Var.d;
        if ((i5 & 7) == 0) {
            i5 |= 8388611;
        }
        if ((i5 & 112) == 0) {
            i5 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & 112;
        if (i8 != 1) {
            iWidth = i8 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i9 != 16) {
            iHeight = i9 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i6 == 1) {
            iWidth -= i2 / 2;
        } else if (i6 != 5) {
            iWidth -= i2;
        }
        if (i7 == 16) {
            iHeight -= i3 / 2;
        } else if (i7 != 80) {
            iHeight -= i3;
        }
        rect2.set(iWidth, iHeight, i2 + iWidth, i3 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ek0 n(View view) {
        ek0 ek0Var = (ek0) view.getLayoutParams();
        if (!ek0Var.b) {
            if (view instanceof ak0) {
                bk0 behavior = ((ak0) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                ek0Var.b(behavior);
                ek0Var.b = true;
                return ek0Var;
            }
            ck0 ck0Var = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                ck0Var = (ck0) superclass.getAnnotation(ck0.class);
                if (ck0Var != null) {
                    break;
                }
            }
            if (ck0Var != null) {
                try {
                    ek0Var.b((bk0) ck0Var.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e) {
                    Log.e("CoordinatorLayout", "Default behavior class " + ck0Var.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                }
            }
            ek0Var.b = true;
        }
        return ek0Var;
    }

    public static void v(int i, View view) {
        ek0 ek0Var = (ek0) view.getLayoutParams();
        int i2 = ek0Var.i;
        if (i2 != i) {
            WeakHashMap weakHashMap = zz4.a;
            view.offsetLeftAndRight(i - i2);
            ek0Var.i = i;
        }
    }

    public static void w(int i, View view) {
        ek0 ek0Var = (ek0) view.getLayoutParams();
        int i2 = ek0Var.j;
        if (i2 != i) {
            WeakHashMap weakHashMap = zz4.a;
            view.offsetTopAndBottom(i - i2);
            ek0Var.j = i;
        }
    }

    @Override // defpackage.aq2
    public final void a(int i, View view) {
        ru0 ru0Var = this.m0;
        if (i == 1) {
            ru0Var.b = 0;
        } else {
            ru0Var.a = 0;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            ek0 ek0Var = (ek0) childAt.getLayoutParams();
            if (ek0Var.a(i)) {
                bk0 bk0Var = ek0Var.a;
                if (bk0Var != null) {
                    bk0Var.u(this, childAt, view, i);
                }
                if (i == 0) {
                    ek0Var.m = false;
                } else if (i == 1) {
                    ek0Var.n = false;
                }
                ek0Var.o = false;
            }
        }
        this.e0 = null;
    }

    @Override // defpackage.bq2
    public final void b(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        bk0 bk0Var;
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        boolean z = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                ek0 ek0Var = (ek0) childAt.getLayoutParams();
                if (ek0Var.a(i5) && (bk0Var = ek0Var.a) != null) {
                    int[] iArr2 = this.V;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bk0Var.p(this, childAt, i2, i3, i4, iArr2);
                    iMax = i3 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i4 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z) {
            p(1);
        }
    }

    @Override // defpackage.aq2
    public final void c(View view, int i, int i2, int i3, int i4, int i5) {
        b(view, i, i2, i3, i4, 0, this.W);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof ek0) && super.checkLayoutParams(layoutParams);
    }

    @Override // defpackage.aq2
    public final boolean d(View view, View view2, int i, int i2) {
        View view3;
        int i3;
        int i4;
        int childCount = getChildCount();
        int i5 = 0;
        boolean z = false;
        while (i5 < childCount) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() == 8) {
                view3 = view;
                i3 = i;
                i4 = i2;
            } else {
                ek0 ek0Var = (ek0) childAt.getLayoutParams();
                bk0 bk0Var = ek0Var.a;
                if (bk0Var != null) {
                    view3 = view;
                    i3 = i;
                    i4 = i2;
                    boolean zT = bk0Var.t(this, childAt, view3, i3, i4);
                    z |= zT;
                    if (i4 == 0) {
                        ek0Var.m = zT;
                    } else if (i4 == 1) {
                        ek0Var.n = zT;
                    }
                } else {
                    view3 = view;
                    i3 = i;
                    i4 = i2;
                    if (i4 == 0) {
                        ek0Var.m = false;
                    } else if (i4 == 1) {
                        ek0Var.n = false;
                    }
                }
            }
            i5++;
            view = view3;
            i = i3;
            i2 = i4;
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bk0 bk0Var = ((ek0) view.getLayoutParams()).a;
        if (bk0Var != null) {
            bk0Var.getClass();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.j0;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // defpackage.aq2
    public final void e(View view, View view2, int i, int i2) {
        ru0 ru0Var = this.m0;
        if (i2 == 1) {
            ru0Var.b = i;
        } else {
            ru0Var.a = i;
        }
        this.e0 = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ((ek0) getChildAt(i3).getLayoutParams()).getClass();
        }
    }

    @Override // defpackage.aq2
    public final void f(View view, int i, int i2, int[] iArr, int i3) {
        bk0 bk0Var;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                ek0 ek0Var = (ek0) childAt.getLayoutParams();
                if (ek0Var.a(i3) && (bk0Var = ek0Var.a) != null) {
                    int[] iArr2 = this.V;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bk0Var.o(this, childAt, view, i, i2, iArr2, i3);
                    iMax = i > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i2 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z) {
            p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ek0(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ek0(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        t();
        return Collections.unmodifiableList(this.R);
    }

    public final r55 getLastWindowInsets() {
        return this.h0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        ru0 ru0Var = this.m0;
        return ru0Var.b | ru0Var.a;
    }

    public Drawable getStatusBarBackground() {
        return this.j0;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(ek0 ek0Var, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) ek0Var).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) ek0Var).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) ek0Var).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) ek0Var).bottomMargin));
        rect.set(iMax, iMax2, i + iMax, i2 + iMax2);
    }

    public final void i(View view, Rect rect, boolean z) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            k(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList j(View view) {
        vv3 vv3Var = (vv3) this.S.T;
        int i = vv3Var.T;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = (ArrayList) vv3Var.n(i2);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(vv3Var.j(i2));
            }
        }
        ArrayList arrayList3 = this.U;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void k(View view, Rect rect) {
        ThreadLocal threadLocal = g05.a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = g05.a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        g05.a(this, view, matrix);
        ThreadLocal threadLocal3 = g05.b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int m(int i) {
        int[] iArr = this.c0;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        }
        if (i >= 0 && i < iArr.length) {
            return iArr[i];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
        return 0;
    }

    public final boolean o(View view, int i, int i2) {
        n83 n83Var = r0;
        Rect rectG = g();
        k(view, rectG);
        try {
            return rectG.contains(i, i2);
        } finally {
            rectG.setEmpty();
            n83Var.a(rectG);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u(false);
        int i = 1;
        if (this.g0) {
            if (this.f0 == null) {
                this.f0 = new xw(this, i);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f0);
        }
        if (this.h0 == null) {
            WeakHashMap weakHashMap = zz4.a;
            if (getFitsSystemWindows()) {
                lz4.c(this);
            }
        }
        this.b0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u(false);
        if (this.g0 && this.f0 != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f0);
        }
        View view = this.e0;
        if (view != null) {
            a(0, view);
        }
        this.b0 = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.i0 || this.j0 == null) {
            return;
        }
        r55 r55Var = this.h0;
        int iD = r55Var != null ? r55Var.d() : 0;
        if (iD > 0) {
            this.j0.setBounds(0, 0, getWidth(), iD);
            this.j0.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            u(true);
        }
        boolean zS = s(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zS;
        }
        u(true);
        return zS;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        bk0 bk0Var;
        WeakHashMap weakHashMap = zz4.a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = (View) arrayList.get(i5);
            if (view.getVisibility() != 8 && ((bk0Var = ((ek0) view.getLayoutParams()).a) == null || !bk0Var.l(this, view, layoutDirection))) {
                q(layoutDirection, view);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x012e  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0169  */
    /* JADX WARN: Code duplicated, block: B:79:0x0188  */
    /* JADX WARN: Code duplicated, block: B:80:0x018b  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        bk0 bk0Var;
        int i7;
        int i8;
        boolean z2;
        int i9;
        int i10;
        ArrayList arrayList;
        int i11;
        View view;
        int i12;
        boolean zM;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.t();
        int childCount = coordinatorLayout.getChildCount();
        int i13 = 0;
        loop0: while (true) {
            i3 = 1;
            if (i13 >= childCount) {
                z = false;
                break;
            }
            View childAt = coordinatorLayout.getChildAt(i13);
            vv3 vv3Var = (vv3) coordinatorLayout.S.T;
            int i14 = vv3Var.T;
            for (int i15 = 0; i15 < i14; i15++) {
                ArrayList arrayList2 = (ArrayList) vv3Var.n(i15);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z = true;
                    break loop0;
                }
            }
            i13++;
        }
        if (z != coordinatorLayout.g0) {
            if (z) {
                if (coordinatorLayout.b0) {
                    if (coordinatorLayout.f0 == null) {
                        coordinatorLayout.f0 = new xw(coordinatorLayout, i3);
                    }
                    coordinatorLayout.getViewTreeObserver().addOnPreDrawListener(coordinatorLayout.f0);
                }
                coordinatorLayout.g0 = true;
            } else {
                if (coordinatorLayout.b0 && coordinatorLayout.f0 != null) {
                    coordinatorLayout.getViewTreeObserver().removeOnPreDrawListener(coordinatorLayout.f0);
                }
                coordinatorLayout.g0 = false;
            }
        }
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        WeakHashMap weakHashMap = zz4.a;
        int layoutDirection = coordinatorLayout.getLayoutDirection();
        boolean z3 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i16 = paddingLeft + paddingRight;
        int i17 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z4 = coordinatorLayout.h0 != null && coordinatorLayout.getFitsSystemWindows();
        ArrayList arrayList3 = coordinatorLayout.R;
        int size3 = arrayList3.size();
        int i18 = 0;
        int iCombineMeasuredStates = 0;
        while (i18 < size3) {
            View view2 = (View) arrayList3.get(i18);
            int i19 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i5 = size3;
                i12 = i18;
                i7 = paddingLeft;
                suggestedMinimumWidth = i19;
                z2 = false;
                i9 = paddingRight;
            } else {
                ek0 ek0Var = (ek0) view2.getLayoutParams();
                int i20 = ek0Var.e;
                if (i20 < 0 || mode == 0) {
                    i4 = suggestedMinimumHeight;
                } else {
                    int iM = coordinatorLayout.m(i20);
                    int i21 = ek0Var.c;
                    if (i21 == 0) {
                        i21 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i21, layoutDirection) & 7;
                    i4 = suggestedMinimumHeight;
                    if ((absoluteGravity != 3 || z3) && !(absoluteGravity == 5 && z3)) {
                        if ((absoluteGravity == 5 && !z3) || (absoluteGravity == 3 && z3)) {
                            iMax = Math.max(0, iM - paddingLeft);
                        }
                        if (z4 || view2.getFitsSystemWindows()) {
                            iMakeMeasureSpec = i;
                            iMakeMeasureSpec2 = i2;
                        } else {
                            int iC = coordinatorLayout.h0.c() + coordinatorLayout.h0.b();
                            int iA = coordinatorLayout.h0.a() + coordinatorLayout.h0.d();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                        }
                        bk0Var = ek0Var.a;
                        if (bk0Var != null) {
                            z2 = false;
                            i7 = paddingLeft;
                            i8 = i19;
                            i9 = paddingRight;
                            i10 = i4;
                            arrayList = arrayList3;
                            int i22 = iMakeMeasureSpec;
                            i12 = i18;
                            int i23 = iMakeMeasureSpec2;
                            zM = bk0Var.m(this, view2, i22, i6, i23);
                            view = view2;
                            iMakeMeasureSpec = i22;
                            i11 = i23;
                            if (zM) {
                                coordinatorLayout = this;
                            }
                            int iMax2 = Math.max(i8, view.getMeasuredWidth() + i16 + ((ViewGroup.MarginLayoutParams) ek0Var).leftMargin + ((ViewGroup.MarginLayoutParams) ek0Var).rightMargin);
                            int iMax3 = Math.max(i10, view.getMeasuredHeight() + i17 + ((ViewGroup.MarginLayoutParams) ek0Var).topMargin + ((ViewGroup.MarginLayoutParams) ek0Var).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                            suggestedMinimumWidth = iMax2;
                            suggestedMinimumHeight = iMax3;
                        } else {
                            i7 = paddingLeft;
                            i8 = i19;
                            z2 = false;
                            i9 = paddingRight;
                            i10 = i4;
                            arrayList = arrayList3;
                            i11 = iMakeMeasureSpec2;
                            view = view2;
                            i12 = i18;
                        }
                        coordinatorLayout = this;
                        coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i6, i11, 0);
                        int iMax4 = Math.max(i8, view.getMeasuredWidth() + i16 + ((ViewGroup.MarginLayoutParams) ek0Var).leftMargin + ((ViewGroup.MarginLayoutParams) ek0Var).rightMargin);
                        int iMax5 = Math.max(i10, view.getMeasuredHeight() + i17 + ((ViewGroup.MarginLayoutParams) ek0Var).topMargin + ((ViewGroup.MarginLayoutParams) ek0Var).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax4;
                        suggestedMinimumHeight = iMax5;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iM);
                    }
                    int i24 = size3;
                    i6 = iMax;
                    i5 = i24;
                    if (z4) {
                        iMakeMeasureSpec = i;
                        iMakeMeasureSpec2 = i2;
                    } else {
                        iMakeMeasureSpec = i;
                        iMakeMeasureSpec2 = i2;
                    }
                    bk0Var = ek0Var.a;
                    if (bk0Var != null) {
                        z2 = false;
                        i7 = paddingLeft;
                        i8 = i19;
                        i9 = paddingRight;
                        i10 = i4;
                        arrayList = arrayList3;
                        int i25 = iMakeMeasureSpec;
                        i12 = i18;
                        int i26 = iMakeMeasureSpec2;
                        zM = bk0Var.m(this, view2, i25, i6, i26);
                        view = view2;
                        iMakeMeasureSpec = i25;
                        i11 = i26;
                        if (zM) {
                            coordinatorLayout = this;
                        }
                        int iMax6 = Math.max(i8, view.getMeasuredWidth() + i16 + ((ViewGroup.MarginLayoutParams) ek0Var).leftMargin + ((ViewGroup.MarginLayoutParams) ek0Var).rightMargin);
                        int iMax7 = Math.max(i10, view.getMeasuredHeight() + i17 + ((ViewGroup.MarginLayoutParams) ek0Var).topMargin + ((ViewGroup.MarginLayoutParams) ek0Var).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax6;
                        suggestedMinimumHeight = iMax7;
                    } else {
                        i7 = paddingLeft;
                        i8 = i19;
                        z2 = false;
                        i9 = paddingRight;
                        i10 = i4;
                        arrayList = arrayList3;
                        i11 = iMakeMeasureSpec2;
                        view = view2;
                        i12 = i18;
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i6, i11, 0);
                    int iMax8 = Math.max(i8, view.getMeasuredWidth() + i16 + ((ViewGroup.MarginLayoutParams) ek0Var).leftMargin + ((ViewGroup.MarginLayoutParams) ek0Var).rightMargin);
                    int iMax9 = Math.max(i10, view.getMeasuredHeight() + i17 + ((ViewGroup.MarginLayoutParams) ek0Var).topMargin + ((ViewGroup.MarginLayoutParams) ek0Var).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax8;
                    suggestedMinimumHeight = iMax9;
                }
                i5 = size3;
                i6 = 0;
                if (z4) {
                    iMakeMeasureSpec = i;
                    iMakeMeasureSpec2 = i2;
                } else {
                    iMakeMeasureSpec = i;
                    iMakeMeasureSpec2 = i2;
                }
                bk0Var = ek0Var.a;
                if (bk0Var != null) {
                    z2 = false;
                    i7 = paddingLeft;
                    i8 = i19;
                    i9 = paddingRight;
                    i10 = i4;
                    arrayList = arrayList3;
                    int i27 = iMakeMeasureSpec;
                    i12 = i18;
                    int i28 = iMakeMeasureSpec2;
                    zM = bk0Var.m(this, view2, i27, i6, i28);
                    view = view2;
                    iMakeMeasureSpec = i27;
                    i11 = i28;
                    if (zM) {
                        coordinatorLayout = this;
                    }
                    int iMax10 = Math.max(i8, view.getMeasuredWidth() + i16 + ((ViewGroup.MarginLayoutParams) ek0Var).leftMargin + ((ViewGroup.MarginLayoutParams) ek0Var).rightMargin);
                    int iMax11 = Math.max(i10, view.getMeasuredHeight() + i17 + ((ViewGroup.MarginLayoutParams) ek0Var).topMargin + ((ViewGroup.MarginLayoutParams) ek0Var).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax10;
                    suggestedMinimumHeight = iMax11;
                } else {
                    i7 = paddingLeft;
                    i8 = i19;
                    z2 = false;
                    i9 = paddingRight;
                    i10 = i4;
                    arrayList = arrayList3;
                    i11 = iMakeMeasureSpec2;
                    view = view2;
                    i12 = i18;
                }
                coordinatorLayout = this;
                coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i6, i11, 0);
                int iMax12 = Math.max(i8, view.getMeasuredWidth() + i16 + ((ViewGroup.MarginLayoutParams) ek0Var).leftMargin + ((ViewGroup.MarginLayoutParams) ek0Var).rightMargin);
                int iMax13 = Math.max(i10, view.getMeasuredHeight() + i17 + ((ViewGroup.MarginLayoutParams) ek0Var).topMargin + ((ViewGroup.MarginLayoutParams) ek0Var).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                suggestedMinimumWidth = iMax12;
                suggestedMinimumHeight = iMax13;
            }
            i18 = i12 + 1;
            paddingLeft = i7;
            paddingRight = i9;
            size3 = i5;
            arrayList3 = arrayList;
        }
        int i29 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i, (-16777216) & i29), View.resolveSizeAndState(suggestedMinimumHeight, i2, i29 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                ek0 ek0Var = (ek0) childAt.getLayoutParams();
                if (ek0Var.a(0)) {
                    bk0 bk0Var = ek0Var.a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        bk0 bk0Var;
        int childCount = getChildCount();
        boolean zN = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                ek0 ek0Var = (ek0) childAt.getLayoutParams();
                if (ek0Var.a(0) && (bk0Var = ek0Var.a) != null) {
                    zN |= bk0Var.n(view);
                }
            }
        }
        return zN;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        f(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        c(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        e(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof fk0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        fk0 fk0Var = (fk0) parcelable;
        super.onRestoreInstanceState(fk0Var.R);
        SparseArray sparseArray = fk0Var.T;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            bk0 bk0Var = n(childAt).a;
            if (id != -1 && bk0Var != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                bk0Var.r(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableS;
        fk0 fk0Var = new fk0(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            bk0 bk0Var = ((ek0) childAt.getLayoutParams()).a;
            if (id != -1 && bk0Var != null && (parcelableS = bk0Var.s(childAt)) != null) {
                sparseArray.append(id, parcelableS);
            }
        }
        fk0Var.T = sparseArray;
        return fk0Var;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return d(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        a(0, view);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zS;
        boolean zV;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.d0 == null) {
            zS = s(motionEvent, 1);
            if (!zS) {
                zV = false;
            }
            motionEventObtain = null;
            if (this.d0 == null) {
                zV |= super.onTouchEvent(motionEvent);
            } else if (zS) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zV;
            }
            u(false);
            return zV;
        }
        zS = false;
        bk0 bk0Var = ((ek0) this.d0.getLayoutParams()).a;
        if (bk0Var != null) {
            zV = bk0Var.v(this, this.d0, motionEvent);
        } else {
            zV = false;
        }
        motionEventObtain = null;
        if (this.d0 == null) {
            zV |= super.onTouchEvent(motionEvent);
        } else if (zS) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked == 1) {
        }
        u(false);
        return zV;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    public final void p(int i) {
        int i2;
        Rect rect;
        int i3;
        ArrayList arrayList;
        boolean zH;
        boolean z;
        boolean z2;
        int width;
        int i4;
        int i5;
        int i6;
        int height;
        int i7;
        int i8;
        int i9;
        ek0 ek0Var;
        int i10;
        View view;
        bk0 bk0Var;
        WeakHashMap weakHashMap = zz4.a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        Rect rectG = g();
        Rect rectG2 = g();
        Rect rectG3 = g();
        int i11 = 0;
        while (true) {
            n83 n83Var = r0;
            if (i11 >= size) {
                Rect rect2 = rectG3;
                rectG.setEmpty();
                n83Var.a(rectG);
                rectG2.setEmpty();
                n83Var.a(rectG2);
                rect2.setEmpty();
                n83Var.a(rect2);
                return;
            }
            View view2 = (View) arrayList2.get(i11);
            ek0 ek0Var2 = (ek0) view2.getLayoutParams();
            if (i != 0 || view2.getVisibility() != 8) {
                int i12 = 0;
                while (i12 < i11) {
                    if (ek0Var2.l == ((View) arrayList2.get(i12))) {
                        ek0 ek0Var3 = (ek0) view2.getLayoutParams();
                        if (ek0Var3.k != null) {
                            Rect rectG4 = g();
                            Rect rectG5 = g();
                            ek0 ek0Var4 = ek0Var2;
                            Rect rectG6 = g();
                            k(ek0Var3.k, rectG4);
                            i(view2, rectG5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            View view3 = view2;
                            int measuredHeight = view3.getMeasuredHeight();
                            ek0Var = ek0Var4;
                            i10 = i12;
                            layoutDirection = layoutDirection;
                            view = view3;
                            l(layoutDirection, rectG4, rectG6, ek0Var3, measuredWidth, measuredHeight);
                            boolean z3 = (rectG6.left == rectG5.left && rectG6.top == rectG5.top) ? false : true;
                            h(ek0Var3, rectG6, measuredWidth, measuredHeight);
                            int i13 = rectG6.left - rectG5.left;
                            int i14 = rectG6.top - rectG5.top;
                            if (i13 != 0) {
                                WeakHashMap weakHashMap2 = zz4.a;
                                view.offsetLeftAndRight(i13);
                            }
                            if (i14 != 0) {
                                WeakHashMap weakHashMap3 = zz4.a;
                                view.offsetTopAndBottom(i14);
                            }
                            if (z3 && (bk0Var = ek0Var3.a) != null) {
                                bk0Var.h(this, view, ek0Var3.k);
                            }
                            rectG4.setEmpty();
                            n83Var.a(rectG4);
                            rectG5.setEmpty();
                            n83Var.a(rectG5);
                            rectG6.setEmpty();
                            n83Var.a(rectG6);
                        } else {
                            ek0Var = ek0Var2;
                            i10 = i12;
                            view = view2;
                        }
                    } else {
                        ek0Var = ek0Var2;
                        i10 = i12;
                        view = view2;
                    }
                    i12 = i10 + 1;
                    ek0Var2 = ek0Var;
                    view2 = view;
                    arrayList2 = arrayList2;
                    size = size;
                    i11 = i11;
                    rectG3 = rectG3;
                }
                ArrayList arrayList3 = arrayList2;
                ek0 ek0Var5 = ek0Var2;
                int i15 = size;
                Rect rect3 = rectG3;
                i2 = i11;
                View view4 = view2;
                i(view4, rectG2, true);
                if (ek0Var5.g != 0 && !rectG2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(ek0Var5.g, layoutDirection);
                    int i16 = absoluteGravity & 112;
                    if (i16 == 48) {
                        rectG.top = Math.max(rectG.top, rectG2.bottom);
                    } else if (i16 == 80) {
                        rectG.bottom = Math.max(rectG.bottom, getHeight() - rectG2.top);
                    }
                    int i17 = absoluteGravity & 7;
                    if (i17 == 3) {
                        rectG.left = Math.max(rectG.left, rectG2.right);
                    } else if (i17 == 5) {
                        rectG.right = Math.max(rectG.right, getWidth() - rectG2.left);
                    }
                }
                if (ek0Var5.h != 0 && view4.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = zz4.a;
                    if (view4.isLaidOut() && view4.getWidth() > 0 && view4.getHeight() > 0) {
                        ek0 ek0Var6 = (ek0) view4.getLayoutParams();
                        bk0 bk0Var2 = ek0Var6.a;
                        Rect rectG7 = g();
                        Rect rectG8 = g();
                        rectG8.set(view4.getLeft(), view4.getTop(), view4.getRight(), view4.getBottom());
                        if (bk0Var2 == null || !bk0Var2.e(view4)) {
                            rectG7.set(rectG8);
                        } else if (!rectG8.contains(rectG7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectG7.toShortString() + " | Bounds:" + rectG8.toShortString());
                        }
                        rectG8.setEmpty();
                        n83Var.a(rectG8);
                        if (rectG7.isEmpty()) {
                            rectG7.setEmpty();
                            n83Var.a(rectG7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(ek0Var6.h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i8 = (rectG7.top - ((ViewGroup.MarginLayoutParams) ek0Var6).topMargin) - ek0Var6.j) >= (i9 = rectG.top)) {
                                z = false;
                            } else {
                                w(i9 - i8, view4);
                                z = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectG7.bottom) - ((ViewGroup.MarginLayoutParams) ek0Var6).bottomMargin) + ek0Var6.j) < (i7 = rectG.bottom)) {
                                w(height - i7, view4);
                                z = true;
                            }
                            if (!z) {
                                w(0, view4);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i5 = (rectG7.left - ((ViewGroup.MarginLayoutParams) ek0Var6).leftMargin) - ek0Var6.i) >= (i6 = rectG.left)) {
                                z2 = false;
                            } else {
                                v(i6 - i5, view4);
                                z2 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectG7.right) - ((ViewGroup.MarginLayoutParams) ek0Var6).rightMargin) + ek0Var6.i) < (i4 = rectG.right)) {
                                v(width - i4, view4);
                                z2 = true;
                            }
                            if (!z2) {
                                v(0, view4);
                            }
                            rectG7.setEmpty();
                            n83Var.a(rectG7);
                        }
                    }
                }
                if (i != 2) {
                    rect = rect3;
                    rect.set(((ek0) view4.getLayoutParams()).p);
                    if (rect.equals(rectG2)) {
                        arrayList = arrayList3;
                        i3 = i15;
                    } else {
                        ((ek0) view4.getLayoutParams()).p.set(rectG2);
                    }
                } else {
                    rect = rect3;
                }
                int i18 = i2 + 1;
                i3 = i15;
                while (true) {
                    arrayList = arrayList3;
                    if (i18 >= i3) {
                        break;
                    }
                    View view5 = (View) arrayList.get(i18);
                    ek0 ek0Var7 = (ek0) view5.getLayoutParams();
                    bk0 bk0Var3 = ek0Var7.a;
                    if (bk0Var3 != null && bk0Var3.f(view5, view4)) {
                        if (i == 0 && ek0Var7.o) {
                            ek0Var7.o = false;
                        } else {
                            if (i != 2) {
                                zH = bk0Var3.h(this, view5, view4);
                            } else {
                                bk0Var3.i(this, view4);
                                zH = true;
                            }
                            if (i == 1) {
                                ek0Var7.o = zH;
                            }
                        }
                    }
                    i18++;
                    arrayList3 = arrayList;
                }
            } else {
                arrayList = arrayList2;
                i3 = size;
                rect = rectG3;
                i2 = i11;
            }
            i11 = i2 + 1;
            rectG3 = rect;
            size = i3;
            arrayList2 = arrayList;
        }
    }

    public final void q(int i, View view) {
        int i2;
        ek0 ek0Var = (ek0) view.getLayoutParams();
        View view2 = ek0Var.k;
        if (view2 == null && ek0Var.f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        n83 n83Var = r0;
        if (view2 != null) {
            Rect rectG = g();
            Rect rectG2 = g();
            try {
                k(view2, rectG);
                ek0 ek0Var2 = (ek0) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                l(i, rectG, rectG2, ek0Var2, measuredWidth, measuredHeight);
                h(ek0Var2, rectG2, measuredWidth, measuredHeight);
                view.layout(rectG2.left, rectG2.top, rectG2.right, rectG2.bottom);
                return;
            } finally {
                rectG.setEmpty();
                n83Var.a(rectG);
                rectG2.setEmpty();
                n83Var.a(rectG2);
            }
        }
        int i3 = ek0Var.e;
        if (i3 < 0) {
            ek0 ek0Var3 = (ek0) view.getLayoutParams();
            Rect rectG3 = g();
            rectG3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) ek0Var3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) ek0Var3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) ek0Var3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) ek0Var3).bottomMargin);
            if (this.h0 != null) {
                WeakHashMap weakHashMap = zz4.a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectG3.left = this.h0.b() + rectG3.left;
                    rectG3.top = this.h0.d() + rectG3.top;
                    rectG3.right -= this.h0.c();
                    rectG3.bottom -= this.h0.a();
                }
            }
            Rect rectG4 = g();
            int i4 = ek0Var3.c;
            if ((i4 & 7) == 0) {
                i4 |= 8388611;
            }
            if ((i4 & 112) == 0) {
                i4 |= 48;
            }
            Gravity.apply(i4, view.getMeasuredWidth(), view.getMeasuredHeight(), rectG3, rectG4, i);
            view.layout(rectG4.left, rectG4.top, rectG4.right, rectG4.bottom);
            rectG3.setEmpty();
            n83Var.a(rectG3);
            rectG4.setEmpty();
            n83Var.a(rectG4);
            return;
        }
        ek0 ek0Var4 = (ek0) view.getLayoutParams();
        int i5 = ek0Var4.c;
        if (i5 == 0) {
            i5 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i == 1) {
            i3 = width - i3;
        }
        int iM = m(i3) - measuredWidth2;
        if (i6 == 1) {
            iM += measuredWidth2 / 2;
        } else if (i6 == 5) {
            iM += measuredWidth2;
        }
        if (i7 != 16) {
            i2 = i7 != 80 ? 0 : measuredHeight2;
        } else {
            i2 = measuredHeight2 / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) ek0Var4).leftMargin, Math.min(iM, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) ek0Var4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) ek0Var4).topMargin, Math.min(i2, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) ek0Var4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    public final void r(int i, int i2, int i3, View view) {
        measureChildWithMargins(view, i, i2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        bk0 bk0Var = ((ek0) view.getLayoutParams()).a;
        if (bk0Var == null || !bk0Var.q(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.a0) {
            return;
        }
        u(false);
        this.a0 = true;
    }

    public final boolean s(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.T;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i2 = childCount - 1; i2 >= 0; i2--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i2) : i2));
        }
        be2 be2Var = q0;
        if (be2Var != null) {
            Collections.sort(arrayList, be2Var);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zK = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) arrayList.get(i3);
            bk0 bk0Var = ((ek0) view.getLayoutParams()).a;
            if (zK && actionMasked != 0) {
                if (bk0Var != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i == 0) {
                        bk0Var.k(this, view, motionEventObtain);
                    } else if (i == 1) {
                        bk0Var.v(this, view, motionEventObtain);
                    }
                }
            } else if (!zK && bk0Var != null) {
                if (i == 0) {
                    zK = bk0Var.k(this, view, motionEvent);
                } else if (i == 1) {
                    zK = bk0Var.v(this, view, motionEvent);
                }
                if (zK) {
                    this.d0 = view;
                }
            }
        }
        arrayList.clear();
        return zK;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        x();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.k0 = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.j0;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.j0 = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.j0.setState(getDrawableState());
                }
                Drawable drawable3 = this.j0;
                WeakHashMap weakHashMap = zz4.a;
                nx0.b(drawable3, getLayoutDirection());
                this.j0.setVisible(getVisibility() == 0, false);
                this.j0.setCallback(this);
            }
            WeakHashMap weakHashMap2 = zz4.a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? gj0.b(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.j0;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        this.j0.setVisible(z, false);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:38:0x0095
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void t() {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.t():void");
    }

    public final void u(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            bk0 bk0Var = ((ek0) childAt.getLayoutParams()).a;
            if (bk0Var != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    bk0Var.k(this, childAt, motionEventObtain);
                } else {
                    bk0Var.v(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((ek0) getChildAt(i2).getLayoutParams()).getClass();
        }
        this.d0 = null;
        this.a0 = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.j0;
    }

    public final void x() {
        WeakHashMap weakHashMap = zz4.a;
        if (!getFitsSystemWindows()) {
            nz4.u(this, null);
            return;
        }
        if (this.l0 == null) {
            this.l0 = new w4(this);
        }
        nz4.u(this, this.l0);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ek0) {
            return new ek0((ek0) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new ek0((ViewGroup.MarginLayoutParams) layoutParams) : new ek0(layoutParams);
    }
}

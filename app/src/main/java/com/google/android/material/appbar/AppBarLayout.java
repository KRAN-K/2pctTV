package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.ab;
import defpackage.af3;
import defpackage.ak0;
import defpackage.bk0;
import defpackage.da2;
import defpackage.ek0;
import defpackage.hj0;
import defpackage.ka0;
import defpackage.kk5;
import defpackage.l06;
import defpackage.l26;
import defpackage.m35;
import defpackage.n96;
import defpackage.nx0;
import defpackage.nz4;
import defpackage.o06;
import defpackage.ok1;
import defpackage.qj5;
import defpackage.qk1;
import defpackage.r55;
import defpackage.si5;
import defpackage.sp5;
import defpackage.tj5;
import defpackage.uj5;
import defpackage.vc;
import defpackage.vv3;
import defpackage.w;
import defpackage.wc;
import defpackage.yp2;
import defpackage.zj5;
import defpackage.zz4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements ak0 {
    public static final /* synthetic */ int s0 = 0;
    public int R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public int W;
    public r55 a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public WeakReference g0;
    public final boolean h0;
    public ValueAnimator i0;
    public final ValueAnimator.AnimatorUpdateListener j0;
    public final ArrayList k0;
    public final long l0;
    public final TimeInterpolator m0;
    public int[] n0;
    public Drawable o0;
    public Integer p0;
    public final float q0;
    public Behavior r0;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class ScrollingViewBehavior extends qk1 {
        public ScrollingViewBehavior() {
        }

        public static AppBarLayout z(ArrayList arrayList) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                View view = (View) arrayList.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // defpackage.bk0
        public final boolean f(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // defpackage.bk0
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            bk0 bk0Var = ((ek0) view2.getLayoutParams()).a;
            if (bk0Var instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) bk0Var).a0) + this.V) - y(view2);
                WeakHashMap weakHashMap = zz4.a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.e0) {
                return false;
            }
            appBarLayout.e(appBarLayout.f(view));
            return false;
        }

        @Override // defpackage.bk0
        public final void i(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                zz4.m(coordinatorLayout, null);
            }
        }

        @Override // defpackage.bk0
        public final boolean q(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout appBarLayoutZ = z(coordinatorLayout.j(view));
            if (appBarLayoutZ != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.T;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    appBarLayoutZ.d(false, !z, true);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, af3.E);
            this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        Integer numValueOf;
        super(si5.c(context, attributeSet, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout), attributeSet, R.attr.appBarLayoutStyle);
        this.S = -1;
        this.T = -1;
        this.U = -1;
        int i = 0;
        this.W = 0;
        this.k0 = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        int i2 = Build.VERSION.SDK_INT;
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray typedArrayL = kk5.l(context3, attributeSet, l06.a, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (typedArrayL.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayL.getResourceId(0, 0)));
            }
            typedArrayL.recycle();
            TypedArray typedArrayL2 = kk5.l(context2, attributeSet, af3.a, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
            Drawable drawable = typedArrayL2.getDrawable(0);
            WeakHashMap weakHashMap = zz4.a;
            setBackground(drawable);
            int i3 = 6;
            final ColorStateList colorStateListB = tj5.b(context2, typedArrayL2, 6);
            this.h0 = colorStateListB != null;
            final ColorStateList colorStateListA = n96.a(getBackground());
            if (colorStateListA != null) {
                final da2 da2Var = new da2();
                da2Var.k(colorStateListA);
                if (colorStateListB != null) {
                    Context context4 = getContext();
                    TypedValue typedValueB = qj5.b(context4, R.attr.colorSurface);
                    if (typedValueB != null) {
                        int i4 = typedValueB.resourceId;
                        numValueOf = Integer.valueOf(i4 != 0 ? hj0.a(context4, i4) : typedValueB.data);
                    } else {
                        numValueOf = null;
                    }
                    final Integer num = numValueOf;
                    this.j0 = new ValueAnimator.AnimatorUpdateListener() { // from class: uc
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num2;
                            AppBarLayout appBarLayout = this.a;
                            ArrayList arrayList = appBarLayout.k0;
                            int iF = sj5.f(colorStateListA.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue(), colorStateListB.getDefaultColor());
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iF);
                            da2 da2Var2 = da2Var;
                            da2Var2.k(colorStateListValueOf);
                            if (appBarLayout.o0 != null && (num2 = appBarLayout.p0) != null && num2.equals(num)) {
                                mx0.g(appBarLayout.o0, iF);
                            }
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            int size = arrayList.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj = arrayList.get(i5);
                                i5++;
                                if (obj != null) {
                                    throw new ClassCastException();
                                }
                                if (da2Var2.R.c != null) {
                                    throw null;
                                }
                            }
                        }
                    };
                    setBackground(da2Var);
                } else {
                    da2Var.i(context2);
                    this.j0 = new vc(this, da2Var, i);
                    setBackground(da2Var);
                }
            }
            this.l0 = o06.c(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.m0 = o06.d(context2, R.attr.motionEasingStandardInterpolator, ab.a);
            if (typedArrayL2.hasValue(4)) {
                d(typedArrayL2.getBoolean(4, false), false, false);
            }
            if (typedArrayL2.hasValue(3)) {
                l06.b(this, typedArrayL2.getDimensionPixelSize(3, 0));
            }
            if (i2 >= 26) {
                if (typedArrayL2.hasValue(2)) {
                    setKeyboardNavigationCluster(typedArrayL2.getBoolean(2, false));
                }
                if (typedArrayL2.hasValue(1)) {
                    setTouchscreenBlocksFocus(typedArrayL2.getBoolean(1, false));
                }
            }
            this.q0 = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.e0 = typedArrayL2.getBoolean(5, false);
            this.f0 = typedArrayL2.getResourceId(7, -1);
            setStatusBarForeground(typedArrayL2.getDrawable(8));
            typedArrayL2.recycle();
            nz4.u(this, new m35(this, i3));
        } catch (Throwable th) {
            typedArrayL.recycle();
            throw th;
        }
    }

    public static wc b(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            wc wcVar = new wc((LinearLayout.LayoutParams) layoutParams);
            wcVar.a = 1;
            return wcVar;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            wc wcVar2 = new wc((ViewGroup.MarginLayoutParams) layoutParams);
            wcVar2.a = 1;
            return wcVar2;
        }
        wc wcVar3 = new wc(layoutParams);
        wcVar3.a = 1;
        return wcVar3;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final wc generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        wc wcVar = new wc(context, attributeSet);
        wcVar.a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, af3.b);
        wcVar.a = typedArrayObtainStyledAttributes.getInt(1, 0);
        wcVar.b = typedArrayObtainStyledAttributes.getInt(0, 0) != 1 ? null : new sp5(1);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            wcVar.c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return wcVar;
    }

    public final void c() {
        Behavior behavior = this.r0;
        d dVarF = (behavior == null || this.S == -1 || this.W != 0) ? null : behavior.F(w.S, this);
        this.S = -1;
        this.T = -1;
        this.U = -1;
        if (dVarF != null) {
            Behavior behavior2 = this.r0;
            if (behavior2.d0 != null) {
                return;
            }
            behavior2.d0 = dVarF;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof wc;
    }

    public final void d(boolean z, boolean z2, boolean z3) {
        this.W = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.o0 == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.R);
        this.o0.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.o0;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final boolean e(boolean z) {
        if (this.b0 || this.d0 == z) {
            return false;
        }
        this.d0 = z;
        refreshDrawableState();
        if (!(getBackground() instanceof da2)) {
            return true;
        }
        if (this.h0) {
            g(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
            return true;
        }
        if (!this.e0) {
            return true;
        }
        float f = this.q0;
        g(z ? 0.0f : f, z ? f : 0.0f);
        return true;
    }

    public final boolean f(View view) {
        int i;
        if (this.g0 == null && (i = this.f0) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f0);
            }
            if (viewFindViewById != null) {
                this.g0 = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.g0;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    public final void g(float f, float f2) {
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        this.i0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.l0);
        this.i0.setInterpolator(this.m0);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.j0;
        if (animatorUpdateListener != null) {
            this.i0.addUpdateListener(animatorUpdateListener);
        }
        this.i0.start();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        wc wcVar = new wc(-1, -2);
        wcVar.a = 1;
        return wcVar;
    }

    @Override // defpackage.ak0
    public bk0 getBehavior() {
        Behavior behavior = new Behavior();
        this.r0 = behavior;
        return behavior;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i = this.T;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                wc wcVar = (wc) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i3 = wcVar.a;
                if ((i3 & 5) != 5) {
                    if (i2 > 0) {
                        break;
                    }
                } else {
                    int i4 = ((LinearLayout.LayoutParams) wcVar).topMargin + ((LinearLayout.LayoutParams) wcVar).bottomMargin;
                    if ((i3 & 8) != 0) {
                        WeakHashMap weakHashMap = zz4.a;
                        minimumHeight = childAt.getMinimumHeight();
                    } else {
                        if ((i3 & 2) != 0) {
                            WeakHashMap weakHashMap2 = zz4.a;
                            minimumHeight = measuredHeight - childAt.getMinimumHeight();
                        } else {
                            iMin = i4 + measuredHeight;
                        }
                        if (childCount == 0) {
                            WeakHashMap weakHashMap3 = zz4.a;
                            if (childAt.getFitsSystemWindows()) {
                                iMin = Math.min(iMin, measuredHeight - getTopInset());
                            }
                        }
                        i2 += iMin;
                    }
                    iMin = minimumHeight + i4;
                    if (childCount == 0) {
                        WeakHashMap weakHashMap4 = zz4.a;
                        if (childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i2 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i2);
        this.T = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i = this.U;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                wc wcVar = (wc) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) wcVar).topMargin + ((LinearLayout.LayoutParams) wcVar).bottomMargin + childAt.getMeasuredHeight();
                int i3 = wcVar.a;
                if ((i3 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i3 & 2) != 0) {
                    WeakHashMap weakHashMap = zz4.a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.U = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f0;
    }

    public da2 getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof da2) {
            return (da2) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = zz4.a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.W;
    }

    public Drawable getStatusBarForeground() {
        return this.o0;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        r55 r55Var = this.a0;
        if (r55Var != null) {
            return r55Var.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.S;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                wc wcVar = (wc) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i3 = wcVar.a;
                if ((i3 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) wcVar).topMargin + ((LinearLayout.LayoutParams) wcVar).bottomMargin + minimumHeight;
                if (i2 == 0) {
                    WeakHashMap weakHashMap = zz4.a;
                    if (childAt.getFitsSystemWindows()) {
                        topInset -= getTopInset();
                    }
                }
                minimumHeight = topInset;
                if ((i3 & 2) != 0) {
                    WeakHashMap weakHashMap2 = zz4.a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.S = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uj5.d(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        if (this.n0 == null) {
            this.n0 = new int[4];
        }
        int[] iArr = this.n0;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.c0;
        iArr[0] = z ? R.attr.state_liftable : -2130969770;
        iArr[1] = (z && this.d0) ? R.attr.state_lifted : -2130969771;
        iArr[2] = z ? R.attr.state_collapsible : -2130969766;
        iArr[3] = (z && this.d0) ? R.attr.state_collapsed : -2130969765;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.g0;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.g0 = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        WeakHashMap weakHashMap = zz4.a;
        boolean z2 = true;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    getChildAt(childCount).offsetTopAndBottom(topInset);
                }
            }
        }
        c();
        this.V = false;
        int childCount2 = getChildCount();
        for (int i5 = 0; i5 < childCount2; i5++) {
            if (((wc) getChildAt(i5).getLayoutParams()).c != null) {
                this.V = true;
                break;
            }
        }
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.b0) {
            return;
        }
        if (!this.e0) {
            int childCount3 = getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount3) {
                    z2 = false;
                    break;
                }
                int i7 = ((wc) getChildAt(i6).getLayoutParams()).a;
                if ((i7 & 1) == 1 && (i7 & 10) != 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        if (this.c0 != z2) {
            this.c0 = z2;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = zz4.a;
            if (getFitsSystemWindows() && getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                    int measuredHeight = getMeasuredHeight();
                    if (mode == Integer.MIN_VALUE) {
                        measuredHeight = zj5.b(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i2));
                    } else if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                    setMeasuredDimension(getMeasuredWidth(), measuredHeight);
                }
            }
        }
        c();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        uj5.b(this, f);
    }

    public void setExpanded(boolean z) {
        WeakHashMap weakHashMap = zz4.a;
        d(z, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z) {
        this.e0 = z;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f0 = -1;
        if (view != null) {
            this.g0 = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.g0;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.g0 = null;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.f0 = i;
        WeakReference weakReference = this.g0;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.g0 = null;
    }

    public void setLiftableOverrideEnabled(boolean z) {
        this.b0 = z;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.o0;
        if (drawable2 != drawable) {
            Integer numValueOf = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.o0 = drawableMutate;
            if (drawableMutate instanceof da2) {
                numValueOf = Integer.valueOf(((da2) drawableMutate).l0);
            } else {
                ColorStateList colorStateListA = n96.a(drawableMutate);
                if (colorStateListA != null) {
                    numValueOf = Integer.valueOf(colorStateListA.getDefaultColor());
                }
            }
            this.p0 = numValueOf;
            Drawable drawable3 = this.o0;
            boolean z = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.o0.setState(getDrawableState());
                }
                Drawable drawable4 = this.o0;
                WeakHashMap weakHashMap = zz4.a;
                nx0.b(drawable4, getLayoutDirection());
                this.o0.setVisible(getVisibility() == 0, false);
                this.o0.setCallback(this);
            }
            if (this.o0 != null && getTopInset() > 0) {
                z = true;
            }
            setWillNotDraw(!z);
            WeakHashMap weakHashMap2 = zz4.a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(l26.h(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        l06.b(this, f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.o0;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return b(layoutParams);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class BaseBehavior<T extends AppBarLayout> extends ok1 {
        public int a0;
        public int b0;
        public ValueAnimator c0;
        public d d0;
        public WeakReference e0;

        public BaseBehavior() {
            this.W = -1;
            this.Y = -1;
        }

        public static View B(BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (((ek0) childAt.getLayoutParams()).a instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        public static View D(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof yp2) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x005d  */
        public static void H(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, boolean z) {
            View childAt;
            boolean zF;
            int iAbs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = appBarLayout.getChildAt(i3);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    break;
                } else {
                    i3++;
                }
            }
            if (childAt != null) {
                int i4 = ((wc) childAt.getLayoutParams()).a;
                if ((i4 & 1) != 0) {
                    WeakHashMap weakHashMap = zz4.a;
                    int minimumHeight = childAt.getMinimumHeight();
                    zF = true;
                    if (i2 <= 0 || (i4 & 12) == 0 ? (i4 & 2) == 0 || (-i) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset() : (-i) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset()) {
                        zF = false;
                    }
                } else {
                    zF = false;
                }
            } else {
                zF = false;
            }
            if (appBarLayout.e0) {
                zF = appBarLayout.f(D(coordinatorLayout));
            }
            boolean zE = appBarLayout.e(zF);
            if (!z) {
                if (zE) {
                    List list = (List) ((vv3) coordinatorLayout.S.T).getOrDefault(appBarLayout, null);
                    ArrayList arrayList = coordinatorLayout.U;
                    arrayList.clear();
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        bk0 bk0Var = ((ek0) ((View) arrayList.get(i5)).getLayoutParams()).a;
                        if (bk0Var instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) bk0Var).W == 0) {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (appBarLayout.getBackground() != null) {
                appBarLayout.getBackground().jumpToCurrentState();
            }
            if (appBarLayout.getForeground() != null) {
                appBarLayout.getForeground().jumpToCurrentState();
            }
            if (appBarLayout.getStateListAnimator() != null) {
                appBarLayout.getStateListAnimator().jumpToCurrentState();
            }
        }

        public final void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            int iAbs = Math.abs(y() - i);
            float fAbs = Math.abs(0.0f);
            int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iY = y();
            if (iY == i) {
                ValueAnimator valueAnimator = this.c0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.c0.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.c0;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.c0 = valueAnimator3;
                valueAnimator3.setInterpolator(ab.e);
                this.c0.addUpdateListener(new a(coordinatorLayout, this, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.c0.setDuration(Math.min(iRound, 600));
            this.c0.setIntValues(iY, i);
            this.c0.start();
        }

        /* JADX WARN: Code duplicated, block: B:9:0x002b  */
        public final void E(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int[] iArr) {
            AppBarLayout appBarLayout2;
            int i2;
            int downNestedPreScrollRange;
            if (i == 0) {
                appBarLayout2 = appBarLayout;
            } else {
                if (i < 0) {
                    i2 = -appBarLayout.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i2;
                } else {
                    i2 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i3 = i2;
                int i4 = downNestedPreScrollRange;
                if (i3 != i4) {
                    appBarLayout2 = appBarLayout;
                    iArr[1] = z(coordinatorLayout, appBarLayout2, y() - i, i3, i4);
                } else {
                    appBarLayout2 = appBarLayout;
                }
            }
            if (appBarLayout2.e0) {
                appBarLayout2.e(appBarLayout2.f(view));
            }
        }

        public final d F(Parcelable parcelable, AppBarLayout appBarLayout) {
            int iW = w();
            int childCount = appBarLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = appBarLayout.getChildAt(i);
                int bottom = childAt.getBottom() + iW;
                if (childAt.getTop() + iW <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = w.S;
                    }
                    d dVar = new d(parcelable);
                    boolean z = iW == 0;
                    dVar.U = z;
                    dVar.T = !z && (-iW) >= appBarLayout.getTotalScrollRange();
                    dVar.V = i;
                    WeakHashMap weakHashMap = zz4.a;
                    dVar.X = bottom == appBarLayout.getTopInset() + childAt.getMinimumHeight();
                    dVar.W = bottom / childAt.getHeight();
                    return dVar;
                }
            }
            return null;
        }

        public final void G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int paddingTop = appBarLayout.getPaddingTop() + appBarLayout.getTopInset();
            int iY = y() - paddingTop;
            int childCount = appBarLayout.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    i = -1;
                    break;
                }
                View childAt = appBarLayout.getChildAt(i);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                wc wcVar = (wc) childAt.getLayoutParams();
                if ((wcVar.a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) wcVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) wcVar).bottomMargin;
                }
                int i2 = -iY;
                if (top <= i2 && bottom >= i2) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                View childAt2 = appBarLayout.getChildAt(i);
                wc wcVar2 = (wc) childAt2.getLayoutParams();
                int i3 = wcVar2.a;
                if ((i3 & 17) == 17) {
                    int topInset = -childAt2.getTop();
                    int minimumHeight = -childAt2.getBottom();
                    if (i == 0) {
                        WeakHashMap weakHashMap = zz4.a;
                        if (appBarLayout.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                            topInset -= appBarLayout.getTopInset();
                        }
                    }
                    if ((i3 & 2) == 2) {
                        WeakHashMap weakHashMap2 = zz4.a;
                        minimumHeight += childAt2.getMinimumHeight();
                    } else if ((i3 & 5) == 5) {
                        WeakHashMap weakHashMap3 = zz4.a;
                        int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                        if (iY < minimumHeight2) {
                            topInset = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if ((i3 & 32) == 32) {
                        topInset += ((LinearLayout.LayoutParams) wcVar2).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) wcVar2).bottomMargin;
                    }
                    if (iY < (minimumHeight + topInset) / 2) {
                        topInset = minimumHeight;
                    }
                    C(coordinatorLayout, appBarLayout, zj5.b(topInset + paddingTop, -appBarLayout.getTotalScrollRange(), 0));
                }
            }
        }

        @Override // defpackage.p05, defpackage.bk0
        public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.l(coordinatorLayout, appBarLayout, i);
            int pendingAction = appBarLayout.getPendingAction();
            d dVar = this.d0;
            if (dVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i2 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z) {
                            C(coordinatorLayout, appBarLayout, i2);
                        } else {
                            A(coordinatorLayout, appBarLayout, i2);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z) {
                            C(coordinatorLayout, appBarLayout, 0);
                        } else {
                            A(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (dVar.T) {
                A(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (dVar.U) {
                A(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(dVar.V);
                int i3 = -childAt.getBottom();
                if (this.d0.X) {
                    WeakHashMap weakHashMap = zz4.a;
                    iRound = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i3;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.d0.W) + i3;
                }
                A(coordinatorLayout, appBarLayout, iRound);
            }
            appBarLayout.W = 0;
            this.d0 = null;
            int iB = zj5.b(w(), -appBarLayout.getTotalScrollRange(), 0);
            ka0 ka0Var = this.R;
            if (ka0Var == null) {
                this.S = iB;
            } else if (ka0Var.c != iB) {
                ka0Var.c = iB;
                ka0Var.a();
            }
            H(coordinatorLayout, appBarLayout, w(), 0, true);
            appBarLayout.R = w();
            if (!appBarLayout.willNotDraw()) {
                WeakHashMap weakHashMap2 = zz4.a;
                appBarLayout.postInvalidateOnAnimation();
            }
            if (zz4.d(coordinatorLayout) != null) {
                return true;
            }
            zz4.m(coordinatorLayout, new b(coordinatorLayout, this, appBarLayout));
            return true;
        }

        @Override // defpackage.bk0
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((ek0) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.r(i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), appBarLayout);
            return true;
        }

        @Override // defpackage.bk0
        public final /* bridge */ /* synthetic */ void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            E(coordinatorLayout, (AppBarLayout) view, view2, i2, iArr);
        }

        @Override // defpackage.bk0
        public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i3 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                iArr[1] = z(coordinatorLayout2, appBarLayout, y() - i3, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
            }
            if (i3 == 0 && zz4.d(coordinatorLayout2) == null) {
                zz4.m(coordinatorLayout2, new b(coordinatorLayout2, this, appBarLayout));
            }
        }

        @Override // defpackage.bk0
        public final void r(View view, Parcelable parcelable) {
            if (parcelable instanceof d) {
                this.d0 = (d) parcelable;
            } else {
                this.d0 = null;
            }
        }

        @Override // defpackage.bk0
        public final Parcelable s(View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            d dVarF = F(absSavedState, (AppBarLayout) view);
            return dVarF == null ? absSavedState : dVarF;
        }

        @Override // defpackage.bk0
        public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean z = (i & 2) != 0 && (appBarLayout.e0 || (appBarLayout.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()));
            if (z && (valueAnimator = this.c0) != null) {
                valueAnimator.cancel();
            }
            this.e0 = null;
            this.b0 = i2;
            return z;
        }

        @Override // defpackage.bk0
        public final void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.b0 == 0 || i == 1) {
                G(coordinatorLayout, appBarLayout);
                if (appBarLayout.e0) {
                    appBarLayout.e(appBarLayout.f(view2));
                }
            }
            this.e0 = new WeakReference(view2);
        }

        @Override // defpackage.ok1
        public final int y() {
            return w() + this.a0;
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00af  */
        /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:66:0x016b  */
        /* JADX WARN: Code duplicated, block: B:68:0x017b  */
        /* JADX WARN: Code duplicated, block: B:72:0x018d  */
        /* JADX WARN: Code duplicated, block: B:74:0x0194  */
        /* JADX WARN: Code duplicated, block: B:75:0x0196  */
        /* JADX WARN: Code duplicated, block: B:94:0x017e A[SYNTHETIC] */
        @Override // defpackage.ok1
        public final int z(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            int top;
            boolean z;
            int i4;
            List list;
            int i5;
            View view2;
            bk0 bk0Var;
            int i6;
            sp5 sp5Var;
            int topInset;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iY = y();
            int i7 = 0;
            if (i2 == 0 || iY < i2 || iY > i3) {
                this.a0 = 0;
            } else {
                int iB = zj5.b(i, i2, i3);
                if (iY != iB) {
                    if (!appBarLayout.V) {
                        top = iB;
                        break;
                    }
                    int iAbs = Math.abs(iB);
                    int childCount = appBarLayout.getChildCount();
                    int i8 = 0;
                    while (true) {
                        if (i8 < childCount) {
                            View childAt = appBarLayout.getChildAt(i8);
                            wc wcVar = (wc) childAt.getLayoutParams();
                            Interpolator interpolator = wcVar.c;
                            if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                                i8++;
                            } else if (interpolator != null) {
                                int i9 = wcVar.a;
                                if ((i9 & 1) != 0) {
                                    topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) wcVar).topMargin + ((LinearLayout.LayoutParams) wcVar).bottomMargin;
                                    if ((i9 & 2) != 0) {
                                        WeakHashMap weakHashMap = zz4.a;
                                        topInset -= childAt.getMinimumHeight();
                                    }
                                } else {
                                    topInset = 0;
                                }
                                WeakHashMap weakHashMap2 = zz4.a;
                                if (childAt.getFitsSystemWindows()) {
                                    topInset -= appBarLayout.getTopInset();
                                }
                                if (topInset > 0) {
                                    float f = topInset;
                                    top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f) * f)) * Integer.signum(iB);
                                    break;
                                }
                            }
                        }
                        top = iB;
                        break;
                    }
                    ka0 ka0Var = this.R;
                    int i10 = 1;
                    if (ka0Var != null) {
                        if (ka0Var.c != top) {
                            ka0Var.c = top;
                            ka0Var.a();
                            z = true;
                        }
                        int i11 = iY - iB;
                        this.a0 = iB - top;
                        if (z) {
                            i6 = 0;
                            while (i6 < appBarLayout.getChildCount()) {
                                wc wcVar2 = (wc) appBarLayout.getChildAt(i6).getLayoutParams();
                                sp5Var = wcVar2.b;
                                if (sp5Var == null && (wcVar2.a & i10) != 0) {
                                    View childAt2 = appBarLayout.getChildAt(i6);
                                    float fW = w();
                                    Rect rect = (Rect) sp5Var.S;
                                    Rect rect2 = (Rect) sp5Var.R;
                                    childAt2.getDrawingRect(rect2);
                                    appBarLayout.offsetDescendantRectToMyCoords(childAt2, rect2);
                                    rect2.offset(0, -appBarLayout.getTopInset());
                                    float fAbs = rect2.top - Math.abs(fW);
                                    if (fAbs <= 0.0f) {
                                        float fA = 1.0f - zj5.a(Math.abs(fAbs / rect2.height()), 0.0f, 1.0f);
                                        float fHeight = (-fAbs) - ((rect2.height() * 0.3f) * (1.0f - (fA * fA)));
                                        childAt2.setTranslationY(fHeight);
                                        childAt2.getDrawingRect(rect);
                                        rect.offset(0, (int) (-fHeight));
                                        if (fHeight >= rect.height()) {
                                            childAt2.setVisibility(4);
                                        } else {
                                            childAt2.setVisibility(0);
                                        }
                                        WeakHashMap weakHashMap3 = zz4.a;
                                        childAt2.setClipBounds(rect);
                                    } else {
                                        WeakHashMap weakHashMap4 = zz4.a;
                                        childAt2.setClipBounds(null);
                                        childAt2.setTranslationY(0.0f);
                                        childAt2.setVisibility(0);
                                    }
                                }
                                i6++;
                                i10 = 1;
                            }
                        }
                        if (!z && appBarLayout.V && (list = (List) ((vv3) coordinatorLayout.S.T).getOrDefault(appBarLayout, null)) != null && !list.isEmpty()) {
                            for (i5 = 0; i5 < list.size(); i5++) {
                                view2 = (View) list.get(i5);
                                bk0Var = ((ek0) view2.getLayoutParams()).a;
                                if (bk0Var != null) {
                                    bk0Var.h(coordinatorLayout, view2, appBarLayout);
                                }
                            }
                        }
                        appBarLayout.R = w();
                        if (!appBarLayout.willNotDraw()) {
                            WeakHashMap weakHashMap5 = zz4.a;
                            appBarLayout.postInvalidateOnAnimation();
                        }
                        if (iB < iY) {
                            i4 = -1;
                        } else {
                            i4 = 1;
                        }
                        H(coordinatorLayout, appBarLayout, iB, i4, false);
                        i7 = i11;
                    } else {
                        this.S = top;
                    }
                    z = false;
                    int i12 = iY - iB;
                    this.a0 = iB - top;
                    if (z) {
                        i6 = 0;
                        while (i6 < appBarLayout.getChildCount()) {
                            wc wcVar3 = (wc) appBarLayout.getChildAt(i6).getLayoutParams();
                            sp5Var = wcVar3.b;
                            if (sp5Var == null) {
                            }
                            i6++;
                            i10 = 1;
                        }
                    }
                    if (!z) {
                        while (i5 < list.size()) {
                            view2 = (View) list.get(i5);
                            bk0Var = ((ek0) view2.getLayoutParams()).a;
                            if (bk0Var != null) {
                                bk0Var.h(coordinatorLayout, view2, appBarLayout);
                            }
                        }
                    }
                    appBarLayout.R = w();
                    if (!appBarLayout.willNotDraw()) {
                        WeakHashMap weakHashMap6 = zz4.a;
                        appBarLayout.postInvalidateOnAnimation();
                    }
                    if (iB < iY) {
                        i4 = -1;
                    } else {
                        i4 = 1;
                    }
                    H(coordinatorLayout, appBarLayout, iB, i4, false);
                    i7 = i12;
                }
            }
            if (zz4.d(coordinatorLayout) != null) {
                return i7;
            }
            zz4.m(coordinatorLayout, new b(coordinatorLayout, this, appBarLayout));
            return i7;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            this.W = -1;
            this.Y = -1;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        wc wcVar = new wc(-1, -2);
        wcVar.a = 1;
        return wcVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return b(layoutParams);
    }
}

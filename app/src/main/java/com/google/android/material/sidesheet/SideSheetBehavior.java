package com.google.android.material.sidesheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import defpackage.af3;
import defpackage.bk0;
import defpackage.cd2;
import defpackage.cv;
import defpackage.da2;
import defpackage.e05;
import defpackage.ek0;
import defpackage.fa2;
import defpackage.g22;
import defpackage.g92;
import defpackage.k60;
import defpackage.kn;
import defpackage.nz4;
import defpackage.oj;
import defpackage.qv3;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tj5;
import defpackage.tu3;
import defpackage.uu3;
import defpackage.v66;
import defpackage.x;
import defpackage.x3;
import defpackage.yu;
import defpackage.zz4;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends bk0 implements g92 {
    public v66 R;
    public final da2 S;
    public final ColorStateList T;
    public final uu3 U;
    public final cv V;
    public final float W;
    public final boolean X;
    public int Y;
    public e05 Z;
    public boolean a0;
    public final float b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public WeakReference g0;
    public WeakReference h0;
    public final int i0;
    public VelocityTracker j0;
    public fa2 k0;
    public int l0;
    public final LinkedHashSet m0;
    public final yu n0;

    public SideSheetBehavior() {
        this.V = new cv(this);
        this.X = true;
        this.Y = 5;
        this.b0 = 0.1f;
        this.i0 = -1;
        this.m0 = new LinkedHashSet();
        this.n0 = new yu(this, 1);
    }

    public final void A() {
        View view;
        WeakReference weakReference = this.g0;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        zz4.j(262144, view);
        zz4.h(0, view);
        zz4.j(1048576, view);
        zz4.h(0, view);
        int i = 5;
        if (this.Y != 5) {
            zz4.k(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS, new k60(this, i, 4));
        }
        int i2 = 3;
        if (this.Y != 3) {
            zz4.k(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, new k60(this, i2, 4));
        }
    }

    @Override // defpackage.g92
    public final void a() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        fa2 fa2Var = this.k0;
        if (fa2Var == null) {
            return;
        }
        kn knVar = fa2Var.f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        fa2Var.f = null;
        int i = 5;
        if (knVar == null || Build.VERSION.SDK_INT < 34) {
            w(5);
            return;
        }
        v66 v66Var = this.R;
        if (v66Var != null && v66Var.l() != 0) {
            i = 3;
        }
        x3 x3Var = new x3(this, 8);
        WeakReference weakReference = this.h0;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int iE = this.R.e(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: pv3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.a.R.r(marginLayoutParams, ab.c(iE, valueAnimator.getAnimatedFraction(), 0));
                    view.requestLayout();
                }
            };
        }
        fa2Var.b(knVar, i, x3Var, animatorUpdateListener);
    }

    @Override // defpackage.g92
    public final void b(kn knVar) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        fa2 fa2Var = this.k0;
        if (fa2Var == null) {
            return;
        }
        v66 v66Var = this.R;
        int i = (v66Var == null || v66Var.l() == 0) ? 5 : 3;
        kn knVar2 = fa2Var.f;
        fa2Var.f = knVar;
        if (knVar2 != null) {
            fa2Var.c(knVar.c, knVar.d == 0, i);
        }
        WeakReference weakReference = this.g0;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.g0.get();
        WeakReference weakReference2 = this.h0;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.R.r(marginLayoutParams, (int) ((view.getScaleX() * this.c0) + this.f0));
        view2.requestLayout();
    }

    @Override // defpackage.g92
    public final void c(kn knVar) {
        fa2 fa2Var = this.k0;
        if (fa2Var == null) {
            return;
        }
        fa2Var.f = knVar;
    }

    @Override // defpackage.g92
    public final void d() {
        fa2 fa2Var = this.k0;
        if (fa2Var == null) {
            return;
        }
        fa2Var.a();
    }

    @Override // defpackage.bk0
    public final void g(ek0 ek0Var) {
        this.g0 = null;
        this.Z = null;
        this.k0 = null;
    }

    @Override // defpackage.bk0
    public final void j() {
        this.g0 = null;
        this.Z = null;
        this.k0 = null;
    }

    @Override // defpackage.bk0
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        e05 e05Var;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && zz4.e(view) == null) || !this.X) {
            this.a0 = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.j0) != null) {
            velocityTracker.recycle();
            this.j0 = null;
        }
        if (this.j0 == null) {
            this.j0 = VelocityTracker.obtain();
        }
        this.j0.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.l0 = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.a0) {
            this.a0 = false;
            return false;
        }
        return (this.a0 || (e05Var = this.Z) == null || !e05Var.r(motionEvent)) ? false : true;
    }

    @Override // defpackage.bk0
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        View view2;
        View view3;
        int i2;
        View viewFindViewById;
        WeakHashMap weakHashMap = zz4.a;
        int i3 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference = this.g0;
        da2 da2Var = this.S;
        int iJ = 0;
        if (weakReference == null) {
            this.g0 = new WeakReference(view);
            this.k0 = new fa2(view);
            if (da2Var != null) {
                view.setBackground(da2Var);
                float fI = this.W;
                if (fI == -1.0f) {
                    fI = nz4.i(view);
                }
                da2Var.j(fI);
            } else {
                ColorStateList colorStateList = this.T;
                if (colorStateList != null) {
                    nz4.q(view, colorStateList);
                }
            }
            int i4 = this.Y == 5 ? 4 : 0;
            if (view.getVisibility() != i4) {
                view.setVisibility(i4);
            }
            A();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (zz4.e(view) == null) {
                zz4.n(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i5 = Gravity.getAbsoluteGravity(((ek0) view.getLayoutParams()).c, i) == 3 ? 1 : 0;
        v66 v66Var = this.R;
        if (v66Var == null || v66Var.l() != i5) {
            ek0 ek0Var = null;
            uu3 uu3Var = this.U;
            if (i5 == 0) {
                this.R = new g22(this, i3);
                if (uu3Var != null) {
                    WeakReference weakReference2 = this.g0;
                    if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof ek0)) {
                        ek0Var = (ek0) view3.getLayoutParams();
                    }
                    if (ek0Var == null || ((ViewGroup.MarginLayoutParams) ek0Var).rightMargin <= 0) {
                        tu3 tu3VarE = uu3Var.e();
                        tu3VarE.f = new x(0.0f);
                        tu3VarE.g = new x(0.0f);
                        uu3 uu3VarA = tu3VarE.a();
                        if (da2Var != null) {
                            da2Var.setShapeAppearanceModel(uu3VarA);
                        }
                    }
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalArgumentException(t00.o("Invalid sheet edge position value: ", i5, ". Must be 0 or 1."));
                }
                this.R = new g22(this, iJ);
                if (uu3Var != null) {
                    WeakReference weakReference3 = this.g0;
                    if (weakReference3 != null && (view2 = (View) weakReference3.get()) != null && (view2.getLayoutParams() instanceof ek0)) {
                        ek0Var = (ek0) view2.getLayoutParams();
                    }
                    if (ek0Var == null || ((ViewGroup.MarginLayoutParams) ek0Var).leftMargin <= 0) {
                        tu3 tu3VarE2 = uu3Var.e();
                        tu3VarE2.e = new x(0.0f);
                        tu3VarE2.h = new x(0.0f);
                        uu3 uu3VarA2 = tu3VarE2.a();
                        if (da2Var != null) {
                            da2Var.setShapeAppearanceModel(uu3VarA2);
                        }
                    }
                }
            }
        }
        if (this.Z == null) {
            this.Z = new e05(coordinatorLayout.getContext(), coordinatorLayout, this.n0);
        }
        int iJ2 = this.R.j(view);
        coordinatorLayout.q(i, view);
        this.d0 = coordinatorLayout.getWidth();
        this.e0 = this.R.k(coordinatorLayout);
        this.c0 = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f0 = marginLayoutParams != null ? this.R.b(marginLayoutParams) : 0;
        int i6 = this.Y;
        if (i6 == 1 || i6 == 2) {
            iJ = iJ2 - this.R.j(view);
        } else if (i6 != 3) {
            if (i6 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.Y);
            }
            iJ = this.R.g();
        }
        view.offsetLeftAndRight(iJ);
        if (this.h0 == null && (i2 = this.i0) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i2)) != null) {
            this.h0 = new WeakReference(viewFindViewById);
        }
        Iterator it = this.m0.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // defpackage.bk0
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // defpackage.bk0
    public final void r(View view, Parcelable parcelable) {
        int i = ((qv3) parcelable).T;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.Y = i;
    }

    @Override // defpackage.bk0
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new qv3(this);
    }

    @Override // defpackage.bk0
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.Y == 1 && actionMasked == 0) {
            return true;
        }
        if (y()) {
            this.Z.k(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.j0) != null) {
            velocityTracker.recycle();
            this.j0 = null;
        }
        if (this.j0 == null) {
            this.j0 = VelocityTracker.obtain();
        }
        this.j0.addMovement(motionEvent);
        if (y() && actionMasked == 2 && !this.a0 && y()) {
            float fAbs = Math.abs(this.l0 - motionEvent.getX());
            e05 e05Var = this.Z;
            if (fAbs > e05Var.b) {
                e05Var.b(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.a0;
    }

    public final void w(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(sc0.i(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.g0;
        if (weakReference == null || weakReference.get() == null) {
            x(i);
            return;
        }
        View view = (View) this.g0.get();
        oj ojVar = new oj(this, i, 6);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = zz4.a;
            if (view.isAttachedToWindow()) {
                view.post(ojVar);
                return;
            }
        }
        ojVar.run();
    }

    public final void x(int i) {
        View view;
        if (this.Y == i) {
            return;
        }
        this.Y = i;
        WeakReference weakReference = this.g0;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = this.Y == 5 ? 4 : 0;
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
        Iterator it = this.m0.iterator();
        if (it.hasNext()) {
            throw cd2.k(it);
        }
        A();
    }

    public final boolean y() {
        if (this.Z != null) {
            return this.X || this.Y == 1;
        }
        return false;
    }

    public final void z(View view, int i, boolean z) {
        int iF;
        if (i == 3) {
            iF = this.R.f();
        } else {
            if (i != 5) {
                throw new IllegalArgumentException(cd2.l(i, "Invalid state to get outer edge offset: "));
            }
            iF = this.R.g();
        }
        e05 e05Var = this.Z;
        if (e05Var == null || (!z ? e05Var.s(view, iF, view.getTop()) : e05Var.q(iF, view.getTop()))) {
            x(i);
        } else {
            x(2);
            this.V.b(i);
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.V = new cv(this);
        this.X = true;
        this.Y = 5;
        this.b0 = 0.1f;
        this.i0 = -1;
        this.m0 = new LinkedHashSet();
        this.n0 = new yu(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, af3.G);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.T = tj5.b(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.U = uu3.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.i0 = resourceId;
            WeakReference weakReference = this.h0;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.h0 = null;
            WeakReference weakReference2 = this.g0;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = zz4.a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        uu3 uu3Var = this.U;
        if (uu3Var != null) {
            da2 da2Var = new da2(uu3Var);
            this.S = da2Var;
            da2Var.i(context);
            ColorStateList colorStateList = this.T;
            if (colorStateList != null) {
                this.S.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.S.setTint(typedValue.data);
            }
        }
        this.W = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.X = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}

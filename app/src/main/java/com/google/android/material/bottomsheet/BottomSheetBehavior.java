package com.google.android.material.bottomsheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import defpackage.a55;
import defpackage.a91;
import defpackage.ab;
import defpackage.af;
import defpackage.af3;
import defpackage.av;
import defpackage.b55;
import defpackage.bk0;
import defpackage.bv;
import defpackage.ca2;
import defpackage.cd2;
import defpackage.cv;
import defpackage.da2;
import defpackage.e05;
import defpackage.ek0;
import defpackage.g92;
import defpackage.k92;
import defpackage.ka;
import defpackage.kn;
import defpackage.lz4;
import defpackage.m2;
import defpackage.n2;
import defpackage.nz4;
import defpackage.o2;
import defpackage.os;
import defpackage.sc0;
import defpackage.sp5;
import defpackage.tj5;
import defpackage.uu3;
import defpackage.wn4;
import defpackage.x3;
import defpackage.yu;
import defpackage.z45;
import defpackage.zi0;
import defpackage.zu;
import defpackage.zz4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends bk0 implements g92 {
    public boolean A0;
    public boolean B0;
    public int C0;
    public e05 D0;
    public boolean E0;
    public int F0;
    public boolean G0;
    public final float H0;
    public int I0;
    public int J0;
    public int K0;
    public WeakReference L0;
    public WeakReference M0;
    public final ArrayList N0;
    public VelocityTracker O0;
    public k92 P0;
    public int Q0;
    public final int R;
    public int R0;
    public boolean S;
    public boolean S0;
    public final float T;
    public HashMap T0;
    public final int U;
    public final SparseIntArray U0;
    public int V;
    public final yu V0;
    public boolean W;
    public int X;
    public final int Y;
    public final da2 Z;
    public final ColorStateList a0;
    public final int b0;
    public final int c0;
    public int d0;
    public final boolean e0;
    public final boolean f0;
    public final boolean g0;
    public final boolean h0;
    public final boolean i0;
    public final boolean j0;
    public final boolean k0;
    public final boolean l0;
    public int m0;
    public int n0;
    public final boolean o0;
    public final uu3 p0;
    public boolean q0;
    public final cv r0;
    public final ValueAnimator s0;
    public int t0;
    public int u0;
    public int v0;
    public final float w0;
    public int x0;
    public final float y0;
    public boolean z0;

    public BottomSheetBehavior() {
        this.R = 0;
        this.S = true;
        this.b0 = -1;
        this.c0 = -1;
        this.r0 = new cv(this);
        this.w0 = 0.5f;
        this.y0 = -1.0f;
        this.B0 = true;
        this.C0 = 4;
        this.H0 = 0.1f;
        this.N0 = new ArrayList();
        this.R0 = -1;
        this.U0 = new SparseIntArray();
        this.V0 = new yu(this, 0);
    }

    public static View A(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = zz4.a;
        if (nz4.p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewA = A(viewGroup.getChildAt(i));
            if (viewA != null) {
                return viewA;
            }
        }
        return null;
    }

    public static BottomSheetBehavior B(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ek0)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        bk0 bk0Var = ((ek0) layoutParams).a;
        if (bk0Var instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) bk0Var;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    public static int C(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    public final int D() {
        if (this.S) {
            return this.u0;
        }
        return Math.max(this.t0, this.i0 ? 0 : this.n0);
    }

    public final int E(int i) {
        if (i == 3) {
            return D();
        }
        if (i == 4) {
            return this.x0;
        }
        if (i == 5) {
            return this.K0;
        }
        if (i == 6) {
            return this.v0;
        }
        throw new IllegalArgumentException(cd2.l(i, "Invalid state to get top offset: "));
    }

    public final boolean F() {
        WeakReference weakReference = this.L0;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.L0.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void G(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.t0 = i;
        P(this.C0, true);
    }

    public final void H(boolean z) {
        if (this.S == z) {
            return;
        }
        this.S = z;
        if (this.L0 != null) {
            w();
        }
        L((this.S && this.C0 == 6) ? 3 : this.C0);
        P(this.C0, true);
        O();
    }

    public final void I(boolean z) {
        if (this.z0 != z) {
            this.z0 = z;
            if (!z && this.C0 == 5) {
                K(4);
            }
            O();
        }
    }

    public final void J(int i) {
        if (i == -1) {
            if (this.W) {
                return;
            } else {
                this.W = true;
            }
        } else {
            if (!this.W && this.V == i) {
                return;
            }
            this.W = false;
            this.V = Math.max(0, i);
        }
        R();
    }

    public final void K(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(sc0.i(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (this.z0 || i != 5) {
            int i2 = (i == 6 && this.S && E(i) <= this.u0) ? 3 : i;
            WeakReference weakReference = this.L0;
            if (weakReference == null || weakReference.get() == null) {
                L(i);
                return;
            }
            View view = (View) this.L0.get();
            af afVar = new af(this, view, i2);
            ViewParent parent = view.getParent();
            if (parent != null && parent.isLayoutRequested()) {
                WeakHashMap weakHashMap = zz4.a;
                if (view.isAttachedToWindow()) {
                    view.post(afVar);
                    return;
                }
            }
            afVar.run();
        }
    }

    public final void L(int i) {
        View view;
        if (this.C0 == i) {
            return;
        }
        this.C0 = i;
        if (i != 4 && i != 3 && i != 6) {
            boolean z = this.z0;
        }
        WeakReference weakReference = this.L0;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = 0;
        if (i == 3) {
            Q(true);
        } else if (i == 6 || i == 5 || i == 4) {
            Q(false);
        }
        P(i, true);
        while (true) {
            ArrayList arrayList = this.N0;
            if (i2 >= arrayList.size()) {
                O();
                return;
            } else {
                ((av) arrayList.get(i2)).c(i, view);
                i2++;
            }
        }
    }

    public final boolean M(View view, float f) {
        if (this.A0) {
            return true;
        }
        if (view.getTop() < this.x0) {
            return false;
        }
        return Math.abs(((f * this.H0) + ((float) view.getTop())) - ((float) this.x0)) / ((float) y()) > 0.5f;
    }

    public final void N(View view, int i, boolean z) {
        int iE = E(i);
        e05 e05Var = this.D0;
        if (e05Var == null || (!z ? e05Var.s(view, view.getLeft(), iE) : e05Var.q(view.getLeft(), iE))) {
            L(i);
            return;
        }
        L(2);
        P(i, true);
        this.r0.b(i);
    }

    public final void O() {
        View view;
        int id;
        WeakReference weakReference = this.L0;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        zz4.j(524288, view);
        zz4.h(0, view);
        zz4.j(262144, view);
        zz4.h(0, view);
        zz4.j(1048576, view);
        zz4.h(0, view);
        SparseIntArray sparseIntArray = this.U0;
        int i = sparseIntArray.get(0, -1);
        if (i != -1) {
            zz4.j(i, view);
            zz4.h(0, view);
            sparseIntArray.delete(0);
        }
        if (!this.S && this.C0 != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            zu zuVar = new zu(this, 6);
            ArrayList arrayListF = zz4.f(view);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayListF.size()) {
                    int i3 = 0;
                    int i4 = -1;
                    while (true) {
                        int[] iArr = zz4.d;
                        if (i3 >= 32 || i4 != -1) {
                            break;
                        }
                        int i5 = iArr[i3];
                        boolean z = true;
                        for (int i6 = 0; i6 < arrayListF.size(); i6++) {
                            z &= ((AccessibilityNodeInfoCompat.AccessibilityActionCompat) arrayListF.get(i6)).getId() != i5;
                        }
                        if (z) {
                            i4 = i5;
                        }
                        i3++;
                    }
                    id = i4;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfoCompat.AccessibilityActionCompat) arrayListF.get(i2)).getLabel())) {
                    id = ((AccessibilityNodeInfoCompat.AccessibilityActionCompat) arrayListF.get(i2)).getId();
                    break;
                }
                i2++;
            }
            if (id != -1) {
                AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(id, string, zuVar);
                View.AccessibilityDelegate accessibilityDelegateD = zz4.d(view);
                o2 o2Var = accessibilityDelegateD == null ? null : accessibilityDelegateD instanceof n2 ? ((n2) accessibilityDelegateD).a : new o2(accessibilityDelegateD);
                if (o2Var == null) {
                    o2Var = new o2();
                }
                zz4.m(view, o2Var);
                zz4.j(accessibilityActionCompat.getId(), view);
                zz4.f(view).add(accessibilityActionCompat);
                zz4.h(0, view);
            }
            sparseIntArray.put(0, id);
        }
        if (this.z0 && this.C0 != 5) {
            zz4.k(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS, new zu(this, 5));
        }
        int i7 = this.C0;
        if (i7 == 3) {
            zz4.k(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, new zu(this, this.S ? 4 : 6));
            return;
        }
        if (i7 == 4) {
            zz4.k(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, new zu(this, this.S ? 3 : 6));
        } else {
            if (i7 != 6) {
                return;
            }
            zz4.k(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, new zu(this, 4));
            zz4.k(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, new zu(this, 3));
        }
    }

    public final void P(int i, boolean z) {
        da2 da2Var;
        if (i == 2) {
            return;
        }
        boolean z2 = this.C0 == 3 && (this.o0 || F());
        if (this.q0 == z2 || (da2Var = this.Z) == null) {
            return;
        }
        this.q0 = z2;
        ValueAnimator valueAnimator = this.s0;
        if (z && valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(da2Var.R.i, z2 ? x() : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float fX = this.q0 ? x() : 1.0f;
        ca2 ca2Var = da2Var.R;
        if (ca2Var.i != fX) {
            ca2Var.i = fX;
            da2Var.V = true;
            da2Var.invalidateSelf();
        }
    }

    public final void Q(boolean z) {
        WeakReference weakReference = this.L0;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.T0 != null) {
                    return;
                } else {
                    this.T0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.L0.get() && z) {
                    this.T0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.T0 = null;
        }
    }

    public final void R() {
        View view;
        if (this.L0 != null) {
            w();
            if (this.C0 != 4 || (view = (View) this.L0.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // defpackage.g92
    public final void a() {
        k92 k92Var = this.P0;
        if (k92Var == null) {
            return;
        }
        int i = k92Var.d;
        int i2 = k92Var.c;
        kn knVar = k92Var.f;
        k92Var.f = null;
        if (knVar != null) {
            float f = knVar.c;
            if (Build.VERSION.SDK_INT >= 34) {
                if (!this.z0) {
                    AnimatorSet animatorSetA = k92Var.a();
                    animatorSetA.setDuration(ab.c(i2, f, i));
                    animatorSetA.start();
                    K(4);
                    return;
                }
                x3 x3Var = new x3(this, 3);
                View view = k92Var.b;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
                objectAnimatorOfFloat.setInterpolator(new a91(1));
                objectAnimatorOfFloat.setDuration(ab.c(i2, f, i));
                objectAnimatorOfFloat.addListener(new x3(k92Var, 6));
                objectAnimatorOfFloat.addListener(x3Var);
                objectAnimatorOfFloat.start();
                return;
            }
        }
        K(this.z0 ? 5 : 4);
    }

    @Override // defpackage.g92
    public final void b(kn knVar) {
        k92 k92Var = this.P0;
        if (k92Var == null) {
            return;
        }
        kn knVar2 = k92Var.f;
        k92Var.f = knVar;
        if (knVar2 == null) {
            return;
        }
        k92Var.b(knVar.c);
    }

    @Override // defpackage.g92
    public final void c(kn knVar) {
        k92 k92Var = this.P0;
        if (k92Var == null) {
            return;
        }
        k92Var.f = knVar;
    }

    @Override // defpackage.g92
    public final void d() {
        k92 k92Var = this.P0;
        if (k92Var == null) {
            return;
        }
        kn knVar = k92Var.f;
        k92Var.f = null;
        if (knVar == null) {
            return;
        }
        AnimatorSet animatorSetA = k92Var.a();
        animatorSetA.setDuration(k92Var.e);
        animatorSetA.start();
    }

    @Override // defpackage.bk0
    public final void g(ek0 ek0Var) {
        this.L0 = null;
        this.D0 = null;
        this.P0 = null;
    }

    @Override // defpackage.bk0
    public final void j() {
        this.L0 = null;
        this.D0 = null;
        this.P0 = null;
    }

    @Override // defpackage.bk0
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i;
        e05 e05Var;
        if (!view.isShown() || !this.B0) {
            this.E0 = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Q0 = -1;
            this.R0 = -1;
            VelocityTracker velocityTracker = this.O0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.O0 = null;
            }
        }
        if (this.O0 == null) {
            this.O0 = VelocityTracker.obtain();
        }
        this.O0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.R0 = (int) motionEvent.getY();
            if (this.C0 != 2) {
                WeakReference weakReference = this.M0;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.o(view2, x, this.R0)) {
                    this.Q0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.S0 = true;
                }
            }
            this.E0 = this.Q0 == -1 && !coordinatorLayout.o(view, x, this.R0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.S0 = false;
            this.Q0 = -1;
            if (this.E0) {
                this.E0 = false;
                return false;
            }
        }
        if (this.E0 || (e05Var = this.D0) == null || !e05Var.r(motionEvent)) {
            WeakReference weakReference2 = this.M0;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.E0 || this.C0 == 1 || coordinatorLayout.o(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.D0 == null || (i = this.R0) == -1 || Math.abs(i - motionEvent.getY()) <= this.D0.b) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.bk0
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = zz4.a;
        int i2 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i3 = 0;
        if (this.L0 == null) {
            this.X = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            int i4 = Build.VERSION.SDK_INT;
            boolean z = (i4 < 29 || this.e0 || this.W) ? false : true;
            if (this.f0 || this.g0 || this.h0 || this.j0 || this.k0 || this.l0 || z) {
                ka kaVar = new ka(this, z);
                int paddingStart = view.getPaddingStart();
                view.getPaddingTop();
                int paddingEnd = view.getPaddingEnd();
                int paddingBottom = view.getPaddingBottom();
                m2 m2Var = new m2();
                m2Var.a = paddingStart;
                m2Var.b = paddingEnd;
                m2Var.c = paddingBottom;
                nz4.u(view, new sp5(kaVar, m2Var));
                if (view.isAttachedToWindow()) {
                    lz4.c(view);
                } else {
                    view.addOnAttachStateChangeListener(new wn4(i2));
                }
            }
            zi0 zi0Var = new zi0(view);
            if (i4 >= 30) {
                view.setWindowInsetsAnimationCallback(new b55(zi0Var));
            } else {
                PathInterpolator pathInterpolator = a55.e;
                Object tag = view.getTag(R.id.tag_on_apply_window_listener);
                View.OnApplyWindowInsetsListener z45Var = new z45(view, zi0Var);
                view.setTag(R.id.tag_window_insets_animation_callback, z45Var);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(z45Var);
                }
            }
            this.L0 = new WeakReference(view);
            this.P0 = new k92(view);
            da2 da2Var = this.Z;
            if (da2Var != null) {
                view.setBackground(da2Var);
                float fI = this.y0;
                if (fI == -1.0f) {
                    fI = nz4.i(view);
                }
                da2Var.j(fI);
            } else {
                ColorStateList colorStateList = this.a0;
                if (colorStateList != null) {
                    nz4.q(view, colorStateList);
                }
            }
            O();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.D0 == null) {
            this.D0 = new e05(coordinatorLayout.getContext(), coordinatorLayout, this.V0);
        }
        int top = view.getTop();
        coordinatorLayout.q(i, view);
        this.J0 = coordinatorLayout.getWidth();
        this.K0 = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.I0 = height;
        int iMin = this.K0;
        int i5 = iMin - height;
        int i6 = this.n0;
        if (i5 < i6) {
            boolean z2 = this.i0;
            int i7 = this.c0;
            if (z2) {
                if (i7 != -1) {
                    iMin = Math.min(iMin, i7);
                }
                this.I0 = iMin;
            } else {
                int iMin2 = iMin - i6;
                if (i7 != -1) {
                    iMin2 = Math.min(iMin2, i7);
                }
                this.I0 = iMin2;
            }
        }
        this.u0 = Math.max(0, this.K0 - this.I0);
        this.v0 = (int) ((1.0f - this.w0) * this.K0);
        w();
        int i8 = this.C0;
        if (i8 == 3) {
            view.offsetTopAndBottom(D());
        } else if (i8 == 6) {
            view.offsetTopAndBottom(this.v0);
        } else if (this.z0 && i8 == 5) {
            view.offsetTopAndBottom(this.K0);
        } else if (i8 == 4) {
            view.offsetTopAndBottom(this.x0);
        } else if (i8 == 1 || i8 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        P(this.C0, false);
        this.M0 = new WeakReference(A(view));
        while (true) {
            ArrayList arrayList = this.N0;
            if (i3 >= arrayList.size()) {
                return true;
            }
            ((av) arrayList.get(i3)).a(view);
            i3++;
        }
    }

    @Override // defpackage.bk0
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(C(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.b0, marginLayoutParams.width), C(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.c0, marginLayoutParams.height));
        return true;
    }

    @Override // defpackage.bk0
    public final boolean n(View view) {
        WeakReference weakReference = this.M0;
        return (weakReference == null || view != weakReference.get() || this.C0 == 3) ? false : true;
    }

    @Override // defpackage.bk0
    public final void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference weakReference = this.M0;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < D()) {
                int iD = top - D();
                iArr[1] = iD;
                int i5 = -iD;
                WeakHashMap weakHashMap = zz4.a;
                view.offsetTopAndBottom(i5);
                L(3);
            } else {
                if (!this.B0) {
                    return;
                }
                iArr[1] = i2;
                WeakHashMap weakHashMap2 = zz4.a;
                view.offsetTopAndBottom(-i2);
                L(1);
            }
        } else if (i2 < 0 && !view2.canScrollVertically(-1)) {
            int i6 = this.x0;
            if (i4 > i6 && !this.z0) {
                int i7 = top - i6;
                iArr[1] = i7;
                int i8 = -i7;
                WeakHashMap weakHashMap3 = zz4.a;
                view.offsetTopAndBottom(i8);
                L(4);
            } else {
                if (!this.B0) {
                    return;
                }
                iArr[1] = i2;
                WeakHashMap weakHashMap4 = zz4.a;
                view.offsetTopAndBottom(-i2);
                L(1);
            }
        }
        z(view.getTop());
        this.F0 = i2;
        this.G0 = true;
    }

    @Override // defpackage.bk0
    public final void r(View view, Parcelable parcelable) {
        bv bvVar = (bv) parcelable;
        int i = this.R;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.V = bvVar.U;
            }
            if (i == -1 || (i & 2) == 2) {
                this.S = bvVar.V;
            }
            if (i == -1 || (i & 4) == 4) {
                this.z0 = bvVar.W;
            }
            if (i == -1 || (i & 8) == 8) {
                this.A0 = bvVar.X;
            }
        }
        int i2 = bvVar.T;
        if (i2 == 1 || i2 == 2) {
            this.C0 = 4;
        } else {
            this.C0 = i2;
        }
    }

    @Override // defpackage.bk0
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new bv(this);
    }

    @Override // defpackage.bk0
    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        this.F0 = 0;
        this.G0 = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // defpackage.bk0
    public final void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        int top;
        int top2;
        int i2;
        float yVelocity;
        int i3 = 3;
        if (view.getTop() == D()) {
            L(3);
            return;
        }
        WeakReference weakReference = this.M0;
        if (weakReference != null && view2 == weakReference.get() && this.G0) {
            if (this.F0 > 0) {
                if (!this.S && view.getTop() > this.v0) {
                    i3 = 6;
                }
            } else if (this.z0) {
                VelocityTracker velocityTracker = this.O0;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.T);
                    yVelocity = this.O0.getYVelocity(this.Q0);
                }
                if (M(view, yVelocity)) {
                    i3 = 5;
                } else if (this.F0 == 0) {
                    top2 = view.getTop();
                    if (this.S) {
                        i2 = this.v0;
                        if (top2 < i2) {
                            if (top2 >= Math.abs(top2 - this.x0)) {
                            }
                        } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.x0)) {
                            i3 = 4;
                        }
                        i3 = 6;
                    } else if (Math.abs(top2 - this.u0) >= Math.abs(top2 - this.x0)) {
                        i3 = 4;
                    }
                } else {
                    if (!this.S) {
                        top = view.getTop();
                        if (Math.abs(top - this.v0) < Math.abs(top - this.x0)) {
                            i3 = 6;
                        }
                    }
                    i3 = 4;
                }
            } else if (this.F0 == 0) {
                top2 = view.getTop();
                if (this.S) {
                    i2 = this.v0;
                    if (top2 < i2) {
                        if (top2 >= Math.abs(top2 - this.x0)) {
                        }
                    } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.x0)) {
                        i3 = 4;
                    }
                    i3 = 6;
                } else if (Math.abs(top2 - this.u0) >= Math.abs(top2 - this.x0)) {
                    i3 = 4;
                }
            } else {
                if (!this.S) {
                    top = view.getTop();
                    if (Math.abs(top - this.v0) < Math.abs(top - this.x0)) {
                        i3 = 6;
                    }
                }
                i3 = 4;
            }
            N(view, i3, false);
            this.G0 = false;
        }
    }

    @Override // defpackage.bk0
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.C0;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        e05 e05Var = this.D0;
        if (e05Var != null && (this.B0 || i == 1)) {
            e05Var.k(motionEvent);
        }
        if (actionMasked == 0) {
            this.Q0 = -1;
            this.R0 = -1;
            VelocityTracker velocityTracker = this.O0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.O0 = null;
            }
        }
        if (this.O0 == null) {
            this.O0 = VelocityTracker.obtain();
        }
        this.O0.addMovement(motionEvent);
        if (this.D0 != null && ((this.B0 || this.C0 == 1) && actionMasked == 2 && !this.E0)) {
            float fAbs = Math.abs(this.R0 - motionEvent.getY());
            e05 e05Var2 = this.D0;
            if (fAbs > e05Var2.b) {
                e05Var2.b(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.E0;
    }

    public final void w() {
        int iY = y();
        if (this.S) {
            this.x0 = Math.max(this.K0 - iY, this.u0);
        } else {
            this.x0 = this.K0 - iY;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    public final float x() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        float f;
        float f2 = 0.0f;
        if (this.Z != null && (weakReference = this.L0) != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 31) {
            View view = (View) this.L0.get();
            if (F() && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                da2 da2Var = this.Z;
                float fA = da2Var.R.a.e.a(da2Var.g());
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    float radius = roundedCorner.getRadius();
                    if (radius <= 0.0f || fA <= 0.0f) {
                        f = 0.0f;
                    } else {
                        f = radius / fA;
                    }
                } else {
                    f = 0.0f;
                }
                da2 da2Var2 = this.Z;
                float fA2 = da2Var2.R.a.f.a(da2Var2.g());
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                    float radius2 = roundedCorner2.getRadius();
                    if (radius2 > 0.0f && fA2 > 0.0f) {
                        f2 = radius2 / fA2;
                    }
                }
                return Math.max(f, f2);
            }
        }
        return 0.0f;
    }

    public final int y() {
        int i;
        if (this.W) {
            return Math.min(Math.max(this.X, this.K0 - ((this.J0 * 9) / 16)), this.I0) + this.m0;
        }
        return (this.e0 || this.f0 || (i = this.d0) <= 0) ? this.V + this.m0 : Math.max(this.V, i + this.Y);
    }

    public final void z(int i) {
        View view = (View) this.L0.get();
        if (view != null) {
            ArrayList arrayList = this.N0;
            if (arrayList.isEmpty()) {
                return;
            }
            int i2 = this.x0;
            if (i <= i2 && i2 != D()) {
                D();
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((av) arrayList.get(i3)).b(view);
            }
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        this.R = 0;
        int i2 = 1;
        this.S = true;
        this.b0 = -1;
        this.c0 = -1;
        this.r0 = new cv(this);
        this.w0 = 0.5f;
        this.y0 = -1.0f;
        this.B0 = true;
        this.C0 = 4;
        this.H0 = 0.1f;
        this.N0 = new ArrayList();
        this.R0 = -1;
        this.U0 = new SparseIntArray();
        this.V0 = new yu(this, 0);
        this.Y = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, af3.e);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.a0 = tj5.b(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.p0 = uu3.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        uu3 uu3Var = this.p0;
        if (uu3Var != null) {
            da2 da2Var = new da2(uu3Var);
            this.Z = da2Var;
            da2Var.i(context);
            ColorStateList colorStateList = this.a0;
            if (colorStateList != null) {
                this.Z.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.Z.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(x(), 1.0f);
        this.s0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.s0.addUpdateListener(new os(this, i2));
        this.y0 = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            J(i);
        } else {
            J(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        I(typedArrayObtainStyledAttributes.getBoolean(8, false));
        this.e0 = typedArrayObtainStyledAttributes.getBoolean(13, false);
        H(typedArrayObtainStyledAttributes.getBoolean(6, true));
        this.A0 = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.B0 = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.R = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f > 0.0f && f < 1.0f) {
            this.w0 = f;
            if (this.L0 != null) {
                this.v0 = (int) ((1.0f - f) * this.K0);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                G(typedValuePeekValue2.data);
            } else {
                G(typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0));
            }
            this.U = typedArrayObtainStyledAttributes.getInt(11, 500);
            this.f0 = typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.g0 = typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.h0 = typedArrayObtainStyledAttributes.getBoolean(19, false);
            this.i0 = typedArrayObtainStyledAttributes.getBoolean(20, true);
            this.j0 = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.k0 = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.l0 = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.o0 = typedArrayObtainStyledAttributes.getBoolean(23, true);
            typedArrayObtainStyledAttributes.recycle();
            this.T = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    @Override // defpackage.bk0
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
    }
}

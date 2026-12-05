package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.ListView;
import defpackage.a64;
import defpackage.aq2;
import defpackage.b64;
import defpackage.bq2;
import defpackage.c64;
import defpackage.he2;
import defpackage.hj0;
import defpackage.ja0;
import defpackage.nz4;
import defpackage.ra0;
import defpackage.ru0;
import defpackage.sa0;
import defpackage.xe3;
import defpackage.y54;
import defpackage.yp2;
import defpackage.z54;
import defpackage.zp2;
import defpackage.zz4;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements bq2, aq2, yp2 {
    public static final int[] F0 = {R.attr.enabled};
    public boolean A0;
    public boolean B0;
    public final y54 C0;
    public final z54 D0;
    public final z54 E0;
    public View R;
    public b64 S;
    public boolean T;
    public final int U;
    public float V;
    public float W;
    public final ru0 a0;
    public final zp2 b0;
    public final int[] c0;
    public final int[] d0;
    public final int[] e0;
    public boolean f0;
    public final int g0;
    public int h0;
    public float i0;
    public float j0;
    public boolean k0;
    public int l0;
    public final DecelerateInterpolator m0;
    public final ja0 n0;
    public int o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public final sa0 t0;
    public z54 u0;
    public z54 v0;
    public he2 w0;
    public he2 x0;
    public boolean y0;
    public int z0;

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.T = false;
        this.V = -1.0f;
        this.c0 = new int[2];
        this.d0 = new int[2];
        this.e0 = new int[2];
        this.l0 = -1;
        this.o0 = -1;
        this.C0 = new y54(this, 0);
        this.D0 = new z54(this, 2);
        this.E0 = new z54(this, 3);
        this.U = ViewConfiguration.get(context).getScaledTouchSlop();
        this.g0 = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.m0 = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.z0 = (int) (displayMetrics.density * 40.0f);
        ja0 ja0Var = new ja0(getContext());
        float f = ja0Var.getContext().getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = ja0Var.getContext().obtainStyledAttributes(xe3.a);
        ja0Var.S = typedArrayObtainStyledAttributes.getColor(0, -328966);
        typedArrayObtainStyledAttributes.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        WeakHashMap weakHashMap = zz4.a;
        nz4.s(ja0Var, f * 4.0f);
        shapeDrawable.getPaint().setColor(ja0Var.S);
        ja0Var.setBackground(shapeDrawable);
        this.n0 = ja0Var;
        sa0 sa0Var = new sa0(getContext());
        this.t0 = sa0Var;
        sa0Var.c(1);
        this.n0.setImageDrawable(this.t0);
        this.n0.setVisibility(8);
        addView(this.n0);
        setChildrenDrawingOrderEnabled(true);
        int i = (int) (displayMetrics.density * 64.0f);
        this.r0 = i;
        this.V = i;
        this.a0 = new ru0();
        this.b0 = new zp2(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.z0;
        this.h0 = i2;
        this.q0 = i2;
        k(1.0f);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, F0);
        setEnabled(typedArrayObtainStyledAttributes2.getBoolean(0, true));
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void setColorViewAlpha(int i) {
        this.n0.getBackground().setAlpha(i);
        this.t0.setAlpha(i);
    }

    @Override // defpackage.aq2
    public final void a(int i, View view) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // defpackage.bq2
    public final void b(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i5 != 0) {
            return;
        }
        int i6 = iArr[1];
        if (i5 == 0) {
            this.b0.d(i, i2, i3, i4, this.d0, i5, iArr);
        }
        int i7 = i4 - (iArr[1] - i6);
        int i8 = i7 == 0 ? i4 + this.d0[1] : i7;
        if (i8 >= 0 || g()) {
            return;
        }
        float fAbs = this.W + Math.abs(i8);
        this.W = fAbs;
        j(fAbs);
        iArr[1] = iArr[1] + i7;
    }

    @Override // defpackage.aq2
    public final void c(View view, int i, int i2, int i3, int i4, int i5) {
        b(view, i, i2, i3, i4, i5, this.e0);
    }

    @Override // defpackage.aq2
    public final boolean d(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            return onStartNestedScroll(view, view2, i);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.b0.a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.b0.b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.b0.c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.b0.d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // defpackage.aq2
    public final void e(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.aq2
    public final void f(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    public final boolean g() {
        View view = this.R;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        int i3 = this.o0;
        if (i3 < 0) {
            return i2;
        }
        if (i2 == i - 1) {
            return i3;
        }
        return i2 >= i3 ? i2 + 1 : i2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        ru0 ru0Var = this.a0;
        return ru0Var.b | ru0Var.a;
    }

    public int getProgressCircleDiameter() {
        return this.z0;
    }

    public int getProgressViewEndOffset() {
        return this.r0;
    }

    public int getProgressViewStartOffset() {
        return this.q0;
    }

    public final void h() {
        if (this.R == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.n0)) {
                    this.R = childAt;
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.b0.f(0);
    }

    public final void i(float f) {
        if (f > this.V) {
            m(true, true);
            return;
        }
        this.T = false;
        sa0 sa0Var = this.t0;
        ra0 ra0Var = sa0Var.R;
        ra0Var.e = 0.0f;
        ra0Var.f = 0.0f;
        sa0Var.invalidateSelf();
        y54 y54Var = new y54(this, 1);
        this.p0 = this.h0;
        z54 z54Var = this.E0;
        z54Var.reset();
        z54Var.setDuration(200L);
        z54Var.setInterpolator(this.m0);
        this.n0.R = y54Var;
        this.n0.clearAnimation();
        this.n0.startAnimation(z54Var);
        sa0 sa0Var2 = this.t0;
        ra0 ra0Var2 = sa0Var2.R;
        if (ra0Var2.n) {
            ra0Var2.n = false;
        }
        sa0Var2.invalidateSelf();
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.b0.d;
    }

    public final void j(float f) {
        he2 he2Var;
        he2 he2Var2;
        sa0 sa0Var = this.t0;
        ra0 ra0Var = sa0Var.R;
        if (!ra0Var.n) {
            ra0Var.n = true;
        }
        sa0Var.invalidateSelf();
        float fMin = Math.min(1.0f, Math.abs(f / this.V));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f) - this.V;
        int i = this.s0;
        if (i <= 0) {
            i = this.A0 ? this.r0 - this.q0 : this.r0;
        }
        float f2 = i;
        double dMax = Math.max(0.0f, Math.min(fAbs, f2 * 2.0f) / f2) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i2 = this.q0 + ((int) ((f2 * fMin) + (f2 * fPow * 2.0f)));
        if (this.n0.getVisibility() != 0) {
            this.n0.setVisibility(0);
        }
        this.n0.setScaleX(1.0f);
        this.n0.setScaleY(1.0f);
        if (f < this.V) {
            if (this.t0.R.t > 76 && ((he2Var2 = this.w0) == null || !he2Var2.hasStarted() || he2Var2.hasEnded())) {
                he2 he2Var3 = new he2(this, this.t0.R.t, 76);
                he2Var3.setDuration(300L);
                ja0 ja0Var = this.n0;
                ja0Var.R = null;
                ja0Var.clearAnimation();
                this.n0.startAnimation(he2Var3);
                this.w0 = he2Var3;
            }
        } else if (this.t0.R.t < 255 && ((he2Var = this.x0) == null || !he2Var.hasStarted() || he2Var.hasEnded())) {
            he2 he2Var4 = new he2(this, this.t0.R.t, 255);
            he2Var4.setDuration(300L);
            ja0 ja0Var2 = this.n0;
            ja0Var2.R = null;
            ja0Var2.clearAnimation();
            this.n0.startAnimation(he2Var4);
            this.x0 = he2Var4;
        }
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        sa0 sa0Var2 = this.t0;
        ra0 ra0Var2 = sa0Var2.R;
        ra0Var2.e = 0.0f;
        ra0Var2.f = fMin2;
        sa0Var2.invalidateSelf();
        float fMin3 = Math.min(1.0f, fMax);
        sa0 sa0Var3 = this.t0;
        ra0 ra0Var3 = sa0Var3.R;
        if (fMin3 != ra0Var3.p) {
            ra0Var3.p = fMin3;
        }
        sa0Var3.invalidateSelf();
        sa0 sa0Var4 = this.t0;
        sa0Var4.R.g = ((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f;
        sa0Var4.invalidateSelf();
        setTargetOffsetTopAndBottom(i2 - this.h0);
    }

    public final void k(float f) {
        int i = this.p0;
        setTargetOffsetTopAndBottom((i + ((int) ((this.q0 - i) * f))) - this.n0.getTop());
    }

    public final void l() {
        this.n0.clearAnimation();
        this.t0.stop();
        this.n0.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.q0 - this.h0);
        this.h0 = this.n0.getTop();
    }

    public final void m(boolean z, boolean z2) {
        if (this.T != z) {
            this.y0 = z2;
            h();
            this.T = z;
            y54 y54Var = this.C0;
            if (!z) {
                z54 z54Var = new z54(this, 1);
                this.v0 = z54Var;
                z54Var.setDuration(150L);
                ja0 ja0Var = this.n0;
                ja0Var.R = y54Var;
                ja0Var.clearAnimation();
                this.n0.startAnimation(this.v0);
                return;
            }
            this.p0 = this.h0;
            z54 z54Var2 = this.D0;
            z54Var2.reset();
            z54Var2.setDuration(200L);
            z54Var2.setInterpolator(this.m0);
            if (y54Var != null) {
                this.n0.R = y54Var;
            }
            this.n0.clearAnimation();
            this.n0.startAnimation(z54Var2);
        }
    }

    public final void n(float f) {
        float f2 = this.j0;
        float f3 = f - f2;
        float f4 = this.U;
        if (f3 <= f4 || this.k0) {
            return;
        }
        this.i0 = f2 + f4;
        this.k0 = true;
        this.t0.setAlpha(76);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h();
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !g() && !this.T && !this.f0) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.k0 = false;
                    this.l0 = -1;
                } else if (actionMasked == 2) {
                    int i = this.l0;
                    if (i == -1) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(i);
                    if (iFindPointerIndex >= 0) {
                        n(motionEvent.getY(iFindPointerIndex));
                    }
                } else if (actionMasked == 3) {
                    this.k0 = false;
                    this.l0 = -1;
                } else if (actionMasked == 6) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == this.l0) {
                        this.l0 = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    }
                }
                return this.k0;
            }
            setTargetOffsetTopAndBottom(this.q0 - this.n0.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.l0 = pointerId;
            this.k0 = false;
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 >= 0) {
                this.j0 = motionEvent.getY(iFindPointerIndex2);
                return this.k0;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.R == null) {
            h();
        }
        View view = this.R;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.n0.getMeasuredWidth();
        int measuredHeight2 = this.n0.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.h0;
        this.n0.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.R == null) {
            h();
        }
        View view = this.R;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.n0.measure(View.MeasureSpec.makeMeasureSpec(this.z0, 1073741824), View.MeasureSpec.makeMeasureSpec(this.z0, 1073741824));
        this.o0 = -1;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3) == this.n0) {
                this.o0 = i3;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.b0.a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.b0.b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.W;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = (int) f;
                    this.W = 0.0f;
                } else {
                    this.W = f - f2;
                    iArr[1] = i2;
                }
                j(this.W);
            }
        }
        if (this.A0 && i2 > 0 && this.W == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.n0.setVisibility(8);
        }
        int i3 = i - iArr[0];
        int i4 = i2 - iArr[1];
        int[] iArr2 = this.c0;
        if (dispatchNestedPreScroll(i3, i4, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        b(view, i, i2, i3, i4, 0, this.e0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a0.a = i;
        startNestedScroll(i & 2);
        this.W = 0.0f;
        this.f0 = true;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        c64 c64Var = (c64) parcelable;
        super.onRestoreInstanceState(c64Var.getSuperState());
        setRefreshing(c64Var.R);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new c64(super.onSaveInstanceState(), this.T);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return (!isEnabled() || this.T || (i & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a0.a = 0;
        this.f0 = false;
        float f = this.W;
        if (f > 0.0f) {
            i(f);
            this.W = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !g() && !this.T && !this.f0) {
            if (actionMasked == 0) {
                this.l0 = motionEvent.getPointerId(0);
                this.k0 = false;
                return true;
            }
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.l0);
                if (iFindPointerIndex < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.k0) {
                    float y = (motionEvent.getY(iFindPointerIndex) - this.i0) * 0.5f;
                    this.k0 = false;
                    i(y);
                }
                this.l0 = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.l0);
                if (iFindPointerIndex2 < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = motionEvent.getY(iFindPointerIndex2);
                n(y2);
                if (this.k0) {
                    float f = (y2 - this.i0) * 0.5f;
                    if (f > 0.0f) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        j(f);
                    }
                }
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == this.l0) {
                            this.l0 = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            return true;
                        }
                    }
                    return true;
                }
                int actionIndex2 = motionEvent.getActionIndex();
                if (actionIndex2 < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.l0 = motionEvent.getPointerId(actionIndex2);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent;
        View view = this.R;
        if (view != null) {
            WeakHashMap weakHashMap = zz4.a;
            if (!nz4.p(view)) {
                if (this.B0 || (parent = getParent()) == null) {
                    return;
                }
                parent.requestDisallowInterceptTouchEvent(z);
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setAnimationProgress(float f) {
        this.n0.setScaleX(f);
        this.n0.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        h();
        sa0 sa0Var = this.t0;
        ra0 ra0Var = sa0Var.R;
        ra0Var.i = iArr;
        ra0Var.a(0);
        ra0Var.a(0);
        sa0Var.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = hj0.a(context, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i) {
        this.V = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        l();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z) {
        this.B0 = z;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        zp2 zp2Var = this.b0;
        if (zp2Var.d) {
            ViewGroup viewGroup = zp2Var.c;
            WeakHashMap weakHashMap = zz4.a;
            nz4.z(viewGroup);
        }
        zp2Var.d = z;
    }

    public void setOnRefreshListener(b64 b64Var) {
        this.S = b64Var;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.n0.setBackgroundColor(i);
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        setProgressBackgroundColorSchemeColor(hj0.a(getContext(), i));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.T == z) {
            m(z, false);
            return;
        }
        this.T = z;
        setTargetOffsetTopAndBottom((!this.A0 ? this.r0 + this.q0 : this.r0) - this.h0);
        this.y0 = false;
        this.n0.setVisibility(0);
        this.t0.setAlpha(255);
        z54 z54Var = new z54(this, 0);
        this.u0 = z54Var;
        z54Var.setDuration(this.g0);
        y54 y54Var = this.C0;
        if (y54Var != null) {
            this.n0.R = y54Var;
        }
        this.n0.clearAnimation();
        this.n0.startAnimation(this.u0);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i == 0) {
                this.z0 = (int) (displayMetrics.density * 56.0f);
            } else {
                this.z0 = (int) (displayMetrics.density * 40.0f);
            }
            this.n0.setImageDrawable(null);
            this.t0.c(i);
            this.n0.setImageDrawable(this.t0);
        }
    }

    public void setSlingshotDistance(int i) {
        this.s0 = i;
    }

    public void setTargetOffsetTopAndBottom(int i) {
        ja0 ja0Var = this.n0;
        ja0Var.bringToFront();
        WeakHashMap weakHashMap = zz4.a;
        ja0Var.offsetTopAndBottom(i);
        this.h0 = ja0Var.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return this.b0.g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.b0.h(0);
    }

    public void setOnChildScrollUpCallback(a64 a64Var) {
    }
}

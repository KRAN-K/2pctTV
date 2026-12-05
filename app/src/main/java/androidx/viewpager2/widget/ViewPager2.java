package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import defpackage.a15;
import defpackage.b11;
import defpackage.b15;
import defpackage.bq3;
import defpackage.cq3;
import defpackage.kw2;
import defpackage.mf0;
import defpackage.ps;
import defpackage.q05;
import defpackage.r05;
import defpackage.s05;
import defpackage.t05;
import defpackage.x05;
import defpackage.y05;
import defpackage.ye3;
import defpackage.z05;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {
    public final Rect R;
    public final Rect S;
    public final mf0 T;
    public int U;
    public boolean V;
    public final q05 W;
    public final t05 a0;
    public int b0;
    public Parcelable c0;
    public final a15 d0;
    public final z05 e0;
    public final cq3 f0;
    public final mf0 g0;
    public final b11 h0;
    public final kw2 i0;
    public d j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public final x05 n0;

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.R = new Rect();
        this.S = new Rect();
        mf0 mf0Var = new mf0();
        this.T = mf0Var;
        int i = 0;
        this.V = false;
        this.W = new q05(this, i);
        this.b0 = -1;
        this.j0 = null;
        this.k0 = false;
        int i2 = 1;
        this.l0 = true;
        this.m0 = -1;
        this.n0 = new x05(this);
        a15 a15Var = new a15(this, context);
        this.d0 = a15Var;
        WeakHashMap weakHashMap = zz4.a;
        a15Var.setId(View.generateViewId());
        this.d0.setDescendantFocusability(131072);
        t05 t05Var = new t05(this);
        this.a0 = t05Var;
        this.d0.setLayoutManager(t05Var);
        this.d0.setScrollingTouchSlop(1);
        int[] iArr = ye3.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        zz4.l(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.d0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            a15 a15Var2 = this.d0;
            s05 s05Var = new s05();
            if (a15Var2.x0 == null) {
                a15Var2.x0 = new ArrayList();
            }
            a15Var2.x0.add(s05Var);
            cq3 cq3Var = new cq3(this);
            this.f0 = cq3Var;
            this.h0 = new b11(cq3Var, 2);
            z05 z05Var = new z05(this);
            this.e0 = z05Var;
            z05Var.a(this.d0);
            this.d0.j(this.f0);
            mf0 mf0Var2 = new mf0();
            this.g0 = mf0Var2;
            this.f0.a = mf0Var2;
            r05 r05Var = new r05(this, i);
            r05 r05Var2 = new r05(this, i2);
            ((ArrayList) mf0Var2.b).add(r05Var);
            ((ArrayList) this.g0.b).add(r05Var2);
            x05 x05Var = this.n0;
            a15 a15Var3 = this.d0;
            x05Var.getClass();
            a15Var3.setImportantForAccessibility(2);
            x05Var.c = new q05(x05Var, i2);
            ViewPager2 viewPager2 = x05Var.d;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            ((ArrayList) this.g0.b).add(mf0Var);
            kw2 kw2Var = new kw2();
            this.i0 = kw2Var;
            ((ArrayList) this.g0.b).add(kw2Var);
            a15 a15Var4 = this.d0;
            attachViewToParent(a15Var4, 0, a15Var4.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void a() {
        c adapter;
        if (this.b0 == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.c0 != null) {
            this.c0 = null;
        }
        int iMax = Math.max(0, Math.min(this.b0, adapter.getItemCount() - 1));
        this.U = iMax;
        this.b0 = -1;
        this.d0.i0(iMax);
        this.n0.c();
    }

    public final void b(int i) {
        Object obj = this.h0.S;
        c(i);
    }

    public final void c(int i) {
        c adapter = getAdapter();
        if (adapter == null) {
            if (this.b0 != -1) {
                this.b0 = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
        int i2 = this.U;
        if ((iMin == i2 && this.f0.f == 0) || iMin == i2) {
            return;
        }
        double d = i2;
        this.U = iMin;
        this.n0.c();
        cq3 cq3Var = this.f0;
        if (cq3Var.f != 0) {
            cq3Var.f();
            bq3 bq3Var = cq3Var.g;
            d = ((double) bq3Var.b) + ((double) bq3Var.a);
        }
        cq3 cq3Var2 = this.f0;
        cq3Var2.getClass();
        cq3Var2.e = 2;
        boolean z = cq3Var2.i != iMin;
        cq3Var2.i = iMin;
        cq3Var2.d(2);
        if (z) {
            cq3Var2.c(iMin);
        }
        double d2 = iMin;
        if (Math.abs(d2 - d) <= 3.0d) {
            this.d0.n0(iMin);
            return;
        }
        this.d0.i0(d2 > d ? iMin - 3 : iMin + 3);
        a15 a15Var = this.d0;
        a15Var.post(new ps(iMin, a15Var));
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.d0.canScrollVertically(i);
    }

    public final void d() {
        z05 z05Var = this.e0;
        if (z05Var == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewE = z05Var.e(this.a0);
        if (viewE == null) {
            return;
        }
        this.a0.getClass();
        int iN = e.N(viewE);
        if (iN != this.U && getScrollState() == 0) {
            this.g0.c(iN);
        }
        this.V = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof b15) {
            int i = ((b15) parcelable).R;
            sparseArray.put(this.d0.getId(), (Parcelable) sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.n0.getClass();
        this.n0.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public c getAdapter() {
        return this.d0.getAdapter();
    }

    public int getCurrentItem() {
        return this.U;
    }

    public int getItemDecorationCount() {
        return this.d0.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.m0;
    }

    public int getOrientation() {
        return this.a0.p == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        int orientation = getOrientation();
        a15 a15Var = this.d0;
        if (orientation == 0) {
            height = a15Var.getWidth() - a15Var.getPaddingLeft();
            paddingBottom = a15Var.getPaddingRight();
        } else {
            height = a15Var.getHeight() - a15Var.getPaddingTop();
            paddingBottom = a15Var.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f0.f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        x05 x05Var = this.n0;
        x05Var.getClass();
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
        ViewPager2 viewPager2 = x05Var.d;
        if (viewPager2.getAdapter() == null) {
            itemCount = 0;
            itemCount2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            itemCount = viewPager2.getAdapter().getItemCount();
            itemCount2 = 1;
        } else {
            itemCount2 = viewPager2.getAdapter().getItemCount();
            itemCount = 1;
        }
        accessibilityNodeInfoCompatWrap.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(itemCount, itemCount2, false, 0));
        c adapter = viewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !viewPager2.l0) {
            return;
        }
        if (viewPager2.U > 0) {
            accessibilityNodeInfoCompatWrap.addAction(8192);
        }
        if (viewPager2.U < itemCount3 - 1) {
            accessibilityNodeInfoCompatWrap.addAction(4096);
        }
        accessibilityNodeInfoCompatWrap.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.d0.getMeasuredWidth();
        int measuredHeight = this.d0.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.R;
        rect.left = paddingLeft;
        rect.right = (i3 - i) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i4 - i2) - getPaddingBottom();
        Rect rect2 = this.S;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.d0.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.V) {
            d();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        measureChild(this.d0, i, i2);
        int measuredWidth = this.d0.getMeasuredWidth();
        int measuredHeight = this.d0.getMeasuredHeight();
        int measuredState = this.d0.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b15)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b15 b15Var = (b15) parcelable;
        super.onRestoreInstanceState(b15Var.getSuperState());
        this.b0 = b15Var.S;
        this.c0 = b15Var.T;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        b15 b15Var = new b15(super.onSaveInstanceState());
        b15Var.R = this.d0.getId();
        int i = this.b0;
        if (i == -1) {
            i = this.U;
        }
        b15Var.S = i;
        Parcelable parcelable = this.c0;
        if (parcelable != null) {
            b15Var.T = parcelable;
            return b15Var;
        }
        this.d0.getAdapter();
        return b15Var;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        this.n0.getClass();
        if (i != 8192 && i != 4096) {
            return super.performAccessibilityAction(i, bundle);
        }
        x05 x05Var = this.n0;
        ViewPager2 viewPager2 = x05Var.d;
        if (i != 8192 && i != 4096) {
            throw new IllegalStateException();
        }
        int currentItem = i == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        ViewPager2 viewPager3 = x05Var.d;
        if (viewPager3.l0) {
            viewPager3.c(currentItem);
        }
        return true;
    }

    public void setAdapter(c cVar) {
        c adapter = this.d0.getAdapter();
        x05 x05Var = this.n0;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(x05Var.c);
        } else {
            x05Var.getClass();
        }
        q05 q05Var = this.W;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(q05Var);
        }
        this.d0.setAdapter(cVar);
        this.U = 0;
        a();
        x05 x05Var2 = this.n0;
        x05Var2.c();
        if (cVar != null) {
            cVar.registerAdapterDataObserver(x05Var2.c);
        }
        if (cVar != null) {
            cVar.registerAdapterDataObserver(q05Var);
        }
    }

    public void setCurrentItem(int i) {
        b(i);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.n0.c();
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.m0 = i;
        this.d0.requestLayout();
    }

    public void setOrientation(int i) {
        this.a0.t1(i);
        this.n0.c();
    }

    public void setPageTransformer(y05 y05Var) {
        if (y05Var != null) {
            if (!this.k0) {
                this.j0 = this.d0.getItemAnimator();
                this.k0 = true;
            }
            this.d0.setItemAnimator(null);
        } else if (this.k0) {
            this.d0.setItemAnimator(this.j0);
            this.j0 = null;
            this.k0 = false;
        }
        this.i0.getClass();
        if (y05Var == null) {
            return;
        }
        this.i0.getClass();
        this.i0.getClass();
    }

    public void setUserInputEnabled(boolean z) {
        this.l0 = z;
        this.n0.c();
    }
}

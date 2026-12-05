package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.mlkit.common.MlKitException;
import defpackage.ab;
import defpackage.af3;
import defpackage.c15;
import defpackage.da2;
import defpackage.g84;
import defpackage.h84;
import defpackage.j84;
import defpackage.k84;
import defpackage.kk5;
import defpackage.l26;
import defpackage.lf3;
import defpackage.lw2;
import defpackage.m83;
import defpackage.m84;
import defpackage.mx0;
import defpackage.n34;
import defpackage.n83;
import defpackage.n96;
import defpackage.nz4;
import defpackage.o06;
import defpackage.os;
import defpackage.qj5;
import defpackage.sc6;
import defpackage.si5;
import defpackage.tj5;
import defpackage.uj5;
import defpackage.x01;
import defpackage.yf3;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {
    public static final n83 J0 = new n83(16);
    public int A0;
    public boolean B0;
    public n34 C0;
    public final TimeInterpolator D0;
    public g84 E0;
    public final ArrayList F0;
    public ValueAnimator G0;
    public int H0;
    public final m83 I0;
    public int R;
    public final ArrayList S;
    public k84 T;
    public final j84 U;
    public final int V;
    public final int W;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public final int e0;
    public ColorStateList f0;
    public ColorStateList g0;
    public ColorStateList h0;
    public Drawable i0;
    public int j0;
    public final PorterDuff.Mode k0;
    public final float l0;
    public final float m0;
    public final int n0;
    public int o0;
    public final int p0;
    public final int q0;
    public final int r0;
    public final int s0;
    public int t0;
    public final int u0;
    public int v0;
    public int w0;
    public boolean x0;
    public boolean y0;
    public int z0;

    public TabLayout(Context context, AttributeSet attributeSet) {
        super(si5.c(context, attributeSet, R.attr.tabStyle, R.style.Widget_Design_TabLayout), attributeSet, R.attr.tabStyle);
        this.R = -1;
        this.S = new ArrayList();
        this.e0 = -1;
        this.j0 = 0;
        this.o0 = Integer.MAX_VALUE;
        this.z0 = -1;
        this.F0 = new ArrayList();
        this.I0 = new m83(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        j84 j84Var = new j84(this, context2);
        this.U = j84Var;
        super.addView(j84Var, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayL = kk5.l(context2, attributeSet, af3.L, R.attr.tabStyle, R.style.Widget_Design_TabLayout, 24);
        ColorStateList colorStateListA = n96.a(getBackground());
        if (colorStateListA != null) {
            da2 da2Var = new da2();
            da2Var.k(colorStateListA);
            da2Var.i(context2);
            WeakHashMap weakHashMap = zz4.a;
            da2Var.j(nz4.i(this));
            setBackground(da2Var);
        }
        setSelectedTabIndicator(tj5.d(context2, typedArrayL, 5));
        setSelectedTabIndicatorColor(typedArrayL.getColor(8, 0));
        j84Var.b(typedArrayL.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(typedArrayL.getInt(10, 0));
        setTabIndicatorAnimationMode(typedArrayL.getInt(7, 0));
        setTabIndicatorFullWidth(typedArrayL.getBoolean(9, true));
        int dimensionPixelSize = typedArrayL.getDimensionPixelSize(16, 0);
        this.b0 = dimensionPixelSize;
        this.a0 = dimensionPixelSize;
        this.W = dimensionPixelSize;
        this.V = dimensionPixelSize;
        this.V = typedArrayL.getDimensionPixelSize(19, dimensionPixelSize);
        this.W = typedArrayL.getDimensionPixelSize(20, dimensionPixelSize);
        this.a0 = typedArrayL.getDimensionPixelSize(18, dimensionPixelSize);
        this.b0 = typedArrayL.getDimensionPixelSize(17, dimensionPixelSize);
        if (qj5.c(context2, R.attr.isMaterial3Theme, false)) {
            this.c0 = R.attr.textAppearanceTitleSmall;
        } else {
            this.c0 = R.attr.textAppearanceButton;
        }
        int resourceId = typedArrayL.getResourceId(24, R.style.TextAppearance_Design_Tab);
        this.d0 = resourceId;
        int[] iArr = lf3.w;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.l0 = dimensionPixelSize2;
            this.f0 = tj5.b(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayL.hasValue(22)) {
                this.e0 = typedArrayL.getResourceId(22, resourceId);
            }
            int i = this.e0;
            int[] iArr2 = HorizontalScrollView.EMPTY_STATE_SET;
            int[] iArr3 = HorizontalScrollView.SELECTED_STATE_SET;
            if (i != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(i, iArr);
                try {
                    typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList colorStateListB = tj5.b(context2, typedArrayObtainStyledAttributes2, 3);
                    if (colorStateListB != null) {
                        this.f0 = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{colorStateListB.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListB.getDefaultColor()), this.f0.getDefaultColor()});
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th;
                }
            }
            if (typedArrayL.hasValue(25)) {
                this.f0 = tj5.b(context2, typedArrayL, 25);
            }
            if (typedArrayL.hasValue(23)) {
                this.f0 = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{typedArrayL.getColor(23, 0), this.f0.getDefaultColor()});
            }
            this.g0 = tj5.b(context2, typedArrayL, 3);
            this.k0 = sc6.e(typedArrayL.getInt(4, -1), null);
            this.h0 = tj5.b(context2, typedArrayL, 21);
            this.u0 = typedArrayL.getInt(6, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
            this.D0 = o06.d(context2, R.attr.motionEasingEmphasizedInterpolator, ab.b);
            this.p0 = typedArrayL.getDimensionPixelSize(14, -1);
            this.q0 = typedArrayL.getDimensionPixelSize(13, -1);
            this.n0 = typedArrayL.getResourceId(0, 0);
            this.s0 = typedArrayL.getDimensionPixelSize(1, 0);
            this.w0 = typedArrayL.getInt(15, 1);
            this.t0 = typedArrayL.getInt(2, 0);
            this.x0 = typedArrayL.getBoolean(12, false);
            this.B0 = typedArrayL.getBoolean(26, false);
            typedArrayL.recycle();
            Resources resources = getResources();
            this.m0 = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.r0 = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            e();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k84 k84Var = (k84) arrayList.get(i);
            if (k84Var != null && k84Var.b != null && !TextUtils.isEmpty(k84Var.c)) {
                return !this.x0 ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i = this.p0;
        if (i != -1) {
            return i;
        }
        int i2 = this.w0;
        if (i2 == 0 || i2 == 2) {
            return this.r0;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.U.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i) {
        j84 j84Var = this.U;
        int childCount = j84Var.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = j84Var.getChildAt(i2);
                if ((i2 != i || childAt.isSelected()) && (i2 == i || !childAt.isSelected())) {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                } else {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                    if (childAt instanceof m84) {
                        ((m84) childAt).f();
                    }
                }
                i2++;
            }
        }
    }

    public final void a(g84 g84Var) {
        ArrayList arrayList = this.F0;
        if (arrayList.contains(g84Var)) {
            return;
        }
        arrayList.add(g84Var);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        c(view);
    }

    public final void b(k84 k84Var, int i, boolean z) {
        if (k84Var.g != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        k84Var.e = i;
        ArrayList arrayList = this.S;
        arrayList.add(i, k84Var);
        int size = arrayList.size();
        int i2 = -1;
        for (int i3 = i + 1; i3 < size; i3++) {
            if (((k84) arrayList.get(i3)).e == this.R) {
                i2 = i3;
            }
            ((k84) arrayList.get(i3)).e = i3;
        }
        this.R = i2;
        m84 m84Var = k84Var.h;
        m84Var.setSelected(false);
        m84Var.setActivated(false);
        int i4 = k84Var.e;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.w0 == 1 && this.t0 == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.U.addView(m84Var, i4, layoutParams);
        if (z) {
            TabLayout tabLayout = k84Var.g;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.k(k84Var, true);
        }
    }

    public final void c(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        TabItem tabItem = (TabItem) view;
        k84 k84VarI = i();
        CharSequence charSequence = tabItem.R;
        if (charSequence != null) {
            k84VarI.a(charSequence);
        }
        Drawable drawable = tabItem.S;
        if (drawable != null) {
            k84VarI.b = drawable;
            TabLayout tabLayout = k84VarI.g;
            if (tabLayout.t0 == 1 || tabLayout.w0 == 2) {
                tabLayout.m(true);
            }
            k84VarI.b();
        }
        int i = tabItem.T;
        if (i != 0) {
            k84VarI.f = LayoutInflater.from(k84VarI.h.getContext()).inflate(i, (ViewGroup) k84VarI.h, false);
            k84VarI.b();
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            k84VarI.d = tabItem.getContentDescription();
            k84VarI.b();
        }
        ArrayList arrayList = this.S;
        b(k84VarI, arrayList.size(), arrayList.isEmpty());
    }

    public final void d(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = zz4.a;
            if (isLaidOut()) {
                j84 j84Var = this.U;
                int childCount = j84Var.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    if (j84Var.getChildAt(i2).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iF = f(0.0f, i);
                if (scrollX != iF) {
                    g();
                    this.G0.setIntValues(scrollX, iF);
                    this.G0.start();
                }
                ValueAnimator valueAnimator = j84Var.R;
                if (valueAnimator != null && valueAnimator.isRunning() && j84Var.S.R != i) {
                    j84Var.R.cancel();
                }
                j84Var.d(i, this.u0, true);
                return;
            }
        }
        l(i, 0.0f, true, true, true);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    public final void e() {
        int i = this.w0;
        int iMax = (i == 0 || i == 2) ? Math.max(0, this.s0 - this.V) : 0;
        WeakHashMap weakHashMap = zz4.a;
        j84 j84Var = this.U;
        j84Var.setPaddingRelative(iMax, 0, 0, 0);
        int i2 = this.w0;
        if (i2 == 0) {
            int i3 = this.t0;
            if (i3 == 0) {
                j84Var.setGravity(8388611);
            } else if (i3 == 1) {
                j84Var.setGravity(1);
            } else if (i3 == 2) {
                j84Var.setGravity(8388611);
            }
        } else if (i2 == 1 || i2 == 2) {
            j84Var.setGravity(1);
        }
        m(true);
    }

    public final int f(float f, int i) {
        j84 j84Var;
        View childAt;
        int i2 = this.w0;
        if ((i2 != 0 && i2 != 2) || (childAt = (j84Var = this.U).getChildAt(i)) == null) {
            return 0;
        }
        int i3 = i + 1;
        View childAt2 = i3 < j84Var.getChildCount() ? j84Var.getChildAt(i3) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i4 = (int) ((width + width2) * 0.5f * f);
        WeakHashMap weakHashMap = zz4.a;
        return getLayoutDirection() == 0 ? left + i4 : left - i4;
    }

    public final void g() {
        if (this.G0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.G0 = valueAnimator;
            valueAnimator.setInterpolator(this.D0);
            this.G0.setDuration(this.u0);
            this.G0.addUpdateListener(new os(this, 3));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        k84 k84Var = this.T;
        if (k84Var != null) {
            return k84Var.e;
        }
        return -1;
    }

    public int getTabCount() {
        return this.S.size();
    }

    public int getTabGravity() {
        return this.t0;
    }

    public ColorStateList getTabIconTint() {
        return this.g0;
    }

    public int getTabIndicatorAnimationMode() {
        return this.A0;
    }

    public int getTabIndicatorGravity() {
        return this.v0;
    }

    public int getTabMaxWidth() {
        return this.o0;
    }

    public int getTabMode() {
        return this.w0;
    }

    public ColorStateList getTabRippleColor() {
        return this.h0;
    }

    public Drawable getTabSelectedIndicator() {
        return this.i0;
    }

    public ColorStateList getTabTextColors() {
        return this.f0;
    }

    public final k84 h(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return (k84) this.S.get(i);
    }

    public final k84 i() {
        k84 k84Var = (k84) J0.c();
        if (k84Var == null) {
            k84Var = new k84();
            k84Var.e = -1;
        }
        k84Var.g = this;
        m83 m83Var = this.I0;
        m84 m84Var = m83Var != null ? (m84) m83Var.c() : null;
        if (m84Var == null) {
            m84Var = new m84(this, getContext());
        }
        m84Var.setTab(k84Var);
        m84Var.setFocusable(true);
        m84Var.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(k84Var.d)) {
            m84Var.setContentDescription(k84Var.c);
        } else {
            m84Var.setContentDescription(k84Var.d);
        }
        k84Var.h = m84Var;
        return k84Var;
    }

    public final void j() {
        j84 j84Var = this.U;
        int childCount = j84Var.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            m84 m84Var = (m84) j84Var.getChildAt(childCount);
            j84Var.removeViewAt(childCount);
            if (m84Var != null) {
                m84Var.setTab(null);
                m84Var.setSelected(false);
                this.I0.a(m84Var);
            }
            requestLayout();
        }
        Iterator it = this.S.iterator();
        while (it.hasNext()) {
            k84 k84Var = (k84) it.next();
            it.remove();
            k84Var.g = null;
            k84Var.h = null;
            k84Var.a = null;
            k84Var.b = null;
            k84Var.c = null;
            k84Var.d = null;
            k84Var.e = -1;
            k84Var.f = null;
            J0.a(k84Var);
        }
        this.T = null;
    }

    public final void k(k84 k84Var, boolean z) {
        TabLayout tabLayout;
        k84 k84Var2 = this.T;
        ArrayList arrayList = this.F0;
        if (k84Var2 == k84Var) {
            if (k84Var2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((g84) arrayList.get(size)).b(k84Var);
                }
                d(k84Var.e);
                return;
            }
            return;
        }
        int i = k84Var != null ? k84Var.e : -1;
        if (z) {
            if ((k84Var2 == null || k84Var2.e == -1) && i != -1) {
                tabLayout = this;
                tabLayout.l(i, 0.0f, true, true, true);
            } else {
                tabLayout = this;
                d(i);
            }
            if (i != -1) {
                setSelectedTabView(i);
            }
        } else {
            tabLayout = this;
        }
        tabLayout.T = k84Var;
        if (k84Var2 != null && k84Var2.g != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((g84) arrayList.get(size2)).a(k84Var2);
            }
        }
        if (k84Var != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((g84) arrayList.get(size3)).c(k84Var);
            }
        }
    }

    public final void l(int i, float f, boolean z, boolean z2, boolean z3) {
        float f2 = i + f;
        int iRound = Math.round(f2);
        if (iRound >= 0) {
            j84 j84Var = this.U;
            if (iRound >= j84Var.getChildCount()) {
                return;
            }
            if (z2) {
                j84Var.S.R = Math.round(f2);
                ValueAnimator valueAnimator = j84Var.R;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    j84Var.R.cancel();
                }
                j84Var.c(j84Var.getChildAt(i), j84Var.getChildAt(i + 1), f);
            }
            ValueAnimator valueAnimator2 = this.G0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.G0.cancel();
            }
            int iF = f(f, i);
            int scrollX = getScrollX();
            boolean z4 = (i < getSelectedTabPosition() && iF >= scrollX) || (i > getSelectedTabPosition() && iF <= scrollX) || i == getSelectedTabPosition();
            WeakHashMap weakHashMap = zz4.a;
            if (getLayoutDirection() == 1) {
                z4 = (i < getSelectedTabPosition() && iF <= scrollX) || (i > getSelectedTabPosition() && iF >= scrollX) || i == getSelectedTabPosition();
            }
            if (z4 || this.H0 == 1 || z3) {
                if (i < 0) {
                    iF = 0;
                }
                scrollTo(iF, 0);
            }
            if (z) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void m(boolean z) {
        int i = 0;
        while (true) {
            j84 j84Var = this.U;
            if (i >= j84Var.getChildCount()) {
                return;
            }
            View childAt = j84Var.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.w0 == 1 && this.t0 == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z) {
                childAt.requestLayout();
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uj5.d(this);
        getParent();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        m84 m84Var;
        Drawable drawable;
        int i = 0;
        while (true) {
            j84 j84Var = this.U;
            if (i >= j84Var.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = j84Var.getChildAt(i);
            if ((childAt instanceof m84) && (drawable = (m84Var = (m84) childAt).c0) != null) {
                drawable.setBounds(m84Var.getLeft(), m84Var.getTop(), m84Var.getRight(), m84Var.getBottom());
                m84Var.c0.draw(canvas);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iRound = Math.round(sc6.b(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i2) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int iB = this.q0;
            if (iB <= 0) {
                iB = (int) (size - sc6.b(getContext(), 56));
            }
            this.o0 = iB;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i3 = this.w0;
            if (i3 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i3 != 1) {
                if (i3 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        uj5.b(this, f);
    }

    public void setInlineLabel(boolean z) {
        if (this.x0 == z) {
            return;
        }
        this.x0 = z;
        int i = 0;
        while (true) {
            j84 j84Var = this.U;
            if (i >= j84Var.getChildCount()) {
                e();
                return;
            }
            View childAt = j84Var.getChildAt(i);
            if (childAt instanceof m84) {
                m84 m84Var = (m84) childAt;
                m84Var.setOrientation(!m84Var.e0.x0 ? 1 : 0);
                TextView textView = m84Var.a0;
                if (textView == null && m84Var.b0 == null) {
                    m84Var.g(m84Var.S, m84Var.T, true);
                } else {
                    m84Var.g(textView, m84Var.b0, false);
                }
            }
            i++;
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(h84 h84Var) {
        setOnTabSelectedListener((g84) h84Var);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        g();
        this.G0.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.i0 = drawableMutate;
        int i = this.j0;
        if (i != 0) {
            mx0.g(drawableMutate, i);
        } else {
            mx0.h(drawableMutate, null);
        }
        int intrinsicHeight = this.z0;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.i0.getIntrinsicHeight();
        }
        this.U.b(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.j0 = i;
        Drawable drawable = this.i0;
        if (i != 0) {
            mx0.g(drawable, i);
        } else {
            mx0.h(drawable, null);
        }
        m(false);
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.v0 != i) {
            this.v0 = i;
            WeakHashMap weakHashMap = zz4.a;
            this.U.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.z0 = i;
        this.U.b(i);
    }

    public void setTabGravity(int i) {
        if (this.t0 != i) {
            this.t0 = i;
            e();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.g0 != colorStateList) {
            this.g0 = colorStateList;
            ArrayList arrayList = this.S;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((k84) arrayList.get(i)).b();
            }
        }
    }

    public void setTabIconTintResource(int i) {
        setTabIconTint(yf3.b(getContext(), i));
    }

    public void setTabIndicatorAnimationMode(int i) {
        this.A0 = i;
        if (i == 0) {
            this.C0 = new n34();
            return;
        }
        if (i == 1) {
            this.C0 = new x01(0);
        } else {
            if (i == 2) {
                this.C0 = new x01(1);
                return;
            }
            throw new IllegalArgumentException(i + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.y0 = z;
        int i = j84.T;
        j84 j84Var = this.U;
        j84Var.a(j84Var.S.getSelectedTabPosition());
        WeakHashMap weakHashMap = zz4.a;
        j84Var.postInvalidateOnAnimation();
    }

    public void setTabMode(int i) {
        if (i != this.w0) {
            this.w0 = i;
            e();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.h0 == colorStateList) {
            return;
        }
        this.h0 = colorStateList;
        int i = 0;
        while (true) {
            j84 j84Var = this.U;
            if (i >= j84Var.getChildCount()) {
                return;
            }
            View childAt = j84Var.getChildAt(i);
            if (childAt instanceof m84) {
                Context context = getContext();
                int i2 = m84.f0;
                ((m84) childAt).e(context);
            }
            i++;
        }
    }

    public void setTabRippleColorResource(int i) {
        setTabRippleColor(yf3.b(getContext(), i));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f0 != colorStateList) {
            this.f0 = colorStateList;
            ArrayList arrayList = this.S;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((k84) arrayList.get(i)).b();
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(lw2 lw2Var) {
        j();
    }

    public void setUnboundedRipple(boolean z) {
        if (this.B0 == z) {
            return;
        }
        this.B0 = z;
        int i = 0;
        while (true) {
            j84 j84Var = this.U;
            if (i >= j84Var.getChildCount()) {
                return;
            }
            View childAt = j84Var.getChildAt(i);
            if (childAt instanceof m84) {
                Context context = getContext();
                int i2 = m84.f0;
                ((m84) childAt).e(context);
            }
            i++;
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(c15 c15Var) {
        j();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        c(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(g84 g84Var) {
        g84 g84Var2 = this.E0;
        if (g84Var2 != null) {
            this.F0.remove(g84Var2);
        }
        this.E0 = g84Var;
        if (g84Var != null) {
            a(g84Var);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        c(view);
    }

    public void setSelectedTabIndicator(int i) {
        if (i != 0) {
            setSelectedTabIndicator(l26.h(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}

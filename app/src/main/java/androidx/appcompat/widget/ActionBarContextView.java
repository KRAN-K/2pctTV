package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.f15;
import defpackage.f4;
import defpackage.k4;
import defpackage.l15;
import defpackage.l26;
import defpackage.lf3;
import defpackage.o4;
import defpackage.sk2;
import defpackage.t;
import defpackage.w3;
import defpackage.zj2;
import defpackage.zz4;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {
    public final t R;
    public final Context S;
    public ActionMenuView T;
    public k4 U;
    public int V;
    public f15 W;
    public boolean a0;
    public boolean b0;
    public CharSequence c0;
    public CharSequence d0;
    public View e0;
    public View f0;
    public View g0;
    public LinearLayout h0;
    public TextView i0;
    public TextView j0;
    public final int k0;
    public final int l0;
    public boolean m0;
    public final int n0;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        this.R = new t(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.S = context;
        } else {
            this.S = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lf3.d, R.attr.actionModeStyle, 0);
        setBackground((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : l26.h(context, resourceId));
        this.k0 = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.l0 = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.V = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.n0 = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int f(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    public static int g(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public final void c(o4 o4Var) {
        View view = this.e0;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.n0, (ViewGroup) this, false);
            this.e0 = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.e0);
        }
        View viewFindViewById = this.e0.findViewById(R.id.action_mode_close_button);
        this.f0 = viewFindViewById;
        viewFindViewById.setOnClickListener(new w3(o4Var, 0));
        zj2 zj2VarC = o4Var.c();
        k4 k4Var = this.U;
        if (k4Var != null) {
            k4Var.f();
            f4 f4Var = k4Var.l0;
            if (f4Var != null && f4Var.b()) {
                f4Var.i.dismiss();
            }
        }
        k4 k4Var2 = new k4(getContext());
        this.U = k4Var2;
        k4Var2.d0 = true;
        k4Var2.e0 = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        zj2VarC.b(this.U, this.S);
        k4 k4Var3 = this.U;
        sk2 sk2Var = k4Var3.Y;
        if (sk2Var == null) {
            sk2 sk2Var2 = (sk2) k4Var3.U.inflate(k4Var3.W, (ViewGroup) this, false);
            k4Var3.Y = sk2Var2;
            sk2Var2.b(k4Var3.T);
            k4Var3.j();
        }
        sk2 sk2Var3 = k4Var3.Y;
        if (sk2Var != sk2Var3) {
            ((ActionMenuView) sk2Var3).setPresenter(k4Var3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) sk2Var3;
        this.T = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.T, layoutParams);
    }

    public final void d() {
        if (this.h0 == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.h0 = linearLayout;
            this.i0 = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.j0 = (TextView) this.h0.findViewById(R.id.action_bar_subtitle);
            int i = this.k0;
            if (i != 0) {
                this.i0.setTextAppearance(getContext(), i);
            }
            int i2 = this.l0;
            if (i2 != 0) {
                this.j0.setTextAppearance(getContext(), i2);
            }
        }
        this.i0.setText(this.c0);
        this.j0.setText(this.d0);
        boolean zIsEmpty = TextUtils.isEmpty(this.c0);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.d0);
        this.j0.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.h0.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.h0.getParent() == null) {
            addView(this.h0);
        }
    }

    public final void e() {
        removeAllViews();
        this.g0 = null;
        this.T = null;
        this.U = null;
        View view = this.f0;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.W != null ? this.R.b : getVisibility();
    }

    public int getContentHeight() {
        return this.V;
    }

    public CharSequence getSubtitle() {
        return this.d0;
    }

    public CharSequence getTitle() {
        return this.c0;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i) {
        if (i != getVisibility()) {
            f15 f15Var = this.W;
            if (f15Var != null) {
                f15Var.b();
            }
            super.setVisibility(i);
        }
    }

    public final f15 i(int i, long j) {
        f15 f15Var = this.W;
        if (f15Var != null) {
            f15Var.b();
        }
        t tVar = this.R;
        if (i != 0) {
            f15 f15VarA = zz4.a(this);
            f15VarA.a(0.0f);
            f15VarA.c(j);
            tVar.c.W = f15VarA;
            tVar.b = i;
            f15VarA.d(tVar);
            return f15VarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        f15 f15VarA2 = zz4.a(this);
        f15VarA2.a(1.0f);
        f15VarA2.c(j);
        tVar.c.W = f15VarA2;
        tVar.b = i;
        f15VarA2.d(tVar);
        return f15VarA2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, lf3.a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        k4 k4Var = this.U;
        if (k4Var != null) {
            Configuration configuration2 = k4Var.S.getResources().getConfiguration();
            int i2 = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
                i = 5;
            } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
                i = 4;
            } else {
                i = i2 >= 360 ? 3 : 2;
            }
            k4Var.h0 = i;
            zj2 zj2Var = k4Var.T;
            if (zj2Var != null) {
                zj2Var.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k4 k4Var = this.U;
        if (k4Var != null) {
            k4Var.f();
            f4 f4Var = this.U.l0;
            if (f4Var == null || !f4Var.b()) {
                return;
            }
            f4Var.i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.b0 = false;
        }
        if (!this.b0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.b0 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.b0 = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = l15.a;
        boolean z3 = getLayoutDirection() == 1;
        int paddingRight = z3 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.e0;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e0.getLayoutParams();
            int i5 = z3 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = z3 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i7 = z3 ? paddingRight - i5 : paddingRight + i5;
            int iG = g(this.e0, i7, paddingTop, paddingTop2, z3) + i7;
            paddingRight = z3 ? iG - i6 : iG + i6;
        }
        LinearLayout linearLayout = this.h0;
        if (linearLayout != null && this.g0 == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(this.h0, paddingRight, paddingTop, paddingTop2, z3);
        }
        View view2 = this.g0;
        if (view2 != null) {
            g(view2, paddingRight, paddingTop, paddingTop2, z3);
        }
        int paddingLeft = z3 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.T;
        if (actionMenuView != null) {
            g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.V;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.e0;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e0.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.T;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.T, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.h0;
        if (linearLayout != null && this.g0 == null) {
            if (this.m0) {
                this.h0.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.h0.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.h0.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.g0;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = i3 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i3 >= 0) {
                paddingLeft = Math.min(i3, paddingLeft);
            }
            int i5 = layoutParams.height;
            int i6 = i5 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i5 >= 0) {
                iMin = Math.min(i5, iMin);
            }
            this.g0.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i4), View.MeasureSpec.makeMeasureSpec(iMin, i6));
        }
        if (this.V > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            int measuredHeight = getChildAt(i8).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i7) {
                i7 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i7);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.a0 = false;
        }
        if (!this.a0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.a0 = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.a0 = false;
        return true;
    }

    public void setContentHeight(int i) {
        this.V = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.g0;
        if (view2 != null) {
            removeView(view2);
        }
        this.g0 = view;
        if (view != null && (linearLayout = this.h0) != null) {
            removeView(linearLayout);
            this.h0 = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d0 = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.c0 = charSequence;
        d();
        zz4.n(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.m0) {
            requestLayout();
        }
        this.m0 = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}

package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.dk2;
import defpackage.gc1;
import defpackage.i96;
import defpackage.j32;
import defpackage.ll3;
import defpackage.mx0;
import defpackage.ql3;
import defpackage.rk2;
import defpackage.zs;
import defpackage.zz4;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuItemView extends gc1 implements rk2 {
    public static final int[] A0 = {R.attr.state_checked};
    public int p0;
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public final CheckedTextView t0;
    public FrameLayout u0;
    public dk2 v0;
    public ColorStateList w0;
    public boolean x0;
    public Drawable y0;
    public final zs z0;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s0 = true;
        zs zsVar = new zs(this, 4);
        this.z0 = zsVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(org.clipbox.player.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(org.clipbox.player.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(org.clipbox.player.R.id.design_menu_item_text);
        this.t0 = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        zz4.m(checkedTextView, zsVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.u0 == null) {
                this.u0 = (FrameLayout) ((ViewStub) findViewById(org.clipbox.player.R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.u0.removeAllViews();
            this.u0.addView(view);
        }
    }

    @Override // defpackage.rk2
    public final void c(dk2 dk2Var) {
        StateListDrawable stateListDrawable;
        this.v0 = dk2Var;
        int i = dk2Var.R;
        if (i > 0) {
            setId(i);
        }
        setVisibility(dk2Var.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(org.clipbox.player.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(A0, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = zz4.a;
            setBackground(stateListDrawable);
        }
        setCheckable(dk2Var.isCheckable());
        setChecked(dk2Var.isChecked());
        setEnabled(dk2Var.isEnabled());
        setTitle(dk2Var.V);
        setIcon(dk2Var.getIcon());
        setActionView(dk2Var.getActionView());
        setContentDescription(dk2Var.h0);
        i96.b(this, dk2Var.i0);
        dk2 dk2Var2 = this.v0;
        CharSequence charSequence = dk2Var2.V;
        CheckedTextView checkedTextView = this.t0;
        if (charSequence == null && dk2Var2.getIcon() == null && this.v0.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.u0;
            if (frameLayout != null) {
                j32 j32Var = (j32) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) j32Var).width = -1;
                this.u0.setLayoutParams(j32Var);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.u0;
        if (frameLayout2 != null) {
            j32 j32Var2 = (j32) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) j32Var2).width = -2;
            this.u0.setLayoutParams(j32Var2);
        }
    }

    @Override // defpackage.rk2
    public dk2 getItemData() {
        return this.v0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        dk2 dk2Var = this.v0;
        if (dk2Var != null && dk2Var.isCheckable() && this.v0.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A0);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.r0 != z) {
            this.r0 = z;
            this.z0.h(this.t0, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.t0;
        checkedTextView.setChecked(z);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z && this.s0) ? 1 : 0);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.x0) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                mx0.h(drawable, this.w0);
            }
            int i = this.p0;
            drawable.setBounds(0, 0, i, i);
        } else if (this.q0) {
            if (this.y0 == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = ql3.a;
                Drawable drawableA = ll3.a(resources, org.clipbox.player.R.drawable.navigation_empty_icon, theme);
                this.y0 = drawableA;
                if (drawableA != null) {
                    int i2 = this.p0;
                    drawableA.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.y0;
        }
        this.t0.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.t0.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.p0 = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.w0 = colorStateList;
        this.x0 = colorStateList != null;
        dk2 dk2Var = this.v0;
        if (dk2Var != null) {
            setIcon(dk2Var.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.t0.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.q0 = z;
    }

    public void setTextAppearance(int i) {
        this.t0.setTextAppearance(i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.t0.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.t0.setText(charSequence);
    }
}

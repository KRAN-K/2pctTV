package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import defpackage.af3;
import defpackage.b11;
import defpackage.cd2;
import defpackage.ev3;
import defpackage.kk5;
import defpackage.l26;
import defpackage.l92;
import defpackage.m92;
import defpackage.mx0;
import defpackage.n92;
import defpackage.sc6;
import defpackage.si5;
import defpackage.tj5;
import defpackage.tu3;
import defpackage.uj5;
import defpackage.uu3;
import defpackage.vj5;
import defpackage.yf3;
import defpackage.zz4;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, ev3 {
    public static final int[] l0 = {R.attr.state_checkable};
    public static final int[] m0 = {R.attr.state_checked};
    public final n92 U;
    public final LinkedHashSet V;
    public l92 W;
    public PorterDuff.Mode a0;
    public ColorStateList b0;
    public Drawable c0;
    public String d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public boolean i0;
    public boolean j0;
    public int k0;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(si5.c(context, attributeSet, org.clipbox.player.R.attr.materialButtonStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Button), attributeSet, org.clipbox.player.R.attr.materialButtonStyle);
        this.V = new LinkedHashSet();
        this.i0 = false;
        this.j0 = false;
        Context context2 = getContext();
        TypedArray typedArrayL = kk5.l(context2, attributeSet, af3.r, org.clipbox.player.R.attr.materialButtonStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.h0 = typedArrayL.getDimensionPixelSize(12, 0);
        int i = typedArrayL.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.a0 = sc6.e(i, mode);
        this.b0 = tj5.b(getContext(), typedArrayL, 14);
        this.c0 = tj5.d(getContext(), typedArrayL, 10);
        this.k0 = typedArrayL.getInteger(11, 1);
        this.e0 = typedArrayL.getDimensionPixelSize(13, 0);
        n92 n92Var = new n92(this, uu3.b(context2, attributeSet, org.clipbox.player.R.attr.materialButtonStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Button).a());
        this.U = n92Var;
        n92Var.c = typedArrayL.getDimensionPixelOffset(1, 0);
        n92Var.d = typedArrayL.getDimensionPixelOffset(2, 0);
        n92Var.e = typedArrayL.getDimensionPixelOffset(3, 0);
        n92Var.f = typedArrayL.getDimensionPixelOffset(4, 0);
        if (typedArrayL.hasValue(8)) {
            int dimensionPixelSize = typedArrayL.getDimensionPixelSize(8, -1);
            n92Var.g = dimensionPixelSize;
            tu3 tu3VarE = n92Var.b.e();
            tu3VarE.b(dimensionPixelSize);
            n92Var.c(tu3VarE.a());
            n92Var.p = true;
        }
        n92Var.h = typedArrayL.getDimensionPixelSize(20, 0);
        n92Var.i = sc6.e(typedArrayL.getInt(7, -1), mode);
        n92Var.j = tj5.b(getContext(), typedArrayL, 6);
        n92Var.k = tj5.b(getContext(), typedArrayL, 19);
        n92Var.l = tj5.b(getContext(), typedArrayL, 16);
        n92Var.q = typedArrayL.getBoolean(5, false);
        n92Var.t = typedArrayL.getDimensionPixelSize(9, 0);
        n92Var.r = typedArrayL.getBoolean(21, true);
        WeakHashMap weakHashMap = zz4.a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayL.hasValue(0)) {
            n92Var.o = true;
            setSupportBackgroundTintList(n92Var.j);
            setSupportBackgroundTintMode(n92Var.i);
        } else {
            n92Var.e();
        }
        setPaddingRelative(paddingStart + n92Var.c, paddingTop + n92Var.e, paddingEnd + n92Var.d, paddingBottom + n92Var.f);
        typedArrayL.recycle();
        setCompoundDrawablePadding(this.h0);
        c(this.c0 != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        n92 n92Var = this.U;
        return (n92Var == null || n92Var.o) ? false : true;
    }

    public final void b() {
        int i = this.k0;
        if (i == 1 || i == 2) {
            setCompoundDrawablesRelative(this.c0, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            setCompoundDrawablesRelative(null, null, this.c0, null);
        } else if (i == 16 || i == 32) {
            setCompoundDrawablesRelative(null, this.c0, null, null);
        }
    }

    public final void c(boolean z) {
        Drawable drawable = this.c0;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.c0 = drawableMutate;
            mx0.h(drawableMutate, this.b0);
            PorterDuff.Mode mode = this.a0;
            if (mode != null) {
                mx0.i(this.c0, mode);
            }
            int intrinsicWidth = this.e0;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.c0.getIntrinsicWidth();
            }
            int intrinsicHeight = this.e0;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.c0.getIntrinsicHeight();
            }
            Drawable drawable2 = this.c0;
            int i = this.f0;
            int i2 = this.g0;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.c0.setVisible(true, z);
        }
        if (z) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i3 = this.k0;
        if (((i3 == 1 || i3 == 2) && drawable3 != this.c0) || (((i3 == 3 || i3 == 4) && drawable5 != this.c0) || ((i3 == 16 || i3 == 32) && drawable4 != this.c0))) {
            b();
        }
    }

    public final void d(int i, int i2) {
        if (this.c0 == null || getLayout() == null) {
            return;
        }
        int i3 = this.k0;
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
            if (i3 == 16 || i3 == 32) {
                this.f0 = 0;
                if (i3 == 16) {
                    this.g0 = 0;
                    c(false);
                    return;
                }
                int intrinsicHeight = this.e0;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.c0.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.h0) - getPaddingBottom()) / 2);
                if (this.g0 != iMax) {
                    this.g0 = iMax;
                    c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.g0 = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i4 = this.k0;
        if (i4 == 1 || i4 == 3 || ((i4 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i4 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f0 = 0;
            c(false);
            return;
        }
        int intrinsicWidth = this.e0;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.c0.getIntrinsicWidth();
        }
        int textLayoutWidth = i - getTextLayoutWidth();
        WeakHashMap weakHashMap = zz4.a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.h0) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.k0 == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f0 != paddingEnd) {
            this.f0 = paddingEnd;
            c(false);
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.d0)) {
            return this.d0;
        }
        n92 n92Var = this.U;
        return ((n92Var == null || !n92Var.q) ? Button.class : CompoundButton.class).getName();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.U.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.c0;
    }

    public int getIconGravity() {
        return this.k0;
    }

    public int getIconPadding() {
        return this.h0;
    }

    public int getIconSize() {
        return this.e0;
    }

    public ColorStateList getIconTint() {
        return this.b0;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.a0;
    }

    public int getInsetBottom() {
        return this.U.f;
    }

    public int getInsetTop() {
        return this.U.e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.U.l;
        }
        return null;
    }

    public uu3 getShapeAppearanceModel() {
        if (a()) {
            return this.U.b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.U.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.U.h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.U.j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.U.i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.i0;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            uj5.c(this, this.U.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        n92 n92Var = this.U;
        if (n92Var != null && n92Var.q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, l0);
        }
        if (this.i0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, m0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.i0);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        n92 n92Var = this.U;
        accessibilityNodeInfo.setCheckable(n92Var != null && n92Var.q);
        accessibilityNodeInfo.setChecked(this.i0);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof m92)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        m92 m92Var = (m92) parcelable;
        super.onRestoreInstanceState(m92Var.R);
        setChecked(m92Var.T);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        m92 m92Var = new m92(super.onSaveInstanceState());
        m92Var.T = this.i0;
        return m92Var;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.U.r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.c0 != null) {
            if (this.c0.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.d0 = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!a()) {
            super.setBackgroundColor(i);
            return;
        }
        n92 n92Var = this.U;
        if (n92Var.b(false) != null) {
            n92Var.b(false).setTint(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        n92 n92Var = this.U;
        n92Var.o = true;
        MaterialButton materialButton = n92Var.a;
        materialButton.setSupportBackgroundTintList(n92Var.j);
        materialButton.setSupportBackgroundTintMode(n92Var.i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? l26.h(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (a()) {
            this.U.q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        n92 n92Var = this.U;
        if (n92Var == null || !n92Var.q || !isEnabled() || this.i0 == z) {
            return;
        }
        this.i0 = z;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z2 = this.i0;
            if (!materialButtonToggleGroup.W) {
                materialButtonToggleGroup.b(getId(), z2);
            }
        }
        if (this.j0) {
            return;
        }
        this.j0 = true;
        Iterator it = this.V.iterator();
        if (it.hasNext()) {
            throw cd2.k(it);
        }
        this.j0 = false;
    }

    public void setCornerRadius(int i) {
        if (a()) {
            n92 n92Var = this.U;
            if (n92Var.p && n92Var.g == i) {
                return;
            }
            n92Var.g = i;
            n92Var.p = true;
            tu3 tu3VarE = n92Var.b.e();
            tu3VarE.b(i);
            n92Var.c(tu3VarE.a());
        }
    }

    public void setCornerRadiusResource(int i) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (a()) {
            this.U.b(false).j(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.c0 != drawable) {
            this.c0 = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.k0 != i) {
            this.k0 = i;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.h0 != i) {
            this.h0 = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? l26.h(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.e0 != i) {
            this.e0 = i;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.b0 != colorStateList) {
            this.b0 = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.a0 != mode) {
            this.a0 = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(yf3.b(getContext(), i));
    }

    public void setInsetBottom(int i) {
        n92 n92Var = this.U;
        n92Var.d(n92Var.e, i);
    }

    public void setInsetTop(int i) {
        n92 n92Var = this.U;
        n92Var.d(i, n92Var.f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(l92 l92Var) {
        this.W = l92Var;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        l92 l92Var = this.W;
        if (l92Var != null) {
            ((MaterialButtonToggleGroup) ((b11) l92Var).S).invalidate();
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            n92 n92Var = this.U;
            MaterialButton materialButton = n92Var.a;
            if (n92Var.l != colorStateList) {
                n92Var.l = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(vj5.c(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (a()) {
            setRippleColor(yf3.b(getContext(), i));
        }
    }

    @Override // defpackage.ev3
    public void setShapeAppearanceModel(uu3 uu3Var) {
        if (!a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.U.c(uu3Var);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (a()) {
            n92 n92Var = this.U;
            n92Var.n = z;
            n92Var.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            n92 n92Var = this.U;
            if (n92Var.k != colorStateList) {
                n92Var.k = colorStateList;
                n92Var.f();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (a()) {
            setStrokeColor(yf3.b(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (a()) {
            n92 n92Var = this.U;
            if (n92Var.h != i) {
                n92Var.h = i;
                n92Var.f();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        n92 n92Var = this.U;
        if (n92Var.j != colorStateList) {
            n92Var.j = colorStateList;
            if (n92Var.b(false) != null) {
                mx0.h(n92Var.b(false), n92Var.j);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        n92 n92Var = this.U;
        if (n92Var.i != mode) {
            n92Var.i = mode;
            if (n92Var.b(false) == null || n92Var.i == null) {
                return;
            }
            mx0.i(n92Var.b(false), n92Var.i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.U.r = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.i0);
    }
}

package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import defpackage.af3;
import defpackage.hn3;
import defpackage.i90;
import defpackage.j90;
import defpackage.k90;
import defpackage.kk5;
import defpackage.l90;
import defpackage.m35;
import defpackage.ob1;
import defpackage.si5;
import defpackage.w80;
import defpackage.z92;
import defpackage.zz4;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ChipGroup extends ob1 {
    public int V;
    public int W;
    public k90 a0;
    public final w80 b0;
    public final int c0;
    public final l90 d0;

    /* JADX WARN: Illegal instructions before constructor call */
    public ChipGroup(Context context, AttributeSet attributeSet) {
        Context contextC = si5.c(context, attributeSet, R.attr.chipGroupStyle, R.style.Widget_MaterialComponents_ChipGroup);
        super(contextC, attributeSet, R.attr.chipGroupStyle);
        this.T = false;
        TypedArray typedArrayObtainStyledAttributes = contextC.getTheme().obtainStyledAttributes(attributeSet, af3.n, 0, 0);
        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        w80 w80Var = new w80();
        this.b0 = w80Var;
        l90 l90Var = new l90(this);
        this.d0 = l90Var;
        TypedArray typedArrayL = kk5.l(getContext(), attributeSet, af3.h, R.attr.chipGroupStyle, R.style.Widget_MaterialComponents_ChipGroup, new int[0]);
        int dimensionPixelOffset = typedArrayL.getDimensionPixelOffset(1, 0);
        setChipSpacingHorizontal(typedArrayL.getDimensionPixelOffset(2, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayL.getDimensionPixelOffset(3, dimensionPixelOffset));
        setSingleLine(typedArrayL.getBoolean(5, false));
        setSingleSelection(typedArrayL.getBoolean(6, false));
        setSelectionRequired(typedArrayL.getBoolean(4, false));
        this.c0 = typedArrayL.getResourceId(0, -1);
        typedArrayL.recycle();
        w80Var.e = new hn3(this, 16);
        super.setOnHierarchyChangeListener(l90Var);
        WeakHashMap weakHashMap = zz4.a;
        setImportantForAccessibility(1);
    }

    private int getVisibleChipCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof Chip) && getChildAt(i2).getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof i90);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new i90(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new i90(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.b0.c();
    }

    public List<Integer> getCheckedChipIds() {
        return this.b0.b(this);
    }

    public int getChipSpacingHorizontal() {
        return this.V;
    }

    public int getChipSpacingVertical() {
        return this.W;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = this.c0;
        if (i != -1) {
            w80 w80Var = this.b0;
            z92 z92Var = (z92) ((HashMap) w80Var.c).get(Integer.valueOf(i));
            if (z92Var != null && w80Var.a(z92Var)) {
                w80Var.d();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(getRowCount(), this.T ? getVisibleChipCount() : -1, false, this.b0.a ? 1 : 2));
    }

    public void setChipSpacing(int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingHorizontal(int i) {
        if (this.V != i) {
            this.V = i;
            setItemSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingResource(int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingVertical(int i) {
        if (this.W != i) {
            this.W = i;
            setLineSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(j90 j90Var) {
        if (j90Var == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new m35(this, 17));
        }
    }

    public void setOnCheckedStateChangeListener(k90 k90Var) {
        this.a0 = k90Var;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.d0.R = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.b0.b = z;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // defpackage.ob1
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
    }

    public void setSingleSelection(boolean z) {
        w80 w80Var = this.b0;
        if (w80Var.a != z) {
            w80Var.a = z;
            boolean zIsEmpty = ((HashSet) w80Var.d).isEmpty();
            Iterator it = ((HashMap) w80Var.c).values().iterator();
            while (it.hasNext()) {
                w80Var.e((z92) it.next(), false);
            }
            if (zIsEmpty) {
                return;
            }
            w80Var.d();
        }
    }

    public void setSingleLine(int i) {
        setSingleLine(getResources().getBoolean(i));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new i90(layoutParams);
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }
}

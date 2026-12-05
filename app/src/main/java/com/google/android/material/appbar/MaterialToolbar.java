package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import defpackage.af3;
import defpackage.da2;
import defpackage.kk5;
import defpackage.mx0;
import defpackage.n96;
import defpackage.nz4;
import defpackage.ok5;
import defpackage.p42;
import defpackage.si5;
import defpackage.uj5;
import defpackage.zj2;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {
    public static final ImageView.ScaleType[] T0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public Integer O0;
    public boolean P0;
    public boolean Q0;
    public ImageView.ScaleType R0;
    public Boolean S0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        super(si5.c(context, attributeSet, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar), attributeSet, 0);
        Context context2 = getContext();
        TypedArray typedArrayL = kk5.l(context2, attributeSet, af3.A, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (typedArrayL.hasValue(2)) {
            setNavigationIconTint(typedArrayL.getColor(2, -1));
        }
        this.P0 = typedArrayL.getBoolean(4, false);
        this.Q0 = typedArrayL.getBoolean(3, false);
        int i = typedArrayL.getInt(1, -1);
        if (i >= 0) {
            ImageView.ScaleType[] scaleTypeArr = T0;
            if (i < scaleTypeArr.length) {
                this.R0 = scaleTypeArr[i];
            }
        }
        if (typedArrayL.hasValue(0)) {
            this.S0 = Boolean.valueOf(typedArrayL.getBoolean(0, false));
        }
        typedArrayL.recycle();
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : n96.a(background);
        if (colorStateListValueOf != null) {
            da2 da2Var = new da2();
            da2Var.k(colorStateListValueOf);
            da2Var.i(context2);
            WeakHashMap weakHashMap = zz4.a;
            da2Var.j(nz4.i(this));
            setBackground(da2Var);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.R0;
    }

    public Integer getNavigationIconTint() {
        return this.O0;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void m(int i) {
        Menu menu = getMenu();
        boolean z = menu instanceof zj2;
        if (z) {
            ((zj2) menu).w();
        }
        super.m(i);
        if (z) {
            ((zj2) menu).v();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uj5.d(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        ImageView imageView2 = null;
        if (this.P0 || this.Q0) {
            ArrayList arrayListB = ok5.b(this, getTitle());
            boolean zIsEmpty = arrayListB.isEmpty();
            p42 p42Var = ok5.a;
            TextView textView = zIsEmpty ? null : (TextView) Collections.min(arrayListB, p42Var);
            ArrayList arrayListB2 = ok5.b(this, getSubtitle());
            TextView textView2 = arrayListB2.isEmpty() ? null : (TextView) Collections.max(arrayListB2, p42Var);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i5 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i6 = 0; i6 < getChildCount(); i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i5 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i5 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.P0 && textView != null) {
                    x(textView, pair);
                }
                if (this.Q0 && textView2 != null) {
                    x(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                View childAt2 = getChildAt(i7);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.S0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.R0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        uj5.b(this, f);
    }

    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.S0;
        if (bool == null || bool.booleanValue() != z) {
            this.S0 = Boolean.valueOf(z);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.R0 != scaleType) {
            this.R0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.O0 != null) {
            drawable = drawable.mutate();
            mx0.g(drawable, this.O0.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i) {
        this.O0 = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.Q0 != z) {
            this.Q0 = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.P0 != z) {
            this.P0 = z;
            requestLayout();
        }
    }

    public final void x(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i += iMax;
            i2 -= iMax;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i, textView.getTop(), i2, textView.getBottom());
    }
}

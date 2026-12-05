package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ct extends FrameLayout {
    public static final bt f0 = new bt(0);
    public dt R;
    public final uu3 S;
    public int T;
    public final float U;
    public final float V;
    public final int W;
    public final int a0;
    public ColorStateList b0;
    public PorterDuff.Mode c0;
    public Rect d0;
    public boolean e0;

    public ct(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        super(si5.c(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, af3.I);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = zz4.a;
            nz4.s(this, dimensionPixelSize);
        }
        this.T = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
            this.S = uu3.b(context2, attributeSet, 0, 0).a();
        }
        this.U = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(tj5.b(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(sc6.e(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.V = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f0);
        setFocusable(true);
        if (getBackground() == null) {
            int iF = sj5.f(sj5.b(R.attr.colorSurface, this), getBackgroundOverlayColorAlpha(), sj5.b(R.attr.colorOnSurface, this));
            uu3 uu3Var = this.S;
            if (uu3Var != null) {
                a91 a91Var = dt.u;
                da2 da2Var = new da2(uu3Var);
                da2Var.k(ColorStateList.valueOf(iF));
                drawable = da2Var;
            } else {
                Resources resources = getResources();
                a91 a91Var2 = dt.u;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(iF);
                drawable = gradientDrawable;
            }
            ColorStateList colorStateList = this.b0;
            if (colorStateList != null) {
                mx0.h(drawable, colorStateList);
            }
            WeakHashMap weakHashMap2 = zz4.a;
            setBackground(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaseTransientBottomBar(dt dtVar) {
        this.R = dtVar;
    }

    public float getActionTextColorAlpha() {
        return this.V;
    }

    public int getAnimationMode() {
        return this.T;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.U;
    }

    public int getMaxInlineActionWidth() {
        return this.a0;
    }

    public int getMaxWidth() {
        return this.W;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        WindowInsets rootWindowInsets;
        super.onAttachedToWindow();
        dt dtVar = this.R;
        if (dtVar != null && Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = dtVar.i.getRootWindowInsets()) != null) {
            dtVar.p = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            dtVar.e();
        }
        WeakHashMap weakHashMap = zz4.a;
        lz4.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        boolean z;
        super.onDetachedFromWindow();
        dt dtVar = this.R;
        if (dtVar != null) {
            r74 r74VarU = r74.U();
            at atVar = dtVar.t;
            synchronized (r74VarU.S) {
                z = true;
                if (!r74VarU.a0(atVar)) {
                    dx3 dx3Var = (dx3) r74VarU.V;
                    if (!(dx3Var != null && dx3Var.a.get() == atVar)) {
                        z = false;
                    }
                }
            }
            if (z) {
                dt.x.post(new ys(dtVar, 1));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        dt dtVar = this.R;
        if (dtVar == null || !dtVar.r) {
            return;
        }
        dtVar.d();
        dtVar.r = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.W;
        if (i3 <= 0 || getMeasuredWidth() <= i3) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
    }

    public void setAnimationMode(int i) {
        this.T = i;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.b0 != null) {
            drawable = drawable.mutate();
            mx0.h(drawable, this.b0);
            mx0.i(drawable, this.c0);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.b0 = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            mx0.h(drawableMutate, colorStateList);
            mx0.i(drawableMutate, this.c0);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.c0 = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            mx0.i(drawableMutate, mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (this.e0 || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.d0 = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        dt dtVar = this.R;
        if (dtVar != null) {
            a91 a91Var = dt.u;
            dtVar.e();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f0);
        super.setOnClickListener(onClickListener);
    }
}

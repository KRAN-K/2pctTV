package com.google.android.material.slider;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import defpackage.da2;
import defpackage.ss;
import defpackage.t02;
import defpackage.uj5;
import defpackage.uu3;
import defpackage.v01;
import defpackage.w76;
import defpackage.x;
import defpackage.yf3;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class Slider extends ss {
    public Slider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.value});
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setValue(typedArrayObtainStyledAttributes.getFloat(0, 0.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public int getActiveThumbIndex() {
        return this.O0;
    }

    public int getFocusedThumbIndex() {
        return this.P0;
    }

    public int getHaloRadius() {
        return this.A0;
    }

    public ColorStateList getHaloTintList() {
        return this.Y0;
    }

    public int getLabelBehavior() {
        return this.v0;
    }

    public float getStepSize() {
        return this.Q0;
    }

    public float getThumbElevation() {
        return this.g1.R.m;
    }

    public int getThumbHeight() {
        return this.z0;
    }

    @Override // defpackage.ss
    public int getThumbRadius() {
        return this.y0 / 2;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.g1.R.d;
    }

    public float getThumbStrokeWidth() {
        return this.g1.R.j;
    }

    public ColorStateList getThumbTintList() {
        return this.g1.R.c;
    }

    public int getThumbTrackGapSize() {
        return this.B0;
    }

    public int getThumbWidth() {
        return this.y0;
    }

    public int getTickActiveRadius() {
        return this.T0;
    }

    public ColorStateList getTickActiveTintList() {
        return this.Z0;
    }

    public int getTickInactiveRadius() {
        return this.U0;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.a1;
    }

    public ColorStateList getTickTintList() {
        if (this.a1.equals(this.Z0)) {
            return this.Z0;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.b1;
    }

    public int getTrackHeight() {
        return this.w0;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.c1;
    }

    public int getTrackInsideCornerSize() {
        return this.F0;
    }

    public int getTrackSidePadding() {
        return this.x0;
    }

    public int getTrackStopIndicatorSize() {
        return this.E0;
    }

    public ColorStateList getTrackTintList() {
        if (this.c1.equals(this.b1)) {
            return this.b1;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.V0;
    }

    public float getValue() {
        return getValues().get(0).floatValue();
    }

    public float getValueFrom() {
        return this.L0;
    }

    public float getValueTo() {
        return this.M0;
    }

    public void setCustomThumbDrawable(int i) {
        setCustomThumbDrawable(getResources().getDrawable(i));
    }

    @Override // defpackage.ss, android.view.View
    public /* bridge */ /* synthetic */ void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.N0.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.P0 = i;
        this.b0.w(i);
        postInvalidate();
    }

    @Override // defpackage.ss
    public void setHaloRadius(int i) {
        if (i == this.A0) {
            return;
        }
        this.A0 = i;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setRadius(this.A0);
        } else {
            postInvalidate();
        }
    }

    public void setHaloRadiusResource(int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    @Override // defpackage.ss
    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.Y0)) {
            return;
        }
        this.Y0 = colorStateList;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        int i = i(colorStateList);
        Paint paint = this.U;
        paint.setColor(i);
        paint.setAlpha(63);
        invalidate();
    }

    @Override // defpackage.ss
    public void setLabelBehavior(int i) {
        if (this.v0 != i) {
            this.v0 = i;
            requestLayout();
        }
    }

    public void setLabelFormatter(t02 t02Var) {
        this.J0 = t02Var;
    }

    public void setStepSize(float f) {
        if (f >= 0.0f) {
            if (this.Q0 != f) {
                this.Q0 = f;
                this.X0 = true;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The stepSize(" + f + ") must be 0, or a factor of the valueFrom(" + this.L0 + ")-valueTo(" + this.M0 + ") range");
    }

    @Override // defpackage.ss
    public void setThumbElevation(float f) {
        this.g1.j(f);
    }

    public void setThumbElevationResource(int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    @Override // defpackage.ss
    public void setThumbHeight(int i) {
        if (i == this.z0) {
            return;
        }
        this.z0 = i;
        this.g1.setBounds(0, 0, this.y0, i);
        Drawable drawable = this.h1;
        if (drawable != null) {
            a(drawable);
        }
        Iterator it = this.i1.iterator();
        while (it.hasNext()) {
            a((Drawable) it.next());
        }
        z();
    }

    public void setThumbHeightResource(int i) {
        setThumbHeight(getResources().getDimensionPixelSize(i));
    }

    public void setThumbRadius(int i) {
        int i2 = i * 2;
        setThumbWidth(i2);
        setThumbHeight(i2);
    }

    public void setThumbRadiusResource(int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    @Override // defpackage.ss
    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.g1.m(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i) {
        if (i != 0) {
            setThumbStrokeColor(yf3.b(getContext(), i));
        }
    }

    @Override // defpackage.ss
    public void setThumbStrokeWidth(float f) {
        da2 da2Var = this.g1;
        da2Var.R.j = f;
        da2Var.invalidateSelf();
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        da2 da2Var = this.g1;
        if (colorStateList.equals(da2Var.R.c)) {
            return;
        }
        da2Var.k(colorStateList);
        invalidate();
    }

    @Override // defpackage.ss
    public void setThumbTrackGapSize(int i) {
        if (this.B0 == i) {
            return;
        }
        this.B0 = i;
        invalidate();
    }

    @Override // defpackage.ss
    public void setThumbWidth(int i) {
        if (i == this.y0) {
            return;
        }
        this.y0 = i;
        v01 v01Var = new v01(0);
        v01 v01Var2 = new v01(0);
        v01 v01Var3 = new v01(0);
        v01 v01Var4 = new v01(0);
        float f = this.y0 / 2.0f;
        w76 w76VarA = uj5.a(0);
        x xVar = new x(f);
        x xVar2 = new x(f);
        x xVar3 = new x(f);
        x xVar4 = new x(f);
        uu3 uu3Var = new uu3();
        uu3Var.a = w76VarA;
        uu3Var.b = w76VarA;
        uu3Var.c = w76VarA;
        uu3Var.d = w76VarA;
        uu3Var.e = xVar;
        uu3Var.f = xVar2;
        uu3Var.g = xVar3;
        uu3Var.h = xVar4;
        uu3Var.i = v01Var;
        uu3Var.j = v01Var2;
        uu3Var.k = v01Var3;
        uu3Var.l = v01Var4;
        da2 da2Var = this.g1;
        da2Var.setShapeAppearanceModel(uu3Var);
        da2Var.setBounds(0, 0, this.y0, this.z0);
        Drawable drawable = this.h1;
        if (drawable != null) {
            a(drawable);
        }
        Iterator it = this.i1.iterator();
        while (it.hasNext()) {
            a((Drawable) it.next());
        }
        z();
    }

    public void setThumbWidthResource(int i) {
        setThumbWidth(getResources().getDimensionPixelSize(i));
    }

    @Override // defpackage.ss
    public void setTickActiveRadius(int i) {
        if (this.T0 != i) {
            this.T0 = i;
            this.W.setStrokeWidth(i * 2);
            z();
        }
    }

    @Override // defpackage.ss
    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.Z0)) {
            return;
        }
        this.Z0 = colorStateList;
        this.W.setColor(i(colorStateList));
        invalidate();
    }

    @Override // defpackage.ss
    public void setTickInactiveRadius(int i) {
        if (this.U0 != i) {
            this.U0 = i;
            this.V.setStrokeWidth(i * 2);
            z();
        }
    }

    @Override // defpackage.ss
    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.a1)) {
            return;
        }
        this.a1 = colorStateList;
        this.V.setColor(i(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.S0 != z) {
            this.S0 = z;
            postInvalidate();
        }
    }

    @Override // defpackage.ss
    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.b1)) {
            return;
        }
        this.b1 = colorStateList;
        this.S.setColor(i(colorStateList));
        this.a0.setColor(i(this.b1));
        invalidate();
    }

    @Override // defpackage.ss
    public void setTrackHeight(int i) {
        if (this.w0 != i) {
            this.w0 = i;
            this.R.setStrokeWidth(i);
            this.S.setStrokeWidth(this.w0);
            z();
        }
    }

    @Override // defpackage.ss
    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.c1)) {
            return;
        }
        this.c1 = colorStateList;
        this.R.setColor(i(colorStateList));
        invalidate();
    }

    @Override // defpackage.ss
    public void setTrackInsideCornerSize(int i) {
        if (this.F0 == i) {
            return;
        }
        this.F0 = i;
        invalidate();
    }

    @Override // defpackage.ss
    public void setTrackStopIndicatorSize(int i) {
        if (this.E0 == i) {
            return;
        }
        this.E0 = i;
        this.a0.setStrokeWidth(i);
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValue(float f) {
        setValues(Float.valueOf(f));
    }

    public void setValueFrom(float f) {
        this.L0 = f;
        this.X0 = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.M0 = f;
        this.X0 = true;
        postInvalidate();
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        a(drawableNewDrawable);
        this.h1 = drawableNewDrawable;
        this.i1.clear();
        postInvalidate();
    }
}

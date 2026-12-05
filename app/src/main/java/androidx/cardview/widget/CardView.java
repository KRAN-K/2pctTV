package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.df3;
import defpackage.jn3;
import defpackage.jv5;
import defpackage.t65;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {
    public static final int[] W = {R.attr.colorBackground};
    public static final jv5 a0 = new jv5(25);
    public boolean R;
    public boolean S;
    public final Rect T;
    public final Rect U;
    public final t65 V;

    public CardView(Context context, AttributeSet attributeSet) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, org.clipbox.player.R.attr.cardViewStyle);
        Rect rect = new Rect();
        this.T = rect;
        this.U = new Rect();
        t65 t65Var = new t65(this);
        this.V = t65Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, df3.a, org.clipbox.player.R.attr.cardViewStyle, org.clipbox.player.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(W);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(org.clipbox.player.R.color.cardview_light_background) : getResources().getColor(org.clipbox.player.R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.R = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.S = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        jn3 jn3Var = new jn3(colorStateListValueOf, dimension);
        t65Var.S = jn3Var;
        setBackgroundDrawable(jn3Var);
        setClipToOutline(true);
        setElevation(dimension2);
        a0.j(t65Var, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((jn3) ((Drawable) this.V.S)).h;
    }

    public float getCardElevation() {
        return ((CardView) this.V.T).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.T.bottom;
    }

    public int getContentPaddingLeft() {
        return this.T.left;
    }

    public int getContentPaddingRight() {
        return this.T.right;
    }

    public int getContentPaddingTop() {
        return this.T.top;
    }

    public float getMaxCardElevation() {
        return ((jn3) ((Drawable) this.V.S)).e;
    }

    public boolean getPreventCornerOverlap() {
        return this.S;
    }

    public float getRadius() {
        return ((jn3) ((Drawable) this.V.S)).a;
    }

    public boolean getUseCompatPadding() {
        return this.R;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        jn3 jn3Var = (jn3) ((Drawable) this.V.S);
        if (colorStateListValueOf == null) {
            jn3Var.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        jn3Var.h = colorStateListValueOf;
        jn3Var.b.setColor(colorStateListValueOf.getColorForState(jn3Var.getState(), jn3Var.h.getDefaultColor()));
        jn3Var.invalidateSelf();
    }

    public void setCardElevation(float f) {
        ((CardView) this.V.T).setElevation(f);
    }

    public void setMaxCardElevation(float f) {
        a0.j(this.V, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.S) {
            this.S = z;
            t65 t65Var = this.V;
            a0.j(t65Var, ((jn3) ((Drawable) t65Var.S)).e);
        }
    }

    public void setRadius(float f) {
        jn3 jn3Var = (jn3) ((Drawable) this.V.S);
        if (f == jn3Var.a) {
            return;
        }
        jn3Var.a = f;
        jn3Var.b(null);
        jn3Var.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.R != z) {
            this.R = z;
            t65 t65Var = this.V;
            a0.j(t65Var, ((jn3) ((Drawable) t65Var.S)).e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        jn3 jn3Var = (jn3) ((Drawable) this.V.S);
        if (colorStateList == null) {
            jn3Var.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        jn3Var.h = colorStateList;
        jn3Var.b.setColor(colorStateList.getColorForState(jn3Var.getState(), jn3Var.h.getDefaultColor()));
        jn3Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
    }
}

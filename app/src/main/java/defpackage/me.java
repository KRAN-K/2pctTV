package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class me extends rt0 {
    public final le V;
    public Drawable W;
    public ColorStateList X;
    public PorterDuff.Mode Y;
    public boolean Z;
    public boolean a0;

    public me(le leVar) {
        super(leVar);
        this.X = null;
        this.Y = null;
        this.Z = false;
        this.a0 = false;
        this.V = leVar;
    }

    public final void I() {
        Drawable drawable = this.W;
        if (drawable != null) {
            if (this.Z || this.a0) {
                Drawable drawableMutate = drawable.mutate();
                this.W = drawableMutate;
                if (this.Z) {
                    mx0.h(drawableMutate, this.X);
                }
                if (this.a0) {
                    mx0.i(this.W, this.Y);
                }
                if (this.W.isStateful()) {
                    this.W.setState(this.V.getDrawableState());
                }
            }
        }
    }

    public final void J(Canvas canvas) {
        if (this.W != null) {
            le leVar = this.V;
            int max = leVar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.W.getIntrinsicWidth();
                int intrinsicHeight = this.W.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.W.setBounds(-i, -i2, i, i2);
                float width = ((leVar.getWidth() - leVar.getPaddingLeft()) - leVar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(leVar.getPaddingLeft(), leVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.W.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // defpackage.rt0
    public final void y(AttributeSet attributeSet, int i) {
        super.y(attributeSet, R.attr.seekBarStyle);
        le leVar = this.V;
        Context context = leVar.getContext();
        int[] iArr = lf3.g;
        l65 l65VarE = l65.E(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) l65VarE.T;
        zz4.l(leVar, leVar.getContext(), iArr, attributeSet, (TypedArray) l65VarE.T, R.attr.seekBarStyle);
        Drawable drawableO = l65VarE.o(0);
        if (drawableO != null) {
            leVar.setThumb(drawableO);
        }
        Drawable drawableN = l65VarE.n(1);
        Drawable drawable = this.W;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.W = drawableN;
        if (drawableN != null) {
            drawableN.setCallback(leVar);
            nx0.b(drawableN, leVar.getLayoutDirection());
            if (drawableN.isStateful()) {
                drawableN.setState(leVar.getDrawableState());
            }
            I();
        }
        leVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.Y = vx0.c(typedArray.getInt(3, -1), this.Y);
            this.a0 = true;
        }
        if (typedArray.hasValue(2)) {
            this.X = l65VarE.l(2);
            this.Z = true;
        }
        l65VarE.G();
        I();
    }
}

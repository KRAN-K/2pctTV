package org.clipbox.player.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import defpackage.dm3;
import defpackage.ee;
import defpackage.o56;
import defpackage.xv1;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadowImageButton extends ee {
    public final float U;
    public final float V;
    public final Paint W;
    public Bitmap a0;
    public final int[] b0;
    public Drawable c0;
    public int d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadowImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.imageButtonStyle);
        xv1.f(context, "context");
        float f = getResources().getDisplayMetrics().density;
        this.U = 3.5f * f;
        this.V = f * 1.5f;
        Paint paint = new Paint(1);
        paint.setColor(-1946157056);
        this.W = paint;
        this.b0 = new int[2];
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.a0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.a0 = null;
        this.c0 = null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Object objA;
        Object objA2;
        xv1.f(canvas, "canvas");
        Drawable drawable = getDrawable();
        if (drawable != null && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmap = this.a0;
            int[] iArr = this.b0;
            if (bitmap == null || this.c0 != drawable || this.d0 != getWidth() || this.e0 != getHeight()) {
                Bitmap bitmap2 = this.a0;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                this.a0 = null;
                try {
                    objA = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                Bitmap bitmap3 = (Bitmap) objA;
                if (bitmap3 != null) {
                    Canvas canvas2 = new Canvas(bitmap3);
                    canvas2.translate(getPaddingLeft(), getPaddingTop());
                    Matrix imageMatrix = getImageMatrix();
                    if (imageMatrix != null) {
                        canvas2.concat(imageMatrix);
                    }
                    drawable.draw(canvas2);
                    Paint paint = new Paint();
                    paint.setMaskFilter(new BlurMaskFilter(this.U, BlurMaskFilter.Blur.NORMAL));
                    try {
                        objA2 = bitmap3.extractAlpha(paint, iArr);
                    } catch (Throwable th2) {
                        objA2 = o56.a(th2);
                    }
                    this.a0 = (Bitmap) (objA2 instanceof dm3 ? null : objA2);
                    bitmap3.recycle();
                    this.c0 = drawable;
                    this.d0 = getWidth();
                    this.e0 = getHeight();
                }
            }
            Bitmap bitmap4 = this.a0;
            if (bitmap4 != null) {
                canvas.drawBitmap(bitmap4, iArr[0], iArr[1] + this.V, this.W);
            }
        }
        super.onDraw(canvas);
    }

    @Override // defpackage.ee, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.c0 = null;
    }
}

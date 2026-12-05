package org.clipbox.player.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import defpackage.fe;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadowIconView extends fe {
    public static final /* synthetic */ int a0 = 0;
    public final Paint U;
    public Bitmap V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadowIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xv1.f(context, "context");
        float f = getResources().getDisplayMetrics().density;
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setAlpha(130);
        paint.setMaskFilter(new BlurMaskFilter(f * 2.5f, BlurMaskFilter.Blur.NORMAL));
        this.U = paint;
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        xv1.f(canvas, "canvas");
        Drawable drawable = getDrawable();
        Bitmap bitmapCreateBitmap = null;
        if (drawable != null) {
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            if (width > 0 && height > 0) {
                int iHashCode = drawable.hashCode() + (((width * 31) + height) * 31);
                bitmapCreateBitmap = this.V;
                if (bitmapCreateBitmap == null || iHashCode != this.W || bitmapCreateBitmap.isRecycled()) {
                    bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
                    xv1.e(bitmapCreateBitmap, "createBitmap(...)");
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    drawable.setBounds(0, 0, width, height);
                    drawable.draw(canvas2);
                    this.V = bitmapCreateBitmap;
                    this.W = iHashCode;
                }
            }
        }
        if (bitmapCreateBitmap != null) {
            canvas.drawBitmap(bitmapCreateBitmap, getPaddingLeft(), getPaddingTop(), this.U);
        }
        super.onDraw(canvas);
    }
}

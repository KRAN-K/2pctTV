package org.clipbox.player.tv.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.leanback.widget.HorizontalGridView;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvFadingRowView extends HorizontalGridView {
    public final float W1;
    public final float X1;
    public final Paint Y1;
    public LinearGradient Z1;
    public LinearGradient a2;
    public int b2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvFadingRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xv1.f(context, "context");
        float f = getResources().getDisplayMetrics().density;
        this.W1 = 32.0f * f;
        this.X1 = f * 56.0f;
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.Y1 = paint;
        this.b2 = -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        Canvas canvas2 = canvas;
        xv1.f(canvas2, "canvas");
        int childCount = getChildCount();
        if (childCount == 0 || getWidth() == 0) {
            super.dispatchDraw(canvas);
            return;
        }
        int left = Integer.MAX_VALUE;
        int right = Integer.MIN_VALUE;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getLeft() < left) {
                left = childAt.getLeft();
            }
            if (childAt.getRight() > right) {
                right = childAt.getRight();
            }
        }
        boolean z = left < getPaddingLeft() - 1;
        boolean z2 = right > (getWidth() - getPaddingRight()) + 1;
        if (!z && !z2) {
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        int i2 = this.b2;
        int width2 = getWidth();
        float f3 = this.X1;
        if (i2 != width2) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.Z1 = new LinearGradient(0.0f, 0.0f, this.W1, 0.0f, -16777216, 0, tileMode);
            f = width;
            f2 = f3;
            this.a2 = new LinearGradient(width - f3, 0.0f, f, 0.0f, 0, -16777216, tileMode);
            this.b2 = getWidth();
        } else {
            f = width;
            f2 = f3;
        }
        float f4 = z ? this.W1 : 0.0f;
        float f5 = z2 ? f - f2 : f;
        Paint paint = this.Y1;
        if (z) {
            int iSaveLayer = canvas2.saveLayer(0.0f, 0.0f, this.W1, height, null);
            super.dispatchDraw(canvas);
            paint.setShader(this.Z1);
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, this.W1, height, paint);
            canvas2.restoreToCount(iSaveLayer);
        }
        if (z2) {
            float f6 = f - f2;
            float f7 = f;
            int iSaveLayer2 = canvas2.saveLayer(f6, 0.0f, f7, height, null);
            super.dispatchDraw(canvas);
            paint.setShader(this.a2);
            canvas2 = canvas;
            canvas2.drawRect(f6, 0.0f, f7, height, paint);
            canvas2.restoreToCount(iSaveLayer2);
        }
        int iSave = canvas2.save();
        canvas2.clipRect(f4, 0.0f, f5, height);
        super.dispatchDraw(canvas);
        canvas2.restoreToCount(iSave);
    }
}

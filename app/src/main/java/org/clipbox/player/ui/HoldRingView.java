package org.clipbox.player.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import defpackage.q46;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class HoldRingView extends View {
    public float R;
    public final float S;
    public final Paint T;
    public final Paint U;
    public final RectF V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HoldRingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xv1.f(context, "ctx");
        float f = getResources().getDisplayMetrics().density * 4.0f;
        this.S = f;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(f);
        paint.setColor(-1);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.T = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(f);
        paint2.setColor(1090519039);
        this.U = paint2;
        this.V = new RectF();
    }

    public final float getProgress() {
        return this.R;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xv1.f(canvas, "canvas");
        if (this.R <= 0.0f) {
            return;
        }
        float f = (this.S / 2.0f) + 1.0f;
        float width = getWidth() - f;
        float height = getHeight() - f;
        RectF rectF = this.V;
        rectF.set(f, f, width, height);
        canvas.drawArc(rectF, 0.0f, 360.0f, false, this.U);
        canvas.drawArc(rectF, -90.0f, this.R * 360.0f, false, this.T);
    }

    public final void setProgress(float f) {
        this.R = q46.c(f, 0.0f, 1.0f);
        invalidate();
    }
}

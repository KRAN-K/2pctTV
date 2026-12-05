package org.clipbox.player.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import defpackage.q46;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class LockGlyphView extends View {
    public float R;
    public final float S;
    public final Paint T;
    public final Paint U;
    public final Paint V;
    public final RectF W;
    public final Path a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockGlyphView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xv1.f(context, "ctx");
        this.S = 34.0f;
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setShadowLayer(2.2f, 0.0f, 0.6f, -1728053248);
        this.T = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(2.1f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setShadowLayer(2.2f, 0.0f, 0.6f, -1728053248);
        this.U = paint2;
        Paint paint3 = new Paint(1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.V = paint3;
        this.W = new RectF(4.5f, 10.0f, 19.5f, 21.5f);
        Path path = new Path();
        path.moveTo(8.0f, 12.0f);
        path.lineTo(8.0f, 6.6f);
        path.cubicTo(8.0f, 4.3f, 9.8f, 2.6f, 12.0f, 2.6f);
        path.cubicTo(14.2f, 2.6f, 16.0f, 4.3f, 16.0f, 6.6f);
        path.lineTo(16.0f, 12.0f);
        this.a0 = path;
        setLayerType(1, null);
    }

    public final float getOpenness() {
        return this.R;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xv1.f(canvas, "canvas");
        float f = this.S * getResources().getDisplayMetrics().density;
        float f2 = f / 24.0f;
        canvas.save();
        canvas.translate((getWidth() - f) / 2.0f, (getHeight() - f) / 2.0f);
        canvas.scale(f2, f2);
        float f3 = this.R;
        canvas.save();
        canvas.translate(0.0f, Math.min(f3, 1.0f) * (-2.6f));
        canvas.rotate(f3 * (-24.0f), 8.0f, 6.6f);
        canvas.drawPath(this.a0, this.U);
        canvas.restore();
        canvas.drawRoundRect(this.W, 2.0f, 2.0f, this.T);
        canvas.drawCircle(12.0f, 15.6f, 1.7f, this.V);
        canvas.restore();
    }

    public final void setOpenness(float f) {
        this.R = q46.c(f, 0.0f, 1.15f);
        invalidate();
    }
}

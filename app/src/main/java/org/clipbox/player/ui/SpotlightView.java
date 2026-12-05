package org.clipbox.player.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import defpackage.q46;
import defpackage.xv1;
import defpackage.y6;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SpotlightView extends FrameLayout {
    public static final /* synthetic */ int d0 = 0;
    public RectF R;
    public float S;
    public final RectF T;
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public float a0;
    public final float b0;
    public final ValueAnimator c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotlightView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xv1.f(context, "context");
        float f = getResources().getDisplayMetrics().density;
        this.R = new RectF();
        this.T = new RectF();
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.U = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(2.0f * f);
        this.V = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(2.5f * f);
        this.W = paint3;
        this.b0 = f * 16.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1500L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new y6(this, 5));
        this.c0 = valueAnimatorOfFloat;
        setWillNotDraw(false);
        setLayerType(2, null);
        setBackgroundColor(Color.parseColor("#B8000000"));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.c0.cancel();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xv1.f(canvas, "canvas");
        super.onDraw(canvas);
        if (this.R.isEmpty()) {
            return;
        }
        float f = this.a0;
        float f2 = this.b0 * f;
        int iD = q46.d((int) ((1.0f - f) * 180.0f), 0, 255);
        Paint paint = this.W;
        paint.setAlpha(iD);
        RectF rectF = this.R;
        float f3 = rectF.left - f2;
        float f4 = rectF.top - f2;
        float f5 = rectF.right + f2;
        float f6 = rectF.bottom + f2;
        RectF rectF2 = this.T;
        rectF2.set(f3, f4, f5, f6);
        float f7 = this.S + f2;
        canvas.drawRoundRect(rectF2, f7, f7, paint);
        RectF rectF3 = this.R;
        float f8 = this.S;
        canvas.drawRoundRect(rectF3, f8, f8, this.U);
        RectF rectF4 = this.R;
        float f9 = this.S;
        canvas.drawRoundRect(rectF4, f9, f9, this.V);
    }
}

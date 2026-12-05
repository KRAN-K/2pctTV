package org.clipbox.player.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import defpackage.q46;
import defpackage.xv1;
import defpackage.y6;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SeekRippleView extends View {
    public static final /* synthetic */ int f0 = 0;
    public final Paint R;
    public final Path S;
    public final RectF T;
    public boolean U;
    public float V;
    public float W;
    public float a0;
    public ValueAnimator b0;
    public final float c0;
    public final float d0;
    public final float e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekRippleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xv1.f(context, "context");
        this.R = new Paint(1);
        this.S = new Path();
        this.T = new RectF();
        this.U = true;
        this.c0 = 0.33333334f;
        this.d0 = 0.3f;
        this.e0 = 0.38f;
    }

    public final void a(float f, float f2, boolean z) {
        this.U = z;
        this.W = f;
        this.a0 = f2;
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(480L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new y6(this, 4));
        valueAnimatorOfFloat.start();
        this.b0 = valueAnimatorOfFloat;
        setVisibility(0);
        invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.b0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xv1.f(canvas, "canvas");
        float f = this.V;
        if (f <= 0.0f || f >= 1.0f || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float f2 = width * this.c0;
        Path path = this.S;
        path.reset();
        float f3 = 0.55f * f2;
        boolean z = this.U;
        RectF rectF = this.T;
        if (z) {
            rectF.set(-f2, -height, f3 + f2, 2.0f * height);
        } else {
            rectF.set((width - f2) - f3, -height, width + f2, 2.0f * height);
        }
        path.addOval(rectF, Path.Direction.CW);
        float f4 = this.V;
        float fC = q46.c(f4 < 0.18f ? f4 / 0.18f : 1.0f - ((f4 - 0.18f) / 0.82f), 0.0f, 1.0f);
        if (fC <= 0.0f) {
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        Paint paint = this.R;
        paint.setShader(null);
        float f5 = 255;
        paint.setColor(Color.argb((int) (this.d0 * fC * f5), 255, 255, 255));
        canvas.drawRect(0.0f, 0.0f, width, height, paint);
        float f6 = ((this.V * 1.15f) + 0.45f) * f2;
        float f7 = f6 < 1.0f ? 1.0f : f6;
        int iArgb = Color.argb((int) (this.e0 * fC * f5), 255, 255, 255);
        paint.setShader(new RadialGradient(this.W, this.a0, f7, new int[]{iArgb, iArgb, Color.argb(0, 255, 255, 255)}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, width, height, paint);
        paint.setShader(null);
        canvas.restoreToCount(iSave);
    }
}

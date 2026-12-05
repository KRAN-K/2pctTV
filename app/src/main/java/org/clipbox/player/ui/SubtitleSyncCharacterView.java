package org.clipbox.player.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.media3.ui.DefaultTimeBar;
import defpackage.df1;
import defpackage.q46;
import defpackage.v34;
import defpackage.xv1;
import defpackage.y6;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SubtitleSyncCharacterView extends View {
    public static final /* synthetic */ int a0 = 0;
    public final Paint R;
    public final Paint S;
    public final Path T;
    public final RectF U;
    public float V;
    public final ValueAnimator W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleSyncCharacterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xv1.f(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.R = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.S = paint2;
        this.T = new Path();
        this.U = new RectF();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(11000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new y6(this, 6));
        this.W = valueAnimatorOfFloat;
    }

    public final void a(Canvas canvas, float f, float f2, int i, df1 df1Var) {
        Float fValueOf = Float.valueOf(0.009f);
        Float fValueOf2 = Float.valueOf(0.1f);
        int i2 = 0;
        int i3 = i < 0 ? 0 : i;
        while (i2 < i3) {
            float fFloatValue = f2 - (((Number) df1Var.invoke(Float.valueOf(0.024f))).floatValue() * i2);
            float fFloatValue2 = ((Number) df1Var.invoke(Float.valueOf(0.01f))).floatValue() * ((i2 % 3) - 1);
            float fFloatValue3 = (f - ((Number) df1Var.invoke(fValueOf2)).floatValue()) + fFloatValue2;
            float fFloatValue4 = fFloatValue - ((Number) df1Var.invoke(Float.valueOf(0.02f))).floatValue();
            float fFloatValue5 = ((Number) df1Var.invoke(fValueOf2)).floatValue() + f + fFloatValue2;
            RectF rectF = this.U;
            rectF.set(fFloatValue3, fFloatValue4, fFloatValue5, fFloatValue);
            int i4 = i2 == i + (-1) ? -1513235 : -4605500;
            Paint paint = this.R;
            paint.setColor(i4);
            canvas.drawRoundRect(rectF, ((Number) df1Var.invoke(fValueOf)).floatValue(), ((Number) df1Var.invoke(fValueOf)).floatValue(), paint);
            i2++;
        }
    }

    public final float b(float f, float f2) {
        float f3 = this.V;
        if (f3 < f || f3 > f2) {
            return 0.0f;
        }
        return 0.5f - (((float) Math.cos(((double) ((f3 - f) / (f2 - f))) * 6.283185307179586d)) * 0.5f);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.W.cancel();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float f;
        RectF rectF;
        Paint paint2;
        Paint paint3;
        RectF rectF2;
        xv1.f(canvas, "canvas");
        float fMin = Math.min(getWidth(), getHeight());
        if (fMin <= 0.0f) {
            return;
        }
        float width = getWidth() / 2.0f;
        int i = 0;
        while (true) {
            paint = this.S;
            if (i >= 3) {
                break;
            }
            float f2 = ((i / 3.0f) + (this.V * 2.0f)) % 1.0f;
            float f3 = 0.1f * fMin;
            paint.setStrokeWidth(0.01f * fMin);
            paint.setColor(Color.argb(q46.d((int) ((1.0f - f2) * 40.0f), 0, 255), 255, 255, 255));
            canvas.drawCircle(f3 + width, 0.395f * fMin, (0.3f * fMin * f2) + f3, paint);
            i++;
        }
        float f4 = 0.014f * fMin;
        float f5 = 0.12f;
        float f6 = 0.12f * fMin;
        float f7 = 10;
        int i2 = 11;
        float f8 = 11;
        float f9 = ((fMin - f6) - (f4 * f7)) / f8;
        float f10 = 0.965f * fMin;
        int i3 = 0;
        while (true) {
            f = f5;
            rectF = this.U;
            paint2 = this.R;
            if (i3 >= i2) {
                break;
            }
            float f11 = i3;
            int i4 = i3;
            float fSin = (((float) Math.sin((float) ((((double) (this.V * (((i3 % 4) * 0.9f) + 2.4f) * 2.0f)) * 3.141592653589793d) + ((double) (1.7f * f11))))) * 0.5f) + 0.5f;
            float fAbs = (((1.0f - (Math.abs(f11 - (f7 / 2.0f)) / f8)) * 0.55f) + 0.45f) * 0.085f * fMin * fSin;
            float f12 = ((f9 + f4) * f11) + (0.06f * fMin);
            paint2.setColor(Color.argb(q46.d((int) ((90 * fSin) + 70), 0, 255), Color.red(-1767148), Color.green(-1767148), Color.blue(-1767148)));
            rectF.set(f12, f10 - (fAbs + (0.02f * fMin)), f12 + f9, f10);
            float f13 = f9 / 2.0f;
            canvas.drawRoundRect(rectF, f13, f13, paint2);
            i3 = i4 + 1;
            f5 = f;
            i2 = 11;
        }
        RectF rectF3 = rectF;
        float fB = b(0.55f, 0.78f);
        float fSin2 = (((float) Math.sin(this.V * 2.0f * 3.1415927f * 3.0f)) * 0.5f) + 0.5f;
        float f14 = this.V;
        float fSin3 = ((float) Math.sin(f14 * 2.0f * 3.1415927f * 4.0f)) * (f14 < 0.55f ? 1.0f : 0.0f);
        float f15 = 0.026f * fMin * fB;
        float f16 = (f4 * fSin2) + f15;
        float f17 = (fSin3 * 5.0f) + (fB * 2.0f) + ((1.0f - fB) * (-6.0f));
        float f18 = this.V;
        int i5 = (int) (f18 / 0.14f);
        float f19 = f18 < 0.55f ? (f18 % 0.14f) / 0.14f : 0.0f;
        int i6 = i5 > 3 ? 3 : i5;
        float f20 = 0.838f * fMin;
        float f21 = 0.29f * fMin;
        float f22 = width + f21;
        float f23 = width - f21;
        paint.setStrokeWidth(0.02f * fMin);
        paint.setColor(DefaultTimeBar.DEFAULT_UNPLAYED_COLOR);
        float f24 = 0.06f * fMin;
        float f25 = 0.852f * fMin;
        Paint paint4 = paint2;
        canvas.drawLine(f24, f25, fMin - f24, f25, paint);
        float f26 = (0.52f * fMin) - (f16 * 0.4f);
        paint4.setColor(-1767148);
        Path path = this.T;
        path.reset();
        rectF3.set(width - f6, f26, width + f6, 0.855f * fMin);
        float f27 = 0.095f * fMin;
        path.addRoundRect(rectF3, f27, f27, Path.Direction.CW);
        canvas.drawPath(path, paint4);
        paint.setColor(-1767148);
        paint.setStrokeWidth(0.048f * fMin);
        float f28 = this.V < 0.55f ? f19 : 0.0f;
        float f29 = f22 - f23;
        float f30 = f22 - (f29 * f28);
        float f31 = 0.07f * fMin;
        float fSin4 = (0.775f * fMin) - (((float) Math.sin(((double) f28) * 3.141592653589793d)) * f31);
        float f32 = 0.08f * fMin;
        float f33 = f26 + f31;
        canvas.drawLine(width + f32, f33, f30, fSin4, paint);
        float f34 = 0.19f * fMin;
        canvas.drawLine(width - f32, f33, width - f34, 0.8f * fMin, paint);
        canvas.save();
        float f35 = f26 - (0.125f * fMin);
        canvas.rotate(f17, width, f35);
        paint4.setColor(-855308);
        canvas.drawCircle(width, f35, 0.135f * fMin, paint4);
        paint4.setColor(-15066595);
        paint.setColor(-15066595);
        float f36 = 0.018f * fMin;
        paint.setStrokeWidth(f36);
        float f37 = f35 - f36;
        float f38 = 0.05f * fMin;
        int i7 = 2;
        boolean z = true;
        if (fB > 0.35f) {
            int[] iArr = {-1, 1};
            for (int i8 = 0; i8 < i7; i8++) {
                float f39 = (iArr[i8] * f38) + width;
                float f40 = 0.032f * fMin;
                rectF3.set(f39 - f40, f37 - (0.024f * fMin), f39 + f40, (0.036f * fMin) + f37);
                RectF rectF4 = rectF3;
                canvas.drawArc(rectF4, 200.0f, 140.0f, false, paint);
                rectF3 = rectF4;
                z = true;
                paint4 = paint4;
                i7 = 2;
            }
            Paint paint5 = paint4;
            rectF2 = rectF3;
            paint3 = paint5;
        } else {
            Paint paint6 = paint4;
            RectF rectF5 = rectF3;
            boolean z2 = true;
            float fB2 = (1.0f - b(0.3f, 0.335f)) - b(0.86f, 0.895f);
            if (fB2 >= f) {
                f = fB2;
            }
            int[] iArr2 = {-1, 1};
            int i9 = 0;
            int i10 = 2;
            while (i9 < i10) {
                float f41 = (iArr2[i9] * f38) + width;
                float f42 = 0.022f * fMin;
                float f43 = 0.024f * fMin * f;
                Paint paint7 = paint6;
                canvas.drawOval(f41 - f42, f37 - f43, f41 + f42, f37 + f43, paint7);
                i9++;
                rectF5 = rectF5;
                z2 = z2;
                i10 = i10;
                paint6 = paint7;
            }
            paint3 = paint6;
            rectF2 = rectF5;
        }
        float f44 = 0.044f * fMin;
        float f45 = f36 * fB;
        rectF2.set((width - f44) - f45, (0.028f * fMin) + f37, f44 + width + f45, f37 + f32 + f15);
        RectF rectF6 = rectF2;
        Paint paint8 = paint3;
        canvas.drawArc(rectF6, 15.0f, 150.0f, false, paint);
        canvas.restore();
        a(canvas, f22, f20, 4 - i6, new v34(fMin, 0));
        a(canvas, f23, f20, i6 + 1, new v34(fMin, 1));
        if (this.V < 0.55f) {
            v34 v34Var = new v34(fMin, 2);
            float f46 = f22 - (f29 * f19);
            double d = ((double) f19) * 3.141592653589793d;
            float fFloatValue = ((Number) v34Var.invoke(Float.valueOf(0.818f))).floatValue() - (((Number) v34Var.invoke(Float.valueOf(0.18f))).floatValue() * ((float) Math.sin(d)));
            float fFloatValue2 = ((Number) v34Var.invoke(Float.valueOf(0.1f))).floatValue() * ((float) Math.abs(Math.cos(d)));
            canvas.save();
            canvas.rotate(((float) Math.sin(d)) * (-25.0f), f46, fFloatValue);
            paint8.setColor(-1513235);
            rectF6.set(f46 - fFloatValue2, fFloatValue - ((Number) v34Var.invoke(Float.valueOf(0.022f))).floatValue(), f46 + fFloatValue2, fFloatValue);
            Float fValueOf = Float.valueOf(0.008f);
            canvas.drawRoundRect(rectF6, ((Number) v34Var.invoke(fValueOf)).floatValue(), ((Number) v34Var.invoke(fValueOf)).floatValue(), paint8);
            canvas.restore();
        }
        if (fB > 0.05f) {
            float f47 = this.V;
            float fCos = f47 <= 0.58f ? 0.0f : f47 >= 0.78f ? 1.0f : 0.5f - (((float) Math.cos(((double) ((f47 - 0.58f) / 0.19999999f)) * 3.141592653589793d)) * 0.5f);
            paint8.setColor(Color.argb(q46.d((int) (210 * fB), 0, 255), Color.red(-1767148), Color.green(-1767148), Color.blue(-1767148)));
            float f48 = width + f34;
            float f49 = (f35 - (0.115f * fMin)) - (f31 * fCos);
            float f50 = f38 * fB;
            path.reset();
            float f51 = f49 - f50;
            path.moveTo(f48, f51);
            float f52 = 0.22f * f50;
            float f53 = f48 + f52;
            float f54 = f49 - f52;
            path.quadTo(f53, f54, f48 + f50, f49);
            float f55 = f49 + f52;
            path.quadTo(f53, f55, f48, f49 + f50);
            float f56 = f48 - f52;
            path.quadTo(f56, f55, f48 - f50, f49);
            path.quadTo(f56, f54, f48, f51);
            path.close();
            canvas.drawPath(path, paint8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iResolveSize = View.resolveSize((int) (96 * getResources().getDisplayMetrics().density), i);
        setMeasuredDimension(iResolveSize, View.resolveSize(iResolveSize, i2));
    }
}

package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sa0 extends Drawable implements Animatable {
    public static final LinearInterpolator X = new LinearInterpolator();
    public static final a91 Y = new a91(1);
    public static final int[] Z = {-16777216};
    public final ra0 R;
    public float S;
    public final Resources T;
    public final ValueAnimator U;
    public float V;
    public boolean W;

    public sa0(Context context) {
        context.getClass();
        this.T = context.getResources();
        ra0 ra0Var = new ra0();
        this.R = ra0Var;
        ra0Var.i = Z;
        ra0Var.a(0);
        ra0Var.h = 2.5f;
        ra0Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new pa0(this, ra0Var));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(X);
        valueAnimatorOfFloat.addListener(new qa0(this, ra0Var));
        this.U = valueAnimatorOfFloat;
    }

    public static void d(float f, ra0 ra0Var) {
        if (f <= 0.75f) {
            ra0Var.u = ra0Var.i[ra0Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = ra0Var.i;
        int i = ra0Var.j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        int i4 = (i2 >> 24) & 255;
        int i5 = (i2 >> 16) & 255;
        int i6 = (i2 >> 8) & 255;
        int i7 = i2 & 255;
        ra0Var.u = ((i4 + ((int) ((((i3 >> 24) & 255) - i4) * f2))) << 24) | ((i5 + ((int) ((((i3 >> 16) & 255) - i5) * f2))) << 16) | ((i6 + ((int) ((((i3 >> 8) & 255) - i6) * f2))) << 8) | (i7 + ((int) (f2 * ((i3 & 255) - i7))));
    }

    public final void a(float f, ra0 ra0Var, boolean z) {
        float interpolation;
        float interpolation2;
        if (this.W) {
            d(f, ra0Var);
            float fFloor = (float) (Math.floor(ra0Var.m / 0.8f) + 1.0d);
            float f2 = ra0Var.k;
            float f3 = ra0Var.l;
            ra0Var.e = (((f3 - 0.01f) - f2) * f) + f2;
            ra0Var.f = f3;
            float f4 = ra0Var.m;
            ra0Var.g = sc0.b(fFloor, f4, f, f4);
            return;
        }
        if (f != 1.0f || z) {
            float f5 = ra0Var.m;
            a91 a91Var = Y;
            if (f < 0.5f) {
                interpolation = ra0Var.k;
                interpolation2 = (a91Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f6 = ra0Var.k + 0.79f;
                interpolation = f6 - (((1.0f - a91Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = f6;
            }
            float f7 = (0.20999998f * f) + f5;
            float f8 = (f + this.V) * 216.0f;
            ra0Var.e = interpolation;
            ra0Var.f = interpolation2;
            ra0Var.g = f7;
            this.S = f8;
        }
    }

    public final void b(float f, float f2, float f3, float f4) {
        float f5 = this.T.getDisplayMetrics().density;
        float f6 = f2 * f5;
        ra0 ra0Var = this.R;
        ra0Var.h = f6;
        ra0Var.b.setStrokeWidth(f6);
        ra0Var.q = f * f5;
        ra0Var.a(0);
        ra0Var.r = (int) (f3 * f5);
        ra0Var.s = (int) (f4 * f5);
    }

    public final void c(int i) {
        if (i == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.S, bounds.exactCenterX(), bounds.exactCenterY());
        ra0 ra0Var = this.R;
        Paint paint = ra0Var.b;
        RectF rectF = ra0Var.a;
        float f = ra0Var.q;
        float fMin = (ra0Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((ra0Var.r * ra0Var.p) / 2.0f, ra0Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f2 = ra0Var.e;
        float f3 = ra0Var.g;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((ra0Var.f + f3) * 360.0f) - f4;
        paint.setColor(ra0Var.u);
        paint.setAlpha(ra0Var.t);
        float f6 = ra0Var.h / 2.0f;
        rectF.inset(f6, f6);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, ra0Var.d);
        float f7 = -f6;
        rectF.inset(f7, f7);
        canvas.drawArc(rectF, f4, f5, false, paint);
        Paint paint2 = ra0Var.c;
        if (ra0Var.n) {
            Path path = ra0Var.o;
            if (path == null) {
                Path path2 = new Path();
                ra0Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f8 = (ra0Var.r * ra0Var.p) / 2.0f;
            ra0Var.o.moveTo(0.0f, 0.0f);
            ra0Var.o.lineTo(ra0Var.r * ra0Var.p, 0.0f);
            Path path3 = ra0Var.o;
            float f9 = ra0Var.r;
            float f10 = ra0Var.p;
            path3.lineTo((f9 * f10) / 2.0f, ra0Var.s * f10);
            ra0Var.o.offset((rectF.centerX() + fMin2) - f8, (ra0Var.h / 2.0f) + rectF.centerY());
            ra0Var.o.close();
            paint2.setColor(ra0Var.u);
            paint2.setAlpha(ra0Var.t);
            canvas.save();
            canvas.rotate(f4 + f5, rectF.centerX(), rectF.centerY());
            canvas.drawPath(ra0Var.o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.R.t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.U.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.R.t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.R.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.U.cancel();
        ra0 ra0Var = this.R;
        float f = ra0Var.e;
        ra0Var.k = f;
        float f2 = ra0Var.f;
        ra0Var.l = f2;
        ra0Var.m = ra0Var.g;
        if (f2 != f) {
            this.W = true;
            this.U.setDuration(666L);
            this.U.start();
            return;
        }
        ra0Var.a(0);
        ra0Var.k = 0.0f;
        ra0Var.l = 0.0f;
        ra0Var.m = 0.0f;
        ra0Var.e = 0.0f;
        ra0Var.f = 0.0f;
        ra0Var.g = 0.0f;
        this.U.setDuration(1332L);
        this.U.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.U.cancel();
        this.S = 0.0f;
        ra0 ra0Var = this.R;
        if (ra0Var.n) {
            ra0Var.n = false;
        }
        ra0Var.a(0);
        ra0Var.k = 0.0f;
        ra0Var.l = 0.0f;
        ra0Var.m = 0.0f;
        ra0Var.e = 0.0f;
        ra0Var.f = 0.0f;
        ra0Var.g = 0.0f;
        invalidateSelf();
    }
}

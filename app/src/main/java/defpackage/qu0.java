package defpackage;

import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Looper;
import android.provider.Settings;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qu0 extends xx0 {
    public static final pu0 h0 = new pu0();
    public final la0 c0;
    public final zy3 d0;
    public final yy3 e0;
    public final iy0 f0;
    public boolean g0;

    public qu0(Context context, ua0 ua0Var, la0 la0Var) {
        super(context, ua0Var);
        this.g0 = false;
        this.c0 = la0Var;
        this.f0 = new iy0();
        zy3 zy3Var = new zy3();
        this.d0 = zy3Var;
        zy3Var.b = 1.0f;
        zy3Var.c = false;
        zy3Var.a = Math.sqrt(50.0f);
        zy3Var.c = false;
        yy3 yy3Var = new yy3(this);
        this.e0 = yy3Var;
        yy3Var.k = zy3Var;
        if (this.Y != 1.0f) {
            this.Y = 1.0f;
            invalidateSelf();
        }
    }

    @Override // defpackage.xx0
    public final boolean d(boolean z, boolean z2, boolean z3) {
        boolean zD = super.d(z, z2, z3);
        bb bbVar = this.T;
        ContentResolver contentResolver = this.R.getContentResolver();
        bbVar.getClass();
        float f = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f == 0.0f) {
            this.g0 = true;
            return zD;
        }
        this.g0 = false;
        float f2 = 50.0f / f;
        zy3 zy3Var = this.d0;
        zy3Var.getClass();
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        zy3Var.a = Math.sqrt(f2);
        zy3Var.c = false;
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            Rect bounds = getBounds();
            float fB = b();
            ObjectAnimator objectAnimator = this.U;
            boolean z = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.V;
            this.c0.a(canvas, bounds, fB, z, objectAnimator2 != null && objectAnimator2.isRunning());
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.Z;
            paint.setStyle(style);
            paint.setAntiAlias(true);
            ua0 ua0Var = this.S;
            int i = ua0Var.c[0];
            iy0 iy0Var = this.f0;
            iy0Var.c = i;
            int i2 = ua0Var.g;
            if (i2 > 0) {
                int iA = (int) ((zj5.a(iy0Var.b, 0.0f, 0.01f) * i2) / 0.01f);
                float f = iy0Var.b;
                int i3 = ua0Var.d;
                int i4 = this.a0;
                la0 la0Var = this.c0;
                la0Var.getClass();
                la0Var.b(canvas, paint, f, 1.0f, sj5.a(i3, i4), iA, iA);
            } else {
                int i5 = ua0Var.d;
                int i6 = this.a0;
                la0 la0Var2 = this.c0;
                la0Var2.getClass();
                la0Var2.b(canvas, paint, 0.0f, 1.0f, sj5.a(i5, i6), 0, 0);
            }
            int i7 = this.a0;
            la0 la0Var3 = this.c0;
            la0Var3.getClass();
            la0Var3.b(canvas, paint, iy0Var.a, iy0Var.b, sj5.a(iy0Var.c, i7), 0, 0);
            int i8 = ua0Var.c[0];
            this.c0.getClass();
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.c0.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.c0.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.e0.b();
        this.f0.b = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean z = this.g0;
        iy0 iy0Var = this.f0;
        yy3 yy3Var = this.e0;
        if (z) {
            yy3Var.b();
            iy0Var.b = i / 10000.0f;
            invalidateSelf();
            return true;
        }
        yy3Var.b = iy0Var.b * 10000.0f;
        yy3Var.c = true;
        float f = i;
        if (yy3Var.f) {
            yy3Var.l = f;
            return true;
        }
        if (yy3Var.k == null) {
            yy3Var.k = new zy3(f);
        }
        zy3 zy3Var = yy3Var.k;
        double d = f;
        zy3Var.i = d;
        double d2 = (float) d;
        if (d2 > Float.MAX_VALUE) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d2 < -3.4028235E38f) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(yy3Var.h * 0.75f);
        zy3Var.d = dAbs;
        zy3Var.e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z2 = yy3Var.f;
        if (!z2 && !z2) {
            yy3Var.f = true;
            if (!yy3Var.c) {
                pu0 pu0Var = yy3Var.e;
                qu0 qu0Var = yy3Var.d;
                pu0Var.getClass();
                yy3Var.b = qu0Var.f0.b * 10000.0f;
            }
            float f2 = yy3Var.b;
            if (f2 > Float.MAX_VALUE || f2 < -3.4028235E38f) {
                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
            }
            ThreadLocal threadLocal = za.f;
            if (threadLocal.get() == null) {
                threadLocal.set(new za());
            }
            za zaVar = (za) threadLocal.get();
            ArrayList arrayList = zaVar.b;
            if (arrayList.size() == 0) {
                if (zaVar.d == null) {
                    zaVar.d = new l65(zaVar.c);
                }
                l65 l65Var = zaVar.d;
                ((Choreographer) l65Var.T).postFrameCallback((ya) l65Var.U);
            }
            if (!arrayList.contains(yy3Var)) {
                arrayList.add(yy3Var);
                return true;
            }
        }
        return true;
    }
}

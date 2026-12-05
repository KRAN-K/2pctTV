package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import defpackage.ab;
import defpackage.af3;
import defpackage.o06;
import defpackage.sc6;
import defpackage.zb0;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {
    public final ValueAnimator R;
    public boolean S;
    public final ArrayList T;
    public final int U;
    public final float V;
    public final Paint W;
    public final RectF a0;
    public final int b0;
    public float c0;
    public boolean d0;
    public double e0;
    public int f0;
    public int g0;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.R = new ValueAnimator();
        this.T = new ArrayList();
        Paint paint = new Paint();
        this.W = paint;
        this.a0 = new RectF();
        this.g0 = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, af3.k, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        o06.c(context, R.attr.motionDurationLong2, 200);
        o06.d(context, R.attr.motionEasingEmphasizedInterpolator, ab.b);
        this.f0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.b0 = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.V = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = zz4.a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(int i) {
        return i == 2 ? Math.round(this.f0 * 0.66f) : this.f0;
    }

    public final void b(float f) {
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = f % 360.0f;
        this.c0 = f2;
        this.e0 = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fA = a(this.g0);
        float fCos = (((float) Math.cos(this.e0)) * fA) + width;
        float fSin = (fA * ((float) Math.sin(this.e0))) + height;
        float f3 = this.U;
        this.a0.set(fCos - f3, fSin - f3, fCos + f3, fSin + f3);
        ArrayList arrayList = this.T;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ClockFaceView clockFaceView = (ClockFaceView) ((zb0) obj);
            if (Math.abs(clockFaceView.A0 - f2) > 0.001f) {
                clockFaceView.A0 = f2;
                clockFaceView.n();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iA = a(this.g0);
        float f = width;
        float f2 = iA;
        float fCos = (((float) Math.cos(this.e0)) * f2) + f;
        float f3 = height;
        float fSin = (f2 * ((float) Math.sin(this.e0))) + f3;
        Paint paint = this.W;
        paint.setStrokeWidth(0.0f);
        int i = this.U;
        canvas.drawCircle(fCos, fSin, i, paint);
        double dSin = Math.sin(this.e0);
        double d = iA - i;
        paint.setStrokeWidth(this.b0);
        canvas.drawLine(f, f3, width + ((int) (Math.cos(this.e0) * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f, f3, this.V, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.R.isRunning()) {
            return;
        }
        b(this.c0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z3 = false;
        if (actionMasked == 0) {
            this.d0 = false;
            z = true;
            z2 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z2 = this.d0;
            if (this.S) {
                this.g0 = ((float) Math.hypot((double) (x - ((float) (getWidth() / 2))), (double) (y - ((float) (getHeight() / 2))))) <= ((float) a(2)) + sc6.b(getContext(), 12) ? 2 : 1;
            }
            z = false;
        } else {
            z2 = false;
            z = false;
        }
        boolean z4 = this.d0;
        int degrees = (int) Math.toDegrees(Math.atan2(y - (getHeight() / 2), x - (getWidth() / 2)));
        int i = degrees + 90;
        if (i < 0) {
            i = degrees + 450;
        }
        float f = i;
        boolean z5 = this.c0 != f;
        if (z && z5) {
            z3 = true;
        } else if (z5 || z2) {
            b(f);
            z3 = true;
        }
        this.d0 = z4 | z3;
        return true;
    }
}

package org.clipbox.player.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import defpackage.c24;
import defpackage.gj0;
import defpackage.hj0;
import defpackage.jc0;
import defpackage.q46;
import defpackage.qw2;
import defpackage.xv1;
import defpackage.y6;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class VpnNodesView extends View {
    public static final /* synthetic */ int q0 = 0;
    public boolean R;
    public String S;
    public final float T;
    public final int U;
    public final int V;
    public final int W;
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public final Paint d0;
    public final Drawable e0;
    public final Drawable f0;
    public final Drawable g0;
    public final List h0;
    public final int i0;
    public float j0;
    public float k0;
    public final ValueAnimator l0;
    public final Path m0;
    public final PathMeasure n0;
    public final float[] o0;
    public final RectF p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VpnNodesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Double dValueOf = Double.valueOf(0.85d);
        Double dValueOf2 = Double.valueOf(0.75d);
        Double dValueOf3 = Double.valueOf(0.95d);
        xv1.f(context, "context");
        this.S = "";
        float f = getResources().getDisplayMetrics().density;
        this.T = f;
        this.U = Color.parseColor("#22C55E");
        this.V = hj0.a(context, R.color.clipbox_red);
        this.W = Color.parseColor("#4B5563");
        int iA = hj0.a(context, R.color.text_secondary);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.a0 = paint;
        this.b0 = new Paint(1);
        Paint paint2 = new Paint(1);
        Paint.Align align = Paint.Align.CENTER;
        paint2.setTextAlign(align);
        paint2.setTextSize(12 * f);
        paint2.setColor(iA);
        this.c0 = paint2;
        Paint paint3 = new Paint(1);
        paint3.setTextAlign(align);
        paint3.setTextSize(16 * f);
        this.d0 = paint3;
        Drawable drawableB = gj0.b(context, R.drawable.ic_device_phone);
        this.e0 = drawableB != null ? drawableB.mutate() : null;
        Drawable drawableB2 = gj0.b(context, R.drawable.ic_shield);
        this.f0 = drawableB2 != null ? drawableB2.mutate() : null;
        Drawable drawableB3 = gj0.b(context, R.drawable.ic_website);
        this.g0 = drawableB3 != null ? drawableB3.mutate() : null;
        this.h0 = jc0.v(new qw2(Double.valueOf(200.0d), dValueOf3), new qw2(Double.valueOf(235.0d), dValueOf2), new qw2(Double.valueOf(270.0d), Double.valueOf(1.0d)), new qw2(Double.valueOf(305.0d), Double.valueOf(0.8d)), new qw2(Double.valueOf(340.0d), dValueOf3), new qw2(Double.valueOf(20.0d), dValueOf), new qw2(Double.valueOf(160.0d), dValueOf), new qw2(Double.valueOf(120.0d), Double.valueOf(0.7d)), new qw2(Double.valueOf(60.0d), dValueOf2));
        this.i0 = 2;
        this.k0 = 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(2400L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new y6(this, 8));
        this.l0 = valueAnimatorOfFloat;
        this.m0 = new Path();
        this.n0 = new PathMeasure();
        this.o0 = new float[2];
        this.p0 = new RectF();
    }

    public static int b(int i, int i2) {
        return (i & 16777215) | (q46.d(i2, 0, 255) << 24);
    }

    public final void a(Canvas canvas, float f, float f2, float f3, Drawable drawable, int i, int i2) {
        Paint paint = this.b0;
        paint.setColor(i2);
        canvas.drawCircle(f, f2, f3, paint);
        int iB = b(i, 160);
        Paint paint2 = this.a0;
        paint2.setColor(iB);
        paint2.setStrokeWidth(this.T * 1.5f);
        canvas.drawCircle(f, f2, f3, paint2);
        if (drawable == null) {
            return;
        }
        float f4 = f3 * 0.62f;
        float f5 = f - f4;
        float f6 = f2 - f4;
        float f7 = f + f4;
        float f8 = f2 + f4;
        RectF rectF = this.p0;
        rectF.set(f5, f6, f7, f8);
        drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        drawable.setTint(i);
        drawable.draw(canvas);
    }

    public final boolean getConnected() {
        return this.R;
    }

    public final String getServerLabel() {
        return this.S;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l0.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.l0.cancel();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Failed to calculate best type for var: r6v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v5 ??, new type: android.graphics.PathMeasure
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v5 ??, new type: android.graphics.PathMeasure
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v5 android.graphics.PathMeasure, new type: android.graphics.PathMeasure
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        boolean z;
        xv1.f(canvas, "c");
        float width = getWidth();
        float height = getHeight();
        float f2 = height * 0.58f;
        float f3 = this.T;
        float f4 = 26 * f3;
        float f5 = 44 * f3;
        float f6 = width - f5;
        float f7 = 2;
        float f8 = width / f7;
        boolean z2 = this.R;
        int i = this.U;
        int i2 = z2 ? i : this.V;
        float fMin = Math.min(width * 0.22f, height * 0.36f);
        List list = this.h0;
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            float f9 = 3.5f;
            float f10 = f3;
            int i4 = this.W;
            float f11 = f4;
            Paint paint = this.b0;
            Paint paint2 = this.a0;
            if (!zHasNext) {
                float f12 = f2;
                float f13 = fMin;
                float f14 = f8;
                int i5 = i;
                int i6 = i2;
                Canvas canvas2 = canvas;
                Path path = this.m0;
                path.reset();
                path.moveTo(f5 + f11, f12);
                if (this.R) {
                    path.lineTo(f14 - f11, f12);
                    path.moveTo(f14 + f11, f12);
                    path.lineTo(f6 - f11, f12);
                    f = f12;
                } else {
                    float f15 = (1.1f * f13) + f12;
                    f = f12;
                    path.cubicTo(f14 - f13, f15, f14 + f13, f15, f6 - f11, f);
                }
                PathMeasure pathMeasure = this.n0;
                pathMeasure.setPath(path, r22);
                paint2.setColor(b(i6, 110));
                paint2.setStrokeWidth(3 * f10);
                if (this.R) {
                    z = true;
                } else {
                    float f16 = 6 * f10;
                    z = true;
                    paint2.setPathEffect(new DashPathEffect(new float[]{f16, f16}, 0.0f));
                }
                float f17 = this.k0;
                if (f17 >= 1.0f) {
                    canvas2.drawPath(path, paint2);
                } else {
                    pathMeasure.setPath(path, r22);
                    Path path2 = new Path();
                    while (true) {
                        pathMeasure.getSegment(0.0f, pathMeasure.getLength() * f17, path2, z);
                        if (!pathMeasure.nextContour()) {
                            break;
                        }
                        z = true;
                        canvas2 = canvas2;
                    }
                    canvas2.drawPath(path2, paint2);
                    pathMeasure.setPath(path, false);
                }
                paint2.setPathEffect(null);
                paint.setColor(i6);
                while (true) {
                    float length = pathMeasure.getLength();
                    for (int i7 = 0; i7 < 3; i7++) {
                        float f18 = (((i7 / 3.0f) + this.j0) % 1.0f) * this.k0 * length;
                        float[] fArr = this.o0;
                        if (pathMeasure.getPosTan(f18, fArr, null)) {
                            canvas2.drawCircle(fArr[0], fArr[1], f10 * 3.5f, paint);
                        }
                    }
                    if (!pathMeasure.nextContour()) {
                        break;
                    } else {
                        canvas2 = canvas2;
                    }
                }
                Canvas canvas3 = canvas2;
                float f19 = f;
                a(canvas3, f5, f19, f11, this.e0, -1, b(-1, 30));
                boolean z3 = this.R;
                int i8 = z3 ? i5 : i4;
                if (z3) {
                    paint.setColor(b(i5, (int) ((1 - this.j0) * 90)));
                    canvas3.drawCircle(f14, f19, (18 * f10 * this.j0) + f11, paint);
                }
                float f20 = f11 * 1.15f;
                a(canvas3, f14, f19, f20, this.f0, i8, b(i8, 45));
                a(canvas, f6, f19, f11, this.g0, -1, b(-1, 30));
                float f21 = (18 * f10) + f19 + f20;
                String string = getContext().getString(R.string.vpn_node_you);
                Paint paint3 = this.c0;
                canvas.drawText(string, f5, f21, paint3);
                canvas.drawText("VPN", f14, f21, paint3);
                canvas.drawText("Internet", f6, f21, paint3);
                return;
            }
            Object next = it.next();
            int i9 = i3 + 1;
            if (i3 < 0) {
                jc0.A();
                throw null;
            }
            qw2 qw2Var = (qw2) next;
            double dDoubleValue = ((Number) qw2Var.R).doubleValue();
            double dDoubleValue2 = ((Number) qw2Var.S).doubleValue();
            float f22 = f8;
            double d = (dDoubleValue * 3.141592653589793d) / ((double) 180);
            double d2 = fMin;
            float fCos = f22 + ((float) (Math.cos(d) * d2 * dDoubleValue2));
            float fSin = ((float) (Math.sin(d) * d2 * dDoubleValue2 * 0.75d)) + f2;
            boolean z4 = this.R;
            int i10 = this.i0;
            paint2.setColor(z4 ? b(i, i3 == i10 ? 200 : 60) : b(i4, 70));
            paint2.setStrokeWidth(((i3 == i10 && this.R) ? 2.0f : 1.0f) * f10);
            float f23 = f2;
            float f24 = fMin;
            List list2 = list;
            float f25 = f7;
            int i11 = i3;
            canvas.drawLine(f22, f23, fCos, fSin, paint2);
            float fSin2 = 0.35f;
            if (this.R) {
                double d3 = 0.5f;
                fSin2 = (((float) ((Math.sin(((double) ((((i11 / list2.size()) + this.j0) % 1.0f) * f25)) * 3.141592653589793d) * d3) + d3)) * 0.65f) + 0.35f;
            }
            if (this.R) {
                i4 = i;
            }
            paint.setColor(b(i4, (int) (255 * fSin2)));
            if (i11 == i10 && this.R) {
                f9 = 5.0f;
            }
            canvas.drawCircle(fCos, fSin, f9 * f10, paint);
            if (i11 == i10 && this.R && !c24.J(this.S)) {
                canvas.drawText(this.S, fCos, fSin - (9 * f10), this.d0);
            }
            f2 = f23;
            fMin = f24;
            f3 = f10;
            f4 = f11;
            i3 = i9;
            f7 = f25;
            list = list2;
            f8 = f22;
            i = i;
            i2 = i2;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.resolveSize((int) (200 * this.T), i2));
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        ValueAnimator valueAnimator = this.l0;
        if (z && valueAnimator.isPaused()) {
            valueAnimator.resume();
            return;
        }
        if (z && !valueAnimator.isStarted()) {
            valueAnimator.start();
        } else {
            if (z || !valueAnimator.isRunning()) {
                return;
            }
            valueAnimator.pause();
        }
    }

    public final void setConnected(boolean z) {
        if (this.R != z) {
            this.R = z;
            this.k0 = 0.0f;
            invalidate();
        }
    }

    public final void setServerLabel(String str) {
        xv1.f(str, "value");
        this.S = str;
        invalidate();
    }
}

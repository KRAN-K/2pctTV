package org.clipbox.player.tv.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.a7;
import defpackage.ao4;
import defpackage.bf3;
import defpackage.e6;
import defpackage.k6;
import defpackage.q46;
import defpackage.xv1;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class TvPanel extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public final int R;
    public float S;
    public int T;
    public boolean U;
    public final Paint V;
    public final Paint W;
    public final Paint a0;
    public final RectF b0;
    public final RectF c0;
    public final Rect d0;
    public final Rect e0;
    public final RectF f0;
    public final Rect g0;
    public final int[] h0;
    public final int[] i0;
    public Bitmap j0;
    public Bitmap k0;
    public long l0;
    public final Paint m0;
    public final a7 n0;
    public final e6 o0;
    public Integer p0;
    public final Paint q0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TvPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        xv1.f(context, "context");
    }

    public final float getCornerRadius() {
        return this.S;
    }

    public final boolean getFixedFrost() {
        return this.U;
    }

    @Override // android.view.View
    public final Integer getSolidColor() {
        return this.p0;
    }

    public final int getTint() {
        return this.T;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ao4 ao4Var = ao4.a;
        ao4.a(this.n0);
        getViewTreeObserver().addOnScrollChangedListener(this.o0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ao4 ao4Var = ao4.a;
        ao4.i(this.n0);
        getViewTreeObserver().removeOnScrollChangedListener(this.o0);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0115  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmapE;
        xv1.f(canvas, "canvas");
        Integer num = this.p0;
        RectF rectF = this.f0;
        if (num != null) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            float f = this.S;
            canvas.drawRoundRect(rectF, f, f, this.q0);
            super.onDraw(canvas);
            return;
        }
        if (this.U) {
            ao4 ao4Var = ao4.a;
            Bitmap bitmap = ao4.k;
            bitmapE = (bitmap != null && ao4.j == bitmap) ? ao4.i : null;
            if (bitmapE == null) {
            }
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            if (bitmapE != null || bitmapE.isRecycled()) {
                float f2 = this.S;
                canvas.drawRoundRect(rectF, f2, f2, this.a0);
            } else {
                View rootView = getRootView();
                int[] iArr = this.h0;
                getLocationInWindow(iArr);
                int[] iArr2 = this.i0;
                rootView.getLocationInWindow(iArr2);
                int i = iArr[0] - iArr2[0];
                int i2 = iArr[1] - iArr2[1];
                int width = getWidth() + i;
                int height = getHeight() + (iArr[1] - iArr2[1]);
                Rect rect = this.g0;
                rect.set(i, i2, width, height);
                ao4 ao4Var2 = ao4.a;
                int width2 = rootView.getWidth();
                int height2 = rootView.getHeight();
                RectF rectF2 = this.b0;
                ao4.f(bitmapE, width2, height2, rect, rectF2);
                int i3 = (int) rectF2.left;
                int i4 = (int) rectF2.top;
                int i5 = (int) rectF2.right;
                int i6 = i3 + 1;
                if (i5 < i6) {
                    i5 = i6;
                }
                int i7 = (int) rectF2.bottom;
                int i8 = i4 + 1;
                if (i7 < i8) {
                    i7 = i8;
                }
                Rect rect2 = this.e0;
                rect2.set(i3, i4, i5, i7);
                Bitmap bitmap2 = this.k0;
                float fUptimeMillis = (SystemClock.uptimeMillis() - this.l0) / 320.0f;
                Paint paint = this.W;
                if (bitmap2 == null || bitmap2 == bitmapE || bitmap2.isRecycled() || fUptimeMillis >= 1.0f) {
                    this.k0 = null;
                    canvas.drawBitmap(bitmapE, rect2, rectF, paint);
                } else {
                    int width3 = rootView.getWidth();
                    int height3 = rootView.getHeight();
                    RectF rectF3 = this.c0;
                    ao4.f(bitmap2, width3, height3, rect, rectF3);
                    int i9 = (int) rectF3.left;
                    int i10 = (int) rectF3.top;
                    int i11 = (int) rectF3.right;
                    int i12 = i9 + 1;
                    if (i11 < i12) {
                        i11 = i12;
                    }
                    int i13 = (int) rectF3.bottom;
                    int i14 = i10 + 1;
                    if (i13 < i14) {
                        i13 = i14;
                    }
                    Rect rect3 = this.d0;
                    rect3.set(i9, i10, i11, i13);
                    canvas.drawBitmap(bitmap2, rect3, rectF, paint);
                    int iC = (int) (q46.c(fUptimeMillis, 0.0f, 1.0f) * 255);
                    Paint paint2 = this.m0;
                    paint2.setAlpha(iC);
                    canvas.drawBitmap(bitmapE, rect2, rectF, paint2);
                    postInvalidateOnAnimation();
                }
                this.j0 = bitmapE;
            }
            float f3 = this.S;
            canvas.drawRoundRect(rectF, f3, f3, this.V);
            super.onDraw(canvas);
        }
        ao4 ao4Var3 = ao4.a;
        bitmapE = ao4.e();
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        if (bitmapE != null) {
            float f4 = this.S;
            canvas.drawRoundRect(rectF, f4, f4, this.a0);
        } else {
            float f5 = this.S;
            canvas.drawRoundRect(rectF, f5, f5, this.a0);
        }
        float f6 = this.S;
        canvas.drawRoundRect(rectF, f6, f6, this.V);
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.R;
        if (i3 > 0 && (View.MeasureSpec.getMode(i) == 0 || size > i3)) {
            i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public final void setCornerRadius(float f) {
        this.S = f;
        invalidateOutline();
        invalidate();
    }

    public final void setFixedFrost(boolean z) {
        this.U = z;
        invalidate();
    }

    public final void setSolidColor(Integer num) {
        this.p0 = num;
        this.q0.setColor(num != null ? num.intValue() : 0);
        invalidate();
    }

    public final void setTint(int i) {
        this.T = i;
        this.V.setColor(i);
        invalidate();
    }

    public TvPanel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.T = -1726737384;
        Paint paint = new Paint(1);
        paint.setColor(-1726737384);
        this.V = paint;
        this.W = new Paint(3);
        Paint paint2 = new Paint(1);
        paint2.setColor(context.getColor(R.color.tv_page));
        this.a0 = paint2;
        this.b0 = new RectF();
        this.c0 = new RectF();
        this.d0 = new Rect();
        this.e0 = new Rect();
        this.f0 = new RectF();
        this.g0 = new Rect();
        this.h0 = new int[2];
        this.i0 = new int[2];
        this.m0 = new Paint(3);
        this.n0 = new a7(this, 21);
        this.o0 = new e6(this, 2);
        setClipToOutline(true);
        setOutlineProvider(new k6(this, 4));
        setWillNotDraw(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bf3.b);
        xv1.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setCornerRadius(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        setTint(typedArrayObtainStyledAttributes.getColor(3, -1726737384));
        setFixedFrost(typedArrayObtainStyledAttributes.getBoolean(1, false));
        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.q0 = new Paint(1);
    }
}

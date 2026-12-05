package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h90 extends da2 implements Drawable.Callback, x94 {
    public static final int[] x1 = {R.attr.state_enabled};
    public static final ShapeDrawable y1 = new ShapeDrawable(new OvalShape());
    public float A0;
    public boolean B0;
    public boolean C0;
    public Drawable D0;
    public RippleDrawable E0;
    public ColorStateList F0;
    public float G0;
    public SpannableStringBuilder H0;
    public boolean I0;
    public boolean J0;
    public Drawable K0;
    public ColorStateList L0;
    public xm2 M0;
    public xm2 N0;
    public float O0;
    public float P0;
    public float Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public final Context W0;
    public final Paint X0;
    public final Paint.FontMetrics Y0;
    public final RectF Z0;
    public final PointF a1;
    public final Path b1;
    public final y94 c1;
    public int d1;
    public int e1;
    public int f1;
    public int g1;
    public int h1;
    public int i1;
    public boolean j1;
    public int k1;
    public int l1;
    public ColorFilter m1;
    public PorterDuffColorFilter n1;
    public ColorStateList o1;
    public ColorStateList p0;
    public PorterDuff.Mode p1;
    public ColorStateList q0;
    public int[] q1;
    public float r0;
    public ColorStateList r1;
    public float s0;
    public WeakReference s1;
    public ColorStateList t0;
    public TextUtils.TruncateAt t1;
    public float u0;
    public boolean u1;
    public ColorStateList v0;
    public int v1;
    public CharSequence w0;
    public boolean w1;
    public boolean x0;
    public Drawable y0;
    public ColorStateList z0;

    public h90(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, org.clipbox.player.R.attr.chipStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Chip_Action);
        this.s0 = -1.0f;
        this.X0 = new Paint(1);
        this.Y0 = new Paint.FontMetrics();
        this.Z0 = new RectF();
        this.a1 = new PointF();
        this.b1 = new Path();
        this.l1 = 255;
        this.p1 = PorterDuff.Mode.SRC_IN;
        this.s1 = new WeakReference(null);
        i(context);
        this.W0 = context;
        y94 y94Var = new y94(this);
        this.c1 = y94Var;
        this.w0 = "";
        y94Var.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = x1;
        setState(iArr);
        if (!Arrays.equals(this.q1, iArr)) {
            this.q1 = iArr;
            if (V()) {
                y(getState(), iArr);
            }
        }
        this.u1 = true;
        y1.setTint(-1);
    }

    public static void W(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean v(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean w(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(Drawable drawable) {
        if (this.K0 != drawable) {
            float fS = s();
            this.K0 = drawable;
            float fS2 = s();
            W(this.K0);
            q(this.K0);
            invalidateSelf();
            if (fS != fS2) {
                x();
            }
        }
    }

    public final void B(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.L0 != colorStateList) {
            this.L0 = colorStateList;
            if (this.J0 && (drawable = this.K0) != null && this.I0) {
                mx0.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void C(boolean z) {
        if (this.J0 != z) {
            boolean zT = T();
            this.J0 = z;
            boolean zT2 = T();
            if (zT != zT2) {
                if (zT2) {
                    q(this.K0);
                } else {
                    W(this.K0);
                }
                invalidateSelf();
                x();
            }
        }
    }

    public final void D(float f) {
        if (this.s0 != f) {
            this.s0 = f;
            tu3 tu3VarE = this.R.a.e();
            tu3VarE.b(f);
            setShapeAppearanceModel(tu3VarE.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void E(Drawable drawable) {
        ?? r0;
        Object obj = this.y0;
        if (obj != null) {
            boolean z = obj instanceof z65;
            r0 = obj;
            if (z) {
                r0 = 0;
            }
        } else {
            r0 = 0;
        }
        if (r0 != drawable) {
            float fS = s();
            this.y0 = drawable != null ? drawable.mutate() : null;
            float fS2 = s();
            W(r0);
            if (U()) {
                q(this.y0);
            }
            invalidateSelf();
            if (fS != fS2) {
                x();
            }
        }
    }

    public final void F(float f) {
        if (this.A0 != f) {
            float fS = s();
            this.A0 = f;
            float fS2 = s();
            invalidateSelf();
            if (fS != fS2) {
                x();
            }
        }
    }

    public final void G(ColorStateList colorStateList) {
        this.B0 = true;
        if (this.z0 != colorStateList) {
            this.z0 = colorStateList;
            if (U()) {
                mx0.h(this.y0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void H(boolean z) {
        if (this.x0 != z) {
            boolean zU = U();
            this.x0 = z;
            boolean zU2 = U();
            if (zU != zU2) {
                if (zU2) {
                    q(this.y0);
                } else {
                    W(this.y0);
                }
                invalidateSelf();
                x();
            }
        }
    }

    public final void I(ColorStateList colorStateList) {
        if (this.t0 != colorStateList) {
            this.t0 = colorStateList;
            if (this.w1) {
                m(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void J(float f) {
        if (this.u0 != f) {
            this.u0 = f;
            this.X0.setStrokeWidth(f);
            if (this.w1) {
                this.R.j = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void K(Drawable drawable) {
        ?? r0;
        Object obj = this.D0;
        if (obj != null) {
            boolean z = obj instanceof z65;
            r0 = obj;
            if (z) {
                r0 = 0;
            }
        } else {
            r0 = 0;
        }
        if (r0 != drawable) {
            float fT = t();
            this.D0 = drawable != null ? drawable.mutate() : null;
            this.E0 = new RippleDrawable(vj5.c(this.v0), this.D0, y1);
            float fT2 = t();
            W(r0);
            if (V()) {
                q(this.D0);
            }
            invalidateSelf();
            if (fT != fT2) {
                x();
            }
        }
    }

    public final void L(float f) {
        if (this.U0 != f) {
            this.U0 = f;
            invalidateSelf();
            if (V()) {
                x();
            }
        }
    }

    public final void M(float f) {
        if (this.G0 != f) {
            this.G0 = f;
            invalidateSelf();
            if (V()) {
                x();
            }
        }
    }

    public final void N(float f) {
        if (this.T0 != f) {
            this.T0 = f;
            invalidateSelf();
            if (V()) {
                x();
            }
        }
    }

    public final void O(ColorStateList colorStateList) {
        if (this.F0 != colorStateList) {
            this.F0 = colorStateList;
            if (V()) {
                mx0.h(this.D0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void P(boolean z) {
        if (this.C0 != z) {
            boolean zV = V();
            this.C0 = z;
            boolean zV2 = V();
            if (zV != zV2) {
                if (zV2) {
                    q(this.D0);
                } else {
                    W(this.D0);
                }
                invalidateSelf();
                x();
            }
        }
    }

    public final void Q(float f) {
        if (this.Q0 != f) {
            float fS = s();
            this.Q0 = f;
            float fS2 = s();
            invalidateSelf();
            if (fS != fS2) {
                x();
            }
        }
    }

    public final void R(float f) {
        if (this.P0 != f) {
            float fS = s();
            this.P0 = f;
            float fS2 = s();
            invalidateSelf();
            if (fS != fS2) {
                x();
            }
        }
    }

    public final void S(ColorStateList colorStateList) {
        if (this.v0 != colorStateList) {
            this.v0 = colorStateList;
            this.r1 = null;
            onStateChange(getState());
        }
    }

    public final boolean T() {
        return this.J0 && this.K0 != null && this.j1;
    }

    public final boolean U() {
        return this.x0 && this.y0 != null;
    }

    public final boolean V() {
        return this.C0 && this.D0 != null;
    }

    @Override // defpackage.da2, defpackage.x94
    public final void a() {
        x();
        invalidateSelf();
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Canvas canvas2;
        int iSaveLayerAlpha;
        int i2;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.l1) == 0) {
            return;
        }
        if (i < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z = this.w1;
        Paint paint = this.X0;
        RectF rectF = this.Z0;
        if (!z) {
            paint.setColor(this.d1);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, u(), u(), paint);
        }
        if (!this.w1) {
            paint.setColor(this.e1);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.m1;
            if (colorFilter == null) {
                colorFilter = this.n1;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, u(), u(), paint);
        }
        if (this.w1) {
            super.draw(canvas);
        }
        if (this.u0 > 0.0f && !this.w1) {
            paint.setColor(this.g1);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.w1) {
                ColorFilter colorFilter2 = this.m1;
                if (colorFilter2 == null) {
                    colorFilter2 = this.n1;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f = bounds.left;
            float f2 = this.u0 / 2.0f;
            rectF.set(f + f2, bounds.top + f2, bounds.right - f2, bounds.bottom - f2);
            float f3 = this.s0 - (this.u0 / 2.0f);
            canvas2.drawRoundRect(rectF, f3, f3, paint);
        }
        paint.setColor(this.h1);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.w1) {
            RectF rectF2 = new RectF(bounds);
            ca2 ca2Var = this.R;
            uu3 uu3Var = ca2Var.a;
            float f4 = ca2Var.i;
            qd1 qd1Var = this.h0;
            oj2 oj2Var = this.i0;
            Path path = this.b1;
            oj2Var.b(uu3Var, f4, rectF2, qd1Var, path);
            e(canvas2, paint, path, this.R.a, g());
        } else {
            canvas2.drawRoundRect(rectF, u(), u(), paint);
        }
        if (U()) {
            r(bounds, rectF);
            float f5 = rectF.left;
            float f6 = rectF.top;
            canvas2.translate(f5, f6);
            this.y0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.y0.draw(canvas2);
            canvas2.translate(-f5, -f6);
        }
        if (T()) {
            r(bounds, rectF);
            float f7 = rectF.left;
            float f8 = rectF.top;
            canvas2.translate(f7, f8);
            this.K0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.K0.draw(canvas2);
            canvas2.translate(-f7, -f8);
        }
        if (this.u1 && this.w0 != null) {
            PointF pointF = this.a1;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.w0;
            y94 y94Var = this.c1;
            if (charSequence != null) {
                float fS = s() + this.O0 + this.R0;
                if (nx0.a(this) == 0) {
                    pointF.x = bounds.left + fS;
                } else {
                    pointF.x = bounds.right - fS;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = y94Var.a;
                Paint.FontMetrics fontMetrics = this.Y0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.w0 != null) {
                float fS2 = s() + this.O0 + this.R0;
                float fT = t() + this.V0 + this.S0;
                if (nx0.a(this) == 0) {
                    rectF.left = bounds.left + fS2;
                    rectF.right = bounds.right - fT;
                } else {
                    rectF.left = bounds.left + fT;
                    rectF.right = bounds.right - fS2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            v94 v94Var = y94Var.g;
            TextPaint textPaint2 = y94Var.a;
            if (v94Var != null) {
                textPaint2.drawableState = getState();
                y94Var.g.e(this.W0, textPaint2, y94Var.b);
            }
            textPaint2.setTextAlign(align);
            boolean z2 = Math.round(y94Var.a(this.w0.toString())) > Math.round(rectF.width());
            if (z2) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i2 = iSave;
            } else {
                i2 = 0;
            }
            CharSequence charSequenceEllipsize = this.w0;
            if (z2 && this.t1 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.t1);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z2) {
                canvas2.restoreToCount(i2);
            }
        }
        if (V()) {
            rectF.setEmpty();
            if (V()) {
                float f9 = this.V0 + this.U0;
                if (nx0.a(this) == 0) {
                    float f10 = bounds.right - f9;
                    rectF.right = f10;
                    rectF.left = f10 - this.G0;
                } else {
                    float f11 = bounds.left + f9;
                    rectF.left = f11;
                    rectF.right = f11 + this.G0;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f12 = this.G0;
                float f13 = fExactCenterY - (f12 / 2.0f);
                rectF.top = f13;
                rectF.bottom = f13 + f12;
            }
            float f14 = rectF.left;
            float f15 = rectF.top;
            canvas2.translate(f14, f15);
            this.D0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.E0.setBounds(this.D0.getBounds());
            this.E0.jumpToCurrentState();
            this.E0.draw(canvas2);
            canvas2.translate(-f14, -f15);
        }
        if (this.l1 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.l1;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.m1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.r0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(t() + this.c1.a(this.w0.toString()) + s() + this.O0 + this.R0 + this.S0 + this.V0), this.v1);
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.w1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.r0, this.s0);
        } else {
            outline.setRoundRect(bounds, this.s0);
            outline2 = outline;
        }
        outline2.setAlpha(this.l1 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (v(this.p0) || v(this.q0) || v(this.t0)) {
            return true;
        }
        v94 v94Var = this.c1.g;
        if (v94Var == null || (colorStateList = v94Var.j) == null || !colorStateList.isStateful()) {
            return (this.J0 && this.K0 != null && this.I0) || w(this.y0) || w(this.K0) || v(this.o1);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (U()) {
            zOnLayoutDirectionChanged |= nx0.b(this.y0, i);
        }
        if (T()) {
            zOnLayoutDirectionChanged |= nx0.b(this.K0, i);
        }
        if (V()) {
            zOnLayoutDirectionChanged |= nx0.b(this.D0, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (U()) {
            zOnLevelChange |= this.y0.setLevel(i);
        }
        if (T()) {
            zOnLevelChange |= this.K0.setLevel(i);
        }
        if (V()) {
            zOnLevelChange |= this.D0.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.w1) {
            super.onStateChange(iArr);
        }
        return y(iArr, this.q1);
    }

    public final void q(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        nx0.b(drawable, nx0.a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.D0) {
            if (drawable.isStateful()) {
                drawable.setState(this.q1);
            }
            mx0.h(drawable, this.F0);
            return;
        }
        Drawable drawable2 = this.y0;
        if (drawable == drawable2 && this.B0) {
            mx0.h(drawable2, this.z0);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void r(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (U() || T()) {
            float f = this.O0 + this.P0;
            Drawable drawable = this.j1 ? this.K0 : this.y0;
            float intrinsicWidth = this.A0;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (nx0.a(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + intrinsicWidth;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - intrinsicWidth;
            }
            Drawable drawable2 = this.j1 ? this.K0 : this.y0;
            float fCeil = this.A0;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(sc6.b(this.W0, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float s() {
        if (!U() && !T()) {
            return 0.0f;
        }
        float f = this.P0;
        Drawable drawable = this.j1 ? this.K0 : this.y0;
        float intrinsicWidth = this.A0;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f + this.Q0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.l1 != i) {
            this.l1 = i;
            invalidateSelf();
        }
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.m1 != colorFilter) {
            this.m1 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.o1 != colorStateList) {
            this.o1 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.p1 != mode) {
            this.p1 = mode;
            ColorStateList colorStateList = this.o1;
            this.n1 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (U()) {
            visible |= this.y0.setVisible(z, z2);
        }
        if (T()) {
            visible |= this.K0.setVisible(z, z2);
        }
        if (V()) {
            visible |= this.D0.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final float t() {
        if (V()) {
            return this.T0 + this.G0 + this.U0;
        }
        return 0.0f;
    }

    public final float u() {
        return this.w1 ? this.R.a.e.a(g()) : this.s0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void x() {
        g90 g90Var = (g90) this.s1.get();
        if (g90Var != null) {
            Chip chip = (Chip) g90Var;
            chip.c(chip.k0);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    public final boolean y(int[] iArr, int[] iArr2) {
        int colorForState;
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.p0;
        int iC = c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.d1) : 0);
        boolean state = true;
        if (this.d1 != iC) {
            this.d1 = iC;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.q0;
        int iC2 = c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.e1) : 0);
        if (this.e1 != iC2) {
            this.e1 = iC2;
            zOnStateChange = true;
        }
        int iF = ed0.f(iC2, iC);
        if ((this.f1 != iF) | (this.R.c == null)) {
            this.f1 = iF;
            k(ColorStateList.valueOf(iF));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.t0;
        int colorForState2 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.g1) : 0;
        if (this.g1 != colorForState2) {
            this.g1 = colorForState2;
            zOnStateChange = true;
        }
        if (this.r1 != null) {
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            for (int i : iArr) {
                if (i == 16842910) {
                    z4 = true;
                } else if (i == 16842908 || i == 16842919 || i == 16843623) {
                    z5 = true;
                }
            }
            if (z4 && z5) {
                z3 = true;
            }
            if (z3) {
                colorForState = this.r1.getColorForState(iArr, this.h1);
            } else {
                colorForState = 0;
            }
        } else {
            colorForState = 0;
        }
        if (this.h1 != colorForState) {
            this.h1 = colorForState;
        }
        v94 v94Var = this.c1.g;
        int colorForState3 = (v94Var == null || (colorStateList = v94Var.j) == null) ? 0 : colorStateList.getColorForState(iArr, this.i1);
        if (this.i1 != colorForState3) {
            this.i1 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 == null) {
            z = false;
            break;
        }
        int length = state2.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                if (state2[i2] == 16842912) {
                    if (this.I0) {
                        z = true;
                        break;
                    }
                } else {
                    i2++;
                }
            }
            z = false;
            break;
        }
        if (this.j1 == z || this.K0 == null) {
            z2 = false;
        } else {
            float fS = s();
            this.j1 = z;
            if (fS != s()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                z2 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.o1;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.k1) : 0;
        if (this.k1 != colorForState4) {
            this.k1 = colorForState4;
            ColorStateList colorStateList6 = this.o1;
            PorterDuff.Mode mode = this.p1;
            this.n1 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (w(this.y0)) {
            state |= this.y0.setState(iArr);
        }
        if (w(this.K0)) {
            state |= this.K0.setState(iArr);
        }
        if (w(this.D0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.D0.setState(iArr3);
        }
        if (w(this.E0)) {
            state |= this.E0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            x();
        }
        return state;
    }

    public final void z(boolean z) {
        if (this.I0 != z) {
            this.I0 = z;
            float fS = s();
            if (!z && this.j1) {
                this.j1 = false;
            }
            float fS2 = s();
            invalidateSelf();
            if (fS != fS2) {
                x();
            }
        }
    }
}

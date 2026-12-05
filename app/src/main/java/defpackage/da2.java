package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class da2 extends Drawable implements ev3 {
    public static final Paint o0;
    public ca2 R;
    public final cv3[] S;
    public final cv3[] T;
    public final BitSet U;
    public boolean V;
    public final Matrix W;
    public final Path X;
    public final Path Y;
    public final RectF Z;
    public final RectF a0;
    public final Region b0;
    public final Region c0;
    public uu3 d0;
    public final Paint e0;
    public final Paint f0;
    public final su3 g0;
    public final qd1 h0;
    public final oj2 i0;
    public PorterDuffColorFilter j0;
    public PorterDuffColorFilter k0;
    public int l0;
    public final RectF m0;
    public final boolean n0;

    static {
        Paint paint = new Paint(1);
        o0 = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public da2() {
        this(new uu3());
    }

    public void a() {
        invalidateSelf();
    }

    public final void b(RectF rectF, Path path) {
        ca2 ca2Var = this.R;
        this.i0.b(ca2Var.a, ca2Var.i, rectF, this.h0, path);
        if (this.R.h != 1.0f) {
            Matrix matrix = this.W;
            matrix.reset();
            float f = this.R.h;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.m0, true);
    }

    public final int c(int i) {
        ca2 ca2Var = this.R;
        float f = ca2Var.m + 0.0f + ca2Var.l;
        g11 g11Var = ca2Var.b;
        return g11Var != null ? g11Var.a(f, i) : i;
    }

    public final void d(Canvas canvas) {
        this.U.cardinality();
        int i = this.R.p;
        Path path = this.X;
        su3 su3Var = this.g0;
        if (i != 0) {
            canvas.drawPath(path, (Paint) su3Var.d);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            cv3 cv3Var = this.S[i2];
            int i3 = this.R.o;
            Matrix matrix = cv3.b;
            cv3Var.a(matrix, su3Var, i3, canvas);
            this.T[i2].a(matrix, su3Var, this.R.o, canvas);
        }
        if (this.n0) {
            double d = 0;
            int iSin = (int) (Math.sin(Math.toRadians(d)) * ((double) this.R.p));
            int iCos = (int) (Math.cos(Math.toRadians(d)) * ((double) this.R.p));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, o0);
            canvas.translate(iSin, iCos);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:42:0x0122  */
    /* JADX WARN: Code duplicated, block: B:43:0x012a  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iWidth;
        PorterDuffColorFilter porterDuffColorFilter = this.j0;
        Paint paint = this.e0;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i = this.R.k;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.k0;
        Paint paint2 = this.f0;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.R.j);
        int alpha2 = paint2.getAlpha();
        int i2 = this.R.k;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = this.V;
        Path path = this.X;
        if (z) {
            float f = -(h() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            uu3 uu3Var = this.R.a;
            tu3 tu3VarE = uu3Var.e();
            hk0 m8Var = uu3Var.e;
            if (!(m8Var instanceof kj3)) {
                m8Var = new m8(f, m8Var);
            }
            tu3VarE.e = m8Var;
            hk0 m8Var2 = uu3Var.f;
            if (!(m8Var2 instanceof kj3)) {
                m8Var2 = new m8(f, m8Var2);
            }
            tu3VarE.f = m8Var2;
            hk0 m8Var3 = uu3Var.h;
            if (!(m8Var3 instanceof kj3)) {
                m8Var3 = new m8(f, m8Var3);
            }
            tu3VarE.h = m8Var3;
            hk0 m8Var4 = uu3Var.g;
            if (!(m8Var4 instanceof kj3)) {
                m8Var4 = new m8(f, m8Var4);
            }
            tu3VarE.g = m8Var4;
            uu3 uu3VarA = tu3VarE.a();
            this.d0 = uu3VarA;
            float f2 = this.R.i;
            RectF rectFG = g();
            RectF rectF = this.a0;
            rectF.set(rectFG);
            float strokeWidth = h() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.i0.b(uu3VarA, f2, rectF, null, this.Y);
            b(g(), path);
            this.V = false;
        }
        ca2 ca2Var = this.R;
        int i3 = ca2Var.n;
        if (i3 != 1 && ca2Var.o > 0) {
            if (i3 != 2) {
                int i4 = Build.VERSION.SDK_INT;
                if (!ca2Var.a.d(g()) && !path.isConvex() && i4 < 29) {
                    canvas.save();
                    double d = 0;
                    canvas.translate((int) (Math.sin(Math.toRadians(d)) * ((double) this.R.p)), (int) (Math.cos(Math.toRadians(d)) * ((double) this.R.p)));
                    if (!this.n0) {
                        RectF rectF2 = this.m0;
                        iWidth = (int) (rectF2.width() - getBounds().width());
                        int iHeight = (int) (rectF2.height() - getBounds().height());
                        if (iWidth >= 0 || iHeight < 0) {
                            throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.R.o * 2) + ((int) rectF2.width()) + iWidth, (this.R.o * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                        float f3 = (getBounds().left - this.R.o) - iWidth;
                        float f4 = (getBounds().top - this.R.o) - iHeight;
                        canvas2.translate(-f3, -f4);
                        d(canvas2);
                        canvas.drawBitmap(bitmapCreateBitmap, f3, f4, (Paint) null);
                        bitmapCreateBitmap.recycle();
                        canvas.restore();
                    } else {
                        d(canvas);
                        canvas.restore();
                    }
                }
            } else {
                canvas.save();
                double d2 = 0;
                canvas.translate((int) (Math.sin(Math.toRadians(d2)) * ((double) this.R.p)), (int) (Math.cos(Math.toRadians(d2)) * ((double) this.R.p)));
                if (!this.n0) {
                    RectF rectF3 = this.m0;
                    iWidth = (int) (rectF3.width() - getBounds().width());
                    int iHeight2 = (int) (rectF3.height() - getBounds().height());
                    if (iWidth >= 0) {
                    }
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                d(canvas);
                canvas.restore();
            }
        }
        ca2 ca2Var2 = this.R;
        Paint.Style style = ca2Var2.q;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint, path, ca2Var2.a, g());
        }
        if (h()) {
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, uu3 uu3Var, RectF rectF) {
        if (!uu3Var.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = uu3Var.f.a(rectF) * this.R.i;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void f(Canvas canvas) {
        uu3 uu3Var = this.d0;
        RectF rectFG = g();
        RectF rectF = this.a0;
        rectF.set(rectFG);
        boolean zH = h();
        Paint paint = this.f0;
        float strokeWidth = zH ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        e(canvas, paint, this.Y, uu3Var, rectF);
    }

    public final RectF g() {
        Rect bounds = getBounds();
        RectF rectF = this.Z;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.R.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.R;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        ca2 ca2Var = this.R;
        if (ca2Var.n == 2) {
            return;
        }
        if (ca2Var.a.d(g())) {
            outline.setRoundRect(getBounds(), this.R.a.e.a(g()) * this.R.i);
            return;
        }
        RectF rectFG = g();
        Path path = this.X;
        b(rectFG, path);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            ux0.a(outline, path);
            return;
        }
        if (i >= 29) {
            try {
                tx0.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            tx0.a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.R.g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.b0;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.X;
        b(rectFG, path);
        Region region2 = this.c0;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final boolean h() {
        Paint.Style style = this.R.q;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f0.getStrokeWidth() > 0.0f;
    }

    public final void i(Context context) {
        this.R.b = new g11(context);
        p();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.V = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.R.e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.R.getClass();
        ColorStateList colorStateList2 = this.R.d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.R.c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    public final void j(float f) {
        ca2 ca2Var = this.R;
        if (ca2Var.m != f) {
            ca2Var.m = f;
            p();
        }
    }

    public final void k(ColorStateList colorStateList) {
        ca2 ca2Var = this.R;
        if (ca2Var.c != colorStateList) {
            ca2Var.c = colorStateList;
            onStateChange(getState());
        }
    }

    public final void l() {
        ca2 ca2Var = this.R;
        if (ca2Var.n != 2) {
            ca2Var.n = 2;
            super.invalidateSelf();
        }
    }

    public final void m(ColorStateList colorStateList) {
        ca2 ca2Var = this.R;
        if (ca2Var.d != colorStateList) {
            ca2Var.d = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.R = new ca2(this.R);
        return this;
    }

    public final boolean n(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.R.c == null || color2 == (colorForState2 = this.R.c.getColorForState(iArr, (color2 = (paint2 = this.e0).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.R.d == null || color == (colorForState = this.R.d.getColorForState(iArr, (color = (paint = this.f0).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean o() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.j0;
        PorterDuffColorFilter porterDuffColorFilter3 = this.k0;
        ca2 ca2Var = this.R;
        ColorStateList colorStateList = ca2Var.e;
        PorterDuff.Mode mode = ca2Var.f;
        if (colorStateList == null || mode == null) {
            int color = this.e0.getColor();
            int iC = c(color);
            this.l0 = iC;
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iC2 = c(colorStateList.getColorForState(getState(), 0));
            this.l0 = iC2;
            porterDuffColorFilter = new PorterDuffColorFilter(iC2, mode);
        }
        this.j0 = porterDuffColorFilter;
        this.R.getClass();
        this.k0 = null;
        this.R.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.j0) && Objects.equals(porterDuffColorFilter3, this.k0)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.V = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z = n(iArr) || o();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final void p() {
        ca2 ca2Var = this.R;
        float f = ca2Var.m + 0.0f;
        ca2Var.o = (int) Math.ceil(0.75f * f);
        this.R.p = (int) Math.ceil(f * 0.25f);
        o();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        ca2 ca2Var = this.R;
        if (ca2Var.k != i) {
            ca2Var.k = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.R.getClass();
        super.invalidateSelf();
    }

    @Override // defpackage.ev3
    public final void setShapeAppearanceModel(uu3 uu3Var) {
        this.R.a = uu3Var;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.R.e = colorStateList;
        o();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        ca2 ca2Var = this.R;
        if (ca2Var.f != mode) {
            ca2Var.f = mode;
            o();
            super.invalidateSelf();
        }
    }

    public da2(Context context, AttributeSet attributeSet, int i, int i2) {
        this(uu3.b(context, attributeSet, i, i2).a());
    }

    public da2(uu3 uu3Var) {
        this(new ca2(uu3Var));
    }

    public da2(ca2 ca2Var) {
        oj2 oj2Var;
        this.S = new cv3[4];
        this.T = new cv3[4];
        this.U = new BitSet(8);
        this.W = new Matrix();
        this.X = new Path();
        this.Y = new Path();
        this.Z = new RectF();
        this.a0 = new RectF();
        this.b0 = new Region();
        this.c0 = new Region();
        Paint paint = new Paint(1);
        this.e0 = paint;
        Paint paint2 = new Paint(1);
        this.f0 = paint2;
        this.g0 = new su3();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            oj2Var = vu3.a;
        } else {
            oj2Var = new oj2();
        }
        this.i0 = oj2Var;
        this.m0 = new RectF();
        this.n0 = true;
        this.R = ca2Var;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        o();
        n(getState());
        this.h0 = new qd1(this, 8);
    }
}

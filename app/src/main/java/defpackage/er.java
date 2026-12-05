package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class er extends Drawable implements x94 {
    public final WeakReference R;
    public final da2 S;
    public final y94 T;
    public final Rect U;
    public final gr V;
    public float W;
    public float X;
    public final int Y;
    public float Z;
    public float a0;
    public float b0;
    public WeakReference c0;
    public WeakReference d0;

    public er(Context context) {
        v94 v94Var;
        WeakReference weakReference = new WeakReference(context);
        this.R = weakReference;
        kk5.c(context, kk5.b, "Theme.MaterialComponents");
        this.U = new Rect();
        y94 y94Var = new y94(this);
        this.T = y94Var;
        Paint.Align align = Paint.Align.CENTER;
        TextPaint textPaint = y94Var.a;
        textPaint.setTextAlign(align);
        gr grVar = new gr(context);
        this.V = grVar;
        boolean zE = e();
        fr frVar = grVar.b;
        da2 da2Var = new da2(uu3.a(context, zE ? frVar.X.intValue() : frVar.V.intValue(), e() ? frVar.Y.intValue() : frVar.W.intValue(), new x(0)).a());
        this.S = da2Var;
        g();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && y94Var.g != (v94Var = new v94(context2, frVar.U.intValue()))) {
            y94Var.c(v94Var, context2);
            textPaint.setColor(frVar.T.intValue());
            invalidateSelf();
            i();
            invalidateSelf();
        }
        int i = frVar.c0;
        if (i != -2) {
            this.Y = ((int) Math.pow(10.0d, ((double) i) - 1.0d)) - 1;
        } else {
            this.Y = frVar.d0;
        }
        y94Var.e = true;
        i();
        invalidateSelf();
        y94Var.e = true;
        g();
        i();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(frVar.S.intValue());
        if (da2Var.R.c != colorStateListValueOf) {
            da2Var.k(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(frVar.T.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.c0;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.c0.get();
            WeakReference weakReference3 = this.d0;
            h(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        i();
        setVisible(frVar.k0.booleanValue(), false);
    }

    @Override // defpackage.x94
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        gr grVar = this.V;
        fr frVar = grVar.b;
        fr frVar2 = grVar.b;
        String str = frVar.a0;
        WeakReference weakReference = this.R;
        if (str == null) {
            if (!f()) {
                return null;
            }
            if (this.Y == -2 || d() <= this.Y) {
                return NumberFormat.getInstance(frVar2.e0).format(d());
            }
            Context context = (Context) weakReference.get();
            return context == null ? "" : String.format(frVar2.e0, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.Y), "+");
        }
        int i = frVar.c0;
        if (i == -2 || str == null || str.length() <= i) {
            return str;
        }
        Context context2 = (Context) weakReference.get();
        if (context2 == null) {
            return "";
        }
        return String.format(context2.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i - 1), "…");
    }

    public final FrameLayout c() {
        WeakReference weakReference = this.d0;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    public final int d() {
        int i = this.V.b.b0;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strB;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.S.draw(canvas);
        if (!e() || (strB = b()) == null) {
            return;
        }
        Rect rect = new Rect();
        y94 y94Var = this.T;
        y94Var.a.getTextBounds(strB, 0, strB.length(), rect);
        float fExactCenterY = this.X - rect.exactCenterY();
        canvas.drawText(strB, this.W, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), y94Var.a);
    }

    public final boolean e() {
        return this.V.b.a0 != null || f();
    }

    public final boolean f() {
        fr frVar = this.V.b;
        return frVar.a0 == null && frVar.b0 != -1;
    }

    public final void g() {
        Context context = (Context) this.R.get();
        if (context == null) {
            return;
        }
        boolean zE = e();
        gr grVar = this.V;
        this.S.setShapeAppearanceModel(uu3.a(context, zE ? grVar.b.X.intValue() : grVar.b.V.intValue(), e() ? grVar.b.Y.intValue() : grVar.b.W.intValue(), new x(0)).a());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.V.b.Z;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.U.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.U.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(View view, FrameLayout frameLayout) {
        this.c0 = new WeakReference(view);
        this.d0 = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        i();
        invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0239  */
    /* JADX WARN: Code duplicated, block: B:101:0x0251  */
    /* JADX WARN: Code duplicated, block: B:104:0x0256  */
    /* JADX WARN: Code duplicated, block: B:107:0x0263  */
    /* JADX WARN: Code duplicated, block: B:110:0x0270  */
    /* JADX WARN: Code duplicated, block: B:113:0x027d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0218  */
    /* JADX WARN: Code duplicated, block: B:97:0x0230  */
    public final void i() {
        float y;
        float x;
        float y2;
        float x2;
        float height;
        float width;
        float f;
        WeakReference weakReference = this.R;
        Context context = (Context) weakReference.get();
        WeakReference weakReference2 = this.c0;
        View view = weakReference2 != null ? (View) weakReference2.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.U;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference3 = this.d0;
        ViewGroup viewGroup = weakReference3 != null ? (ViewGroup) weakReference3.get() : null;
        if (viewGroup != null) {
            viewGroup.offsetDescendantRectToMyCoords(view, rect3);
        }
        boolean zE = e();
        gr grVar = this.V;
        float f2 = zE ? grVar.d : grVar.c;
        this.Z = f2;
        if (f2 != -1.0f) {
            this.a0 = f2;
            this.b0 = f2;
        } else {
            this.a0 = Math.round((e() ? grVar.g : grVar.e) / 2.0f);
            this.b0 = Math.round((e() ? grVar.h : grVar.f) / 2.0f);
        }
        if (e()) {
            String strB = b();
            float f3 = this.a0;
            y94 y94Var = this.T;
            this.a0 = Math.max(f3, (y94Var.a(strB) / 2.0f) + grVar.b.l0.intValue());
            float f4 = this.b0;
            if (y94Var.e) {
                y94Var.b(strB);
                f = y94Var.d;
            } else {
                f = y94Var.d;
            }
            float fMax = Math.max(f4, (f / 2.0f) + grVar.b.m0.intValue());
            this.b0 = fMax;
            this.a0 = Math.max(this.a0, fMax);
        }
        fr frVar = grVar.b;
        fr frVar2 = grVar.b;
        int i = grVar.k;
        int iIntValue = frVar.o0.intValue();
        if (e()) {
            iIntValue = frVar.q0.intValue();
            Context context2 = (Context) weakReference.get();
            if (context2 != null) {
                iIntValue = ab.c(iIntValue, ab.b(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), iIntValue - frVar.t0.intValue());
            }
        }
        if (i == 0) {
            iIntValue -= Math.round(this.b0);
        }
        int iIntValue2 = frVar.s0.intValue() + iIntValue;
        int iIntValue3 = frVar2.j0.intValue();
        if (iIntValue3 == 8388691 || iIntValue3 == 8388693) {
            this.X = rect3.bottom - iIntValue2;
        } else {
            this.X = rect3.top + iIntValue2;
        }
        int iIntValue4 = e() ? frVar.p0.intValue() : frVar.n0.intValue();
        if (i == 1) {
            iIntValue4 += e() ? grVar.j : grVar.i;
        }
        int iIntValue5 = frVar.r0.intValue() + iIntValue4;
        int iIntValue6 = frVar2.j0.intValue();
        if (iIntValue6 == 8388659 || iIntValue6 == 8388691) {
            WeakHashMap weakHashMap = zz4.a;
            this.W = view.getLayoutDirection() == 0 ? (rect3.left - this.a0) + iIntValue5 : (rect3.right + this.a0) - iIntValue5;
        } else {
            WeakHashMap weakHashMap2 = zz4.a;
            this.W = view.getLayoutDirection() == 0 ? (rect3.right + this.a0) - iIntValue5 : (rect3.left - this.a0) + iIntValue5;
        }
        if (frVar.u0.booleanValue()) {
            View viewC = c();
            if (viewC != null) {
                FrameLayout frameLayoutC = c();
                if (frameLayoutC == null || frameLayoutC.getId() != R.id.mtrl_anchor_parent) {
                    y = 0.0f;
                    x = 0.0f;
                } else if (viewC.getParent() instanceof View) {
                    y = viewC.getY();
                    x = viewC.getX();
                    viewC = (View) viewC.getParent();
                }
                y2 = viewC.getY() + (this.X - this.b0) + y;
                x2 = viewC.getX() + (this.W - this.a0) + x;
                if (viewC.getParent() instanceof View) {
                    height = ((this.X + this.b0) - (((View) viewC.getParent()).getHeight() - viewC.getY())) + y;
                } else {
                    height = 0.0f;
                }
                if (viewC.getParent() instanceof View) {
                    width = ((this.W + this.a0) - (((View) viewC.getParent()).getWidth() - viewC.getX())) + x;
                } else {
                    width = 0.0f;
                }
                if (y2 < 0.0f) {
                    this.X = Math.abs(y2) + this.X;
                }
                if (x2 < 0.0f) {
                    this.W = Math.abs(x2) + this.W;
                }
                if (height > 0.0f) {
                    this.X -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.W -= Math.abs(width);
                }
            } else if (view.getParent() instanceof View) {
                float y3 = view.getY();
                x = view.getX();
                View view2 = (View) view.getParent();
                y = y3;
                viewC = view2;
                y2 = viewC.getY() + (this.X - this.b0) + y;
                x2 = viewC.getX() + (this.W - this.a0) + x;
                if (viewC.getParent() instanceof View) {
                    height = ((this.X + this.b0) - (((View) viewC.getParent()).getHeight() - viewC.getY())) + y;
                } else {
                    height = 0.0f;
                }
                if (viewC.getParent() instanceof View) {
                    width = ((this.W + this.a0) - (((View) viewC.getParent()).getWidth() - viewC.getX())) + x;
                } else {
                    width = 0.0f;
                }
                if (y2 < 0.0f) {
                    this.X = Math.abs(y2) + this.X;
                }
                if (x2 < 0.0f) {
                    this.W = Math.abs(x2) + this.W;
                }
                if (height > 0.0f) {
                    this.X -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.W -= Math.abs(width);
                }
            }
        }
        float f5 = this.W;
        float f6 = this.X;
        float f7 = this.a0;
        float f8 = this.b0;
        rect2.set((int) (f5 - f7), (int) (f6 - f8), (int) (f5 + f7), (int) (f6 + f8));
        float f9 = this.Z;
        da2 da2Var = this.S;
        if (f9 != -1.0f) {
            tu3 tu3VarE = da2Var.R.a.e();
            tu3VarE.b(f9);
            da2Var.setShapeAppearanceModel(tu3VarE.a());
        }
        if (rect.equals(rect2)) {
            return;
        }
        da2Var.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, defpackage.x94
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        gr grVar = this.V;
        grVar.a.Z = i;
        grVar.b.Z = i;
        this.T.a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

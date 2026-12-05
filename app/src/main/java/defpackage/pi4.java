package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pi4 extends da2 implements x94 {
    public int A0;
    public int B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public CharSequence p0;
    public final Context q0;
    public final Paint.FontMetrics r0;
    public final y94 s0;
    public final xu t0;
    public final Rect u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public boolean z0;

    public pi4(Context context, int i) {
        super(context, null, 0, i);
        this.r0 = new Paint.FontMetrics();
        y94 y94Var = new y94(this);
        this.s0 = y94Var;
        this.t0 = new xu(this, 1);
        this.u0 = new Rect();
        this.C0 = 1.0f;
        this.D0 = 1.0f;
        this.E0 = 0.5f;
        this.F0 = 1.0f;
        this.q0 = context;
        float f = context.getResources().getDisplayMetrics().density;
        TextPaint textPaint = y94Var.a;
        textPaint.density = f;
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        float fQ = q();
        float f = (float) (-((Math.sqrt(2.0d) * ((double) this.A0)) - ((double) this.A0)));
        canvas.scale(this.C0, this.D0, (getBounds().width() * 0.5f) + getBounds().left, (getBounds().height() * this.E0) + getBounds().top);
        canvas.translate(fQ, f);
        super.draw(canvas);
        if (this.p0 == null) {
            canvas2 = canvas;
        } else {
            Rect bounds = getBounds();
            float fCenterY = bounds.centerY();
            y94 y94Var = this.s0;
            TextPaint textPaint = y94Var.a;
            Paint.FontMetrics fontMetrics = this.r0;
            textPaint.getFontMetrics(fontMetrics);
            int i = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            if (y94Var.g != null) {
                textPaint.drawableState = getState();
                y94Var.g.e(this.q0, y94Var.a, y94Var.b);
                textPaint.setAlpha((int) (this.F0 * 255.0f));
            }
            CharSequence charSequence = this.p0;
            canvas2 = canvas;
            canvas2.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), i, textPaint);
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) Math.max(this.s0.a.getTextSize(), this.x0);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f = this.v0 * 2;
        CharSequence charSequence = this.p0;
        return (int) Math.max(f + (charSequence == null ? 0.0f : this.s0.a(charSequence.toString())), this.w0);
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.z0) {
            tu3 tu3VarE = this.R.a.e();
            tu3VarE.k = r();
            setShapeAppearanceModel(tu3VarE.a());
        }
    }

    public final float q() {
        int i;
        Rect rect = this.u0;
        if (((rect.right - getBounds().right) - this.B0) - this.y0 < 0) {
            i = ((rect.right - getBounds().right) - this.B0) - this.y0;
        } else {
            if (((rect.left - getBounds().left) - this.B0) + this.y0 <= 0) {
                return 0.0f;
            }
            i = ((rect.left - getBounds().left) - this.B0) + this.y0;
        }
        return i;
    }

    public final jt2 r() {
        float f = -q();
        float fWidth = ((float) (((double) getBounds().width()) - (Math.sqrt(2.0d) * ((double) this.A0)))) / 2.0f;
        return new jt2(new s82(this.A0), Math.min(Math.max(f, -fWidth), fWidth));
    }
}

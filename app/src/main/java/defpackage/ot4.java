package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ot4 extends ReplacementSpan {
    public final nt4 S;
    public TextPaint V;
    public final Paint.FontMetricsInt R = new Paint.FontMetricsInt();
    public short T = -1;
    public float U = 1.0f;

    public ot4(nt4 nt4Var) {
        n26.e(nt4Var, "rasterizer cannot be null");
        this.S = nt4Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.V;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.V = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                } else if (paint instanceof TextPaint) {
                    textPaint = (TextPaint) paint;
                }
            } else if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i3, f + this.T, i5, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        n11.a().getClass();
        float f2 = i4;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        nt4 nt4Var = this.S;
        r74 r74Var = nt4Var.b;
        Typeface typeface = (Typeface) r74Var.V;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) r74Var.T, nt4Var.a * 2, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.R;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        nt4 nt4Var = this.S;
        dl2 dl2VarB = nt4Var.b();
        int iA = dl2VarB.a(14);
        this.U = fAbs / (iA != 0 ? ((ByteBuffer) dl2VarB.U).getShort(iA + dl2VarB.R) : (short) 0);
        dl2 dl2VarB2 = nt4Var.b();
        int iA2 = dl2VarB2.a(14);
        if (iA2 != 0) {
            ((ByteBuffer) dl2VarB2.U).getShort(iA2 + dl2VarB2.R);
        }
        dl2 dl2VarB3 = nt4Var.b();
        int iA3 = dl2VarB3.a(12);
        short s = (short) ((iA3 != 0 ? ((ByteBuffer) dl2VarB3.U).getShort(iA3 + dl2VarB3.R) : (short) 0) * this.U);
        this.T = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}

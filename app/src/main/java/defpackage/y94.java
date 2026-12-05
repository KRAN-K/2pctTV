package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y94 {
    public float c;
    public float d;
    public final WeakReference f;
    public v94 g;
    public final TextPaint a = new TextPaint(1);
    public final e90 b = new e90(this, 1);
    public boolean e = true;

    public y94(x94 x94Var) {
        this.f = new WeakReference(null);
        this.f = new WeakReference(x94Var);
    }

    public final float a(String str) {
        if (!this.e) {
            return this.c;
        }
        b(str);
        return this.c;
    }

    public final void b(String str) {
        TextPaint textPaint = this.a;
        this.c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.e = false;
    }

    public final void c(v94 v94Var, Context context) {
        if (this.g != v94Var) {
            this.g = v94Var;
            if (v94Var != null) {
                TextPaint textPaint = this.a;
                e90 e90Var = this.b;
                v94Var.f(context, textPaint, e90Var);
                x94 x94Var = (x94) this.f.get();
                if (x94Var != null) {
                    textPaint.drawableState = x94Var.getState();
                }
                v94Var.e(context, textPaint, e90Var);
                this.e = true;
            }
            x94 x94Var2 = (x94) this.f.get();
            if (x94Var2 != null) {
                x94Var2.a();
                x94Var2.onStateChange(x94Var2.getState());
            }
        }
    }
}

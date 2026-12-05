package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class jy0 {
    public ua0 a;

    public final void a(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        this.a.a();
        la0 la0Var = (la0) this;
        float fWidth = rect.width() / la0Var.d();
        float fHeight = rect.height() / la0Var.d();
        ua0 ua0Var = la0Var.a;
        float f2 = (ua0Var.h / 2.0f) + ua0Var.i;
        canvas.translate((f2 * fWidth) + rect.left, (f2 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (ua0Var.j != 0) {
            canvas.scale(1.0f, -1.0f);
        }
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        int i = ua0Var.a;
        int i2 = i / 2;
        int i3 = ua0Var.b;
        la0Var.e = i2 <= i3;
        la0Var.b = i * f;
        la0Var.c = Math.min(i2, i3) * f;
        int i4 = ua0Var.h;
        int i5 = ua0Var.a;
        float f4 = (i4 - i5) / 2.0f;
        la0Var.d = f4;
        if (z || z2) {
            if ((z && ua0Var.e == 2) || (z2 && ua0Var.f == 1)) {
                la0Var.d = (((1.0f - f) * i5) / 2.0f) + f4;
            } else if ((z && ua0Var.e == 1) || (z2 && ua0Var.f == 2)) {
                la0Var.d = f4 - (((1.0f - f) * i5) / 2.0f);
            }
        }
        if (z2 && ua0Var.f == 3) {
            la0Var.f = f;
        } else {
            la0Var.f = 1.0f;
        }
    }
}

package defpackage;

import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class au1 extends xx0 {
    public la0 c0;
    public na0 d0;
    public gx4 e0;

    @Override // defpackage.xx0
    public final boolean d(boolean z, boolean z2, boolean z3) {
        ObjectAnimator objectAnimator;
        gx4 gx4Var;
        boolean zD = super.d(z, z2, z3);
        if (this.T != null && Settings.Global.getFloat(this.R.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f && (gx4Var = this.e0) != null) {
            return gx4Var.setVisible(z, z2);
        }
        if (!isRunning() && (objectAnimator = this.d0.T) != null) {
            objectAnimator.cancel();
        }
        if (z && z3) {
            this.d0.l();
        }
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        gx4 gx4Var;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            bb bbVar = this.T;
            int i2 = 0;
            ua0 ua0Var = this.S;
            if (bbVar != null && Settings.Global.getFloat(this.R.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f && (gx4Var = this.e0) != null) {
                gx4Var.setBounds(getBounds());
                mx0.g(this.e0, ua0Var.c[0]);
                this.e0.draw(canvas);
                return;
            }
            canvas.save();
            la0 la0Var = this.c0;
            Rect bounds = getBounds();
            float fB = b();
            ObjectAnimator objectAnimator = this.U;
            boolean z = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.V;
            la0Var.a(canvas, bounds, fB, z, objectAnimator2 != null && objectAnimator2.isRunning());
            int i3 = ua0Var.g;
            int i4 = this.a0;
            Paint paint = this.Z;
            if (i3 == 0) {
                la0 la0Var2 = this.c0;
                int i5 = ua0Var.d;
                la0Var2.getClass();
                la0Var2.b(canvas, paint, 0.0f, 1.0f, sj5.a(i5, i4), 0, 0);
            } else {
                iy0 iy0Var = (iy0) ((ArrayList) this.d0.S).get(0);
                iy0 iy0Var2 = (iy0) t00.h(1, (ArrayList) this.d0.S);
                la0 la0Var3 = this.c0;
                float f = iy0Var2.b;
                float f2 = iy0Var.a + 1.0f;
                int i6 = ua0Var.d;
                la0Var3.getClass();
                la0Var3.b(canvas, paint, f, f2, sj5.a(i6, 0), i3, i3);
                i4 = 0;
            }
            while (i2 < ((ArrayList) this.d0.S).size()) {
                iy0 iy0Var3 = (iy0) ((ArrayList) this.d0.S).get(i2);
                la0 la0Var4 = this.c0;
                int i7 = this.a0;
                la0Var4.getClass();
                la0Var4.b(canvas, paint, iy0Var3.a, iy0Var3.b, sj5.a(iy0Var3.c, i7), 0, 0);
                if (i2 <= 0 || i3 <= 0) {
                    i = i3;
                } else {
                    iy0 iy0Var4 = (iy0) ((ArrayList) this.d0.S).get(i2 - 1);
                    la0 la0Var5 = this.c0;
                    float f3 = iy0Var4.b;
                    float f4 = iy0Var3.a;
                    int i8 = ua0Var.d;
                    la0Var5.getClass();
                    i = i3;
                    la0Var5.b(canvas, paint, f3, f4, sj5.a(i8, i4), i, i3);
                }
                i2++;
                i3 = i;
            }
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.c0.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.c0.d();
    }
}

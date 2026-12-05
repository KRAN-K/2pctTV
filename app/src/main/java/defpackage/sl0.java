package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sl0 extends da2 {
    public static final /* synthetic */ int q0 = 0;
    public rl0 p0;

    @Override // defpackage.da2
    public final void f(Canvas canvas) {
        if (this.p0.r.isEmpty()) {
            super.f(canvas);
            return;
        }
        canvas.save();
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutRect(this.p0.r);
        } else {
            canvas.clipRect(this.p0.r, Region.Op.DIFFERENCE);
        }
        super.f(canvas);
        canvas.restore();
    }

    @Override // defpackage.da2, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.p0 = new rl0(this.p0);
        return this;
    }

    public final void q(float f, float f2, float f3, float f4) {
        RectF rectF = this.p0.r;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xu3 extends cv3 {
    public final zu3 c;

    public xu3(zu3 zu3Var) {
        this.c = zu3Var;
    }

    @Override // defpackage.cv3
    public final void a(Matrix matrix, su3 su3Var, int i, Canvas canvas) {
        zu3 zu3Var = this.c;
        float f = zu3Var.f;
        float f2 = zu3Var.g;
        RectF rectF = new RectF(zu3Var.b, zu3Var.c, zu3Var.d, zu3Var.e);
        Paint paint = (Paint) su3Var.e;
        boolean z = f2 < 0.0f;
        Path path = (Path) su3Var.h;
        int[] iArr = su3.k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = su3Var.c;
            iArr[2] = su3Var.b;
            iArr[3] = su3Var.a;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = su3Var.a;
            iArr[2] = su3Var.b;
            iArr[3] = su3Var.c;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float[] fArr = su3.l;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, (Paint) su3Var.g);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}

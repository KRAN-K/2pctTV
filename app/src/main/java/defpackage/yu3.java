package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yu3 extends cv3 {
    public final av3 c;
    public final float d;
    public final float e;

    public yu3(av3 av3Var, float f, float f2) {
        this.c = av3Var;
        this.d = f;
        this.e = f2;
    }

    @Override // defpackage.cv3
    public final void a(Matrix matrix, su3 su3Var, int i, Canvas canvas) {
        av3 av3Var = this.c;
        float f = av3Var.c;
        float f2 = this.e;
        float f3 = av3Var.b;
        float f4 = this.d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = this.a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(b());
        su3Var.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int i2 = su3Var.c;
        int[] iArr = su3.i;
        iArr[0] = i2;
        iArr[1] = su3Var.b;
        iArr[2] = su3Var.a;
        Paint paint = (Paint) su3Var.f;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, su3.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        av3 av3Var = this.c;
        return (float) Math.toDegrees(Math.atan((av3Var.c - this.e) / (av3Var.b - this.d)));
    }
}

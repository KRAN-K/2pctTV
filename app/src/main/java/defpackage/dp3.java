package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dp3 extends View {
    public ep3 R;
    public final float S;
    public final Paint T;
    public final Paint U;
    public final Paint V;
    public final RectF W;
    public final Path a0;

    public dp3(ScanQrActivity scanQrActivity) {
        super(scanQrActivity);
        float f = scanQrActivity.getResources().getDisplayMetrics().density;
        this.S = f;
        Paint paint = new Paint();
        paint.setColor(-1728053248);
        this.T = paint;
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.U = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(-1);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(4 * f);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        this.V = paint3;
        this.W = new RectF();
        this.a0 = new Path();
        setLayerType(2, null);
    }

    public static final void a(dp3 dp3Var, float f, float f2, float f3, float f4, float f5, float f6) {
        Path path = dp3Var.a0;
        path.moveTo(f3, (f6 * f) + f4);
        path.lineTo(f3, (f6 * f2) + f4);
        path.quadTo(f3, f4, (f2 * f5) + f3, f4);
        path.lineTo((f5 * f) + f3, f4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xv1.f(canvas, "c");
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.T);
        float f = 24 * this.S;
        canvas.drawRoundRect(this.W, f, f, this.U);
        canvas.drawPath(this.a0, this.V);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float fMin = Math.min(i, i2) * 0.68f;
        float f = i / 2.0f;
        float f2 = this.S;
        float f3 = 24 * f2;
        float f4 = (i2 / 2.0f) - f3;
        float f5 = fMin / 2;
        float f6 = f - f5;
        float f7 = f4 - f5;
        float f8 = f + f5;
        float f9 = f4 + f5;
        RectF rectF = this.W;
        rectF.set(f6, f7, f8, f9);
        float f10 = 34 * f2;
        this.a0.reset();
        a(this, f10, f3, rectF.left, rectF.top, 1.0f, 1.0f);
        a(this, f10, f3, rectF.right, rectF.top, -1.0f, 1.0f);
        a(this, f10, f3, rectF.left, rectF.bottom, 1.0f, -1.0f);
        a(this, f10, f3, rectF.right, rectF.bottom, -1.0f, -1.0f);
        post(new j73(this, 6));
    }
}

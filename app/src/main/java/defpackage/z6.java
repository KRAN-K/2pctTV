package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import org.clipbox.player.ui.AdPageActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z6 extends View {
    public final float R;
    public final Paint S;
    public final Paint T;
    public final Paint U;
    public float V;
    public float W;
    public float a0;

    public z6(AdPageActivity adPageActivity) {
        super(adPageActivity);
        float f = adPageActivity.getResources().getDisplayMetrics().density;
        this.R = f;
        Paint paint = new Paint(1);
        paint.setColor(-1);
        this.S = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-872415232);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(3.0f * f);
        this.T = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(1728053247);
        paint3.setStyle(style);
        paint3.setStrokeWidth(f * 2.0f);
        this.U = paint3;
        this.V = -100.0f;
        this.W = -100.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xv1.f(canvas, "c");
        float f = this.R;
        float f2 = 11.0f * f;
        canvas.drawCircle(this.V, this.W, f2, this.S);
        canvas.drawCircle(this.V, this.W, f2, this.T);
        float f3 = this.a0;
        if (f3 > 0.0f) {
            float f4 = this.V;
            float f5 = this.W;
            float f6 = ((1.0f - f3) * 22.0f * f) + f2;
            Paint paint = this.U;
            paint.setAlpha((int) (f3 * 200));
            canvas.drawCircle(f4, f5, f6, paint);
        }
    }
}

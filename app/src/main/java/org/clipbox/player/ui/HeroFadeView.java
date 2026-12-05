package org.clipbox.player.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import defpackage.c96;
import defpackage.hj0;
import defpackage.xv1;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class HeroFadeView extends View {
    public static final /* synthetic */ int W = 0;
    public final Paint R;
    public final int S;
    public Bitmap T;
    public int U;
    public final Paint V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeroFadeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xv1.f(context, "context");
        new Paint(3);
        this.R = new Paint();
        this.S = hj0.a(context, R.color.background);
        this.V = new Paint();
    }

    public static final int a(HeroFadeView heroFadeView, int i) {
        return (heroFadeView.S & 16777215) | (i << 24);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xv1.f(canvas, "canvas");
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.R);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.R.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{a(this, 0), a(this, 31), a(this, 94), a(this, 173), a(this, 255)}, new float[]{0.0f, 0.3f, 0.6f, 0.85f, 1.0f}, tileMode));
        Context context = getContext();
        xv1.e(context, "getContext(...)");
        LinearGradient linearGradient = c96.c(context) ? new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{0, 0, -1728053248, -16777216}, new float[]{0.0f, 0.62f, 0.86f, 1.0f}, tileMode) : new LinearGradient(0.0f, 0.0f, 0.0f, f * 0.55f, new int[]{0, 1711276032, -16777216}, new float[]{0.0f, 0.45f, 1.0f}, tileMode);
        Paint paint = this.V;
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }
}

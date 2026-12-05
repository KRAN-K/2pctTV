package defpackage;

import android.content.Context;
import android.graphics.Color;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g11 {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public g11(Context context) {
        boolean zC = qj5.c(context, R.attr.elevationOverlayEnabled, false);
        int iC = sj5.c(context, R.attr.elevationOverlayColor, 0);
        int iC2 = sj5.c(context, R.attr.elevationOverlayAccentColor, 0);
        int iC3 = sj5.c(context, R.attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zC;
        this.b = iC;
        this.c = iC2;
        this.d = iC3;
        this.e = f2;
    }

    public final int a(float f2, int i) {
        int i2;
        if (!this.a || ed0.h(i, 255) != this.d) {
            return i;
        }
        float f3 = this.e;
        float fMin = (f3 <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iF = sj5.f(ed0.h(i, 255), fMin, this.b);
        if (fMin > 0.0f && (i2 = this.c) != 0) {
            iF = ed0.f(ed0.h(i2, f), iF);
        }
        return ed0.h(iF, iAlpha);
    }
}

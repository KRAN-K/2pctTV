package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tp3 implements is1 {
    public ValueAnimator a;
    public final /* synthetic */ up3 b;

    public tp3(up3 up3Var) {
        this.b = up3Var;
    }

    @Override // defpackage.is1
    public final void clear() {
        ej5.a("ScreenFlashView");
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a = null;
        }
        up3 up3Var = this.b;
        up3Var.setAlpha(0.0f);
        up3Var.setBrightness(0.0f);
    }
}

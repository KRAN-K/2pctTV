package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pa0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ra0 a;
    public final /* synthetic */ sa0 b;

    public pa0(sa0 sa0Var, ra0 ra0Var) {
        this.b = sa0Var;
        this.a = ra0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ra0 ra0Var = this.a;
        sa0.d(fFloatValue, ra0Var);
        sa0 sa0Var = this.b;
        sa0Var.a(fFloatValue, ra0Var, false);
        sa0Var.invalidateSelf();
    }
}

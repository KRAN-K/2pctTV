package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ws implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ dt b;

    public /* synthetic */ ws(dt dtVar, int i, byte b) {
        this.a = i;
        this.b = dtVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        dt dtVar = this.b;
        switch (i) {
            case 0:
                dtVar.i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dtVar.i.setScaleX(fFloatValue);
                dtVar.i.setScaleY(fFloatValue);
                break;
            case 2:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                a91 a91Var = dt.u;
                dtVar.i.setTranslationY(iIntValue);
                break;
            default:
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                a91 a91Var2 = dt.u;
                dtVar.i.setTranslationY(iIntValue2);
                break;
        }
    }

    public ws(dt dtVar, int i) {
        this.a = 2;
        this.b = dtVar;
    }
}

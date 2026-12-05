package defpackage;

import android.animation.ValueAnimator;
import com.google.mlkit.nl.translate.TranslateLanguage;
import org.clipbox.player.ui.LockGlyphView;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zz2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ LockGlyphView b;

    public /* synthetic */ zz2(LockGlyphView lockGlyphView, int i) {
        this.a = i;
        this.b = lockGlyphView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        LockGlyphView lockGlyphView = this.b;
        switch (i) {
            case 0:
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(lockGlyphView, "$glyph");
                xv1.f(valueAnimator, TranslateLanguage.ITALIAN);
                Object animatedValue = valueAnimator.getAnimatedValue();
                xv1.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                lockGlyphView.setOpenness(((Float) animatedValue).floatValue());
                break;
            default:
                mi3 mi3Var2 = PlayerActivity.b9;
                xv1.f(lockGlyphView, "$glyph");
                xv1.f(valueAnimator, TranslateLanguage.ITALIAN);
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                xv1.d(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                lockGlyphView.setOpenness(((Float) animatedValue2).floatValue());
                break;
        }
    }
}

package defpackage;

import android.animation.ValueAnimator;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.leanback.widget.VerticalGridView;
import androidx.media3.ui.DefaultTimeBar;
import com.google.mlkit.nl.translate.TranslateLanguage;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.ui.SeekRippleView;
import org.clipbox.player.ui.SpotlightView;
import org.clipbox.player.ui.SubtitleSyncCharacterView;
import org.clipbox.player.ui.VpnNodesView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (i) {
            case 0:
                z6 z6Var = (z6) obj;
                xv1.f(z6Var, "this$0");
                xv1.f(valueAnimator, TranslateLanguage.ITALIAN);
                Object animatedValue = valueAnimator.getAnimatedValue();
                xv1.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                z6Var.a0 = ((Float) animatedValue).floatValue();
                z6Var.invalidate();
                return;
            case 1:
                ((DefaultTimeBar) obj).lambda$new$1(valueAnimator);
                return;
            case 2:
                ((DrawerLayout) obj).setScrimColor(ed0.h(-1728053248, ab.c(hy0.a, valueAnimator.getAnimatedFraction(), 0)));
                return;
            case 3:
                jz0 jz0Var = (jz0) obj;
                jz0Var.getClass();
                jz0Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                SeekRippleView seekRippleView = (SeekRippleView) obj;
                int i3 = SeekRippleView.f0;
                xv1.f(seekRippleView, "this$0");
                xv1.f(valueAnimator, TranslateLanguage.ITALIAN);
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                xv1.d(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                seekRippleView.V = ((Float) animatedValue2).floatValue();
                seekRippleView.invalidate();
                return;
            case 5:
                SpotlightView spotlightView = (SpotlightView) obj;
                int i4 = SpotlightView.d0;
                xv1.f(spotlightView, "this$0");
                xv1.f(valueAnimator, TranslateLanguage.ITALIAN);
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                xv1.d(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                spotlightView.a0 = ((Float) animatedValue3).floatValue();
                spotlightView.invalidate();
                return;
            case 6:
                SubtitleSyncCharacterView subtitleSyncCharacterView = (SubtitleSyncCharacterView) obj;
                int i5 = SubtitleSyncCharacterView.a0;
                xv1.f(subtitleSyncCharacterView, "this$0");
                xv1.f(valueAnimator, TranslateLanguage.ITALIAN);
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                xv1.d(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                subtitleSyncCharacterView.V = ((Float) animatedValue4).floatValue();
                subtitleSyncCharacterView.invalidate();
                return;
            case 7:
                TvDetailActivity tvDetailActivity = (TvDetailActivity) obj;
                int i6 = TvDetailActivity.Y0;
                xv1.f(valueAnimator, TranslateLanguage.ITALIAN);
                Object animatedValue5 = valueAnimator.getAnimatedValue();
                xv1.d(animatedValue5, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) animatedValue5).intValue();
                tvDetailActivity.O0 = iIntValue;
                VerticalGridView verticalGridView = tvDetailActivity.q0;
                if (verticalGridView == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                verticalGridView.setItemAlignmentOffset(iIntValue);
                VerticalGridView verticalGridView2 = tvDetailActivity.q0;
                if (verticalGridView2 != null) {
                    verticalGridView2.post(new an4(tvDetailActivity, i2));
                    return;
                } else {
                    xv1.q("rowsView");
                    throw null;
                }
            default:
                VpnNodesView vpnNodesView = (VpnNodesView) obj;
                int i7 = VpnNodesView.q0;
                xv1.f(vpnNodesView, "this$0");
                xv1.f(valueAnimator, TranslateLanguage.ITALIAN);
                Object animatedValue6 = valueAnimator.getAnimatedValue();
                xv1.d(animatedValue6, "null cannot be cast to non-null type kotlin.Float");
                vpnNodesView.j0 = ((Float) animatedValue6).floatValue();
                float f = vpnNodesView.k0;
                if (f < 1.0f) {
                    float f2 = f + 0.025f;
                    vpnNodesView.k0 = f2 <= 1.0f ? f2 : 1.0f;
                }
                vpnNodesView.invalidate();
                return;
        }
    }
}

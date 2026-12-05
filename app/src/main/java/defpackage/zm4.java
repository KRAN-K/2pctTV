package defpackage;

import android.view.View;
import org.clipbox.player.tv.TvDetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zm4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvDetailActivity S;
    public final /* synthetic */ View T;

    public /* synthetic */ zm4(TvDetailActivity tvDetailActivity, View view, int i) {
        this.R = i;
        this.S = tvDetailActivity;
        this.T = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        View view = this.T;
        TvDetailActivity tvDetailActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvDetailActivity.Y0;
                xv1.f(tvDetailActivity, "this$0");
                xv1.f(view, "$head");
                tvDetailActivity.E(view);
                break;
            case 1:
                int i3 = TvDetailActivity.Y0;
                if (!tvDetailActivity.Q0 && view.isAttachedToWindow() && view.requestFocus()) {
                    tvDetailActivity.Q0 = true;
                    break;
                }
                break;
            default:
                int i4 = TvDetailActivity.Y0;
                xv1.f(tvDetailActivity, "this$0");
                xv1.f(view, "$h");
                TvDetailActivity.T(tvDetailActivity, view, 15);
                break;
        }
    }
}

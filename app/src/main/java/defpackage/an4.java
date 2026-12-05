package defpackage;

import android.view.View;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvDetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class an4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvDetailActivity S;

    public /* synthetic */ an4(TvDetailActivity tvDetailActivity, int i) {
        this.R = i;
        this.S = tvDetailActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewById;
        int i = this.R;
        TvDetailActivity tvDetailActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvDetailActivity.Y0;
                xv1.f(tvDetailActivity, "this$0");
                tvDetailActivity.V();
                break;
            default:
                xv1.f(tvDetailActivity, "this$0");
                View view = tvDetailActivity.x0;
                if (view != null && (viewFindViewById = view.findViewById(R.id.tvDetailPlay)) != null) {
                    viewFindViewById.requestFocus();
                    break;
                }
                break;
        }
    }
}

package defpackage;

import android.view.View;
import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.tv.TvDetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xm4 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvDetailActivity S;

    public /* synthetic */ xm4(TvDetailActivity tvDetailActivity, int i) {
        this.R = i;
        this.S = tvDetailActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.R;
        qj0 qj0Var = null;
        TvDetailActivity tvDetailActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvDetailActivity.Y0;
                xv1.f(tvDetailActivity, "this$0");
                tvDetailActivity.finish();
                break;
            case 1:
                int i3 = TvDetailActivity.Y0;
                xv1.f(tvDetailActivity, "this$0");
                tvDetailActivity.G();
                break;
            case 2:
                int i4 = TvDetailActivity.Y0;
                mo2 mo2VarI = tvDetailActivity.I();
                if (mo2VarI != null) {
                    oi1.s(tvDetailActivity, mo2VarI, null);
                    break;
                }
                break;
            default:
                int i5 = TvDetailActivity.Y0;
                TmdbDetail tmdbDetail = tvDetailActivity.C0;
                l46.c(pi5.a(tvDetailActivity), null, new le4(tvDetailActivity, tmdbDetail != null ? tmdbDetail.getMovie() : null, qj0Var, 4), 3);
                break;
        }
    }
}

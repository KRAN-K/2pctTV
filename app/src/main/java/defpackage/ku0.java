package defpackage;

import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ku0 extends u02 implements bf1 {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ DetailActivity S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku0(DetailActivity detailActivity, int i, int i2, int i3, List list) {
        super(0);
        this.S = detailActivity;
        this.T = i;
        this.U = i2;
        this.V = i3;
        this.W = list;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        String title;
        TmdbMovie movie;
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Object obj = this.W;
        int i2 = this.V;
        int i3 = this.U;
        int i4 = this.T;
        DetailActivity detailActivity = this.S;
        switch (i) {
            case 0:
                TmdbDetail tmdbDetail = detailActivity.r0;
                if (tmdbDetail == null || (movie = tmdbDetail.getMovie()) == null || (title = movie.getTitle()) == null) {
                    title = "";
                }
                String strF = sc0.f(title, " — ", ((TmdbApi$TmdbEpisode) obj).getName());
                StringBuilder sbK = sc0.k(i4, i3, "https://www.themoviedb.org/tv/", "/season/", "/episode/");
                sbK.append(i2);
                oi1.G(detailActivity, strF, sbK.toString());
                return pu4Var;
            default:
                List list = (List) obj;
                detailActivity.s0 = i4;
                detailActivity.t0 = i3;
                detailActivity.I(true);
                a5 a5Var = detailActivity.q0;
                if (a5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                a5Var.v.setText(detailActivity.getString(R.string.play_episode_fmt, Integer.valueOf(i4), Integer.valueOf(detailActivity.t0)));
                j93 j93Var = j93.a;
                j93.Y(detailActivity, i2, i4, i3);
                detailActivity.H();
                detailActivity.C(list, i2, i4);
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku0(DetailActivity detailActivity, TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode, int i, int i2, int i3) {
        super(0);
        this.S = detailActivity;
        this.W = tmdbApi$TmdbEpisode;
        this.T = i;
        this.U = i2;
        this.V = i3;
    }
}

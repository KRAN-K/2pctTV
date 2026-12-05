package defpackage;

import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.tv.TvDetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hn4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvDetailActivity S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hn4(TvDetailActivity tvDetailActivity, int i, int i2) {
        super(1);
        this.R = i2;
        this.S = tvDetailActivity;
        this.T = i;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        TvDetailActivity tvDetailActivity = this.S;
        int i2 = this.T;
        switch (i) {
            case 0:
                TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode = (TmdbApi$TmdbEpisode) obj;
                xv1.f(tmdbApi$TmdbEpisode, "ep");
                TvDetailActivity.x(tvDetailActivity, i2, tmdbApi$TmdbEpisode);
                break;
            default:
                TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode2 = (TmdbApi$TmdbEpisode) obj;
                xv1.f(tmdbApi$TmdbEpisode2, "ep");
                if (!TmdbApi$TmdbEpisode.isUpcoming$default(tmdbApi$TmdbEpisode2, null, 1, null)) {
                    tvDetailActivity.E0 = i2;
                    tvDetailActivity.F0 = tmdbApi$TmdbEpisode2.getNumber();
                    tvDetailActivity.G();
                } else {
                    int i3 = TvDetailActivity.Y0;
                    df6.m(tvDetailActivity, R.string.episode_upcoming, false);
                    TvDetailActivity.x(tvDetailActivity, i2, tmdbApi$TmdbEpisode2);
                }
                break;
        }
        return pu4Var;
    }
}

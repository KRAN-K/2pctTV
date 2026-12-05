package defpackage;

import android.content.Intent;
import android.view.View;
import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tv implements View.OnClickListener {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ zc V;

    public /* synthetic */ tv(BrowseActivity browseActivity, String str, String str2, int i) {
        this.V = browseActivity;
        this.T = str;
        this.U = str2;
        this.S = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String stringExtra;
        String stringExtra2;
        String year;
        TmdbMovie movie;
        TmdbMovie movie2;
        TmdbMovie movie3;
        TmdbMovie movie4;
        TmdbMovie movie5;
        String title;
        TmdbMovie movie6;
        int i = this.R;
        String str = this.U;
        int i2 = this.S;
        zc zcVar = this.V;
        switch (i) {
            case 0:
                BrowseActivity browseActivity = (BrowseActivity) zcVar;
                int i3 = BrowseActivity.p1;
                String str2 = this.T;
                xv1.f(str2, "$tileKind");
                xv1.f(str, "$name");
                Intent intent = new Intent(browseActivity, (Class<?>) CategoryActivity.class);
                intent.putExtra("kind", str2);
                intent.putExtra("title", str);
                intent.putExtra("genre_id", i2);
                String str3 = browseActivity.W0;
                String str4 = "movies";
                if (!xv1.a(str3, "movies")) {
                    str4 = "tv";
                    if (!xv1.a(str3, "tv")) {
                        str4 = null;
                    }
                }
                if (str4 != null) {
                    intent.putExtra("side", str4);
                }
                pa.f(browseActivity, intent);
                break;
            default:
                DetailActivity detailActivity = (DetailActivity) zcVar;
                int i4 = DetailActivity.P0;
                TmdbDetail tmdbDetail = detailActivity.r0;
                int id = (tmdbDetail == null || (movie6 = tmdbDetail.getMovie()) == null) ? i2 : movie6.getId();
                String str5 = (tmdbDetail == null || (movie5 = tmdbDetail.getMovie()) == null || (title = movie5.getTitle()) == null) ? str : title;
                if (tmdbDetail == null || (movie4 = tmdbDetail.getMovie()) == null || (stringExtra = movie4.getPosterPath()) == null) {
                    stringExtra = detailActivity.getIntent().getStringExtra("backdrop");
                }
                String str6 = stringExtra;
                if (tmdbDetail == null || (movie3 = tmdbDetail.getMovie()) == null || (stringExtra2 = movie3.getBackdropPath()) == null) {
                    stringExtra2 = detailActivity.getIntent().getStringExtra("backdrop");
                }
                String str7 = stringExtra2;
                if (tmdbDetail == null || (movie2 = tmdbDetail.getMovie()) == null || (year = movie2.getYear()) == null) {
                    year = "";
                }
                String str8 = year;
                double voteAverage = (tmdbDetail == null || (movie = tmdbDetail.getMovie()) == null) ? 0.0d : movie.getVoteAverage();
                String str9 = this.T;
                mo2 mo2Var = new mo2(id, str9, str5, str6, str7, str8, voteAverage);
                if (!cw4.a(detailActivity).isEmpty()) {
                    w16.e(detailActivity, mo2Var, new ou0(detailActivity, i2, str9, 0));
                } else {
                    oo2 oo2Var = oo2.a;
                    oo2.i(detailActivity, mo2Var);
                    detailActivity.L(i2, str9);
                }
                break;
        }
    }

    public /* synthetic */ tv(DetailActivity detailActivity, int i, String str, String str2) {
        this.V = detailActivity;
        this.S = i;
        this.T = str;
        this.U = str2;
    }
}

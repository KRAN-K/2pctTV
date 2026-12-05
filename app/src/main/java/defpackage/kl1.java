package defpackage;

import android.content.Intent;
import com.google.mlkit.nl.translate.TranslateLanguage;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.HistoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kl1 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ HistoryActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kl1(HistoryActivity historyActivity, int i) {
        super(1);
        this.R = i;
        this.S = historyActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        HistoryActivity historyActivity = this.S;
        switch (i) {
            case 0:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, "movie");
                l46.c(pi5.a(historyActivity), jw0.b, new tw(tmdbMovie, null, 2), 2);
                Intent intent = new Intent(historyActivity, (Class<?>) DetailActivity.class);
                intent.putExtra(TranslateLanguage.INDONESIAN, tmdbMovie.getId());
                intent.putExtra("type", tmdbMovie.getMediaType());
                intent.putExtra("title", tmdbMovie.getTitle());
                String backdropUrl = tmdbMovie.getBackdropUrl();
                if (backdropUrl == null) {
                    backdropUrl = tmdbMovie.getPosterUrl();
                }
                intent.putExtra("backdrop", backdropUrl);
                intent.putExtra("poster", tmdbMovie.getPosterUrl());
                pa.f(historyActivity, intent);
                return pu4.a;
            default:
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                xv1.f(tmdbMovie2, TranslateLanguage.ITALIAN);
                int id = tmdbMovie2.getId();
                String mediaType = tmdbMovie2.getMediaType();
                j93 j93Var = j93.a;
                return id + "_" + mediaType + "_" + j93.u0(historyActivity, tmdbMovie2.getId());
        }
    }
}

package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q60 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Set S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q60(int i, Set set) {
        super(1);
        this.R = i;
        this.S = set;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(this.S.contains(tmdbMovie.getId() + "_" + tmdbMovie.getMediaType()));
            case 1:
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                xv1.f(tmdbMovie2, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(this.S.contains(tmdbMovie2.getId() + "_" + tmdbMovie2.getMediaType()));
            case 2:
                String strQ = (String) obj;
                xv1.f(strQ, "line0");
                if (k24.u(strQ, "#EXT-X-STREAM-INF:", false)) {
                    Set<String> set = this.S;
                    if (!set.isEmpty()) {
                        for (String str : set) {
                            strQ = k24.q(k24.q(strQ, cd2.p(",SUBTITLES=\"", str, "\""), "", false), cd2.p("SUBTITLES=\"", str, "\","), "", false);
                        }
                    }
                }
                if (!k24.u(strQ, "#EXT-X-STREAM-INF:", false) || c24.w(strQ, "BANDWIDTH=", true)) {
                    return strQ;
                }
                String strSubstring = strQ.substring(18);
                xv1.e(strSubstring, "substring(...)");
                return "#EXT-X-STREAM-INF:BANDWIDTH=2000000,".concat(strSubstring);
            default:
                pg3 pg3Var = (pg3) obj;
                xv1.f(pg3Var, "a");
                double voteAverage = pg3Var.b * 2.0d;
                TmdbMovie tmdbMovie3 = pg3Var.a;
                List<Integer> genreIds = tmdbMovie3.getGenreIds();
                if (genreIds == null || !genreIds.isEmpty()) {
                    Iterator<T> it = genreIds.iterator();
                    while (it.hasNext()) {
                        if (this.S.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                            voteAverage += 1.2d;
                        }
                    }
                }
                if (tmdbMovie3.getVoteCount() >= 150) {
                    voteAverage += tmdbMovie3.getVoteAverage() / 10.0d;
                }
                return new qw2(pg3Var, Double.valueOf(voteAverage));
        }
    }
}

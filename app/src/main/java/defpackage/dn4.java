package defpackage;

import android.view.View;
import com.google.mlkit.nl.translate.TranslateLanguage;
import org.clipbox.player.api.CastMember;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvDetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dn4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvDetailActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dn4(TvDetailActivity tvDetailActivity, int i) {
        super(1);
        this.R = i;
        this.S = tvDetailActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, TranslateLanguage.ITALIAN);
                TvDetailActivity.y(this.S, tmdbMovie);
                break;
            case 1:
                CastMember castMember = (CastMember) obj;
                xv1.f(castMember, "member");
                TvDetailActivity tvDetailActivity = this.S;
                c6.b(tvDetailActivity, castMember, new dn4(tvDetailActivity, 0));
                break;
            case 2:
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                xv1.f(tmdbMovie2, "m");
                TvDetailActivity tvDetailActivity2 = this.S;
                v01.z(tvDetailActivity2, tmdbMovie2, false, new en4(tvDetailActivity2, 0), 60);
                break;
            case 3:
                TmdbMovie tmdbMovie3 = (TmdbMovie) obj;
                xv1.f(tmdbMovie3, TranslateLanguage.ITALIAN);
                TvDetailActivity.y(this.S, tmdbMovie3);
                break;
            default:
                View view = (View) obj;
                xv1.f(view, TranslateLanguage.ITALIAN);
                TvDetailActivity.w(this.S, view);
                break;
        }
        return pu4.a;
    }
}

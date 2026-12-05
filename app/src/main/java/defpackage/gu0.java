package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import org.clipbox.player.api.CastMember;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gu0 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ DetailActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gu0(DetailActivity detailActivity, int i) {
        super(1);
        this.R = i;
        this.S = detailActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        DetailActivity detailActivity = this.S;
        switch (i) {
            case 0:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, TranslateLanguage.ITALIAN);
                DetailActivity.w(detailActivity, tmdbMovie);
                break;
            case 1:
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                xv1.f(tmdbMovie2, TranslateLanguage.ITALIAN);
                DetailActivity.w(detailActivity, tmdbMovie2);
                break;
            default:
                CastMember castMember = (CastMember) obj;
                xv1.f(castMember, "member");
                int i2 = DetailActivity.P0;
                c6.b(detailActivity, castMember, new gu0(detailActivity, 1));
                break;
        }
        return pu4Var;
    }
}

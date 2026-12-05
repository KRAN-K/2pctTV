package defpackage;

import android.content.Intent;
import androidx.viewpager2.widget.ViewPager2;
import com.google.mlkit.nl.translate.TranslateLanguage;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.MyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qo2 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ MyListActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qo2(MyListActivity myListActivity, int i) {
        super(1);
        this.R = i;
        this.S = myListActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        qj0 qj0Var = null;
        pu4 pu4Var = pu4.a;
        MyListActivity myListActivity = this.S;
        switch (i) {
            case 0:
                ((Number) obj).intValue();
                int i2 = MyListActivity.G0;
                myListActivity.D();
                return pu4Var;
            case 1:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, "movie");
                l46.c(pi5.a(myListActivity), jw0.b, new tw(tmdbMovie, qj0Var, 3), 2);
                Intent intent = new Intent(myListActivity, (Class<?>) DetailActivity.class);
                intent.putExtra(TranslateLanguage.INDONESIAN, tmdbMovie.getId());
                intent.putExtra("type", tmdbMovie.getMediaType());
                intent.putExtra("title", tmdbMovie.getTitle());
                String backdropUrl = tmdbMovie.getBackdropUrl();
                if (backdropUrl == null) {
                    backdropUrl = tmdbMovie.getPosterUrl();
                }
                intent.putExtra("backdrop", backdropUrl);
                intent.putExtra("poster", tmdbMovie.getPosterUrl());
                pa.f(myListActivity, intent);
                return pu4Var;
            case 2:
                ((Number) obj).intValue();
                int i3 = MyListActivity.G0;
                myListActivity.D();
                ViewPager2 viewPager2 = myListActivity.q0;
                if (viewPager2 != null) {
                    viewPager2.post(new yo2(myListActivity, 2));
                    return pu4Var;
                }
                xv1.q("viewPager");
                throw null;
            default:
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                xv1.f(tmdbMovie2, TranslateLanguage.ITALIAN);
                int id = tmdbMovie2.getId();
                String mediaType = tmdbMovie2.getMediaType();
                j93 j93Var = j93.a;
                return id + "_" + mediaType + "_" + j93.u0(myListActivity, tmdbMovie2.getId());
        }
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.leanback.widget.VerticalGridView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.g;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.tv.TvMyListActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class g53 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ KeyEvent.Callback S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g53(zc zcVar, int i, Object obj, Object obj2, int i2) {
        super(0);
        this.R = i2;
        this.S = zcVar;
        this.T = i;
        this.U = obj;
        this.V = obj2;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        String title;
        String year;
        View viewFindViewById;
        View view;
        View viewFindViewById2;
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Object obj = this.V;
        Object obj2 = this.U;
        int i2 = this.T;
        KeyEvent.Callback callback = this.S;
        switch (i) {
            case 0:
                ((PlayerActivity) callback).M6 = true;
                g71 g71Var = (g71) ((ExoPlayer) obj2);
                qs0 qs0Var = (qs0) g71Var.G0();
                qs0Var.getClass();
                ps0 ps0Var = new ps0(qs0Var);
                ps0Var.j(new fj4(((lj4) obj).b, i2));
                g71Var.O(new qs0(ps0Var));
                return pu4Var;
            case 1:
                PlayerActivity playerActivity = (PlayerActivity) callback;
                wh3 wh3Var = (wh3) obj2;
                TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode = (TmdbApi$TmdbEpisode) obj;
                StringBuilder sb = new StringBuilder();
                MovieInfo movieInfo = playerActivity.c3;
                if (movieInfo == null || (title = movieInfo.getTitle()) == null) {
                    title = playerActivity.S1;
                }
                sb.append(title);
                MovieInfo movieInfo2 = playerActivity.c3;
                if (movieInfo2 != null && (year = movieInfo2.getYear()) != null) {
                    sb.append(" (" + year + ")");
                }
                int i3 = wh3Var.R;
                int number = tmdbApi$TmdbEpisode.getNumber();
                String name = tmdbApi$TmdbEpisode.getName();
                StringBuilder sbK = sc0.k(i3, number, " S", " • E", " — ");
                sbK.append(name);
                sb.append(sbK.toString());
                String string = sb.toString();
                xv1.e(string, "toString(...)");
                int i4 = wh3Var.R;
                int number2 = tmdbApi$TmdbEpisode.getNumber();
                StringBuilder sbK2 = sc0.k(i2, i4, "https://www.themoviedb.org/tv/", "/season/", "/episode/");
                sbK2.append(number2);
                oi1.G(playerActivity, string, sbK2.toString());
                return pu4Var;
            case 2:
                VerticalGridView verticalGridView = (VerticalGridView) obj;
                if (((View) callback).getParent() == ((ViewGroup) obj2)) {
                    g gVarI = verticalGridView.I(i2);
                    if (gVarI == null || (view = gVarI.itemView) == null || (viewFindViewById2 = view.findViewById(R.id.tvCell)) == null) {
                        View childAt = verticalGridView.getChildAt(0);
                        if (childAt != null && (viewFindViewById = childAt.findViewById(R.id.tvCell)) != null) {
                            viewFindViewById.requestFocus();
                        }
                    } else {
                        viewFindViewById2.requestFocus();
                    }
                }
                return pu4Var;
            default:
                CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                TvMyListActivity tvMyListActivity = (TvMyListActivity) callback;
                TmdbMovie tmdbMovie = (TmdbMovie) obj2;
                cw4.g(tvMyListActivity, i2, cu3.h(tmdbMovie.getId() + "_" + (xv1.a(tmdbMovie.getMediaType(), "tv") ? "tv" : "movie")));
                String string2 = tvMyListActivity.getString(R.string.lists_removed_fmt, (String) obj);
                xv1.e(string2, "getString(...)");
                df6.n(tvMyListActivity, string2, false);
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g53(KeyEvent.Callback callback, Object obj, Object obj2, int i, int i2) {
        super(0);
        this.R = i2;
        this.S = callback;
        this.U = obj;
        this.V = obj2;
        this.T = i;
    }
}

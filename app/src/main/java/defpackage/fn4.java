package defpackage;

import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import java.util.WeakHashMap;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvDetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fn4 extends u02 implements df1 {
    public final /* synthetic */ TvDetailActivity R;
    public final /* synthetic */ TmdbApi$TmdbEpisode S;
    public final /* synthetic */ int T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn4(TvDetailActivity tvDetailActivity, TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode, int i, boolean z) {
        super(1);
        this.R = tvDetailActivity;
        this.S = tmdbApi$TmdbEpisode;
        this.T = i;
        this.U = z;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        String title;
        TmdbMovie movie;
        int iIntValue = ((Number) obj).intValue();
        int i = 1;
        TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode = this.S;
        TvDetailActivity tvDetailActivity = this.R;
        if (iIntValue != 0) {
            int i2 = this.T;
            if (iIntValue == 1) {
                j93 j93Var = j93.a;
                int i3 = tvDetailActivity.y0;
                int number = tmdbApi$TmdbEpisode.getNumber();
                boolean z = this.U;
                j93.X(tvDetailActivity, i3, i2, number, !z);
                ln4 ln4Var = (ln4) ic0.W(tvDetailActivity.H0, tvDetailActivity.v0);
                if (ln4Var != null) {
                    c cVar = ln4Var.b;
                    cVar.notifyItemRangeChanged(0, cVar.getItemCount());
                }
                df6.m(tvDetailActivity, z ? R.string.episode_mark_unwatched : R.string.episode_mark_watched, false);
            } else if (iIntValue == 2) {
                TmdbDetail tmdbDetail = tvDetailActivity.C0;
                if (tmdbDetail == null || (movie = tmdbDetail.getMovie()) == null || (title = movie.getTitle()) == null) {
                    title = tvDetailActivity.A0;
                }
                String strF = sc0.f(title, " — ", tmdbApi$TmdbEpisode.getName());
                int i4 = tvDetailActivity.y0;
                int number2 = tmdbApi$TmdbEpisode.getNumber();
                StringBuilder sbK = sc0.k(i4, i2, "https://www.themoviedb.org/tv/", "/season/", "/episode/");
                sbK.append(number2);
                oi1.G(tvDetailActivity, strF, sbK.toString());
            }
        } else {
            String string = tvDetailActivity.getString(R.string.tv_episode_title_fmt, Integer.valueOf(tmdbApi$TmdbEpisode.getNumber()), tmdbApi$TmdbEpisode.getName());
            xv1.e(string, "getString(...)");
            String overview = tmdbApi$TmdbEpisode.getOverview();
            if (overview == null) {
                overview = tvDetailActivity.getString(R.string.episode_no_overview);
                xv1.e(overview, "getString(...)");
            } else {
                if (c24.J(overview)) {
                    overview = null;
                }
                if (overview == null) {
                    overview = tvDetailActivity.getString(R.string.episode_no_overview);
                    xv1.e(overview, "getString(...)");
                }
            }
            final ViewGroup viewGroup = (ViewGroup) tvDetailActivity.findViewById(android.R.id.content);
            if (viewGroup != null) {
                View currentFocus = tvDetailActivity.getCurrentFocus();
                if (currentFocus == null) {
                    WeakHashMap weakHashMap = cm4.a;
                    currentFocus = cm4.a(tvDetailActivity);
                }
                final View view = currentFocus;
                final View viewInflate = LayoutInflater.from(tvDetailActivity).inflate(R.layout.tv_text_overlay, viewGroup, false);
                ((TextView) viewInflate.findViewById(R.id.tvOverlayTitle)).setText(string);
                ((TextView) viewInflate.findViewById(R.id.tvOverlayBody)).setText(overview);
                View viewFindViewById = viewInflate.findViewById(R.id.tvCell);
                final vm4 vm4Var = new vm4(viewGroup, viewInflate, view, i);
                hu2 hu2VarI = tvDetailActivity.i();
                hu2VarI.getClass();
                hu2VarI.b(vm4Var);
                final long jUptimeMillis = SystemClock.uptimeMillis();
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: ss4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        if (SystemClock.uptimeMillis() - jUptimeMillis < 250) {
                            return;
                        }
                        vm4Var.b();
                        View view3 = viewInflate;
                        ha6.e(view3);
                        View view4 = view;
                        if (view4 == null || !view4.isAttachedToWindow()) {
                            view4 = null;
                        }
                        if (view4 != null && !view4.requestFocus()) {
                            view4.post(new w5(25, view4));
                        }
                        oa6.a(view3, new tm4(4, view3, viewGroup));
                    }
                });
                xn4.b(viewFindViewById, 28.0f, false, 8);
                viewGroup.addView(viewInflate);
                ha6.i(viewGroup, viewInflate);
                viewFindViewById.requestFocus();
                oa6.c(viewInflate, new qp4(viewInflate, viewGroup, viewFindViewById, 2));
            }
        }
        return pu4.a;
    }
}

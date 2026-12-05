package defpackage;

import android.view.View;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qa implements View.OnLongClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ qa(int i, df1 df1Var, Object obj) {
        this.R = i;
        this.S = df1Var;
        this.T = obj;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [bf1, u02] */
    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.R) {
            case 0:
                View view2 = (View) this.S;
                ?? r0 = (u02) this.T;
                xv1.f(view2, "$this_setOnFastLongClickListener");
                view2.performHapticFeedback(0);
                r0.invoke();
                break;
            case 1:
                df1 df1Var = (df1) this.S;
                TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode = (TmdbApi$TmdbEpisode) this.T;
                xv1.f(df1Var, "$handler");
                xv1.f(tmdbApi$TmdbEpisode, "$e");
                view.performHapticFeedback(0);
                df1Var.invoke(tmdbApi$TmdbEpisode);
                break;
            default:
                df1 df1Var2 = (df1) this.S;
                TmdbMovie tmdbMovie = (TmdbMovie) this.T;
                xv1.f(df1Var2, "$handler");
                xv1.f(tmdbMovie, "$m");
                df1Var2.invoke(tmdbMovie);
                break;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qa(View view, bf1 bf1Var) {
        this.R = 0;
        this.S = view;
        this.T = (u02) bf1Var;
    }
}

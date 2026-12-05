package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qn4 extends c {
    public static final nj0 g;
    public final int a;
    public final int b;
    public final List c;
    public final df1 d;
    public final boolean e;
    public final u02 f;

    static {
        yr0 yr0Var = jw0.a;
        g = e86.a(r72.a.V);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qn4(int i, int i2, List list, hn4 hn4Var, boolean z, df1 df1Var) {
        xv1.f(list, "episodes");
        this.a = i;
        this.b = i2;
        this.c = list;
        this.d = hn4Var;
        this.e = z;
        this.f = (u02) df1Var;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        List list = this.c;
        if (list.isEmpty()) {
            return 1;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        List list = this.c;
        boolean zIsEmpty = list.isEmpty();
        boolean z = this.e;
        if (!zIsEmpty || z) {
            return (list.isEmpty() && z) ? 2 : 0;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode;
        TextView textView;
        ProgressBar progressBar;
        ImageView imageView;
        View view;
        on4 on4Var = (on4) gVar;
        xv1.f(on4Var, "h");
        if (getItemViewType(i) == 0 && (tmdbApi$TmdbEpisode = (TmdbApi$TmdbEpisode) ic0.W(i, this.c)) != null) {
            Context context = on4Var.itemView.getContext();
            TextView textView2 = on4Var.c;
            if (textView2 == null || (textView = on4Var.d) == null || (progressBar = on4Var.e) == null || (imageView = on4Var.b) == null || (view = on4Var.a) == null) {
                return;
            }
            textView2.setText(context.getString(R.string.tv_episode_title_fmt, Integer.valueOf(tmdbApi$TmdbEpisode.getNumber()), tmdbApi$TmdbEpisode.getName()));
            String strPrettyDate = tmdbApi$TmdbEpisode.prettyDate();
            int runtime = tmdbApi$TmdbEpisode.getRuntime();
            Integer numValueOf = Integer.valueOf(runtime);
            if (runtime <= 0) {
                numValueOf = null;
            }
            textView.setText(ic0.a0(yg.v(new String[]{strPrettyDate, numValueOf != null ? context.getString(R.string.tv_minutes_fmt, Integer.valueOf(numValueOf.intValue())) : null}), "  •  ", null, null, null, 62));
            CharSequence text = textView.getText();
            xv1.e(text, "getText(...)");
            textView.setVisibility(c24.J(text) ? 8 : 0);
            j93 j93Var = j93.a;
            int number = tmdbApi$TmdbEpisode.getNumber();
            int i2 = this.a;
            int i3 = this.b;
            boolean zY = j93.y(context, i2, i3, number);
            float fU = j93.u(context, i2, i3, tmdbApi$TmdbEpisode.getNumber(), tmdbApi$TmdbEpisode.getRuntime());
            progressBar.setProgress(zY ? 1000 : (int) (1000 * fU));
            progressBar.setVisibility((zY || fU > 0.0f) ? 0 : 8);
            View view2 = on4Var.f;
            if (view2 != null) {
                view2.setVisibility(zY ? 0 : 8);
            }
            tz3 tz3Var = on4Var.g;
            if (tz3Var != null) {
                tz3Var.d(null);
            }
            imageView.setImageDrawable(null);
            imageView.setAlpha(0.0f);
            String strStillUrl = tmdbApi$TmdbEpisode.stillUrl(context.getResources().getDimensionPixelSize(R.dimen.tv_episode_width));
            imageView.setTag(strStillUrl);
            if (strStillUrl != null) {
                on4Var.g = l46.c(g, null, new pn4(strStillUrl, imageView, zY, this, null), 3);
            }
            view.setOnClickListener(new v5(this, tmdbApi$TmdbEpisode, 25));
            df1 df1Var = this.d;
            view.setOnLongClickListener(df1Var != null ? new qa(1, df1Var, tmdbApi$TmdbEpisode) : null);
            view.setLongClickable(df1Var != null);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "parent");
        if (i == 1) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.tv_rail_busy, viewGroup, false);
            xv1.e(viewInflate, "inflate(...)");
            return new on4(viewInflate);
        }
        if (i != 2) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.tv_episode_cell, viewGroup, false);
            xv1.c(viewInflate2);
            on4 on4Var = new on4(viewInflate2);
            View view = on4Var.a;
            if (view != null) {
                xn4.b(view, 12.0f, true, 8);
            }
            return on4Var;
        }
        float f = viewGroup.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(viewGroup.getContext());
        textView.setText(R.string.episode_upcoming);
        textView.setTextSize(16.0f);
        textView.setTextColor(hj0.a(textView.getContext(), R.color.tv_text_secondary));
        textView.setGravity(8388659);
        textView.setFocusable(false);
        textView.setPadding((int) (20 * f), (int) (6 * f), (int) (24 * f), 0);
        textView.setLayoutParams(new dh3(-2, -1));
        return new on4(textView);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(g gVar) {
        on4 on4Var = (on4) gVar;
        xv1.f(on4Var, "h");
        tz3 tz3Var = on4Var.g;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
    }
}

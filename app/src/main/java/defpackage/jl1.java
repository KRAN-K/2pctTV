package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.HistoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jl1 extends c {
    public final List a;
    public final /* synthetic */ HistoryActivity b;

    public jl1(HistoryActivity historyActivity, List list) {
        xv1.f(list, "items");
        this.b = historyActivity;
        this.a = list;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        il1 il1Var = (il1) gVar;
        xv1.f(il1Var, "holder");
        ImageView imageView = il1Var.i;
        ImageView imageView2 = il1Var.h;
        FrameLayout frameLayout = il1Var.f;
        View view = il1Var.a;
        ImageView imageView3 = il1Var.e;
        TmdbMovie tmdbMovie = (TmdbMovie) this.a.get(i);
        w56.c(il1Var.g, tmdbMovie.getId());
        tz3 tz3Var = il1Var.j;
        qj0 qj0Var = null;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        il1Var.b.setText(tmdbMovie.getTitle());
        StringBuilder sb = new StringBuilder();
        if (!c24.J(tmdbMovie.getYear())) {
            sb.append(tmdbMovie.getYear());
        }
        boolean zA = xv1.a(tmdbMovie.getMediaType(), "tv");
        HistoryActivity historyActivity = this.b;
        if (zA) {
            if (sb.length() > 0) {
                sb.append("  •  ");
            }
            sb.append(historyActivity.getString(R.string.media_type_series));
        } else if (xv1.a(tmdbMovie.getMediaType(), "movie")) {
            if (sb.length() > 0) {
                sb.append("  •  ");
            }
            sb.append(historyActivity.getString(R.string.media_type_movie));
        }
        if (tmdbMovie.getVoteAverage() > 0.0d) {
            if (sb.length() > 0) {
                sb.append("  •  ");
            }
            sb.append("★ ".concat(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(tmdbMovie.getVoteAverage())}, 1))));
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        il1Var.c.setText(string);
        il1Var.d.setVisibility(8);
        String strL = t00.l(tmdbMovie.getId(), "_", tmdbMovie.getMediaType());
        if (historyActivity.x0) {
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
            frameLayout.setVisibility(0);
            ImageView imageView4 = (ImageView) frameLayout.findViewById(R.id.resCheckIcon);
            if (historyActivity.y0.contains(strL)) {
                imageView4.setImageResource(R.drawable.ic_check);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(hj0.a(view.getContext(), R.color.clipbox_red));
                imageView4.setBackground(gradientDrawable);
                view.setAlpha(1.0f);
            } else {
                imageView4.setImageDrawable(null);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(1);
                gradientDrawable2.setStroke((int) (2 * view.getResources().getDisplayMetrics().density), -1);
                imageView4.setBackground(gradientDrawable2);
                view.setAlpha(0.6f);
            }
        } else {
            imageView2.setVisibility(0);
            imageView.setVisibility(0);
            frameLayout.setVisibility(8);
            view.setAlpha(1.0f);
        }
        imageView3.animate().cancel();
        imageView3.setAlpha(1.0f);
        imageView3.setScaleX(1.0f);
        imageView3.setScaleY(1.0f);
        imageView3.setImageResource(R.drawable.shimmer_placeholder);
        Drawable drawable = imageView3.getDrawable();
        AnimationDrawable animationDrawable = drawable instanceof AnimationDrawable ? (AnimationDrawable) drawable : null;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
        String posterUrl = tmdbMovie.getPosterUrl();
        if (posterUrl == null) {
            imageView3.setImageDrawable(null);
            return;
        }
        x83 x83Var = x83.a;
        Bitmap bitmapB = x83.b(posterUrl);
        if (bitmapB != null) {
            imageView3.setImageBitmap(bitmapB);
            return;
        }
        imageView3.setTag(posterUrl);
        imageView3.setAlpha(0.0f);
        yr0 yr0Var = jw0.a;
        il1Var.j = l46.c(e86.a(r72.a), null, new rq(10, qj0Var, il1Var, posterUrl), 3);
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_list_compact, viewGroup, false);
        boolean z = xn4.a;
        xv1.c(viewInflate);
        xn4.b(viewInflate, 6.0f, false, 8);
        return new il1(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(g gVar) {
        il1 il1Var = (il1) gVar;
        xv1.f(il1Var, "holder");
        tz3 tz3Var = il1Var.j;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        il1Var.j = null;
    }
}

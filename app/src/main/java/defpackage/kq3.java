package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kq3 extends c {
    public static final v83 d = new v83(12288, 1);
    public final List a;
    public final oq3 b;
    public boolean c;

    public kq3(ArrayList arrayList, oq3 oq3Var) {
        xv1.f(arrayList, "items");
        this.a = arrayList;
        this.b = oq3Var;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        return this.c ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        jq3 jq3Var = (jq3) gVar;
        xv1.f(jq3Var, "h");
        TextView textView = jq3Var.f;
        TextView textView2 = jq3Var.e;
        ImageView imageView = jq3Var.a;
        TmdbMovie tmdbMovie = (TmdbMovie) this.a.get(i);
        jq3Var.b.setText(tmdbMovie.getTitle());
        Context context = jq3Var.itemView.getContext();
        View view = jq3Var.d;
        double d2 = 0.0d;
        if (view != null) {
            j93 j93Var = j93.a;
            xv1.c(context);
            boolean z = j93.v(context).getBoolean("show_poster_meta", true);
            if (textView2 != null) {
                textView2.setText(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(tmdbMovie.getVoteAverage())}, 1)));
            }
            if (textView2 == null) {
                d2 = 0.0d;
            } else {
                textView2.setVisibility((!z || tmdbMovie.getVoteAverage() <= 0.0d) ? 8 : 0);
            }
            if (textView != null) {
                textView.setText(tmdbMovie.getYear());
            }
            if (textView != null) {
                textView.setVisibility((!z || c24.J(tmdbMovie.getYear())) ? 8 : 0);
            }
            ProgressBar progressBar = jq3Var.g;
            if (progressBar != null) {
                w56.c(progressBar, tmdbMovie.getId());
                w56.b(view, progressBar, 4.0f);
            }
            View view2 = jq3Var.h;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        } else {
            d2 = 0.0d;
        }
        StringBuilder sb = new StringBuilder();
        if (!c24.J(tmdbMovie.getYear())) {
            sb.append(tmdbMovie.getYear());
        }
        if (xv1.a(tmdbMovie.getMediaType(), "tv")) {
            if (sb.length() > 0) {
                sb.append("  •  ");
            }
            sb.append(context.getString(R.string.media_type_series));
        } else if (xv1.a(tmdbMovie.getMediaType(), "movie")) {
            if (sb.length() > 0) {
                sb.append("  •  ");
            }
            sb.append(context.getString(R.string.media_type_movie));
        }
        if (tmdbMovie.getVoteAverage() > d2) {
            if (sb.length() > 0) {
                sb.append("  •  ");
            }
            sb.append("★ ".concat(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(tmdbMovie.getVoteAverage())}, 1))));
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        TextView textView3 = jq3Var.c;
        if (textView3 != null) {
            textView3.setText(string);
        }
        imageView.setImageResource(R.drawable.shimmer_placeholder);
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).start();
        }
        jq3Var.itemView.setOnClickListener(new m60(context, (g) jq3Var, (c) this, tmdbMovie, 5));
        f74 f74Var = pa.a;
        View view3 = jq3Var.itemView;
        xv1.e(view3, "itemView");
        e26.d(view3, new m3(jq3Var, context, tmdbMovie, 16));
        String posterUrl = tmdbMovie.getPosterUrl();
        if (posterUrl == null) {
            return;
        }
        Bitmap bitmap = (Bitmap) d.get(posterUrl);
        if (bitmap == null) {
            imageView.setTag(posterUrl);
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
            Object context2 = jq3Var.itemView.getContext();
            qj0 qj0Var = null;
            d32 d32Var = context2 instanceof d32 ? (d32) context2 : null;
            if (d32Var != null) {
                l46.c(pi5.a(d32Var), null, new rq(posterUrl, jq3Var, qj0Var, 27), 3);
                return;
            }
            return;
        }
        imageView.setImageBitmap(bitmap);
        if (xv1.a(imageView.getTag(), posterUrl)) {
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
            return;
        }
        imageView.setTag(posterUrl);
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.05f);
        imageView.setScaleY(1.05f);
        ViewPropertyAnimator viewPropertyAnimatorScaleY = imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f);
        xv1.e(viewPropertyAnimatorScaleY, "scaleY(...)");
        ViewPropertyAnimator startDelay = viewPropertyAnimatorScaleY.setStartDelay(pa.b(((long) Math.min(i, 6)) * 20));
        xv1.e(startDelay, "setStartDelay(...)");
        e26.a(startDelay, 300L).setInterpolator(new DecelerateInterpolator()).start();
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "p");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i == 1 ? R.layout.item_grid_movie : R.layout.item_search_result, viewGroup, false);
        xv1.e(viewInflate, "inflate(...)");
        jq3 jq3Var = new jq3(viewInflate);
        boolean z = xn4.a;
        View view = jq3Var.itemView;
        xv1.e(view, "itemView");
        xn4.b(view, 0.0f, false, 8);
        return jq3Var;
    }
}

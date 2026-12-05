package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
public final class p60 extends c {
    public final List a;
    public final v60 b;
    public final w60 c;
    public final v60 d;
    public final v60 e;
    public final boolean f;
    public final v60 g;

    public p60(ArrayList arrayList, v60 v60Var, w60 w60Var, v60 v60Var2, v60 v60Var3, boolean z, v60 v60Var4) {
        xv1.f(arrayList, "items");
        this.a = arrayList;
        this.b = v60Var;
        this.c = w60Var;
        this.d = v60Var2;
        this.e = v60Var3;
        this.f = z;
        this.g = v60Var4;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        TmdbMovie tmdbMovie = (TmdbMovie) this.a.get(i);
        return tmdbMovie.getId() == -1 ? ((long) i) - Long.MIN_VALUE : (((long) tmdbMovie.getId()) * ((long) 31)) + (xv1.a(tmdbMovie.getMediaType(), "tv") ? 1L : 0L);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        n60 n60Var = (n60) gVar;
        xv1.f(n60Var, "h");
        ImageView imageView = n60Var.i;
        View view = n60Var.h;
        TextView textView = n60Var.f;
        TextView textView2 = n60Var.e;
        ImageView imageView2 = n60Var.c;
        TmdbMovie tmdbMovie = (TmdbMovie) this.a.get(i);
        ProgressBar progressBar = n60Var.a;
        w56.c(progressBar, tmdbMovie.getId());
        w56.b(n60Var.b, progressBar, 4.0f);
        int i2 = 8;
        if (((Boolean) this.c.invoke()).booleanValue()) {
            if (view != null) {
                view.setVisibility(0);
            }
            boolean zBooleanValue = ((Boolean) this.d.invoke(tmdbMovie)).booleanValue();
            if (imageView != null) {
                imageView.setImageResource(zBooleanValue ? R.drawable.ic_check : 0);
            }
            if (imageView != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(zBooleanValue ? hj0.a(n60Var.itemView.getContext(), R.color.clipbox_red) : Color.parseColor("#66000000"));
                imageView.setBackground(gradientDrawable);
            }
            n60Var.itemView.setAlpha(zBooleanValue ? 1.0f : 0.7f);
        } else {
            if (view != null) {
                view.setVisibility(8);
            }
            n60Var.itemView.setAlpha(1.0f);
        }
        n60Var.d.setText(tmdbMovie.getTitle());
        Context context = n60Var.itemView.getContext();
        j93 j93Var = j93.a;
        xv1.c(context);
        boolean z = j93.v(context).getBoolean("show_poster_meta", true);
        if (z && tmdbMovie.getVoteAverage() > 0.0d) {
            if (textView2 != null) {
                textView2.setText(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(tmdbMovie.getVoteAverage())}, 1)));
            }
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        } else if (textView2 != null) {
            textView2.setVisibility(8);
        }
        if (z && !c24.J(tmdbMovie.getYear())) {
            if (textView != null) {
                textView.setText(tmdbMovie.getYear());
            }
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        View view2 = n60Var.g;
        if (view2 != null) {
            if ((textView2 != null && textView2.getVisibility() == 0) || (textView != null && textView.getVisibility() == 0)) {
                i2 = 0;
            }
            view2.setVisibility(i2);
        }
        tz3 tz3Var = n60Var.j;
        tz3 tz3Var2 = null;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        imageView2.animate().cancel();
        imageView2.setAlpha(1.0f);
        imageView2.setScaleX(1.0f);
        imageView2.setScaleY(1.0f);
        imageView2.setImageResource(R.drawable.shimmer_placeholder);
        Drawable drawable = imageView2.getDrawable();
        AnimationDrawable animationDrawable = drawable instanceof AnimationDrawable ? (AnimationDrawable) drawable : null;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
        n60Var.itemView.setOnClickListener(new m60(this, tmdbMovie, context, n60Var, 0));
        f74 f74Var = pa.a;
        View view3 = n60Var.itemView;
        xv1.e(view3, "itemView");
        e26.d(view3, new t3(this, n60Var, context, tmdbMovie, 1));
        String posterUrl = tmdbMovie.getPosterUrl();
        if (posterUrl == null) {
            return;
        }
        x83 x83Var = x83.a;
        Bitmap bitmapB = x83.b(posterUrl);
        if (bitmapB != null) {
            imageView2.setImageBitmap(bitmapB);
            return;
        }
        imageView2.setTag(posterUrl);
        Object context2 = n60Var.itemView.getContext();
        d32 d32Var = context2 instanceof d32 ? (d32) context2 : null;
        n60Var.j = d32Var != null ? l46.c(pi5.a(d32Var), null, new rq(posterUrl, n60Var, tz3Var2, 3), 3) : null;
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "p");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_grid_movie, viewGroup, false);
        Context context = viewInflate.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context)) {
            int i2 = (int) (viewInflate.getContext().getResources().getDisplayMetrics().density * 5.0f);
            viewInflate.setPadding(i2, i2, i2, i2);
        }
        xn4.b(viewInflate, 0.0f, false, 14);
        return new n60(viewInflate);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(g gVar) {
        n60 n60Var = (n60) gVar;
        xv1.f(n60Var, "h");
        tz3 tz3Var = n60Var.j;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        n60Var.c.animate().cancel();
    }
}

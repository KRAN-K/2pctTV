package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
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
public final class sn3 extends c {
    public final List a;
    public final df1 b;
    public final boolean c;

    public sn3(ArrayList arrayList, sw swVar, boolean z) {
        xv1.f(arrayList, "items");
        xv1.f(swVar, "onClick");
        this.a = arrayList;
        this.b = swVar;
        this.c = z;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        return ((TmdbMovie) this.a.get(i)).getId();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        ViewGroup.LayoutParams layoutParams;
        y83 y83Var = (y83) gVar;
        xv1.f(y83Var, "h");
        View view = y83Var.f;
        TextView textView = y83Var.e;
        ImageView imageView = y83Var.b;
        TmdbMovie tmdbMovie = (TmdbMovie) this.a.get(i);
        ProgressBar progressBar = y83Var.g;
        w56.c(progressBar, tmdbMovie.getId());
        TextView textView2 = y83Var.c;
        textView2.setText(tmdbMovie.getTitle());
        Context context = y83Var.itemView.getContext();
        j93 j93Var = j93.a;
        xv1.c(context);
        boolean z = j93.v(context).getBoolean("show_poster_meta", true);
        TextView textView3 = y83Var.d;
        int i2 = 0;
        textView3.setVisibility((!z || tmdbMovie.getVoteAverage() <= 0.0d) ? 8 : 0);
        if (textView3.getVisibility() == 0) {
            textView3.setText(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(tmdbMovie.getVoteAverage())}, 1)));
        }
        textView.setVisibility((!z || c24.J(tmdbMovie.getYear())) ? 8 : 0);
        if (textView.getVisibility() == 0) {
            textView.setText(tmdbMovie.getYear());
        }
        if (textView3.getVisibility() != 0 && textView.getVisibility() != 0) {
            i2 = 8;
        }
        view.setVisibility(i2);
        w56.b(view, progressBar, 5.0f);
        View view2 = y83Var.itemView;
        xv1.e(view2, "itemView");
        View view3 = y83Var.a;
        Context context2 = view2.getContext();
        xv1.c(context2);
        if (c96.c(context2)) {
            int iR = j93.R(context2, context2.getResources().getDimension(R.dimen.poster_card_width) / context2.getResources().getDisplayMetrics().density);
            int iR2 = j93.R(context2, context2.getResources().getDimension(R.dimen.poster_card_height) / context2.getResources().getDisplayMetrics().density);
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if (layoutParams2 != null && layoutParams2.width != iR) {
                layoutParams2.width = iR;
                view2.setLayoutParams(layoutParams2);
            }
            if (view3 != null && (layoutParams = view3.getLayoutParams()) != null && layoutParams.height != iR2) {
                layoutParams.height = iR2;
                view3.setLayoutParams(layoutParams);
            }
        }
        tz3 tz3Var = y83Var.h;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        imageView.animate().cancel();
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        imageView.setImageResource(R.drawable.shimmer_placeholder);
        Drawable drawable = imageView.getDrawable();
        AnimationDrawable animationDrawable = drawable instanceof AnimationDrawable ? (AnimationDrawable) drawable : null;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
        String posterUrl = tmdbMovie.getPosterUrl();
        if (tmdbMovie.getId() == -1) {
            textView2.setText("");
            textView3.setVisibility(8);
            textView.setVisibility(8);
            view.setVisibility(8);
            imageView.setImageResource(R.drawable.shimmer_placeholder);
            Drawable drawable2 = imageView.getDrawable();
            if (drawable2 instanceof AnimationDrawable) {
                ((AnimationDrawable) drawable2).start();
            }
            y83Var.itemView.setOnClickListener(null);
            y83Var.itemView.setOnLongClickListener(null);
            return;
        }
        if (posterUrl != null) {
            x83 x83Var = x83.a;
            Bitmap bitmapB = x83.b(posterUrl);
            if (bitmapB != null) {
                imageView.setImageBitmap(bitmapB);
            } else {
                imageView.setTag(posterUrl);
                imageView.setAlpha(0.0f);
                yr0 yr0Var = jw0.a;
                y83Var.h = l46.c(e86.a(r72.a), null, new j3(y83Var, posterUrl, this, (qj0) null), 3);
            }
        }
        int i3 = 4;
        y83Var.itemView.setOnClickListener(new m60(context, (g) y83Var, (c) this, tmdbMovie, i3));
        f74 f74Var = pa.a;
        View view4 = y83Var.itemView;
        xv1.e(view4, "itemView");
        e26.d(view4, new t3(y83Var, context, tmdbMovie, this, i3));
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "p");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_poster, viewGroup, false);
        Context context = viewInflate.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context)) {
            int i2 = (int) (viewInflate.getContext().getResources().getDisplayMetrics().density * 5.0f);
            viewInflate.setPadding(i2, i2, i2, i2);
            ViewGroup viewGroup2 = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
            if (viewGroup2 != null) {
                viewGroup2.setFocusable(false);
                viewGroup2.setFocusableInTouchMode(false);
                viewGroup2.setDescendantFocusability(262144);
            }
        }
        xn4.b(viewInflate, 0.0f, false, 14);
        return new y83(viewInflate);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(g gVar) {
        y83 y83Var = (y83) gVar;
        xv1.f(y83Var, "h");
        tz3 tz3Var = y83Var.h;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        y83Var.b.animate().cancel();
    }
}

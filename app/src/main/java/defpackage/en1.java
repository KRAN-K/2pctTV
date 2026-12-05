package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.leanback.widget.HorizontalGridView;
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
public final class en1 extends c {
    public final /* synthetic */ int a;
    public List b;
    public final u02 c;

    public en1(z5 z5Var) {
        this.a = 1;
        this.b = j21.R;
        this.c = z5Var;
        setHasStableIds(true);
    }

    public void a(List list) {
        xv1.f(list, "newRows");
        jv0 jv0VarC = ft4.c(new a70(this.b, list), true);
        this.b = list;
        jv0VarC.a(this);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        switch (this.a) {
            case 0:
                return this.b.size();
            case 1:
                return this.b.size();
            default:
                return this.b.size() + 1;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public long getItemId(int i) {
        long j;
        switch (this.a) {
            case 1:
                rs3 rs3Var = (rs3) this.b.get(i);
                int i2 = rs3Var.h;
                if (i2 >= 0) {
                    j = 4611686018427387904L;
                } else {
                    i2 = rs3Var.i;
                    if (i2 < 0) {
                        return (((long) rs3Var.e) << 32) | (((long) rs3Var.f) & 4294967295L);
                    }
                    j = 2305843009213693952L;
                }
                return ((long) i2) | j;
            default:
                return super.getItemId(i);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public int getItemViewType(int i) {
        switch (this.a) {
            case 2:
                return i == 0 ? 0 : 1;
            default:
                return super.getItemViewType(i);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        int dimensionPixelSize;
        int i2 = 8;
        switch (this.a) {
            case 0:
                fn1 fn1Var = (fn1) gVar;
                xv1.f(fn1Var, "h");
                View view = fn1Var.e;
                TextView textView = fn1Var.d;
                TextView textView2 = fn1Var.c;
                ImageView imageView = fn1Var.a;
                TmdbMovie tmdbMovie = (TmdbMovie) this.b.get(i);
                ProgressBar progressBar = fn1Var.f;
                w56.c(progressBar, tmdbMovie.getId());
                tz3 tz3Var = fn1Var.g;
                qj0 qj0Var = null;
                if (tz3Var != null) {
                    tz3Var.d(null);
                }
                fn1Var.b.setText(tmdbMovie.getTitle());
                j93 j93Var = j93.a;
                Context context = fn1Var.itemView.getContext();
                xv1.e(context, "getContext(...)");
                boolean z = j93.v(context).getBoolean("show_poster_meta", true);
                textView2.setVisibility((!z || tmdbMovie.getVoteAverage() <= 0.0d) ? 8 : 0);
                if (textView2.getVisibility() == 0) {
                    textView2.setText(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(tmdbMovie.getVoteAverage())}, 1)));
                }
                textView.setVisibility((!z || c24.J(tmdbMovie.getYear())) ? 8 : 0);
                if (textView.getVisibility() == 0) {
                    textView.setText(tmdbMovie.getYear());
                }
                view.setVisibility((textView2.getVisibility() == 0 || textView.getVisibility() == 0) ? 0 : 8);
                w56.b(view, progressBar, 5.0f);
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
                fn1Var.itemView.setOnClickListener(new f3(fn1Var, this, tmdbMovie, 5));
                f74 f74Var = pa.a;
                View view2 = fn1Var.itemView;
                xv1.e(view2, "itemView");
                e26.d(view2, new s(fn1Var, tmdbMovie, 10));
                String posterUrl = tmdbMovie.getPosterUrl();
                if (posterUrl != null) {
                    x83 x83Var = x83.a;
                    Bitmap bitmapB = x83.b(posterUrl);
                    if (bitmapB == null) {
                        imageView.setTag(posterUrl);
                        yr0 yr0Var = jw0.a;
                        fn1Var.g = l46.c(e86.a(r72.a), null, new rq(posterUrl, fn1Var, qj0Var, 11), 3);
                    } else {
                        imageView.setImageBitmap(bitmapB);
                    }
                    break;
                }
                break;
            case 1:
                qs3 qs3Var = (qs3) gVar;
                xv1.f(qs3Var, "holder");
                TextView textView3 = qs3Var.c;
                TextView textView4 = qs3Var.e;
                rs3 rs3Var = (rs3) this.b.get(i);
                TextView textView5 = qs3Var.a;
                int i3 = rs3Var.a;
                String str = rs3Var.c;
                String str2 = rs3Var.g;
                textView5.setText(String.valueOf(i3));
                boolean z2 = rs3Var.d;
                textView5.setBackgroundResource(z2 ? R.drawable.circle_red : R.drawable.circle_dark_gray);
                qs3Var.b.setText(rs3Var.b);
                textView3.setText(str);
                textView3.setVisibility(c24.J(str) ? 8 : 0);
                qs3Var.d.setVisibility(z2 ? 0 : (str2 == null || c24.J(str2)) ? 8 : 4);
                textView4.setVisibility((str2 == null || c24.J(str2)) ? 8 : 0);
                textView4.setText(str2);
                TextView textView6 = qs3Var.f;
                if (rs3Var.j && str2 != null && !c24.J(str2)) {
                    i2 = 0;
                }
                textView6.setVisibility(i2);
                boolean zA = xv1.a(str2, "4K");
                textView4.setBackgroundResource(zA ? R.drawable.bg_quality_badge_uhd : R.drawable.bg_quality_badge);
                textView4.setTextColor(qs3Var.itemView.getContext().getColor(zA ? R.color.quality_badge_uhd_text : R.color.text_primary));
                qs3Var.itemView.setSelected(z2);
                qs3Var.itemView.setOnClickListener(new v5(this, rs3Var, 19));
                break;
            default:
                xv1.f(gVar, "holder");
                if (!(gVar instanceof jn4)) {
                    kn4 kn4Var = (kn4) gVar;
                    HorizontalGridView horizontalGridView = kn4Var.b;
                    ln4 ln4Var = (ln4) this.b.get(i - 1);
                    TextView textView7 = kn4Var.a;
                    String str3 = ln4Var.a;
                    c cVar = ln4Var.b;
                    int i4 = ln4Var.c;
                    textView7.setText(str3);
                    if (ln4Var.d) {
                        j93 j93Var2 = j93.a;
                        Context context2 = horizontalGridView.getContext();
                        xv1.e(context2, "getContext(...)");
                        dimensionPixelSize = j93.R(context2, horizontalGridView.getResources().getDimension(i4) / horizontalGridView.getResources().getDisplayMetrics().density);
                    } else {
                        dimensionPixelSize = horizontalGridView.getResources().getDimensionPixelSize(i4);
                    }
                    if (horizontalGridView.getLayoutParams().height != dimensionPixelSize) {
                        ViewGroup.LayoutParams layoutParams = horizontalGridView.getLayoutParams();
                        layoutParams.height = dimensionPixelSize;
                        horizontalGridView.setLayoutParams(layoutParams);
                    }
                    Resources resources = horizontalGridView.getResources();
                    int dimensionPixelSize2 = resources.getDimensionPixelSize(cVar instanceof qn4 ? R.dimen.tv_episode_focus_room : R.dimen.tv_focus_room);
                    int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.tv_safe_horizontal) - dimensionPixelSize2;
                    if (horizontalGridView.getPaddingLeft() != dimensionPixelSize3) {
                        horizontalGridView.setPadding(dimensionPixelSize3, 0, dimensionPixelSize3, 0);
                        horizontalGridView.setHorizontalSpacing(resources.getDimensionPixelSize(R.dimen.tv_rail_spacing) - (dimensionPixelSize2 * 2));
                        horizontalGridView.setWindowAlignmentOffset(dimensionPixelSize3);
                    }
                    if (horizontalGridView.getAdapter() != cVar) {
                        horizontalGridView.setAdapter(cVar);
                        horizontalGridView.setSelectedPosition(ln4Var.e);
                        if (ln4Var.e > 0) {
                            horizontalGridView.setFocusScrollStrategy(0);
                            horizontalGridView.setSelectedPosition(ln4Var.e);
                            wu2.a(horizontalGridView, new in4(kn4Var, 0));
                        }
                    }
                } else {
                    dn4 dn4Var = (dn4) this.c;
                    View view3 = gVar.itemView;
                    xv1.e(view3, "itemView");
                    dn4Var.invoke(view3);
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        switch (this.a) {
            case 0:
                xv1.f(viewGroup, "p");
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_poster, viewGroup, false);
                Context context = viewInflate.getContext();
                xv1.e(context, "getContext(...)");
                if (c96.c(context)) {
                    int i2 = (int) (viewInflate.getContext().getResources().getDisplayMetrics().density * 5.0f);
                    viewInflate.setPadding(i2, i2, i2, i2);
                }
                xn4.b(viewInflate, 0.0f, false, 14);
                return new fn1(viewInflate);
            case 1:
                xv1.f(viewGroup, "parent");
                View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_server_row, viewGroup, false);
                boolean z = xn4.a;
                xv1.c(viewInflate2);
                xn4.b(viewInflate2, 10.0f, false, 8);
                return new qs3(viewInflate2);
            default:
                xv1.f(viewGroup, "parent");
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                if (i == 0) {
                    View viewInflate3 = layoutInflaterFrom.inflate(R.layout.tv_detail_head, viewGroup, false);
                    xv1.e(viewInflate3, "inflate(...)");
                    return new jn4(viewInflate3);
                }
                View viewInflate4 = layoutInflaterFrom.inflate(R.layout.tv_rail, viewGroup, false);
                xv1.c(viewInflate4);
                kn4 kn4Var = new kn4(viewInflate4);
                HorizontalGridView horizontalGridView = kn4Var.b;
                Resources resources = viewGroup.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.tv_focus_room);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.tv_safe_horizontal) - dimensionPixelSize;
                horizontalGridView.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
                horizontalGridView.setHorizontalSpacing(resources.getDimensionPixelSize(R.dimen.tv_rail_spacing) - (dimensionPixelSize * 2));
                horizontalGridView.setWindowAlignment(3);
                horizontalGridView.setFocusScrollStrategy(1);
                horizontalGridView.setWindowAlignmentOffsetPercent(-1.0f);
                horizontalGridView.setWindowAlignmentOffset(dimensionPixelSize2);
                horizontalGridView.setItemAlignmentOffsetPercent(0.0f);
                return kn4Var;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public void onViewRecycled(g gVar) {
        switch (this.a) {
            case 0:
                fn1 fn1Var = (fn1) gVar;
                xv1.f(fn1Var, "h");
                tz3 tz3Var = fn1Var.g;
                if (tz3Var != null) {
                    tz3Var.d(null);
                }
                fn1Var.g = null;
                fn1Var.a.animate().cancel();
                break;
            default:
                super.onViewRecycled(gVar);
                break;
        }
    }

    public en1(ArrayList arrayList, dn4 dn4Var) {
        this.a = 2;
        xv1.f(arrayList, "rails");
        this.b = arrayList;
        this.c = dn4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public en1(List list, df1 df1Var) {
        this.a = 0;
        xv1.f(list, "items");
        this.b = list;
        this.c = (u02) df1Var;
    }
}

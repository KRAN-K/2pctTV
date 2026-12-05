package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbImages;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rq4 extends c {
    public static final int k = Color.parseColor("#16161A");
    public static final nj0 l;
    public final List a;
    public final qw2 b;
    public Set c;
    public bf1 d;
    public final u02 e;
    public final df1 f;
    public Boolean g;
    public int h;
    public String i;
    public int j;

    static {
        yr0 yr0Var = jw0.a;
        l = e86.a(r72.a.V);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rq4(List list, qw2 qw2Var, m3 m3Var, df1 df1Var, df1 df1Var2, int i) {
        m3Var = (i & 8) != 0 ? null : m3Var;
        xv1.f(list, "items");
        xv1.f(df1Var2, "onClick");
        this.a = list;
        this.b = qw2Var;
        this.c = null;
        this.d = m3Var;
        this.e = (u02) df1Var;
        this.f = df1Var2;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return (this.d != null ? 1 : 0) + this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        if (getItemViewType(i) == 1) {
            return -2L;
        }
        TmdbMovie tmdbMovie = (TmdbMovie) this.a.get(i);
        return (((long) tmdbMovie.getId()) * ((long) 2)) + (xv1.a(tmdbMovie.getMediaType(), "tv") ? 1L : 0L);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        return (this.d == null || i != this.a.size()) ? 0 : 1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [android.view.View$OnLongClickListener] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r1v3, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        boolean z;
        boolean z2;
        boolean zP0;
        String posterUrl;
        qj0 qj0Var;
        ImageView imageView;
        TextView textView;
        xv1.f(gVar, "holder");
        if (gVar instanceof pq4) {
            pq4 pq4Var = (pq4) gVar;
            pq4Var.a.setOnClickListener(new i(this, 23));
            String str = this.i;
            if (str != null && (textView = pq4Var.b) != null) {
                textView.setText(str);
            }
            int i2 = this.j;
            if (i2 == 0 || (imageView = pq4Var.c) == null) {
                return;
            }
            imageView.setImageResource(i2);
            return;
        }
        qq4 qq4Var = (qq4) gVar;
        View view = qq4Var.b;
        ?? r3 = qq4Var.a;
        View view2 = qq4Var.g;
        ImageView imageView2 = qq4Var.c;
        TmdbMovie tmdbMovie = (TmdbMovie) this.a.get(i);
        qq4Var.d.setText(tmdbMovie.getTitle());
        Set set = this.c;
        if (set != null) {
            if (set.contains(tmdbMovie.getId() + "_" + tmdbMovie.getMediaType())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (qq4Var.i == null && z) {
            ViewStub viewStub = qq4Var.h;
            qq4Var.i = viewStub != null ? viewStub.inflate() : null;
        }
        View view3 = qq4Var.i;
        if (view3 != null) {
            view3.setVisibility(z ? 0 : 8);
        }
        j93 j93Var = j93.a;
        View view4 = qq4Var.itemView;
        TextView textView2 = qq4Var.k;
        TextView textView3 = qq4Var.j;
        Context context = view4.getContext();
        xv1.e(context, "getContext(...)");
        if (j93.v(context).getBoolean("show_poster_meta", true)) {
            double voteAverage = tmdbMovie.getVoteAverage();
            Double dValueOf = Double.valueOf(voteAverage);
            if (voteAverage <= 0.0d) {
                dValueOf = null;
            }
            String year = tmdbMovie.getYear();
            if (year == null || c24.J(year)) {
                year = null;
            }
            if (dValueOf == null && year == null) {
                view2.setVisibility(8);
            } else {
                String str2 = dValueOf != null ? String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dValueOf.doubleValue())}, 1)) : null;
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(str2);
                textView3.setVisibility(dValueOf == null ? 8 : 0);
                textView2.setText(year != null ? year : "");
                textView2.setVisibility(year == null ? 8 : 0);
                view2.setVisibility(0);
            }
        } else {
            view2.setVisibility(8);
        }
        Context context2 = qq4Var.itemView.getContext();
        xv1.e(context2, "getContext(...)");
        float fU0 = j93.u0(context2, tmdbMovie.getId());
        if (fU0 <= 0.0f) {
            ProgressBar progressBarA = qq4Var.a(false);
            if (progressBarA != null) {
                progressBarA.setVisibility(8);
            }
            z2 = true;
        } else {
            z2 = true;
            ProgressBar progressBarA2 = qq4Var.a(true);
            if (progressBarA2 != null) {
                progressBarA2.setProgress(q46.d((int) (1000 * fU0), 1, 1000));
                progressBarA2.setVisibility(0);
            }
        }
        view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), (int) ((fU0 > 0.0f ? 7.0f : 3.0f) * qq4Var.itemView.getResources().getDisplayMetrics().density));
        tz3 tz3Var = qq4Var.l;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        imageView2.setImageDrawable(null);
        boolean z3 = view instanceof CardView;
        CardView cardView = z3 ? (CardView) view : null;
        if (cardView != null) {
            cardView.setCardBackgroundColor(k);
        }
        Context context3 = qq4Var.itemView.getContext();
        xv1.e(context3, "getContext(...)");
        Boolean bool = this.g;
        if (bool != null) {
            zP0 = bool.booleanValue();
        } else {
            zP0 = j93.p0(context3);
            this.g = Boolean.valueOf(zP0);
        }
        if (!zP0 || (posterUrl = TmdbImages.INSTANCE.url(tmdbMovie.getBackdropPath(), "w780")) == null) {
            posterUrl = tmdbMovie.getPosterUrl();
        }
        imageView2.setTag(posterUrl);
        if (posterUrl != null) {
            x83 x83Var = x83.a;
            Bitmap bitmapB = x83.b(posterUrl);
            if (bitmapB != null) {
                imageView2.setAlpha(1.0f);
                imageView2.setImageBitmap(bitmapB);
                CardView cardView2 = z3 ? (CardView) view : null;
                if (cardView2 != null) {
                    cardView2.setCardBackgroundColor(0);
                }
                qj0Var = null;
            } else {
                imageView2.setAlpha(0.0f);
                qj0Var = null;
                qq4Var.l = l46.c(l, null, new ul4(posterUrl, qq4Var, qj0Var, 8), 3);
            }
        } else {
            qj0Var = null;
            imageView2.setAlpha(1.0f);
        }
        r3.setOnClickListener(new v5(this, tmdbMovie, 27));
        ?? r1 = this.e;
        r3.setOnLongClickListener(r1 != 0 ? new qa(2, r1, tmdbMovie) : qj0Var);
        r3.setLongClickable(r1 != 0 ? z2 : false);
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        qw2 qw2Var = this.b;
        xv1.f(viewGroup, "parent");
        if (i == 1) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.tv_all_cell, viewGroup, false);
            xv1.c(viewInflate);
            pq4 pq4Var = new pq4(viewInflate);
            View view = pq4Var.a;
            if (qw2Var != null) {
                int iIntValue = ((Number) qw2Var.R).intValue();
                int iIntValue2 = ((Number) qw2Var.S).intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = iIntValue;
                layoutParams.height = iIntValue2;
                view.setLayoutParams(layoutParams);
            }
            boolean z = xn4.a;
            xn4.b(view, 12.0f, true, 8);
            return pq4Var;
        }
        View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.tv_poster_cell, viewGroup, false);
        xv1.c(viewInflate2);
        qq4 qq4Var = new qq4(viewInflate2);
        TextView textView = qq4Var.d;
        if (qw2Var != null) {
            int iIntValue3 = ((Number) qw2Var.R).intValue();
            int iIntValue4 = ((Number) qw2Var.S).intValue();
            View view2 = qq4Var.b;
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            layoutParams2.width = iIntValue3;
            layoutParams2.height = iIntValue4;
            view2.setLayoutParams(layoutParams2);
            if (this.h == 0) {
                textView.setText("Ag");
                textView.measure(0, 0);
                this.h = textView.getMeasuredHeight();
            }
            ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
            layoutParams3.width = iIntValue3;
            layoutParams3.height = this.h;
            textView.setLayoutParams(layoutParams3);
        }
        boolean z2 = xn4.a;
        xn4.b(qq4Var.a, 12.0f, true, 8);
        return qq4Var;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(g gVar) {
        xv1.f(gVar, "holder");
        qq4 qq4Var = gVar instanceof qq4 ? (qq4) gVar : null;
        if (qq4Var == null) {
            return;
        }
        tz3 tz3Var = qq4Var.l;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        qq4Var.c.animate().cancel();
    }
}

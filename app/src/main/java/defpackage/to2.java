package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.MyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class to2 extends c {
    public final /* synthetic */ int a;
    public final List b;
    public final /* synthetic */ MyListActivity c;

    public to2(MyListActivity myListActivity, List list, int i) {
        this.a = i;
        switch (i) {
            case 1:
                xv1.f(list, "items");
                this.c = myListActivity;
                this.b = list;
                break;
            default:
                xv1.f(list, "lists");
                this.c = myListActivity;
                this.b = list;
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        switch (this.a) {
            case 0:
                return this.b.size() + 1;
            default:
                return this.b.size();
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, java.util.List] */
    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        String strValueOf;
        tz3 tz3VarC;
        float f;
        int i2 = this.a;
        List list = this.b;
        qj0 qj0Var = null;
        MyListActivity myListActivity = this.c;
        switch (i2) {
            case 0:
                so2 so2Var = (so2) gVar;
                xv1.f(so2Var, "holder");
                TextView textView = so2Var.g;
                View view = so2Var.e;
                View view2 = so2Var.a;
                TextView textView2 = so2Var.f;
                ImageView imageView = so2Var.d;
                ArrayList arrayList = so2Var.h;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((dx1) obj).d(null);
                }
                arrayList.clear();
                if (i == 0) {
                    view2.setVisibility(8);
                    imageView.setImageResource(R.drawable.ic_plus);
                    imageView.setVisibility(0);
                    view.setVisibility(8);
                    textView2.setVisibility(8);
                    textView.setText(myListActivity.getString(R.string.lists_new));
                    return;
                }
                int i4 = 8;
                bw4 bw4Var = (bw4) ic0.W(i - 1, list);
                if (bw4Var == null) {
                    return;
                }
                textView.setText(bw4Var.b);
                List list2 = (List) ic0.W(myListActivity.u0.indexOf(bw4Var), myListActivity.v0);
                if (list2 == null || (strValueOf = Integer.valueOf(list2.size()).toString()) == null) {
                    strValueOf = String.valueOf(bw4Var.d.size());
                }
                textView2.setText(strValueOf);
                textView2.setVisibility(0);
                view.setVisibility(bw4Var.c ? 0 : 8);
                List list3 = (List) ic0.W(myListActivity.u0.indexOf(bw4Var), myListActivity.v0);
                List listP = j21.R;
                if (list3 == null) {
                    list3 = listP;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    String posterUrl = ((TmdbMovie) it.next()).getPosterUrl();
                    if (posterUrl != null) {
                        arrayList2.add(posterUrl);
                    }
                }
                List listP0 = ic0.p0(ic0.O(arrayList2), 4);
                imageView.setImageResource(R.drawable.ic_user_list);
                imageView.setVisibility(listP0.isEmpty() ? 0 : 8);
                view2.setVisibility(listP0.isEmpty() ? 8 : 0);
                so2Var.b.setVisibility(listP0.size() >= 2 ? 0 : 8);
                int size2 = listP0.size();
                if (size2 != 0) {
                    if (size2 == 1) {
                        listP = v66.p(0);
                    } else if (size2 != 2) {
                        listP = size2 != 3 ? jc0.v(0, 1, 2, 3) : jc0.v(0, 1, 3);
                    } else {
                        listP = jc0.v(0, 1);
                    }
                }
                ArrayList arrayList3 = so2Var.c;
                int size3 = arrayList3.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size3) {
                    Object obj2 = arrayList3.get(i6);
                    i6++;
                    int i7 = i5 + 1;
                    if (i5 < 0) {
                        jc0.A();
                        throw null;
                    }
                    ImageView imageView2 = (ImageView) obj2;
                    int iIndexOf = listP.indexOf(Integer.valueOf(i5));
                    imageView2.setVisibility(iIndexOf >= 0 ? 0 : i4);
                    if (iIndexOf >= 0) {
                        String str = (String) listP0.get(iIndexOf);
                        imageView2.setTag(str);
                        x83 x83Var = x83.a;
                        Bitmap bitmapB = x83.b(str);
                        if (bitmapB != null) {
                            imageView2.setImageBitmap(bitmapB);
                            imageView2.setAlpha(1.0f);
                            tz3VarC = null;
                        } else {
                            imageView2.setImageDrawable(null);
                            tz3VarC = l46.c(pi5.a(myListActivity), null, new rq(14, (qj0) null, imageView2, str), 3);
                        }
                        if (tz3VarC != null) {
                            arrayList.add(tz3VarC);
                        }
                    }
                    i5 = i7;
                    i4 = 8;
                }
                return;
            default:
                uo2 uo2Var = (uo2) gVar;
                xv1.f(uo2Var, "holder");
                FrameLayout frameLayout = uo2Var.f;
                ProgressBar progressBar = uo2Var.h;
                TextView textView3 = uo2Var.d;
                TextView textView4 = uo2Var.c;
                ImageView imageView3 = uo2Var.g;
                View view3 = uo2Var.a;
                ImageView imageView4 = uo2Var.e;
                TmdbMovie tmdbMovie = (TmdbMovie) ic0.W(i, list);
                if (tmdbMovie == null) {
                    return;
                }
                w56.c(progressBar, tmdbMovie.getId());
                w56.b(uo2Var.i, progressBar, 4.0f);
                tz3 tz3Var = uo2Var.j;
                if (tz3Var != null) {
                    tz3Var.d(null);
                }
                uo2Var.b.setText(tmdbMovie.getTitle());
                j93 j93Var = j93.a;
                Context context = uo2Var.itemView.getContext();
                xv1.e(context, "getContext(...)");
                boolean z = j93.v(context).getBoolean("show_poster_meta", true);
                if (!z || c24.J(tmdbMovie.getYear())) {
                    textView4.setVisibility(8);
                } else {
                    textView4.setText(tmdbMovie.getYear());
                    textView4.setVisibility(0);
                }
                if (!z || tmdbMovie.getVoteAverage() <= 0.0d) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(tmdbMovie.getVoteAverage())}, 1)));
                    textView3.setVisibility(0);
                }
                String strL = t00.l(tmdbMovie.getId(), "_", tmdbMovie.getMediaType());
                if (myListActivity.z0) {
                    frameLayout.setVisibility(0);
                    if (myListActivity.A0.contains(strL)) {
                        imageView3.setImageResource(R.drawable.ic_check);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(1);
                        gradientDrawable.setColor(hj0.a(view3.getContext(), R.color.clipbox_red));
                        imageView3.setBackground(gradientDrawable);
                        f = 1.0f;
                        view3.setAlpha(1.0f);
                    } else {
                        imageView3.setImageDrawable(null);
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(1);
                        gradientDrawable2.setStroke((int) (2 * view3.getResources().getDisplayMetrics().density), -1);
                        imageView3.setBackground(gradientDrawable2);
                        view3.setAlpha(0.6f);
                        f = 1.0f;
                    }
                } else {
                    frameLayout.setVisibility(8);
                    f = 1.0f;
                    view3.setAlpha(1.0f);
                }
                imageView4.animate().cancel();
                imageView4.setAlpha(f);
                imageView4.setScaleX(f);
                imageView4.setScaleY(f);
                imageView4.setImageResource(R.drawable.shimmer_placeholder);
                Drawable drawable = imageView4.getDrawable();
                AnimationDrawable animationDrawable = drawable instanceof AnimationDrawable ? (AnimationDrawable) drawable : null;
                if (animationDrawable != null) {
                    animationDrawable.start();
                }
                String posterUrl2 = tmdbMovie.getPosterUrl();
                if (posterUrl2 == null) {
                    imageView4.setImageDrawable(null);
                    return;
                }
                x83 x83Var2 = x83.a;
                Bitmap bitmapB2 = x83.b(posterUrl2);
                if (bitmapB2 != null) {
                    imageView4.setImageBitmap(bitmapB2);
                    return;
                }
                imageView4.setTag(posterUrl2);
                imageView4.setAlpha(0.0f);
                yr0 yr0Var = jw0.a;
                uo2Var.j = l46.c(e86.a(r72.a), null, new rq(13, qj0Var, uo2Var, posterUrl2), 3);
                return;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        switch (this.a) {
            case 0:
                xv1.f(viewGroup, "parent");
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_user_list_card, viewGroup, false);
                xv1.e(viewInflate, "inflate(...)");
                return new so2(this, viewInflate);
            default:
                xv1.f(viewGroup, "parent");
                View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_grid_movie, viewGroup, false);
                Context context = viewInflate2.getContext();
                xv1.e(context, "getContext(...)");
                if (c96.c(context)) {
                    int i2 = (int) (viewInflate2.getContext().getResources().getDisplayMetrics().density * 5.0f);
                    viewInflate2.setPadding(i2, i2, i2, i2);
                }
                xn4.b(viewInflate2, 0.0f, false, 14);
                return new uo2(this, viewInflate2);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(g gVar) {
        switch (this.a) {
            case 0:
                so2 so2Var = (so2) gVar;
                xv1.f(so2Var, "holder");
                ArrayList arrayList = so2Var.h;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((dx1) obj).d(null);
                }
                arrayList.clear();
                break;
            default:
                uo2 uo2Var = (uo2) gVar;
                xv1.f(uo2Var, "holder");
                tz3 tz3Var = uo2Var.j;
                if (tz3Var != null) {
                    tz3Var.d(null);
                }
                uo2Var.j = null;
                uo2Var.e.animate().cancel();
                break;
        }
    }
}

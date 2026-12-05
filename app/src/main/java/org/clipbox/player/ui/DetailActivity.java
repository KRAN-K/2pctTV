package org.clipbox.player.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.a5;
import defpackage.a7;
import defpackage.b41;
import defpackage.bc6;
import defpackage.bu0;
import defpackage.bw4;
import defpackage.c24;
import defpackage.c41;
import defpackage.c96;
import defpackage.cw4;
import defpackage.d35;
import defpackage.di5;
import defpackage.dp0;
import defpackage.du0;
import defpackage.e82;
import defpackage.f3;
import defpackage.f74;
import defpackage.f91;
import defpackage.fu0;
import defpackage.g62;
import defpackage.gj0;
import defpackage.hp;
import defpackage.hz2;
import defpackage.i96;
import defpackage.ic0;
import defpackage.iu0;
import defpackage.ix2;
import defpackage.j21;
import defpackage.j93;
import defpackage.jc0;
import defpackage.ju0;
import defpackage.kc0;
import defpackage.ku0;
import defpackage.l46;
import defpackage.l7;
import defpackage.lu0;
import defpackage.m41;
import defpackage.mi3;
import defpackage.mu0;
import defpackage.n;
import defpackage.nu0;
import defpackage.nz4;
import defpackage.oo2;
import defpackage.p;
import defpackage.pa;
import defpackage.pi5;
import defpackage.q46;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.rq;
import defpackage.tv;
import defpackage.tz3;
import defpackage.v01;
import defpackage.w56;
import defpackage.x83;
import defpackage.xt0;
import defpackage.xv1;
import defpackage.ye6;
import defpackage.z16;
import defpackage.z81;
import defpackage.z83;
import defpackage.zc;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class DetailActivity extends zc {
    public static final /* synthetic */ int P0 = 0;
    public String C0;
    public boolean D0;
    public ImageView E0;
    public View F0;
    public boolean I0;
    public tz3 K0;
    public String L0;
    public boolean M0;
    public String N0;
    public String O0;
    public a5 q0;
    public TmdbDetail r0;
    public String v0;
    public int x0;
    public Integer y0;
    public boolean z0;
    public int s0 = 1;
    public int t0 = 1;
    public int u0 = 1;
    public String w0 = "";
    public final HashMap A0 = new HashMap();
    public final f74 B0 = di5.e(new a7(this, 4));
    public List G0 = j21.R;
    public final int H0 = 5;
    public boolean J0 = true;

    public static final void D(int i, int i2, int i3, List list, TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode, DetailActivity detailActivity) {
        v01 v01Var = v01.Y;
        j93 j93Var = j93.a;
        v01Var.B(detailActivity, tmdbApi$TmdbEpisode, i, j93.y(detailActivity, i2, i, i3), j93.u(detailActivity, i2, i, i3, tmdbApi$TmdbEpisode.getRuntime()), new mu0(detailActivity, i, i3, i2), new ku0(detailActivity, i, i3, i2, list), new lu0(detailActivity, i2, i, i3, list, 1));
    }

    public static final void E(DetailActivity detailActivity, int i, int i2, int i3) {
        detailActivity.s0 = i;
        detailActivity.t0 = i2;
        a5 a5Var = detailActivity.q0;
        if (a5Var == null) {
            xv1.q("binding");
            throw null;
        }
        a5Var.v.setText(detailActivity.getString(R.string.play_episode_fmt, Integer.valueOf(i), Integer.valueOf(detailActivity.t0)));
        j93 j93Var = j93.a;
        j93.Y(detailActivity, i3, i, i2);
        String stringExtra = detailActivity.getIntent().getStringExtra("title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        detailActivity.A("tv", stringExtra);
    }

    public static final void w(DetailActivity detailActivity, TmdbMovie tmdbMovie) {
        Intent intent = new Intent(detailActivity, (Class<?>) DetailActivity.class);
        intent.putExtra(TranslateLanguage.INDONESIAN, tmdbMovie.getId());
        intent.putExtra("type", tmdbMovie.getMediaType());
        intent.putExtra("title", tmdbMovie.getTitle());
        String backdropUrl = tmdbMovie.getBackdropUrl();
        if (backdropUrl == null) {
            backdropUrl = tmdbMovie.getPosterUrl();
        }
        intent.putExtra("backdrop", backdropUrl);
        pa.f(detailActivity, intent);
    }

    public final void A(String str, String str2) {
        String stringExtra;
        String stringExtra2;
        String year;
        TmdbMovie movie;
        TmdbMovie movie2;
        TmdbMovie movie3;
        TmdbMovie movie4;
        TmdbMovie movie5;
        String title;
        TmdbMovie movie6;
        if (ye6.a(this)) {
            TmdbDetail tmdbDetail = this.r0;
            d35 d35Var = d35.a;
            int intExtra = (tmdbDetail == null || (movie6 = tmdbDetail.getMovie()) == null) ? getIntent().getIntExtra(TranslateLanguage.INDONESIAN, 0) : movie6.getId();
            String str3 = (tmdbDetail == null || (movie5 = tmdbDetail.getMovie()) == null || (title = movie5.getTitle()) == null) ? str2 : title;
            if (tmdbDetail == null || (movie4 = tmdbDetail.getMovie()) == null || (stringExtra = movie4.getPosterPath()) == null) {
                stringExtra = getIntent().getStringExtra("poster");
            }
            String str4 = stringExtra;
            if (tmdbDetail == null || (movie3 = tmdbDetail.getMovie()) == null || (stringExtra2 = movie3.getBackdropPath()) == null) {
                stringExtra2 = getIntent().getStringExtra("backdrop");
            }
            String str5 = stringExtra2;
            if (tmdbDetail == null || (movie2 = tmdbDetail.getMovie()) == null || (year = movie2.getYear()) == null) {
                year = "";
            }
            d35.a(this, intExtra, str, str3, str4, str5, year, (tmdbDetail == null || (movie = tmdbDetail.getMovie()) == null) ? 0.0d : movie.getVoteAverage());
            this.J0 = true;
            F(str, str2).b(this);
        }
    }

    public final void B(String str, String str2) {
        String str3;
        if (str == null) {
            str = this.N0;
        }
        this.N0 = str;
        if (str2 == null) {
            str2 = this.O0;
        }
        this.O0 = str2;
        if (this.M0) {
            return;
        }
        if (str2 != null) {
            str = str2;
        } else if (str == null) {
            return;
        }
        int i = getResources().getDisplayMetrics().widthPixels;
        if (i <= 780) {
            str3 = "w780";
        } else {
            str3 = i <= 1280 ? "w1280" : "original";
        }
        String strF = new mi3("/t/p/[^/]+/").f(str, new hp(str3, 3));
        if (!c24.w(strF, "/t/p/", false)) {
            strF = null;
        }
        if (strF == null) {
            return;
        }
        this.M0 = true;
        if (strF.equals(this.L0)) {
            return;
        }
        this.L0 = strF;
        x83 x83Var = x83.a;
        Bitmap bitmapB = x83.b(strF);
        if (bitmapB != null) {
            a5 a5Var = this.q0;
            if (a5Var == null) {
                xv1.q("binding");
                throw null;
            }
            a5Var.c.setImageBitmap(bitmapB);
            a5 a5Var2 = this.q0;
            if (a5Var2 != null) {
                a5Var2.c.setAlpha(1.0f);
                return;
            } else {
                xv1.q("binding");
                throw null;
            }
        }
        a5 a5Var3 = this.q0;
        if (a5Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        boolean z = a5Var3.c.getDrawable() != null;
        if (!z) {
            a5 a5Var4 = this.q0;
            if (a5Var4 == null) {
                xv1.q("binding");
                throw null;
            }
            a5Var4.c.setAlpha(0.0f);
        }
        l46.c(pi5.a(this), null, new fu0(this, strF, z, (qj0) null), 3);
    }

    public final void C(final List list, final int i, final int i2) {
        List list2;
        List<TmdbApi$TmdbEpisode> listP0;
        int i3 = -1;
        if (i2 == this.s0) {
            Iterator it = list.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                if (((TmdbApi$TmdbEpisode) it.next()).getNumber() == this.t0) {
                    i3 = i4;
                    break;
                }
                i4++;
            }
        }
        boolean z = this.J0;
        this.J0 = false;
        int i5 = this.H0;
        if (z && i3 >= i5) {
            this.I0 = true;
        }
        a5 a5Var = this.q0;
        if (a5Var == null) {
            xv1.q("binding");
            throw null;
        }
        LinearLayout linearLayout = a5Var.p;
        if (a5Var == null) {
            xv1.q("binding");
            throw null;
        }
        a5Var.r.setVisibility(8);
        a5 a5Var2 = this.q0;
        if (a5Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        a5Var2.q.setVisibility(8);
        linearLayout.removeAllViews();
        if (this.I0) {
            list2 = list;
            listP0 = list2;
        } else {
            list2 = list;
            listP0 = ic0.p0(list2, i5);
        }
        a5 a5Var3 = this.q0;
        if (a5Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        MaterialButton materialButton = a5Var3.t;
        if (list2.size() <= i5) {
            materialButton.setVisibility(8);
        } else {
            materialButton.setVisibility(0);
            materialButton.setText(this.I0 ? getString(R.string.episodes_show_less) : getString(R.string.episodes_show_all_fmt, Integer.valueOf(list2.size())));
            materialButton.setOnClickListener(new bu0(this, i, i2, list, 0));
        }
        for (final TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode : listP0) {
            View viewInflate = getLayoutInflater().inflate(R.layout.item_episode, (ViewGroup) linearLayout, false);
            xv1.c(viewInflate);
            m41 m41Var = new m41(viewInflate);
            final int number = tmdbApi$TmdbEpisode.getNumber();
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: cu0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = DetailActivity.P0;
                    TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode2 = tmdbApi$TmdbEpisode;
                    xv1.f(tmdbApi$TmdbEpisode2, "$ep");
                    DetailActivity detailActivity = this;
                    xv1.f(detailActivity, "this$0");
                    List list3 = list;
                    xv1.f(list3, "$eps");
                    boolean zIsUpcoming$default = TmdbApi$TmdbEpisode.isUpcoming$default(tmdbApi$TmdbEpisode2, null, 1, null);
                    int i7 = i2;
                    int i8 = number;
                    int i9 = i;
                    if (zIsUpcoming$default) {
                        DetailActivity.D(i7, i9, i8, list3, tmdbApi$TmdbEpisode2, detailActivity);
                    } else {
                        DetailActivity.E(detailActivity, i7, i8, i9);
                    }
                }
            });
            v01 v01Var = v01.Y;
            boolean z2 = i2 == this.s0 && number == this.t0;
            j93 j93Var = j93.a;
            v01Var.g(m41Var, tmdbApi$TmdbEpisode, z2, j93.y(this, i, i2, number), j93.u(this, i, i2, number, tmdbApi$TmdbEpisode.getRuntime()), new ju0(i2, i, number, list, tmdbApi$TmdbEpisode, this), new ku0(this, tmdbApi$TmdbEpisode, i, i2, number), new lu0(this, i, i2, number, list, 0));
            linearLayout.addView(viewInflate);
        }
        if (c96.c(this)) {
            linearLayout.post(new du0(linearLayout, 0));
        }
    }

    public final hz2 F(String str, String str2) {
        String title;
        String backdropUrl;
        TmdbMovie movie;
        String stringExtra;
        TmdbMovie movie2;
        TmdbMovie movie3;
        String lowerCase;
        String string;
        TmdbMovie movie4;
        TmdbMovie movie5;
        TmdbMovie movie6;
        TmdbMovie movie7;
        TmdbMovie movie8;
        TmdbDetail tmdbDetail = this.r0;
        if (tmdbDetail == null || (movie8 = tmdbDetail.getMovie()) == null || (title = movie8.getTitle()) == null) {
            title = str2;
        }
        String originalLanguage = null;
        String year = (tmdbDetail == null || (movie7 = tmdbDetail.getMovie()) == null) ? null : movie7.getYear();
        String imdbId = tmdbDetail != null ? tmdbDetail.getImdbId() : null;
        boolean z = false;
        int intExtra = (tmdbDetail == null || (movie6 = tmdbDetail.getMovie()) == null) ? getIntent().getIntExtra(TranslateLanguage.INDONESIAN, 0) : movie6.getId();
        Integer numValueOf = str.equals("tv") ? Integer.valueOf(this.s0) : null;
        Integer numValueOf2 = str.equals("tv") ? Integer.valueOf(this.t0) : null;
        if (tmdbDetail == null || (movie5 = tmdbDetail.getMovie()) == null || (backdropUrl = movie5.getPosterUrl()) == null) {
            backdropUrl = (tmdbDetail == null || (movie = tmdbDetail.getMovie()) == null) ? null : movie.getBackdropUrl();
            if (backdropUrl == null) {
                backdropUrl = getIntent().getStringExtra("backdrop");
            }
        }
        if (tmdbDetail == null || (movie4 = tmdbDetail.getMovie()) == null || (stringExtra = movie4.getBackdropUrl()) == null) {
            stringExtra = getIntent().getStringExtra("backdrop");
        }
        if (tmdbDetail != null && (movie3 = tmdbDetail.getMovie()) != null) {
            List<Integer> genreIds = movie3.getGenreIds();
            String originalLanguage2 = movie3.getOriginalLanguage();
            xv1.f(genreIds, "genreIds");
            if (genreIds.contains(16)) {
                if (originalLanguage2 == null || (string = c24.p0(originalLanguage2).toString()) == null) {
                    lowerCase = null;
                } else {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                }
                if (xv1.a(lowerCase, TranslateLanguage.JAPANESE)) {
                    z = true;
                }
            }
        }
        boolean z2 = z;
        if (tmdbDetail != null && (movie2 = tmdbDetail.getMovie()) != null) {
            originalLanguage = movie2.getOriginalLanguage();
        }
        return new hz2(title, year, str, imdbId, intExtra, numValueOf, numValueOf2, backdropUrl, stringExtra, z2, originalLanguage);
    }

    public final void G(int i) {
        a5 a5Var = this.q0;
        if (a5Var == null) {
            xv1.q("binding");
            throw null;
        }
        a5Var.s.setVisibility(0);
        this.I0 = false;
        int i2 = this.u0;
        List list = (List) this.A0.get(Integer.valueOf(i2));
        if (list != null) {
            y(list, i, i2);
            C(list, i, i2);
            return;
        }
        a5 a5Var2 = this.q0;
        if (a5Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        a5Var2.p.removeAllViews();
        a5 a5Var3 = this.q0;
        if (a5Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        a5Var3.q.setVisibility(8);
        a5 a5Var4 = this.q0;
        if (a5Var4 == null) {
            xv1.q("binding");
            throw null;
        }
        a5Var4.t.setVisibility(8);
        I(true);
        a5 a5Var5 = this.q0;
        if (a5Var5 == null) {
            xv1.q("binding");
            throw null;
        }
        a5Var5.r.setVisibility(0);
        l46.c(pi5.a(this), null, new nu0(i, i2, this, null), 3);
    }

    public final void H() {
        if (this.r0 == null || !z83.a(this)) {
            return;
        }
        String stringExtra = getIntent().getStringExtra("type");
        if (stringExtra == null) {
            stringExtra = "movie";
        }
        if (stringExtra.equals("tv") && this.y0 == null) {
            return;
        }
        String stringExtra2 = getIntent().getStringExtra("title");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        MovieInfo movieInfoA = F(stringExtra, stringExtra2).a();
        tz3 tz3Var = this.K0;
        qj0 qj0Var = null;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        this.K0 = l46.c(pi5.a(this), null, new rq(this, movieInfoA, qj0Var, 8), 3);
    }

    public final void I(boolean z) {
        a5 a5Var = this.q0;
        if (a5Var == null) {
            xv1.q("binding");
            throw null;
        }
        a5Var.v.setEnabled(z);
        a5 a5Var2 = this.q0;
        if (a5Var2 != null) {
            a5Var2.v.setAlpha(z ? 1.0f : 0.4f);
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public final void J(boolean z) {
        for (View view : this.G0) {
            view.setFocusable(z);
            view.setFocusableInTouchMode(z);
        }
    }

    public final void K() {
        TmdbDetail tmdbDetail = this.r0;
        if (tmdbDetail == null) {
            return;
        }
        f91 f91Var = f91.a;
        boolean zB = f91.b(this, tmdbDetail.getMovie().getId(), tmdbDetail.getMovie().getMediaType());
        ImageView imageView = this.E0;
        if (imageView != null) {
            imageView.setColorFilter(zB ? Color.parseColor("#FFD700") : -1);
            String string = getString(zB ? R.string.remove_from_favourites : R.string.add_to_favourites);
            xv1.e(string, "getString(...)");
            imageView.setContentDescription(string);
            i96.b(imageView, string);
        }
    }

    public final void L(int i, String str) {
        boolean z;
        oo2 oo2Var = oo2.a;
        if (oo2.d(this, i, str)) {
            z = true;
        } else {
            List listA = cw4.a(this);
            if (!listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (true) {
                    if (it.hasNext()) {
                        bw4 bw4Var = (bw4) it.next();
                        CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                        if (cw4.b(this, bw4Var.a, i, str)) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        a5 a5Var = this.q0;
        if (a5Var == null) {
            xv1.q("binding");
            throw null;
        }
        MaterialButton materialButton = a5Var.u;
        materialButton.setText(materialButton.getContext().getString(R.string.nav_mylist));
        a5 a5Var2 = this.q0;
        if (a5Var2 != null) {
            a5Var2.u.setIconResource(z ? R.drawable.ic_check : R.drawable.ic_plus);
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, DetailActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 6));
        super.attachBaseContext(g62.h(context));
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0088 A[EDGE_INSN: B:35:0x007c->B:41:0x0088 BREAK  A[LOOP:0: B:19:0x004a->B:104:?]
    EDGE_INSN: B:37:0x0080->B:41:0x0088 BREAK  A[LOOP:0: B:19:0x004a->B:104:?]
    EDGE_INSN: B:24:0x0062->B:41:0x0088 BREAK  A[LOOP:0: B:19:0x004a->B:104:?]
    EDGE_INSN: B:27:0x006a->B:41:0x0088 BREAK  A[LOOP:0: B:19:0x004a->B:104:?]] */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:86:0x0105 A[LOOP:1: B:79:0x00f5->B:86:0x0105, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x010a  */
    /* JADX WARN: Code duplicated, block: B:89:0x010e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0110  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:96:0x0128  */
    /* JADX WARN: Code duplicated, block: B:98:0x012c  */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0102, code lost:
    
        if (r0 != false) goto L94;
     */
    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r12) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.DetailActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        BitmapDrawable bitmapDrawable;
        View actionView;
        Drawable drawableMutate;
        super.onCreate(bundle);
        j93 j93Var = j93.a;
        final int i2 = 1;
        if (j93.v(this).getBoolean("fast_load", true)) {
            z81 z81Var = z81.a;
            z81.K();
        }
        if (z83.a(this)) {
            int intExtra = getIntent().getIntExtra(TranslateLanguage.INDONESIAN, 0);
            String stringExtra = getIntent().getStringExtra("type");
            if (stringExtra == null) {
                stringExtra = "movie";
            }
            b41 b41VarD = c41.d();
            e82 e82VarL = b41VarD != null ? b41VarD.l() : null;
            this.C0 = e82VarL != null ? e82VarL.e(this, intExtra, stringExtra) : null;
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_detail, (ViewGroup) null, false);
        int i3 = R.id.actionRow;
        LinearLayout linearLayout = (LinearLayout) bc6.a(R.id.actionRow, viewInflate);
        if (linearLayout != null) {
            i3 = R.id.backdrop;
            ImageView imageView = (ImageView) bc6.a(R.id.backdrop, viewInflate);
            if (imageView != null) {
                i3 = R.id.castRecycler;
                RecyclerView recyclerView = (RecyclerView) bc6.a(R.id.castRecycler, viewInflate);
                if (recyclerView != null) {
                    i3 = R.id.castSection;
                    LinearLayout linearLayout2 = (LinearLayout) bc6.a(R.id.castSection, viewInflate);
                    if (linearLayout2 != null) {
                        i3 = R.id.detailContentBody;
                        LinearLayout linearLayout3 = (LinearLayout) bc6.a(R.id.detailContentBody, viewInflate);
                        if (linearLayout3 != null) {
                            i3 = R.id.detailLogo;
                            ImageView imageView2 = (ImageView) bc6.a(R.id.detailLogo, viewInflate);
                            if (imageView2 != null) {
                                i3 = R.id.detailMeta;
                                TextView textView = (TextView) bc6.a(R.id.detailMeta, viewInflate);
                                if (textView != null) {
                                    i3 = R.id.detailOverview;
                                    TextView textView2 = (TextView) bc6.a(R.id.detailOverview, viewInflate);
                                    if (textView2 != null) {
                                        i3 = R.id.detailRating;
                                        TextView textView3 = (TextView) bc6.a(R.id.detailRating, viewInflate);
                                        if (textView3 != null) {
                                            i3 = R.id.detailRatingValue;
                                            TextView textView4 = (TextView) bc6.a(R.id.detailRatingValue, viewInflate);
                                            if (textView4 != null) {
                                                i3 = R.id.detailScroll;
                                                NestedScrollView nestedScrollView = (NestedScrollView) bc6.a(R.id.detailScroll, viewInflate);
                                                if (nestedScrollView != null) {
                                                    i3 = R.id.detailTagline;
                                                    TextView textView5 = (TextView) bc6.a(R.id.detailTagline, viewInflate);
                                                    if (textView5 != null) {
                                                        i3 = R.id.detailTitle;
                                                        TextView textView6 = (TextView) bc6.a(R.id.detailTitle, viewInflate);
                                                        if (textView6 != null) {
                                                            i3 = R.id.detailUnreleased;
                                                            TextView textView7 = (TextView) bc6.a(R.id.detailUnreleased, viewInflate);
                                                            if (textView7 != null) {
                                                                i3 = R.id.episodesContainer;
                                                                LinearLayout linearLayout4 = (LinearLayout) bc6.a(R.id.episodesContainer, viewInflate);
                                                                if (linearLayout4 != null) {
                                                                    i3 = R.id.episodesEmpty;
                                                                    TextView textView8 = (TextView) bc6.a(R.id.episodesEmpty, viewInflate);
                                                                    if (textView8 != null) {
                                                                        i3 = R.id.episodesLoading;
                                                                        ProgressBar progressBar = (ProgressBar) bc6.a(R.id.episodesLoading, viewInflate);
                                                                        if (progressBar != null) {
                                                                            i3 = R.id.episodesSection;
                                                                            LinearLayout linearLayout5 = (LinearLayout) bc6.a(R.id.episodesSection, viewInflate);
                                                                            if (linearLayout5 != null) {
                                                                                i3 = R.id.episodesShowAll;
                                                                                MaterialButton materialButton = (MaterialButton) bc6.a(R.id.episodesShowAll, viewInflate);
                                                                                if (materialButton != null) {
                                                                                    i3 = R.id.loadingBar;
                                                                                    if (((ProgressBar) bc6.a(R.id.loadingBar, viewInflate)) != null) {
                                                                                        i3 = R.id.myListButton;
                                                                                        MaterialButton materialButton2 = (MaterialButton) bc6.a(R.id.myListButton, viewInflate);
                                                                                        if (materialButton2 != null) {
                                                                                            i3 = R.id.playButton;
                                                                                            MaterialButton materialButton3 = (MaterialButton) bc6.a(R.id.playButton, viewInflate);
                                                                                            if (materialButton3 != null) {
                                                                                                i3 = R.id.seasonButton;
                                                                                                MaterialButton materialButton4 = (MaterialButton) bc6.a(R.id.seasonButton, viewInflate);
                                                                                                if (materialButton4 != null) {
                                                                                                    i3 = R.id.similarRecycler;
                                                                                                    RecyclerView recyclerView2 = (RecyclerView) bc6.a(R.id.similarRecycler, viewInflate);
                                                                                                    if (recyclerView2 != null) {
                                                                                                        i3 = R.id.similarSection;
                                                                                                        LinearLayout linearLayout6 = (LinearLayout) bc6.a(R.id.similarSection, viewInflate);
                                                                                                        if (linearLayout6 != null) {
                                                                                                            i3 = R.id.toolbar;
                                                                                                            MaterialToolbar materialToolbar = (MaterialToolbar) bc6.a(R.id.toolbar, viewInflate);
                                                                                                            if (materialToolbar != null) {
                                                                                                                i3 = R.id.topBarBg;
                                                                                                                View viewA = bc6.a(R.id.topBarBg, viewInflate);
                                                                                                                if (viewA != null) {
                                                                                                                    i3 = R.id.topScrim;
                                                                                                                    View viewA2 = bc6.a(R.id.topScrim, viewInflate);
                                                                                                                    if (viewA2 != null) {
                                                                                                                        i3 = R.id.trailerButton;
                                                                                                                        MaterialButton materialButton5 = (MaterialButton) bc6.a(R.id.trailerButton, viewInflate);
                                                                                                                        if (materialButton5 != null) {
                                                                                                                            FrameLayout frameLayout = (FrameLayout) viewInflate;
                                                                                                                            this.q0 = new a5(frameLayout, linearLayout, imageView, recyclerView, linearLayout2, linearLayout3, imageView2, textView, textView2, textView3, textView4, nestedScrollView, textView5, textView6, textView7, linearLayout4, textView8, progressBar, linearLayout5, materialButton, materialButton2, materialButton3, materialButton4, recyclerView2, linearLayout6, materialToolbar, viewA, viewA2, materialButton5);
                                                                                                                            setContentView(frameLayout);
                                                                                                                            a5 a5Var = this.q0;
                                                                                                                            if (a5Var == null) {
                                                                                                                                xv1.q("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            a5Var.a.post(new dp0(this, 7));
                                                                                                                            if (bundle == null) {
                                                                                                                                pa.a(this);
                                                                                                                            }
                                                                                                                            c41.n(getWindow(), false);
                                                                                                                            getWindow().setStatusBarColor(0);
                                                                                                                            a5 a5Var2 = this.q0;
                                                                                                                            if (a5Var2 == null) {
                                                                                                                                xv1.q("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            FrameLayout frameLayout2 = a5Var2.a;
                                                                                                                            l7 l7Var = new l7(this, 12);
                                                                                                                            WeakHashMap weakHashMap = zz4.a;
                                                                                                                            nz4.u(frameLayout2, l7Var);
                                                                                                                            float f = getResources().getDisplayMetrics().density * 210;
                                                                                                                            a5 a5Var3 = this.q0;
                                                                                                                            if (a5Var3 == null) {
                                                                                                                                xv1.q("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            a5Var3.l.setOnScrollChangeListener(new xt0(f, this));
                                                                                                                            int i4 = ShadowIconView.a0;
                                                                                                                            Resources resources = getResources();
                                                                                                                            Drawable drawableB = gj0.b(this, R.drawable.ic_arrow_back);
                                                                                                                            final int i5 = 2;
                                                                                                                            if (drawableB == null || (drawableMutate = drawableB.mutate()) == null) {
                                                                                                                                i = 0;
                                                                                                                                bitmapDrawable = null;
                                                                                                                            } else {
                                                                                                                                drawableMutate.setTint(-1);
                                                                                                                                float f2 = resources.getDisplayMetrics().density;
                                                                                                                                int i6 = (int) (24 * f2);
                                                                                                                                int i7 = (int) (5 * f2);
                                                                                                                                int i8 = (i7 * 2) + i6;
                                                                                                                                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                                                                                                                i = 0;
                                                                                                                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i8, i8, config);
                                                                                                                                xv1.e(bitmapCreateBitmap, "createBitmap(...)");
                                                                                                                                int i9 = i6 + i7;
                                                                                                                                drawableMutate.setBounds(i7, i7, i9, i9);
                                                                                                                                drawableMutate.draw(new Canvas(bitmapCreateBitmap));
                                                                                                                                Paint paint = new Paint(1);
                                                                                                                                paint.setMaskFilter(new BlurMaskFilter(f2 * 2.5f, BlurMaskFilter.Blur.NORMAL));
                                                                                                                                int[] iArr = new int[2];
                                                                                                                                Bitmap bitmapExtractAlpha = bitmapCreateBitmap.extractAlpha(paint, iArr);
                                                                                                                                xv1.e(bitmapExtractAlpha, "extractAlpha(...)");
                                                                                                                                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i8, i8, config);
                                                                                                                                xv1.e(bitmapCreateBitmap2, "createBitmap(...)");
                                                                                                                                Canvas canvas = new Canvas(bitmapCreateBitmap2);
                                                                                                                                float f3 = iArr[0];
                                                                                                                                float f4 = iArr[1];
                                                                                                                                Paint paint2 = new Paint(1);
                                                                                                                                paint2.setColor(-16777216);
                                                                                                                                paint2.setAlpha(130);
                                                                                                                                canvas.drawBitmap(bitmapExtractAlpha, f3, f4, paint2);
                                                                                                                                canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
                                                                                                                                bitmapDrawable = new BitmapDrawable(resources, bitmapCreateBitmap2);
                                                                                                                            }
                                                                                                                            if (bitmapDrawable != null) {
                                                                                                                                a5 a5Var4 = this.q0;
                                                                                                                                if (a5Var4 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                a5Var4.z.setNavigationIcon(bitmapDrawable);
                                                                                                                            }
                                                                                                                            a5 a5Var5 = this.q0;
                                                                                                                            if (a5Var5 == null) {
                                                                                                                                xv1.q("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            a5Var5.z.m(R.menu.detail_menu);
                                                                                                                            a5 a5Var6 = this.q0;
                                                                                                                            if (a5Var6 == null) {
                                                                                                                                xv1.q("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            MenuItem menuItemFindItem = a5Var6.z.getMenu().findItem(R.id.action_bar_icons);
                                                                                                                            if (menuItemFindItem != null && (actionView = menuItemFindItem.getActionView()) != null) {
                                                                                                                                ImageView imageView3 = (ImageView) actionView.findViewById(R.id.actionShare);
                                                                                                                                if (imageView3 != null) {
                                                                                                                                    final int i10 = i;
                                                                                                                                    imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: au0
                                                                                                                                        public final /* synthetic */ DetailActivity S;

                                                                                                                                        {
                                                                                                                                            this.S = this;
                                                                                                                                        }

                                                                                                                                        @Override // android.view.View.OnClickListener
                                                                                                                                        public final void onClick(View view) {
                                                                                                                                            TmdbMovie movie;
                                                                                                                                            String stringExtra2;
                                                                                                                                            int i11 = i10;
                                                                                                                                            DetailActivity detailActivity = this.S;
                                                                                                                                            switch (i11) {
                                                                                                                                                case 0:
                                                                                                                                                    int i12 = DetailActivity.P0;
                                                                                                                                                    TmdbDetail tmdbDetail = detailActivity.r0;
                                                                                                                                                    if (tmdbDetail != null && (movie = tmdbDetail.getMovie()) != null) {
                                                                                                                                                        String str = xv1.a(movie.getMediaType(), "tv") ? "tv" : "movie";
                                                                                                                                                        oi1.G(detailActivity, movie.getTitle(), "https://www.themoviedb.org/" + str + "/" + movie.getId());
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 1:
                                                                                                                                                    int i13 = DetailActivity.P0;
                                                                                                                                                    TmdbDetail tmdbDetail2 = detailActivity.r0;
                                                                                                                                                    if (tmdbDetail2 != null) {
                                                                                                                                                        mo2 mo2Var = new mo2(tmdbDetail2.getMovie().getId(), tmdbDetail2.getMovie().getMediaType(), tmdbDetail2.getMovie().getTitle(), tmdbDetail2.getMovie().getPosterPath(), tmdbDetail2.getMovie().getBackdropPath(), tmdbDetail2.getMovie().getYear(), tmdbDetail2.getMovie().getVoteAverage());
                                                                                                                                                        f91 f91Var = f91.a;
                                                                                                                                                        String string = detailActivity.getString(f91.f(detailActivity, mo2Var) ? R.string.added_to_favourites : R.string.removed_from_favourites);
                                                                                                                                                        xv1.e(string, "getString(...)");
                                                                                                                                                        df6.p(detailActivity, string, false);
                                                                                                                                                        detailActivity.K();
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 2:
                                                                                                                                                    int i14 = DetailActivity.P0;
                                                                                                                                                    pa.d(detailActivity);
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    int i15 = DetailActivity.P0;
                                                                                                                                                    TmdbDetail tmdbDetail3 = detailActivity.r0;
                                                                                                                                                    TmdbMovie movie2 = tmdbDetail3 != null ? tmdbDetail3.getMovie() : null;
                                                                                                                                                    List list = nj4.a;
                                                                                                                                                    String str2 = detailActivity.v0;
                                                                                                                                                    if (movie2 == null || (stringExtra2 = movie2.getTitle()) == null) {
                                                                                                                                                        stringExtra2 = detailActivity.getIntent().getStringExtra("title");
                                                                                                                                                    }
                                                                                                                                                    if (!nj4.a(detailActivity, str2, stringExtra2, movie2 != null ? movie2.getYear() : null)) {
                                                                                                                                                        String string2 = detailActivity.getString(R.string.detail_failed_load);
                                                                                                                                                        xv1.e(string2, "getString(...)");
                                                                                                                                                        df6.p(detailActivity, string2, false);
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    });
                                                                                                                                    i96.b(imageView3, getString(R.string.share_via));
                                                                                                                                }
                                                                                                                                ImageView imageView4 = (ImageView) actionView.findViewById(R.id.actionFavourite);
                                                                                                                                this.E0 = imageView4;
                                                                                                                                if (imageView4 != null) {
                                                                                                                                    imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: au0
                                                                                                                                        public final /* synthetic */ DetailActivity S;

                                                                                                                                        {
                                                                                                                                            this.S = this;
                                                                                                                                        }

                                                                                                                                        @Override // android.view.View.OnClickListener
                                                                                                                                        public final void onClick(View view) {
                                                                                                                                            TmdbMovie movie;
                                                                                                                                            String stringExtra2;
                                                                                                                                            int i11 = i2;
                                                                                                                                            DetailActivity detailActivity = this.S;
                                                                                                                                            switch (i11) {
                                                                                                                                                case 0:
                                                                                                                                                    int i12 = DetailActivity.P0;
                                                                                                                                                    TmdbDetail tmdbDetail = detailActivity.r0;
                                                                                                                                                    if (tmdbDetail != null && (movie = tmdbDetail.getMovie()) != null) {
                                                                                                                                                        String str = xv1.a(movie.getMediaType(), "tv") ? "tv" : "movie";
                                                                                                                                                        oi1.G(detailActivity, movie.getTitle(), "https://www.themoviedb.org/" + str + "/" + movie.getId());
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 1:
                                                                                                                                                    int i13 = DetailActivity.P0;
                                                                                                                                                    TmdbDetail tmdbDetail2 = detailActivity.r0;
                                                                                                                                                    if (tmdbDetail2 != null) {
                                                                                                                                                        mo2 mo2Var = new mo2(tmdbDetail2.getMovie().getId(), tmdbDetail2.getMovie().getMediaType(), tmdbDetail2.getMovie().getTitle(), tmdbDetail2.getMovie().getPosterPath(), tmdbDetail2.getMovie().getBackdropPath(), tmdbDetail2.getMovie().getYear(), tmdbDetail2.getMovie().getVoteAverage());
                                                                                                                                                        f91 f91Var = f91.a;
                                                                                                                                                        String string = detailActivity.getString(f91.f(detailActivity, mo2Var) ? R.string.added_to_favourites : R.string.removed_from_favourites);
                                                                                                                                                        xv1.e(string, "getString(...)");
                                                                                                                                                        df6.p(detailActivity, string, false);
                                                                                                                                                        detailActivity.K();
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 2:
                                                                                                                                                    int i14 = DetailActivity.P0;
                                                                                                                                                    pa.d(detailActivity);
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    int i15 = DetailActivity.P0;
                                                                                                                                                    TmdbDetail tmdbDetail3 = detailActivity.r0;
                                                                                                                                                    TmdbMovie movie2 = tmdbDetail3 != null ? tmdbDetail3.getMovie() : null;
                                                                                                                                                    List list = nj4.a;
                                                                                                                                                    String str2 = detailActivity.v0;
                                                                                                                                                    if (movie2 == null || (stringExtra2 = movie2.getTitle()) == null) {
                                                                                                                                                        stringExtra2 = detailActivity.getIntent().getStringExtra("title");
                                                                                                                                                    }
                                                                                                                                                    if (!nj4.a(detailActivity, str2, stringExtra2, movie2 != null ? movie2.getYear() : null)) {
                                                                                                                                                        String string2 = detailActivity.getString(R.string.detail_failed_load);
                                                                                                                                                        xv1.e(string2, "getString(...)");
                                                                                                                                                        df6.p(detailActivity, string2, false);
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    });
                                                                                                                                }
                                                                                                                                K();
                                                                                                                            }
                                                                                                                            a5 a5Var7 = this.q0;
                                                                                                                            if (a5Var7 == null) {
                                                                                                                                xv1.q("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            a5Var7.z.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: au0
                                                                                                                                public final /* synthetic */ DetailActivity S;

                                                                                                                                {
                                                                                                                                    this.S = this;
                                                                                                                                }

                                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                                public final void onClick(View view) {
                                                                                                                                    TmdbMovie movie;
                                                                                                                                    String stringExtra2;
                                                                                                                                    int i11 = i5;
                                                                                                                                    DetailActivity detailActivity = this.S;
                                                                                                                                    switch (i11) {
                                                                                                                                        case 0:
                                                                                                                                            int i12 = DetailActivity.P0;
                                                                                                                                            TmdbDetail tmdbDetail = detailActivity.r0;
                                                                                                                                            if (tmdbDetail != null && (movie = tmdbDetail.getMovie()) != null) {
                                                                                                                                                String str = xv1.a(movie.getMediaType(), "tv") ? "tv" : "movie";
                                                                                                                                                oi1.G(detailActivity, movie.getTitle(), "https://www.themoviedb.org/" + str + "/" + movie.getId());
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            break;
                                                                                                                                        case 1:
                                                                                                                                            int i13 = DetailActivity.P0;
                                                                                                                                            TmdbDetail tmdbDetail2 = detailActivity.r0;
                                                                                                                                            if (tmdbDetail2 != null) {
                                                                                                                                                mo2 mo2Var = new mo2(tmdbDetail2.getMovie().getId(), tmdbDetail2.getMovie().getMediaType(), tmdbDetail2.getMovie().getTitle(), tmdbDetail2.getMovie().getPosterPath(), tmdbDetail2.getMovie().getBackdropPath(), tmdbDetail2.getMovie().getYear(), tmdbDetail2.getMovie().getVoteAverage());
                                                                                                                                                f91 f91Var = f91.a;
                                                                                                                                                String string = detailActivity.getString(f91.f(detailActivity, mo2Var) ? R.string.added_to_favourites : R.string.removed_from_favourites);
                                                                                                                                                xv1.e(string, "getString(...)");
                                                                                                                                                df6.p(detailActivity, string, false);
                                                                                                                                                detailActivity.K();
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            break;
                                                                                                                                        case 2:
                                                                                                                                            int i14 = DetailActivity.P0;
                                                                                                                                            pa.d(detailActivity);
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            int i15 = DetailActivity.P0;
                                                                                                                                            TmdbDetail tmdbDetail3 = detailActivity.r0;
                                                                                                                                            TmdbMovie movie2 = tmdbDetail3 != null ? tmdbDetail3.getMovie() : null;
                                                                                                                                            List list = nj4.a;
                                                                                                                                            String str2 = detailActivity.v0;
                                                                                                                                            if (movie2 == null || (stringExtra2 = movie2.getTitle()) == null) {
                                                                                                                                                stringExtra2 = detailActivity.getIntent().getStringExtra("title");
                                                                                                                                            }
                                                                                                                                            if (!nj4.a(detailActivity, str2, stringExtra2, movie2 != null ? movie2.getYear() : null)) {
                                                                                                                                                String string2 = detailActivity.getString(R.string.detail_failed_load);
                                                                                                                                                xv1.e(string2, "getString(...)");
                                                                                                                                                df6.p(detailActivity, string2, false);
                                                                                                                                            }
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            });
                                                                                                                            i().a(this, new p(this, 4));
                                                                                                                            if (!c96.c(this)) {
                                                                                                                                a5 a5Var8 = this.q0;
                                                                                                                                if (a5Var8 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                View childAt = a5Var8.l.getChildAt(0);
                                                                                                                                ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                                                                                                                                if (viewGroup != null) {
                                                                                                                                    viewGroup.setFocusableInTouchMode(true);
                                                                                                                                    viewGroup.setDescendantFocusability(131072);
                                                                                                                                    viewGroup.requestFocus();
                                                                                                                                }
                                                                                                                            }
                                                                                                                            int intExtra2 = getIntent().getIntExtra(TranslateLanguage.INDONESIAN, 0);
                                                                                                                            String stringExtra2 = getIntent().getStringExtra("type");
                                                                                                                            if (stringExtra2 == null) {
                                                                                                                                stringExtra2 = "movie";
                                                                                                                            }
                                                                                                                            String stringExtra3 = getIntent().getStringExtra("title");
                                                                                                                            if (stringExtra3 == null) {
                                                                                                                                stringExtra3 = "";
                                                                                                                            }
                                                                                                                            List list = ix2.a;
                                                                                                                            boolean zH = ix2.h(this);
                                                                                                                            if (!zH) {
                                                                                                                                a5 a5Var9 = this.q0;
                                                                                                                                if (a5Var9 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                a5Var9.n.setText(stringExtra3);
                                                                                                                            }
                                                                                                                            this.w0 = stringExtra3;
                                                                                                                            if (!zH) {
                                                                                                                                B(getIntent().getStringExtra("poster"), getIntent().getStringExtra("backdrop"));
                                                                                                                            }
                                                                                                                            a5 a5Var10 = this.q0;
                                                                                                                            if (a5Var10 == null) {
                                                                                                                                xv1.q("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            a5Var10.v.setOnClickListener(new f3(this, stringExtra2, stringExtra3, i5));
                                                                                                                            a5 a5Var11 = this.q0;
                                                                                                                            if (a5Var11 == null) {
                                                                                                                                xv1.q("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            a5Var11.u.setOnClickListener(new tv(this, intExtra2, stringExtra2, stringExtra3));
                                                                                                                            a5 a5Var12 = this.q0;
                                                                                                                            if (a5Var12 == null) {
                                                                                                                                xv1.q("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            final int i11 = 3;
                                                                                                                            a5Var12.C.setOnClickListener(new View.OnClickListener(this) { // from class: au0
                                                                                                                                public final /* synthetic */ DetailActivity S;

                                                                                                                                {
                                                                                                                                    this.S = this;
                                                                                                                                }

                                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                                public final void onClick(View view) {
                                                                                                                                    TmdbMovie movie;
                                                                                                                                    String stringExtra4;
                                                                                                                                    int i12 = i11;
                                                                                                                                    DetailActivity detailActivity = this.S;
                                                                                                                                    switch (i12) {
                                                                                                                                        case 0:
                                                                                                                                            int i13 = DetailActivity.P0;
                                                                                                                                            TmdbDetail tmdbDetail = detailActivity.r0;
                                                                                                                                            if (tmdbDetail != null && (movie = tmdbDetail.getMovie()) != null) {
                                                                                                                                                String str = xv1.a(movie.getMediaType(), "tv") ? "tv" : "movie";
                                                                                                                                                oi1.G(detailActivity, movie.getTitle(), "https://www.themoviedb.org/" + str + "/" + movie.getId());
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            break;
                                                                                                                                        case 1:
                                                                                                                                            int i14 = DetailActivity.P0;
                                                                                                                                            TmdbDetail tmdbDetail2 = detailActivity.r0;
                                                                                                                                            if (tmdbDetail2 != null) {
                                                                                                                                                mo2 mo2Var = new mo2(tmdbDetail2.getMovie().getId(), tmdbDetail2.getMovie().getMediaType(), tmdbDetail2.getMovie().getTitle(), tmdbDetail2.getMovie().getPosterPath(), tmdbDetail2.getMovie().getBackdropPath(), tmdbDetail2.getMovie().getYear(), tmdbDetail2.getMovie().getVoteAverage());
                                                                                                                                                f91 f91Var = f91.a;
                                                                                                                                                String string = detailActivity.getString(f91.f(detailActivity, mo2Var) ? R.string.added_to_favourites : R.string.removed_from_favourites);
                                                                                                                                                xv1.e(string, "getString(...)");
                                                                                                                                                df6.p(detailActivity, string, false);
                                                                                                                                                detailActivity.K();
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            break;
                                                                                                                                        case 2:
                                                                                                                                            int i15 = DetailActivity.P0;
                                                                                                                                            pa.d(detailActivity);
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            int i16 = DetailActivity.P0;
                                                                                                                                            TmdbDetail tmdbDetail3 = detailActivity.r0;
                                                                                                                                            TmdbMovie movie2 = tmdbDetail3 != null ? tmdbDetail3.getMovie() : null;
                                                                                                                                            List list2 = nj4.a;
                                                                                                                                            String str2 = detailActivity.v0;
                                                                                                                                            if (movie2 == null || (stringExtra4 = movie2.getTitle()) == null) {
                                                                                                                                                stringExtra4 = detailActivity.getIntent().getStringExtra("title");
                                                                                                                                            }
                                                                                                                                            if (!nj4.a(detailActivity, str2, stringExtra4, movie2 != null ? movie2.getYear() : null)) {
                                                                                                                                                String string2 = detailActivity.getString(R.string.detail_failed_load);
                                                                                                                                                xv1.e(string2, "getString(...)");
                                                                                                                                                df6.p(detailActivity, string2, false);
                                                                                                                                            }
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            });
                                                                                                                            a5 a5Var13 = this.q0;
                                                                                                                            if (a5Var13 == null) {
                                                                                                                                xv1.q("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            a5Var13.C.setEnabled(false);
                                                                                                                            L(intExtra2, stringExtra2);
                                                                                                                            a5 a5Var14 = this.q0;
                                                                                                                            if (a5Var14 == null) {
                                                                                                                                xv1.q("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            for (MaterialButton materialButton6 : jc0.v(a5Var14.v, a5Var14.u, a5Var14.C, a5Var14.w)) {
                                                                                                                                materialButton6.setStateListAnimator(null);
                                                                                                                                w56.a(materialButton6);
                                                                                                                            }
                                                                                                                            l46.c(pi5.a(this), null, new iu0(intExtra2, stringExtra2, zH, this, null), 3);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        j93 j93Var = j93.a;
        if (j93.L(this, ((Number) this.B0.getValue()).intValue())) {
            return;
        }
        mi3 mi3Var = PlayerActivity.b9;
        if (z16.g(this)) {
            return;
        }
        z();
        String stringExtra = getIntent().getStringExtra("type");
        if (stringExtra == null) {
            stringExtra = "movie";
        }
        if (stringExtra.equals("tv")) {
            return;
        }
        int intExtra = getIntent().getIntExtra(TranslateLanguage.INDONESIAN, 0);
        d35 d35Var = d35.a;
        boolean zE = d35.e(this, intExtra, stringExtra);
        a5 a5Var = this.q0;
        if (a5Var != null) {
            a5Var.v.setText(getString(zE ? R.string.btn_continue_watching : R.string.btn_play));
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onStop() {
        super.onStop();
        String str = this.C0;
        b41 b41VarD = c41.d();
        e82 e82VarL = b41VarD != null ? b41VarD.l() : null;
        if (e82VarL != null) {
            e82VarL.d(str);
        }
    }

    public final int x() {
        TypedValue typedValue = new TypedValue();
        return getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics()) : (int) (getResources().getDisplayMetrics().density * 56);
    }

    public final void y(List list, int i, int i2) {
        if (i2 == this.s0) {
            return;
        }
        j93 j93Var = j93.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode = (TmdbApi$TmdbEpisode) obj;
            if (tmdbApi$TmdbEpisode.getAirDate() != null && !TmdbApi$TmdbEpisode.isUpcoming$default(tmdbApi$TmdbEpisode, null, 1, null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList2.add(Integer.valueOf(((TmdbApi$TmdbEpisode) obj2).getNumber()));
        }
        Integer numS = j93.S(this, i, i2, arrayList2);
        if (numS != null) {
            int iIntValue = numS.intValue();
            this.s0 = i2;
            this.t0 = iIntValue;
            I(true);
            a5 a5Var = this.q0;
            if (a5Var == null) {
                xv1.q("binding");
                throw null;
            }
            a5Var.v.setText(getString(R.string.play_episode_fmt, Integer.valueOf(i2), numS));
            H();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003b  */
    public final void z() {
        Integer num = this.y0;
        if (num != null) {
            int iIntValue = num.intValue();
            int intExtra = getIntent().getIntExtra(TranslateLanguage.INDONESIAN, 0);
            j93 j93Var = j93.a;
            qw2 qw2VarC = j93.C(this, intExtra);
            int iIntValue2 = ((Number) qw2VarC.R).intValue();
            int iIntValue3 = ((Number) qw2VarC.S).intValue();
            if (q46.d(iIntValue2, 1, iIntValue) != this.s0) {
                this.J0 = true;
            } else {
                if ((iIntValue3 < 1 ? 1 : iIntValue3) != this.t0) {
                    this.J0 = true;
                }
            }
            int iD = q46.d(iIntValue2, 1, iIntValue);
            this.s0 = iD;
            if (iIntValue3 < 1) {
                iIntValue3 = 1;
            }
            this.t0 = iIntValue3;
            a5 a5Var = this.q0;
            if (a5Var == null) {
                xv1.q("binding");
                throw null;
            }
            a5Var.v.setText(getString(R.string.play_episode_fmt, Integer.valueOf(iD), Integer.valueOf(this.t0)));
            H();
            int i = this.u0;
            int i2 = this.s0;
            this.u0 = i2;
            a5 a5Var2 = this.q0;
            if (a5Var2 == null) {
                xv1.q("binding");
                throw null;
            }
            a5Var2.w.setText(getString(R.string.season_fmt, Integer.valueOf(i2)));
            a5 a5Var3 = this.q0;
            if (a5Var3 == null) {
                xv1.q("binding");
                throw null;
            }
            if (a5Var3.s.getVisibility() == 0) {
                List list = (List) this.A0.get(Integer.valueOf(this.u0));
                int i3 = this.u0;
                if (i != i3 || list == null) {
                    G(intExtra);
                } else {
                    C(list, intExtra, i3);
                }
            }
        }
    }
}

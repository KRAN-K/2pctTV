package org.clipbox.player.tv;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.c;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.ao4;
import defpackage.as;
import defpackage.b41;
import defpackage.c24;
import defpackage.c41;
import defpackage.cd2;
import defpackage.cn4;
import defpackage.d35;
import defpackage.df6;
import defpackage.dh3;
import defpackage.di5;
import defpackage.dm3;
import defpackage.dn4;
import defpackage.e82;
import defpackage.en1;
import defpackage.en4;
import defpackage.f74;
import defpackage.f91;
import defpackage.fn4;
import defpackage.g62;
import defpackage.hj0;
import defpackage.hz2;
import defpackage.ic0;
import defpackage.ig0;
import defpackage.ix2;
import defpackage.j21;
import defpackage.j23;
import defpackage.j62;
import defpackage.j93;
import defpackage.jc0;
import defpackage.k62;
import defpackage.k7;
import defpackage.l46;
import defpackage.ln4;
import defpackage.m60;
import defpackage.me4;
import defpackage.mi3;
import defpackage.mo2;
import defpackage.n;
import defpackage.n3;
import defpackage.o56;
import defpackage.oo2;
import defpackage.p;
import defpackage.p66;
import defpackage.pi5;
import defpackage.q46;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.rv;
import defpackage.rw1;
import defpackage.tw1;
import defpackage.tz3;
import defpackage.ul4;
import defpackage.v01;
import defpackage.wu2;
import defpackage.x3;
import defpackage.x60;
import defpackage.x83;
import defpackage.xh0;
import defpackage.xm4;
import defpackage.xn4;
import defpackage.xv1;
import defpackage.y6;
import defpackage.y8;
import defpackage.ye6;
import defpackage.yr4;
import defpackage.z16;
import defpackage.z81;
import defpackage.z83;
import defpackage.zc;
import defpackage.zm4;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.api.TmdbImages;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvDetailActivity extends zc {
    public static final /* synthetic */ int Y0 = 0;
    public String B0;
    public TmdbDetail C0;
    public tw1 D0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public int M0;
    public int N0;
    public int O0;
    public ValueAnimator P0;
    public boolean Q0;
    public boolean R0;
    public Bitmap S0;
    public boolean T0;
    public boolean U0;
    public boolean V0;
    public String W0;
    public tz3 X0;
    public VerticalGridView q0;
    public ImageView r0;
    public View s0;
    public View t0;
    public View u0;
    public en1 w0;
    public View x0;
    public int y0;
    public final ArrayList v0 = new ArrayList();
    public String z0 = "movie";
    public String A0 = "";
    public int E0 = 1;
    public int F0 = 1;
    public int G0 = 1;
    public int H0 = -1;
    public final f74 I0 = di5.e(new en4(this, 3));

    public static String M(long j) {
        long jAbs = Math.abs(j);
        if (jAbs >= 1000000000) {
            return cd2.p("$", U(j / 1.0E9d), "B");
        }
        if (jAbs >= 1000000) {
            return cd2.p("$", U(j / 1000000.0d), "M");
        }
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Locale.US);
        currencyInstance.setMaximumFractionDigits(0);
        String str = currencyInstance.format(j);
        xv1.e(str, "format(...)");
        return str;
    }

    public static final void T(TvDetailActivity tvDetailActivity, View view, int i) {
        VerticalGridView verticalGridView = tvDetailActivity.q0;
        if (verticalGridView == null) {
            xv1.q("rowsView");
            throw null;
        }
        if (verticalGridView.getScrollState() == 0 || i <= 0) {
            tvDetailActivity.F(view, view.findViewById(R.id.tvDetailCopy));
            return;
        }
        VerticalGridView verticalGridView2 = tvDetailActivity.q0;
        if (verticalGridView2 != null) {
            verticalGridView2.postDelayed(new k7(i, tvDetailActivity, view, 15), 60L);
        } else {
            xv1.q("rowsView");
            throw null;
        }
    }

    public static String U(double d) {
        double dRint = Math.rint(d * 10.0d) / 10.0d;
        return dRint == Math.floor(dRint) ? String.valueOf((int) dRint) : String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dRint)}, 1));
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0322  */
    public static final void w(final TvDetailActivity tvDetailActivity, final View view) {
        String title;
        String strW;
        String tagline;
        boolean z;
        String overview;
        int i;
        tvDetailActivity.x0 = view;
        VerticalGridView verticalGridView = tvDetailActivity.q0;
        if (verticalGridView == null) {
            xv1.q("rowsView");
            throw null;
        }
        int height = verticalGridView.getHeight();
        Integer numValueOf = Integer.valueOf(height);
        if (height <= 0) {
            numValueOf = null;
        }
        int iIntValue = tvDetailActivity.J0 ? -2 : (int) ((numValueOf != null ? numValueOf.intValue() : tvDetailActivity.getResources().getDisplayMetrics().heightPixels) * 0.92f);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.height != iIntValue) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new dh3(-1, iIntValue);
            }
            layoutParams2.height = iIntValue;
            view.setLayoutParams(layoutParams2);
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.tvDetailLogo);
        TextView textView = (TextView) view.findViewById(R.id.tvDetailTitle);
        TextView textView2 = (TextView) view.findViewById(R.id.tvDetailGenres);
        TextView textView3 = (TextView) view.findViewById(R.id.tvDetailYear);
        TextView textView4 = (TextView) view.findViewById(R.id.tvDetailRuntime);
        TextView textView5 = (TextView) view.findViewById(R.id.tvDetailCert);
        TextView textView6 = (TextView) view.findViewById(R.id.tvDetailRating);
        TextView textView7 = (TextView) view.findViewById(R.id.tvDetailDirector);
        TextView textView8 = (TextView) view.findViewById(R.id.tvDetailOverview);
        TextView textView9 = (TextView) view.findViewById(R.id.tvDetailReadMore);
        TmdbDetail tmdbDetail = tvDetailActivity.C0;
        TmdbMovie movie = tmdbDetail != null ? tmdbDetail.getMovie() : null;
        View viewFindViewById = view.findViewById(R.id.tvDetailCopy);
        if (tmdbDetail == null && !tvDetailActivity.T0) {
            if (viewFindViewById == null) {
                return;
            }
            viewFindViewById.setAlpha(0.0f);
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            if (!tvDetailActivity.J0 || (i = tvDetailActivity.M0) <= 0) {
                layoutParams4.gravity = 8388691;
                layoutParams4.topMargin = 0;
                layoutParams4.bottomMargin = tvDetailActivity.getResources().getDimensionPixelSize(R.dimen.tv_safe_vertical);
            } else {
                layoutParams4.gravity = 8388659;
                layoutParams4.topMargin = i;
                layoutParams4.bottomMargin = 0;
            }
            viewFindViewById.setLayoutParams(layoutParams4);
        } else {
            movie = movie;
        }
        tvDetailActivity.N(view, tvDetailActivity.J0 && tvDetailActivity.N0 > 0);
        Bitmap bitmap = tvDetailActivity.S0;
        if (bitmap != null) {
            int i2 = tvDetailActivity.L0;
            if (i2 > 0) {
                imageView.setMaxHeight(i2);
            }
            imageView.setImageBitmap(bitmap);
            imageView.setVisibility(0);
            textView.setVisibility(8);
        } else {
            if (movie == null || (title = movie.getTitle()) == null) {
                title = tvDetailActivity.A0;
            }
            textView.setText(title);
            textView.setVisibility(0);
            imageView.setVisibility(8);
        }
        List<String> genres = tmdbDetail != null ? tmdbDetail.getGenres() : null;
        if (genres == null) {
            genres = j21.R;
        }
        textView2.setText(ic0.a0(genres, "  •  ", null, null, null, 62));
        CharSequence text = textView2.getText();
        xv1.e(text, "getText(...)");
        textView2.setVisibility(c24.J(text) ? 8 : 0);
        String year = movie != null ? movie.getYear() : null;
        if (year == null) {
            year = "";
        }
        textView3.setText(year);
        CharSequence text2 = textView3.getText();
        xv1.e(text2, "getText(...)");
        textView3.setVisibility(c24.J(text2) ? 8 : 0);
        int runtime = tmdbDetail != null ? tmdbDetail.getRuntime() : 0;
        textView4.setText(runtime > 0 ? tvDetailActivity.Q(runtime) : "");
        textView4.setVisibility(runtime > 0 ? 0 : 8);
        if (tmdbDetail != null) {
            me4 me4Var = me4.a;
            if (me4.W(tmdbDetail.getMovie())) {
                String string = tvDetailActivity.getString(R.string.title_not_available);
                xv1.e(string, "getString(...)");
                df6.w(tvDetailActivity, string, true).show();
                tvDetailActivity.finish();
                return;
            }
        }
        List list = ix2.a;
        if (ix2.b(tvDetailActivity, tmdbDetail != null ? tmdbDetail.getCertification() : null)) {
            String string2 = tvDetailActivity.getString(R.string.parental_blocked_toast);
            xv1.e(string2, "getString(...)");
            df6.w(tvDetailActivity, string2, true).show();
            tvDetailActivity.finish();
            return;
        }
        Object obj = y8.a;
        String strA = y8.a(tvDetailActivity, tmdbDetail != null ? tmdbDetail.getCertification() : null);
        if (strA == null) {
            strA = "";
        }
        textView5.setText(strA);
        CharSequence text3 = textView5.getText();
        xv1.e(text3, "getText(...)");
        textView5.setVisibility(c24.J(text3) ? 8 : 0);
        TextView textView10 = (TextView) view.findViewById(R.id.tvDetailUnreleased);
        if (textView10 != null) {
            if (tmdbDetail != null && tmdbDetail.getUnreleased()) {
                String string3 = tvDetailActivity.getString(R.string.detail_unreleased);
                xv1.e(string3, "getString(...)");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string3);
                spannableStringBuilder.setSpan(new StyleSpan(1), 0, string3.length(), 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FFC14D")), 0, string3.length(), 33);
                spannableStringBuilder.append((CharSequence) "  ·  ");
                spannableStringBuilder.append((CharSequence) tvDetailActivity.getString(R.string.detail_unreleased_note));
                textView10.setText(spannableStringBuilder);
            }
            textView10.setVisibility((tmdbDetail == null || !tmdbDetail.getUnreleased()) ? 8 : 0);
        }
        double voteAverage = movie != null ? movie.getVoteAverage() : 0.0d;
        textView6.setText(voteAverage > 0.0d ? String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(voteAverage)}, 1)) : "");
        textView6.setVisibility(voteAverage > 0.0d ? 0 : 8);
        tw1 tw1Var = tvDetailActivity.D0;
        if (tw1Var != null) {
            tw1 tw1VarT = tw1Var.t("credits");
            rw1 rw1VarS = tw1VarT != null ? tw1VarT.s("crew") : null;
            if (rw1VarS != null) {
                int size = rw1VarS.R.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        tw1 tw1VarJ = rw1VarS.j(i3);
                        if (tw1VarJ != null && xv1.a(tw1VarJ.w("job", ""), "Director")) {
                            strW = tw1VarJ.w("name", "");
                            xv1.c(strW);
                            if (!c24.J(strW) && !strW.equals("null")) {
                                break;
                            } else {
                                break;
                            }
                        }
                        i3++;
                    }
                    strW = null;
                    break;
                }
            } else {
                strW = null;
                break;
            }
        } else {
            strW = null;
            break;
        }
        String string4 = strW != null ? tvDetailActivity.getString(R.string.tv_director_fmt, strW) : null;
        if (string4 == null) {
            string4 = "";
        }
        textView7.setText(string4);
        textView7.setVisibility(strW == null ? 8 : 0);
        TextView textView11 = (TextView) view.findViewById(R.id.tvDetailTagline);
        if (tmdbDetail == null || (tagline = tmdbDetail.getTagline()) == null || c24.J(tagline)) {
            tagline = null;
        }
        String strP = tagline != null ? cd2.p("“", tagline, "”") : null;
        if (strP == null) {
            strP = "";
        }
        textView11.setText(strP);
        textView11.setVisibility((tagline == null || tvDetailActivity.K0) ? 8 : 0);
        String string5 = (movie == null || (overview = movie.getOverview()) == null || c24.J(overview)) ? null : overview;
        if (string5 == null) {
            string5 = tvDetailActivity.getString(R.string.no_description_available);
        }
        textView8.setText(string5);
        int i4 = 3;
        textView8.setMaxLines(3);
        int dimensionPixelSize = tvDetailActivity.getResources().getDimensionPixelSize(R.dimen.tv_detail_text_max_width);
        CharSequence text4 = textView8.getText();
        CharSequence charSequence = text4 != null ? text4 : "";
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textView8.getPaint(), dimensionPixelSize).setLineSpacing(textView8.getLineSpacingExtra(), textView8.getLineSpacingMultiplier()).setIncludePad(textView8.getIncludeFontPadding()).build();
        xv1.e(staticLayoutBuild, "build(...)");
        textView9.setVisibility(staticLayoutBuild.getLineCount() > 3 ? 0 : 8);
        textView8.setMaxLines(tvDetailActivity.J0 ? 60 : 3);
        final View viewFindViewById2 = view.findViewById(R.id.tvDetailCopy);
        if (viewFindViewById2 != null) {
            if (viewFindViewById2.getTag(R.id.tv_clearance_watch) == null) {
                viewFindViewById2.setTag(R.id.tv_clearance_watch, Boolean.TRUE);
                viewFindViewById2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: ym4
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                        int i13 = TvDetailActivity.Y0;
                        View view3 = view;
                        xv1.f(view3, "$head");
                        viewFindViewById2.post(new zm4(tvDetailActivity, view3, 0));
                    }
                });
            }
            wu2.a(viewFindViewById2, new xh0(viewFindViewById2, tvDetailActivity, view, 4));
        }
        textView9.setText(tvDetailActivity.J0 ? R.string.tv_read_less : R.string.tv_read_more);
        textView9.setNextFocusRightId(textView9.getId());
        textView9.setNextFocusLeftId(textView9.getId());
        textView9.setOnClickListener(new m60(tvDetailActivity, view, textView8, textView9, 6));
        View viewFindViewById3 = view.findViewById(R.id.tvDetailPlay);
        View viewFindViewById4 = view.findViewById(R.id.tvDetailAdd);
        View viewFindViewById5 = view.findViewById(R.id.tvDetailFav);
        View viewFindViewById6 = view.findViewById(R.id.tvDetailList);
        View viewFindViewById7 = view.findViewById(R.id.tvDetailTrailer);
        View viewFindViewById8 = view.findViewById(R.id.tvDetailReadMore);
        boolean z2 = xn4.a;
        xv1.c(viewFindViewById3);
        final int i5 = 0;
        xn4.b(viewFindViewById3, 28.0f, false, 8);
        xv1.c(viewFindViewById4);
        xn4.b(viewFindViewById4, 22.0f, false, 8);
        xv1.c(viewFindViewById5);
        xn4.b(viewFindViewById5, 22.0f, false, 8);
        xv1.c(viewFindViewById6);
        xn4.b(viewFindViewById6, 22.0f, false, 8);
        xv1.c(viewFindViewById7);
        xn4.b(viewFindViewById7, 22.0f, false, 8);
        xv1.c(viewFindViewById8);
        xn4.b(viewFindViewById8, 8.0f, false, 8);
        tvDetailActivity.C(view);
        final int i6 = 1;
        viewFindViewById3.setOnClickListener(new xm4(tvDetailActivity, i6));
        viewFindViewById4.setOnClickListener(new View.OnClickListener(tvDetailActivity) { // from class: bn4
            public final /* synthetic */ TvDetailActivity S;

            {
                this.S = tvDetailActivity;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i5;
                View view3 = view;
                TvDetailActivity tvDetailActivity2 = this.S;
                switch (i7) {
                    case 0:
                        int i8 = TvDetailActivity.Y0;
                        xv1.f(view3, "$view");
                        mo2 mo2VarI = tvDetailActivity2.I();
                        if (mo2VarI != null) {
                            oo2 oo2Var = oo2.a;
                            oo2.i(tvDetailActivity2, mo2VarI);
                            tvDetailActivity2.A(view3);
                            df6.m(tvDetailActivity2, oo2.d(tvDetailActivity2, tvDetailActivity2.y0, tvDetailActivity2.z0) ? R.string.added_to_my_list : R.string.removed_from_my_list, false);
                            break;
                        }
                        break;
                    default:
                        int i9 = TvDetailActivity.Y0;
                        xv1.f(view3, "$view");
                        mo2 mo2VarI2 = tvDetailActivity2.I();
                        if (mo2VarI2 != null) {
                            f91 f91Var = f91.a;
                            f91.f(tvDetailActivity2, mo2VarI2);
                            tvDetailActivity2.A(view3);
                            df6.m(tvDetailActivity2, f91.b(tvDetailActivity2, tvDetailActivity2.y0, tvDetailActivity2.z0) ? R.string.added_to_favourites : R.string.removed_from_favourites, false);
                            break;
                        }
                        break;
                }
            }
        });
        viewFindViewById5.setOnClickListener(new View.OnClickListener(tvDetailActivity) { // from class: bn4
            public final /* synthetic */ TvDetailActivity S;

            {
                this.S = tvDetailActivity;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i6;
                View view3 = view;
                TvDetailActivity tvDetailActivity2 = this.S;
                switch (i7) {
                    case 0:
                        int i8 = TvDetailActivity.Y0;
                        xv1.f(view3, "$view");
                        mo2 mo2VarI = tvDetailActivity2.I();
                        if (mo2VarI != null) {
                            oo2 oo2Var = oo2.a;
                            oo2.i(tvDetailActivity2, mo2VarI);
                            tvDetailActivity2.A(view3);
                            df6.m(tvDetailActivity2, oo2.d(tvDetailActivity2, tvDetailActivity2.y0, tvDetailActivity2.z0) ? R.string.added_to_my_list : R.string.removed_from_my_list, false);
                            break;
                        }
                        break;
                    default:
                        int i9 = TvDetailActivity.Y0;
                        xv1.f(view3, "$view");
                        mo2 mo2VarI2 = tvDetailActivity2.I();
                        if (mo2VarI2 != null) {
                            f91 f91Var = f91.a;
                            f91.f(tvDetailActivity2, mo2VarI2);
                            tvDetailActivity2.A(view3);
                            df6.m(tvDetailActivity2, f91.b(tvDetailActivity2, tvDetailActivity2.y0, tvDetailActivity2.z0) ? R.string.added_to_favourites : R.string.removed_from_favourites, false);
                            break;
                        }
                        break;
                }
            }
        });
        viewFindViewById6.setOnClickListener(new xm4(tvDetailActivity, 2));
        viewFindViewById7.setOnClickListener(new xm4(tvDetailActivity, i4));
        tvDetailActivity.A(view);
        if (tvDetailActivity.Q0) {
            z = true;
        } else {
            z = true;
            viewFindViewById3.post(new zm4(tvDetailActivity, viewFindViewById3, 1));
        }
        tvDetailActivity.B(view);
        tvDetailActivity.D(view);
        if (tvDetailActivity.R0) {
            return;
        }
        tvDetailActivity.R0 = z;
        if (viewFindViewById != null) {
            viewFindViewById.setAlpha(0.0f);
        }
        if (viewFindViewById == null || viewFindViewById.getAlpha() >= 1.0f) {
            return;
        }
        viewFindViewById.animate().cancel();
        viewFindViewById.animate().alpha(1.0f).setDuration(220L).start();
    }

    public static final void x(TvDetailActivity tvDetailActivity, int i, TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode) {
        j93 j93Var = j93.a;
        boolean zY = j93.y(tvDetailActivity, tvDetailActivity.y0, i, tmdbApi$TmdbEpisode.getNumber());
        List listV = jc0.v(tvDetailActivity.getString(R.string.episode_info), tvDetailActivity.getString(zY ? R.string.episode_mark_unwatched : R.string.episode_mark_watched), tvDetailActivity.getString(R.string.share));
        String string = tvDetailActivity.getString(R.string.tv_episode_title_fmt, Integer.valueOf(tmdbApi$TmdbEpisode.getNumber()), tmdbApi$TmdbEpisode.getName());
        xv1.e(string, "getString(...)");
        v01.A(tvDetailActivity, string, listV, -1, null, null, null, new fn4(tvDetailActivity, tmdbApi$TmdbEpisode, i, zY), 240);
    }

    public static final void y(TvDetailActivity tvDetailActivity, TmdbMovie tmdbMovie) {
        Intent intent = new Intent(tvDetailActivity, (Class<?>) TvDetailActivity.class);
        intent.putExtra("tv_detail_id", tmdbMovie.getId());
        intent.putExtra("tv_detail_type", tmdbMovie.getMediaType());
        intent.putExtra("tv_detail_title", tmdbMovie.getTitle());
        intent.putExtra("tv_detail_backdrop", tmdbMovie.getBackdropPath());
        tvDetailActivity.startActivity(intent);
    }

    public static final void z(TvDetailActivity tvDetailActivity) {
        ImageView imageView = tvDetailActivity.r0;
        if (imageView == null) {
            xv1.q("backdrop");
            throw null;
        }
        if (imageView.getDrawable() != null) {
            return;
        }
        j93 j93Var = j93.a;
        String strN0 = j93.n0(tvDetailActivity);
        if (strN0.equals("art")) {
            strN0 = (String) jc0.v("midnight", "ocean", "sunset").get(Math.floorMod(tvDetailActivity.y0, 3));
        }
        int i = tvDetailActivity.getResources().getDisplayMetrics().widthPixels / 2;
        ao4 ao4Var = ao4.a;
        xv1.f(strN0, "style");
        tvDetailActivity.O(ao4.g(i, (i * 9) / 16, strN0));
        ImageView imageView2 = tvDetailActivity.r0;
        if (imageView2 == null) {
            xv1.q("backdrop");
            throw null;
        }
        if (imageView2.getAlpha() >= 1.0f) {
            return;
        }
        imageView2.animate().cancel();
        imageView2.animate().alpha(1.0f).setDuration(220L).start();
    }

    public final void A(View view) {
        ImageView imageView;
        C(view);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.tvDetailAdd);
        if (imageView2 == null || (imageView = (ImageView) view.findViewById(R.id.tvDetailFav)) == null) {
            return;
        }
        oo2 oo2Var = oo2.a;
        boolean zD = oo2.d(this, this.y0, this.z0);
        f91 f91Var = f91.a;
        boolean zB = f91.b(this, this.y0, this.z0);
        imageView2.setImageResource(zD ? R.drawable.ic_check : R.drawable.ic_plus);
        int i = R.drawable.tv_circle_translucent;
        imageView2.setBackgroundResource(zD ? R.drawable.tv_circle_on : R.drawable.tv_circle_translucent);
        imageView.setImageResource(zB ? R.drawable.ic_star : R.drawable.ic_star_outline);
        if (zB) {
            i = R.drawable.tv_circle_on;
        }
        imageView.setBackgroundResource(i);
        imageView.setColorFilter(zB ? -8960 : hj0.a(this, R.color.tv_text_primary));
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:129:0x022e  */
    /* JADX WARN: Code duplicated, block: B:148:0x028e  */
    /* JADX WARN: Code duplicated, block: B:152:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0125  */
    /* JADX WARN: Code duplicated, block: B:70:0x013e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0143 A[PHI: r0
  0x0143: PHI (r0v74 ??) = (r0v4 ??), (r0v78 ??) binds: [B:80:0x0159, B:71:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0145  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r0v110 */
    /* JADX WARN: Type inference failed for: r0v111 */
    /* JADX WARN: Type inference failed for: r0v112 */
    /* JADX WARN: Type inference failed for: r0v113 */
    /* JADX WARN: Type inference failed for: r0v114 */
    /* JADX WARN: Type inference failed for: r0v115 */
    /* JADX WARN: Type inference failed for: r0v116 */
    /* JADX WARN: Type inference failed for: r0v117 */
    /* JADX WARN: Type inference failed for: r0v118 */
    /* JADX WARN: Type inference failed for: r0v119 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v120 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v122 */
    /* JADX WARN: Type inference failed for: r0v123 */
    /* JADX WARN: Type inference failed for: r0v124 */
    /* JADX WARN: Type inference failed for: r0v125 */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v71, types: [java.text.DateFormat, java.text.SimpleDateFormat] */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    public final void B(View view) {
        View viewFindViewById;
        Throwable th;
        ?? r2;
        ?? W;
        boolean z;
        String strW;
        ?? r0;
        Integer seasons;
        Object objA;
        String strW2;
        String strW3;
        Object objA2;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.tvDetailFactRows);
        if (linearLayout == null || (viewFindViewById = view.findViewById(R.id.tvDetailFacts)) == null) {
            return;
        }
        tw1 tw1Var = this.D0;
        TmdbDetail tmdbDetail = this.C0;
        ArrayList arrayList = new ArrayList();
        int runtime = tmdbDetail != null ? tmdbDetail.getRuntime() : 0;
        Integer numValueOf = Integer.valueOf(runtime);
        if (runtime <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            arrayList.add(new qw2(getString(R.string.tv_fact_runtime), Q(numValueOf.intValue())));
        }
        if (tw1Var == null || (strW3 = tw1Var.w("original_language", "")) == null) {
            th = null;
        } else {
            String str = (c24.J(strW3) || strW3.equals("null")) ? null : strW3;
            if (str != null) {
                String string = getString(R.string.tv_fact_language);
                try {
                    Locale localeForLanguageTag = Locale.forLanguageTag(str);
                    th = null;
                    try {
                        Locale localeB = new j62(new k62(ig0.a(getResources().getConfiguration()))).b(0);
                        if (localeB == null) {
                            localeB = Locale.US;
                            xv1.e(localeB, "US");
                        }
                        objA2 = localeForLanguageTag.getDisplayLanguage(localeB);
                    } catch (Throwable th2) {
                        th = th2;
                        objA2 = o56.a(th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = null;
                }
                if (objA2 instanceof dm3) {
                    objA2 = th;
                }
                String upperCase = (String) objA2;
                if (upperCase == null || c24.J(upperCase) || upperCase.equalsIgnoreCase(str)) {
                    Locale locale = Locale.US;
                    xv1.e(locale, "US");
                    upperCase = str.toUpperCase(locale);
                    xv1.e(upperCase, "toUpperCase(...)");
                } else if (upperCase.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    char cCharAt = upperCase.charAt(0);
                    Locale localeB2 = new j62(new k62(ig0.a(getResources().getConfiguration()))).b(0);
                    if (localeB2 == null) {
                        localeB2 = Locale.US;
                        xv1.e(localeB2, "US");
                    }
                    sb.append((Object) p66.f(cCharAt, localeB2));
                    String strSubstring = upperCase.substring(1);
                    xv1.e(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    upperCase = sb.toString();
                }
                arrayList.add(new qw2(string, upperCase));
            } else {
                th = null;
            }
        }
        if (tw1Var != null && (strW2 = tw1Var.w("release_date", "")) != null) {
            if (c24.J(strW2)) {
                W = th;
            } else {
                boolean zEquals = strW2.equals("null");
                W = strW2;
                if (zEquals) {
                    W = th;
                }
            }
            if (W == 0) {
                if (tw1Var != null) {
                }
                r2 = th;
            } else {
                r2 = W;
            }
        } else if (tw1Var != null || (W = tw1Var.w("first_air_date", "")) == 0 || c24.J(W) || W.equals("null")) {
            r2 = th;
        } else {
            r2 = W;
        }
        if (r2 != 0) {
            String string2 = getString(R.string.tv_fact_release);
            try {
                Date date = new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(r2);
                DateFormat dateInstance = DateFormat.getDateInstance(2);
                xv1.c(date);
                objA = dateInstance.format(date);
            } catch (Throwable th4) {
                objA = o56.a(th4);
            }
            ?? r3 = r2;
            if (!(objA instanceof dm3)) {
                r3 = objA;
            }
            arrayList.add(new qw2(string2, (String) r3));
        }
        if (xv1.a(this.z0, "tv")) {
            int iIntValue = (tmdbDetail == null || (seasons = tmdbDetail.getSeasons()) == null) ? 0 : seasons.intValue();
            ?? ValueOf = Integer.valueOf(iIntValue);
            if (iIntValue <= 0) {
                ValueOf = th;
            }
            if (ValueOf != 0) {
                arrayList.add(new qw2(getString(R.string.tv_fact_seasons), String.valueOf(ValueOf.intValue())));
            }
            if (tw1Var != null && (strW = tw1Var.w("status", "")) != null) {
                if (c24.J(strW)) {
                    r0 = th;
                } else {
                    boolean zEquals2 = strW.equals("null");
                    r0 = strW;
                    if (zEquals2) {
                        r0 = th;
                    }
                }
                if (r0 != 0) {
                    String string3 = getString(R.string.tv_fact_status);
                    String lowerCase = c24.p0(r0).toString().toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    ?? r1 = r0;
                    switch (lowerCase.hashCode()) {
                        case -1036972635:
                            r1 = r0;
                            if (lowerCase.equals("returning series")) {
                                String string4 = getString(R.string.tv_status_returning);
                                xv1.e(string4, "getString(...)");
                                r1 = string4;
                            }
                            break;
                        case -551298755:
                            r1 = r0;
                            if (lowerCase.equals("released")) {
                                String string5 = getString(R.string.tv_status_released);
                                xv1.e(string5, "getString(...)");
                                r1 = string5;
                            }
                            break;
                        case -493887036:
                            r1 = r0;
                            if (lowerCase.equals("planned")) {
                                String string6 = getString(R.string.tv_status_planned);
                                xv1.e(string6, "getString(...)");
                                r1 = string6;
                            }
                            break;
                        case -443085767:
                            r1 = r0;
                            if (lowerCase.equals("post production")) {
                                String string7 = getString(R.string.tv_status_post_production);
                                xv1.e(string7, "getString(...)");
                                r1 = string7;
                            }
                            break;
                        case -123173735:
                            r1 = r0;
                            if (lowerCase.equals("canceled")) {
                                String string8 = getString(R.string.tv_status_canceled);
                                xv1.e(string8, "getString(...)");
                                r1 = string8;
                            }
                            break;
                        case 96651962:
                            r1 = r0;
                            if (lowerCase.equals("ended")) {
                                String string9 = getString(R.string.tv_status_ended);
                                xv1.e(string9, "getString(...)");
                                r1 = string9;
                            }
                            break;
                        case 106669752:
                            r1 = r0;
                            if (lowerCase.equals("pilot")) {
                                String string10 = getString(R.string.tv_status_pilot);
                                xv1.e(string10, "getString(...)");
                                r1 = string10;
                            }
                            break;
                        case 476588369:
                            r1 = r0;
                            if (lowerCase.equals("cancelled")) {
                                String string11 = getString(R.string.tv_status_canceled);
                                xv1.e(string11, "getString(...)");
                                r1 = string11;
                            }
                            break;
                        case 656802452:
                            r1 = r0;
                            if (lowerCase.equals("in production")) {
                                String string12 = getString(R.string.tv_status_in_production);
                                xv1.e(string12, "getString(...)");
                                r1 = string12;
                            }
                            break;
                        case 802317473:
                            r1 = r0;
                            if (lowerCase.equals("rumoured")) {
                                String string13 = getString(R.string.tv_status_rumored);
                                xv1.e(string13, "getString(...)");
                                r1 = string13;
                            }
                            break;
                        case 1549898572:
                            r1 = r0;
                            if (lowerCase.equals("rumored")) {
                                String string14 = getString(R.string.tv_status_rumored);
                                xv1.e(string14, "getString(...)");
                                r1 = string14;
                            }
                            break;
                        case 1966350342:
                            r1 = r0;
                            if (lowerCase.equals("post-production")) {
                                String string15 = getString(R.string.tv_status_post_production);
                                xv1.e(string15, "getString(...)");
                                r1 = string15;
                            }
                            break;
                    }
                    arrayList.add(new qw2(string3, r1));
                }
            }
        } else {
            if (tw1Var != null) {
                long jU = tw1Var.u(0L, "budget");
                ?? ValueOf2 = Long.valueOf(jU);
                if (jU <= 0) {
                    ValueOf2 = th;
                }
                if (ValueOf2 != 0) {
                    arrayList.add(new qw2(getString(R.string.tv_fact_budget), M(ValueOf2.longValue())));
                }
            }
            if (tw1Var != null) {
                long jU2 = tw1Var.u(0L, "revenue");
                ?? ValueOf3 = Long.valueOf(jU2);
                if (jU2 <= 0) {
                    ValueOf3 = th;
                }
                if (ValueOf3 != 0) {
                    arrayList.add(new qw2(getString(R.string.tv_fact_revenue), M(ValueOf3.longValue())));
                }
            }
        }
        viewFindViewById.setVisibility(arrayList.isEmpty() ? 8 : 0);
        if (arrayList.isEmpty() || linearLayout.getChildCount() != 0 || (this.U0 && !this.V0)) {
            z = false;
        } else {
            z = false;
            new View[]{viewFindViewById}[0].setAlpha(0.0f);
        }
        this.V0 = z;
        linearLayout.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int i3 = i2 + 1;
            if (i2 < 0) {
                jc0.A();
                throw th;
            }
            qw2 qw2Var = (qw2) obj;
            String str2 = (String) qw2Var.R;
            String str3 = (String) qw2Var.S;
            if (i2 > 0) {
                View view2 = new View(this);
                view2.setBackgroundResource(R.drawable.tv_hairline);
                int i4 = (int) view2.getResources().getDisplayMetrics().density;
                if (i4 < 1) {
                    i4 = 1;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, i4);
                layoutParams.setMarginStart((int) (24 * view2.getResources().getDisplayMetrics().density));
                layoutParams.setMarginEnd(layoutParams.getMarginStart());
                view2.setLayoutParams(layoutParams);
                linearLayout.addView(view2);
            }
            View viewInflate = layoutInflaterFrom.inflate(R.layout.tv_fact_row, (ViewGroup) linearLayout, false);
            ((TextView) viewInflate.findViewById(R.id.tvFactLabel)).setText(str2);
            ((TextView) viewInflate.findViewById(R.id.tvFactValue)).setText(str3);
            linearLayout.addView(viewInflate);
            i2 = i3;
        }
        if (arrayList.isEmpty() || viewFindViewById.getAlpha() >= 1.0f) {
            return;
        }
        viewFindViewById.animate().cancel();
        viewFindViewById.animate().alpha(1.0f).setDuration(220L).start();
    }

    public final void C(View view) {
        int i;
        TextView textView = (TextView) view.findViewById(R.id.tvDetailPlayLabel);
        if (textView == null) {
            return;
        }
        if (xv1.a(this.z0, "tv") && (i = this.E0) >= 1 && this.F0 >= 1) {
            textView.setText(getString(R.string.play_episode_fmt, Integer.valueOf(i), Integer.valueOf(this.F0)));
        } else {
            d35 d35Var = d35.a;
            textView.setText(d35.e(this, this.y0, this.z0) ? R.string.btn_resume : R.string.btn_play);
        }
    }

    public final void D(View view) {
        String strUrl;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.tvDetailStudios);
        if (linearLayout == null) {
            return;
        }
        tw1 tw1Var = this.D0;
        rw1 rw1VarS = tw1Var != null ? tw1Var.s("production_companies") : null;
        linearLayout.removeAllViews();
        if (rw1VarS != null) {
            ArrayList arrayList = rw1VarS.R;
            if (arrayList.size() == 0) {
                return;
            }
            ArrayList arrayList2 = new ArrayList(3);
            int size = arrayList.size();
            for (int i = 0; i < size && arrayList2.size() < 3; i++) {
                tw1 tw1VarJ = rw1VarS.j(i);
                if (tw1VarJ != null) {
                    String strW = tw1VarJ.w("logo_path", "");
                    xv1.c(strW);
                    if (c24.J(strW) || strW.equals("null")) {
                        strW = null;
                    }
                    if (strW != null && (strUrl = TmdbImages.INSTANCE.url(strW, "w300")) != null) {
                        arrayList2.add(strUrl);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            l46.c(pi5.a(this), null, new cn4(arrayList2, this, linearLayout, getResources().getDisplayMetrics().density, null), 3);
        }
    }

    public final void E(View view) {
        View viewFindViewById;
        TextView textView;
        if (isFinishing() || isDestroyed() || this.J0) {
            return;
        }
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView == null) {
            xv1.q("rowsView");
            throw null;
        }
        if (verticalGridView.getSelectedPosition() != 0 || (viewFindViewById = view.findViewById(R.id.tvDetailCopy)) == null || (textView = (TextView) view.findViewById(R.id.tvDetailTagline)) == null) {
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.tvDetailLogo);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.tv_detail_back_clearance);
        View view2 = this.u0;
        if (view2 == null) {
            xv1.q("backButton");
            throw null;
        }
        int bottom = view2.getBottom();
        Integer numValueOf = Integer.valueOf(bottom);
        if (bottom <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = (numValueOf.intValue() + dimensionPixelSize) - (viewFindViewById.getTop() + view.getTop());
            if (iIntValue <= 0) {
                return;
            }
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.tv_detail_logo_min_height);
            if (imageView == null || imageView.getVisibility() != 0 || imageView.getHeight() <= 0) {
                imageView = null;
            }
            int height = (imageView != null ? imageView.getHeight() : 0) - dimensionPixelSize2;
            if (height < 0) {
                height = 0;
            }
            if (iIntValue > height && !this.K0 && textView.getVisibility() == 0) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
                this.K0 = true;
                textView.setVisibility(8);
                iIntValue -= textView.getHeight() + i;
            }
            if (iIntValue <= 0 || imageView == null || height <= 0) {
                return;
            }
            int height2 = imageView.getHeight() - Math.min(iIntValue, height);
            this.L0 = height2;
            imageView.setMaxHeight(height2);
            imageView.requestLayout();
        }
    }

    public final void F(View view, View view2) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (!this.J0 || view2 == null) {
            H(0);
            return;
        }
        int top = view.getTop() + this.O0;
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView == null) {
            xv1.q("rowsView");
            throw null;
        }
        int bottom = (view2.getBottom() + top) - (verticalGridView.getHeight() - getResources().getDimensionPixelSize(R.dimen.tv_safe_vertical));
        H(bottom >= 0 ? bottom : 0);
    }

    public final void G() {
        String title;
        String backdropPath;
        String year;
        if (ye6.a(this)) {
            TmdbDetail tmdbDetail = this.C0;
            TmdbMovie movie = tmdbDetail != null ? tmdbDetail.getMovie() : null;
            d35 d35Var = d35.a;
            int id = movie != null ? movie.getId() : this.y0;
            String str = this.z0;
            if (movie == null || (title = movie.getTitle()) == null) {
                title = this.A0;
            }
            String str2 = title;
            String posterPath = movie != null ? movie.getPosterPath() : null;
            if (movie == null || (backdropPath = movie.getBackdropPath()) == null) {
                backdropPath = this.B0;
            }
            String str3 = backdropPath;
            if (movie == null || (year = movie.getYear()) == null) {
                year = "";
            }
            d35.a(this, id, str, str2, posterPath, str3, year, movie != null ? movie.getVoteAverage() : 0.0d);
            P().b(this);
        }
    }

    public final void H(int i) {
        ValueAnimator valueAnimator = this.P0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.O0;
        if (i2 == i) {
            if (i == 0) {
                R();
                return;
            }
            return;
        }
        if (i2 == 0) {
            VerticalGridView verticalGridView = this.q0;
            if (verticalGridView == null) {
                xv1.q("rowsView");
                throw null;
            }
            verticalGridView.setWindowAlignment(0);
            VerticalGridView verticalGridView2 = this.q0;
            if (verticalGridView2 == null) {
                xv1.q("rowsView");
                throw null;
            }
            verticalGridView2.setWindowAlignmentOffsetPercent(-1.0f);
            VerticalGridView verticalGridView3 = this.q0;
            if (verticalGridView3 == null) {
                xv1.q("rowsView");
                throw null;
            }
            verticalGridView3.setWindowAlignmentOffset(0);
            VerticalGridView verticalGridView4 = this.q0;
            if (verticalGridView4 == null) {
                xv1.q("rowsView");
                throw null;
            }
            verticalGridView4.setItemAlignmentOffset(0);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i);
        valueAnimatorOfInt.setDuration(280L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new y6(this, 7));
        valueAnimatorOfInt.addListener(new x3(this, 10));
        valueAnimatorOfInt.start();
        this.P0 = valueAnimatorOfInt;
    }

    public final mo2 I() {
        TmdbMovie movie;
        TmdbDetail tmdbDetail = this.C0;
        if (tmdbDetail == null || (movie = tmdbDetail.getMovie()) == null) {
            return null;
        }
        int id = movie.getId();
        String mediaType = movie.getMediaType();
        if (c24.J(mediaType)) {
            mediaType = this.z0;
        }
        return new mo2(id, mediaType, movie.getTitle(), movie.getPosterPath(), movie.getBackdropPath(), movie.getYear(), movie.getVoteAverage());
    }

    public final void J() {
        l46.c(pi5.a(this), null, new n3(this, null), 3);
    }

    public final void K(String str) {
        String strUrl = TmdbImages.INSTANCE.url(str, "w1280");
        if (strUrl == null) {
            return;
        }
        x83 x83Var = x83.a;
        Bitmap bitmapB = x83.b(strUrl);
        qj0 qj0Var = null;
        if (bitmapB == null) {
            l46.c(pi5.a(this), null, new ul4(this, str, qj0Var, 5), 3);
            return;
        }
        O(bitmapB);
        ImageView imageView = this.r0;
        if (imageView != null) {
            imageView.setAlpha(1.0f);
        } else {
            xv1.q("backdrop");
            throw null;
        }
    }

    public final void L() {
        int i = this.H0;
        Integer numValueOf = Integer.valueOf(i);
        if (i < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            l46.c(pi5.a(this), null, new j23(this, this.G0, numValueOf.intValue(), null), 3);
        }
    }

    public final void N(View view, boolean z) {
        View viewFindViewById = view.findViewById(R.id.tvDetailSide);
        if (viewFindViewById == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        if (z) {
            layoutParams2.gravity = 8388661;
            layoutParams2.topMargin = this.N0;
            layoutParams2.bottomMargin = 0;
        } else {
            layoutParams2.gravity = 8388693;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.tv_safe_vertical);
        }
        viewFindViewById.setLayoutParams(layoutParams2);
    }

    public final void O(Bitmap bitmap) {
        ImageView imageView = this.r0;
        if (imageView == null) {
            xv1.q("backdrop");
            throw null;
        }
        imageView.setImageBitmap(bitmap);
        ao4 ao4Var = ao4.a;
        ao4.j(bitmap);
    }

    public final hz2 P() {
        String title;
        String str;
        String lowerCase;
        String string;
        String year;
        TmdbDetail tmdbDetail = this.C0;
        TmdbMovie movie = tmdbDetail != null ? tmdbDetail.getMovie() : null;
        if (movie == null || (title = movie.getTitle()) == null) {
            title = this.A0;
        }
        String str2 = title;
        String str3 = (movie == null || (year = movie.getYear()) == null || c24.J(year)) ? null : year;
        String str4 = this.z0;
        String imdbId = tmdbDetail != null ? tmdbDetail.getImdbId() : null;
        int id = movie != null ? movie.getId() : this.y0;
        Integer numValueOf = xv1.a(this.z0, "tv") ? Integer.valueOf(this.E0) : null;
        Integer numValueOf2 = xv1.a(this.z0, "tv") ? Integer.valueOf(this.F0) : null;
        if (movie != null && (backdropUrl = movie.getPosterUrl()) != null) {
            str = backdropUrl;
        } else if (movie != null) {
            String backdropUrl = movie.getBackdropUrl();
            str = backdropUrl;
        } else {
            str = null;
        }
        String backdropUrl2 = movie != null ? movie.getBackdropUrl() : null;
        boolean z = false;
        if (movie != null) {
            List<Integer> genreIds = movie.getGenreIds();
            String originalLanguage = movie.getOriginalLanguage();
            xv1.f(genreIds, "genreIds");
            if (genreIds.contains(16)) {
                if (originalLanguage == null || (string = c24.p0(originalLanguage).toString()) == null) {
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
        return new hz2(str2, str3, str4, imdbId, id, numValueOf, numValueOf2, str, backdropUrl2, z, movie != null ? movie.getOriginalLanguage() : null);
    }

    public final String Q(int i) {
        if (i >= 60) {
            String string = getString(R.string.tv_runtime_fmt, Integer.valueOf(i / 60), Integer.valueOf(i % 60));
            xv1.e(string, "getString(...)");
            return string;
        }
        String string2 = getString(R.string.tv_minutes_fmt, Integer.valueOf(i));
        xv1.e(string2, "getString(...)");
        return string2;
    }

    public final void R() {
        ValueAnimator valueAnimator = this.P0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.O0 = 0;
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView.setItemAlignmentOffset(0);
        VerticalGridView verticalGridView2 = this.q0;
        if (verticalGridView2 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView2.setWindowAlignmentOffset(0);
        VerticalGridView verticalGridView3 = this.q0;
        if (verticalGridView3 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView3.setWindowAlignment(3);
        VerticalGridView verticalGridView4 = this.q0;
        if (verticalGridView4 != null) {
            verticalGridView4.setWindowAlignmentOffsetPercent(20.0f);
        } else {
            xv1.q("rowsView");
            throw null;
        }
    }

    public final void S() {
        if (this.C0 == null || !z83.a(this)) {
            return;
        }
        MovieInfo movieInfoA = P().a();
        tz3 tz3Var = this.X0;
        qj0 qj0Var = null;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        this.X0 = l46.c(pi5.a(this), null, new ul4(this, movieInfoA, qj0Var, 6), 3);
    }

    public final void V() {
        float height;
        View view = this.x0;
        if (view == null && (view = this.q0) == null) {
            xv1.q("rowsView");
            throw null;
        }
        int height2 = view.getHeight();
        if (height2 <= 0) {
            return;
        }
        View view2 = this.x0;
        ViewParent parent = view2 != null ? view2.getParent() : null;
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView == null) {
            xv1.q("rowsView");
            throw null;
        }
        boolean z = parent == verticalGridView;
        View view3 = this.x0;
        int i = -(view3 != null ? view3.getTop() : 0);
        int i2 = i >= 0 ? i : 0;
        float fC = (this.x0 == null || z) ? q46.c(i2 / height2, 0.0f, 1.0f) : 1.0f;
        View view4 = this.s0;
        if (view4 == null) {
            xv1.q("pageFade");
            throw null;
        }
        view4.setAlpha(0.94f * fC);
        View view5 = this.t0;
        if (view5 == null) {
            xv1.q("topScrim");
            throw null;
        }
        if (view5.getHeight() > 0) {
            float f = i2 * 2.0f;
            View view6 = this.t0;
            if (view6 == null) {
                xv1.q("topScrim");
                throw null;
            }
            height = f / view6.getHeight();
        } else {
            height = 0.0f;
        }
        View view7 = this.t0;
        if (view7 != null) {
            view7.setAlpha(q46.c(Math.max(fC * 2.4f, height), 0.0f, 1.0f));
        } else {
            xv1.q("topScrim");
            throw null;
        }
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, TvDetailActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 28));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View viewFindViewById;
        View viewFindViewById2;
        xv1.f(keyEvent, "event");
        if (keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        View currentFocus = getCurrentFocus();
        boolean z = getWindow().getDecorView().getLayoutDirection() == 1;
        int i = z ? 22 : 21;
        int i2 = z ? 21 : 22;
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == i) {
            if (currentFocus != null && currentFocus.getId() == R.id.tvDetailPlay) {
                View view = this.u0;
                if (view != null) {
                    return view.requestFocus();
                }
                xv1.q("backButton");
                throw null;
            }
        } else if (keyCode == i2) {
            View view2 = this.u0;
            if (view2 == null) {
                xv1.q("backButton");
                throw null;
            }
            if (currentFocus == view2) {
                View view3 = this.x0;
                if (view3 != null && (viewFindViewById2 = view3.findViewById(R.id.tvDetailPlay)) != null) {
                    return viewFindViewById2.requestFocus();
                }
                return false;
            }
        } else if (keyCode == 20) {
            View view4 = this.u0;
            if (view4 == null) {
                xv1.q("backButton");
                throw null;
            }
            if (currentFocus == view4) {
                View view5 = this.x0;
                if (view5 != null && (viewFindViewById = view5.findViewById(R.id.tvDetailPlay)) != null) {
                    return viewFindViewById.requestFocus();
                }
                return false;
            }
        } else if (keyCode == 19 && currentFocus != null && currentFocus.getId() == R.id.tvDetailPlay) {
            View view6 = this.u0;
            if (view6 != null) {
                return view6.requestFocus();
            }
            xv1.q("backButton");
            throw null;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        j93 j93Var = j93.a;
        int i = 1;
        if (j93.v(this).getBoolean("fast_load", true)) {
            z81 z81Var = z81.a;
            z81.K();
        }
        xn4.a = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        } else {
            getWindow().setFlags(512, 512);
        }
        setContentView(R.layout.tv_activity_detail);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        View viewFindViewById = findViewById(R.id.tvRows);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (VerticalGridView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvBackdrop);
        xv1.e(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.r0 = imageView;
        imageView.setAlpha(0.0f);
        View viewFindViewById3 = findViewById(R.id.tvPageFade);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.s0 = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tvTopScrim);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.t0 = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tvBack);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.u0 = viewFindViewById5;
        int i2 = 0;
        this.y0 = getIntent().getIntExtra("tv_detail_id", 0);
        String stringExtra = getIntent().getStringExtra("tv_detail_type");
        if (stringExtra == null || c24.J(stringExtra)) {
            stringExtra = null;
        }
        if (stringExtra == null) {
            stringExtra = "movie";
        }
        this.z0 = stringExtra;
        if (z83.a(this)) {
            int i3 = this.y0;
            String str2 = this.z0;
            xv1.f(str2, "type");
            b41 b41VarD = c41.d();
            e82 e82VarL = b41VarD != null ? b41VarD.l() : null;
            this.W0 = e82VarL != null ? e82VarL.e(this, i3, str2) : null;
        }
        String stringExtra2 = getIntent().getStringExtra("tv_detail_title");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.A0 = stringExtra2;
        this.B0 = getIntent().getStringExtra("tv_detail_backdrop");
        qw2 qw2VarC = j93.C(this, this.y0);
        int iIntValue = ((Number) qw2VarC.R).intValue();
        int iIntValue2 = ((Number) qw2VarC.S).intValue();
        if (iIntValue > 0) {
            this.E0 = iIntValue;
        }
        if (iIntValue2 > 0) {
            this.F0 = iIntValue2;
        }
        this.G0 = this.E0;
        boolean z = xn4.a;
        View view = this.u0;
        if (view == null) {
            xv1.q("backButton");
            throw null;
        }
        xn4.b(view, 24.0f, false, 8);
        View view2 = this.u0;
        if (view2 == null) {
            xv1.q("backButton");
            throw null;
        }
        view2.setOnClickListener(new xm4(this, i2));
        int i4 = 4;
        en1 en1Var = new en1(this.v0, new dn4(this, i4));
        this.w0 = en1Var;
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView.setAdapter(en1Var);
        VerticalGridView verticalGridView2 = this.q0;
        if (verticalGridView2 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView2.setFocusable(false);
        VerticalGridView verticalGridView3 = this.q0;
        if (verticalGridView3 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView3.setFocusableInTouchMode(false);
        VerticalGridView verticalGridView4 = this.q0;
        if (verticalGridView4 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView4.setDescendantFocusability(262144);
        VerticalGridView verticalGridView5 = this.q0;
        if (verticalGridView5 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView5.getViewTreeObserver().addOnGlobalFocusChangeListener(new rv(this, i));
        VerticalGridView verticalGridView6 = this.q0;
        if (verticalGridView6 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView6.setWindowAlignment(3);
        VerticalGridView verticalGridView7 = this.q0;
        if (verticalGridView7 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView7.setWindowAlignmentOffsetPercent(20.0f);
        VerticalGridView verticalGridView8 = this.q0;
        if (verticalGridView8 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView8.setItemAlignmentOffsetPercent(0.0f);
        VerticalGridView verticalGridView9 = this.q0;
        if (verticalGridView9 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView9.setItemSpacing(getResources().getDimensionPixelSize(R.dimen.tv_rail_spacing));
        VerticalGridView verticalGridView10 = this.q0;
        if (verticalGridView10 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView10.j(new x60(this, i4));
        List list = ix2.a;
        if (!ix2.h(this) && (str = this.B0) != null) {
            K(str);
        }
        J();
        i().a(this, new p(this, 19));
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        Integer seasons;
        Bitmap bitmap;
        super.onResume();
        j93 j93Var = j93.a;
        if (j93.L(this, ((Number) this.I0.getValue()).intValue())) {
            return;
        }
        ImageView imageView = this.r0;
        as asVar = null;
        if (imageView == null) {
            xv1.q("backdrop");
            throw null;
        }
        Drawable drawable = imageView.getDrawable();
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            ao4 ao4Var = ao4.a;
            ao4.j(bitmap);
        }
        qw2 qw2VarC = j93.C(this, this.y0);
        int iIntValue = ((Number) qw2VarC.R).intValue();
        int iIntValue2 = ((Number) qw2VarC.S).intValue();
        TmdbDetail tmdbDetail = this.C0;
        int iIntValue3 = (tmdbDetail == null || (seasons = tmdbDetail.getSeasons()) == null) ? 0 : seasons.intValue();
        if (iIntValue > 0) {
            if (iIntValue3 > 0) {
                iIntValue = q46.d(iIntValue, 1, iIntValue3);
            }
            this.E0 = iIntValue;
        }
        if (iIntValue2 > 0) {
            this.F0 = iIntValue2;
        }
        int i = this.E0;
        boolean z = i != this.G0;
        this.G0 = i;
        ArrayList arrayList = this.v0;
        if (z) {
            ln4 ln4Var = (ln4) ic0.W(this.H0 - 1, arrayList);
            if (ln4Var != null) {
                c cVar = ln4Var.b;
                yr4 yr4Var = cVar instanceof yr4 ? (yr4) cVar : null;
                if (yr4Var != null) {
                    List list = yr4Var.a;
                    int i2 = this.G0;
                    int i3 = yr4Var.b;
                    if (i3 != i2) {
                        int iIndexOf = list.indexOf(Integer.valueOf(i3));
                        yr4Var.b = i2;
                        if (iIndexOf >= 0) {
                            yr4Var.notifyItemChanged(iIndexOf);
                        }
                        int iIndexOf2 = list.indexOf(Integer.valueOf(i2));
                        Integer numValueOf = Integer.valueOf(iIndexOf2);
                        if (iIndexOf2 < 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            int iIntValue4 = numValueOf.intValue();
                            yr4Var.notifyItemChanged(iIntValue4);
                            as asVar2 = yr4Var.d;
                            if (asVar2 != null && !asVar2.hasFocus()) {
                                asVar = asVar2;
                            }
                            if (asVar != null) {
                                asVar.setSelectedPosition(iIntValue4);
                            }
                        }
                    }
                    int iIndexOf3 = list.indexOf(Integer.valueOf(this.G0));
                    if (iIndexOf3 < 0) {
                        iIndexOf3 = 0;
                    }
                    ln4Var.e = iIndexOf3;
                }
            }
            L();
        }
        S();
        View view = this.x0;
        if (view != null) {
            A(view);
        }
        ln4 ln4Var2 = (ln4) ic0.W(this.H0, arrayList);
        if (ln4Var2 != null) {
            c cVar2 = ln4Var2.b;
            cVar2.notifyItemRangeChanged(0, cVar2.getItemCount());
        }
        mi3 mi3Var = PlayerActivity.b9;
        z16.g(this);
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onStop() {
        super.onStop();
        String str = this.W0;
        b41 b41VarD = c41.d();
        e82 e82VarL = b41VarD != null ? b41VarD.l() : null;
        if (e82VarL != null) {
            e82VarL.d(str);
        }
    }
}

package org.clipbox.player.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.util.Base64;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.g;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.a36;
import defpackage.a60;
import defpackage.b11;
import defpackage.b26;
import defpackage.b35;
import defpackage.b60;
import defpackage.bc6;
import defpackage.bf1;
import defpackage.bv1;
import defpackage.bw4;
import defpackage.c24;
import defpackage.c41;
import defpackage.c96;
import defpackage.cw4;
import defpackage.cx3;
import defpackage.d24;
import defpackage.d35;
import defpackage.di5;
import defpackage.dk2;
import defpackage.dx1;
import defpackage.e26;
import defpackage.ek0;
import defpackage.em3;
import defpackage.f74;
import defpackage.fw;
import defpackage.g62;
import defpackage.g65;
import defpackage.gj0;
import defpackage.gp4;
import defpackage.gw;
import defpackage.hi;
import defpackage.hj0;
import defpackage.i6;
import defpackage.ic0;
import defpackage.iw;
import defpackage.ix2;
import defpackage.ix3;
import defpackage.j21;
import defpackage.j3;
import defpackage.j93;
import defpackage.jc0;
import defpackage.jw;
import defpackage.jw0;
import defpackage.kc0;
import defpackage.kg;
import defpackage.ki;
import defpackage.kw;
import defpackage.l46;
import defpackage.li0;
import defpackage.ln3;
import defpackage.lw;
import defpackage.lx3;
import defpackage.me4;
import defpackage.mi3;
import defpackage.mj3;
import defpackage.mo2;
import defpackage.mv;
import defpackage.mw;
import defpackage.n;
import defpackage.nj3;
import defpackage.nv;
import defpackage.nz4;
import defpackage.o56;
import defpackage.o86;
import defpackage.oo2;
import defpackage.ov;
import defpackage.ow;
import defpackage.oz4;
import defpackage.p;
import defpackage.pa;
import defpackage.pi5;
import defpackage.pn3;
import defpackage.ps;
import defpackage.pu4;
import defpackage.pv;
import defpackage.pw;
import defpackage.q3;
import defpackage.q46;
import defpackage.q6;
import defpackage.q65;
import defpackage.q7;
import defpackage.qj0;
import defpackage.qv;
import defpackage.qw;
import defpackage.qw2;
import defpackage.r55;
import defpackage.r74;
import defpackage.rk2;
import defpackage.rn3;
import defpackage.rq;
import defpackage.rv;
import defpackage.rw;
import defpackage.s4;
import defpackage.s55;
import defpackage.sj0;
import defpackage.sn3;
import defpackage.sv;
import defpackage.sw;
import defpackage.t00;
import defpackage.t55;
import defpackage.tb3;
import defpackage.tk0;
import defpackage.tn3;
import defpackage.tp;
import defpackage.tu4;
import defpackage.tv;
import defpackage.tw;
import defpackage.tz3;
import defpackage.ub6;
import defpackage.uw;
import defpackage.v01;
import defpackage.v5;
import defpackage.vk4;
import defpackage.vv;
import defpackage.vw;
import defpackage.w56;
import defpackage.wg0;
import defpackage.wv;
import defpackage.x4;
import defpackage.x64;
import defpackage.xb3;
import defpackage.xn4;
import defpackage.xq;
import defpackage.xu2;
import defpackage.xv1;
import defpackage.xw;
import defpackage.yg;
import defpackage.yv;
import defpackage.yw;
import defpackage.z16;
import defpackage.zc;
import defpackage.zq0;
import defpackage.zw;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.push.PushSyncWorker;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class BrowseActivity extends zc {
    public static final /* synthetic */ int p1 = 0;
    public TmdbMovie A0;
    public boolean G0;
    public fw K0;
    public int O0;
    public final kw R0;
    public final mv S0;
    public FrameLayout V0;
    public boolean X0;
    public boolean Y0;
    public boolean a1;
    public q6 b1;
    public q6 c1;
    public boolean i1;
    public boolean j1;
    public int k1;
    public boolean l1;
    public boolean m1;
    public int n1;
    public final LinkedHashMap o1;
    public x4 q0;
    public rn3 r0;
    public Boolean t0;
    public final ArrayList s0 = new ArrayList();
    public final ArrayList u0 = new ArrayList();
    public final ArrayList v0 = new ArrayList();
    public final ArrayList w0 = new ArrayList();
    public final ConcurrentHashMap.KeySetView x0 = ConcurrentHashMap.newKeySet();
    public final ConcurrentHashMap.KeySetView y0 = ConcurrentHashMap.newKeySet();
    public final ConcurrentHashMap.KeySetView z0 = ConcurrentHashMap.newKeySet();
    public final LinkedHashMap B0 = new LinkedHashMap();
    public final LinkedHashMap C0 = new LinkedHashMap();
    public final LinkedHashMap D0 = new LinkedHashMap();
    public final long E0 = 9000;
    public final Handler F0 = new Handler(Looper.getMainLooper());
    public final s4 H0 = new s4(this, 4);
    public final LinkedHashMap I0 = new LinkedHashMap();
    public boolean J0 = true;
    public final pn3 L0 = new pn3("Search Results", null, 0, new ki(2, 5, null), 30);
    public int M0 = -1;
    public int N0 = -1;
    public String P0 = "home";
    public final kw Q0 = new kw(this, 4);
    public int T0 = -1;
    public int U0 = -1;
    public String W0 = "home";
    public final f74 Z0 = di5.e(new kw(this, 6));
    public final HashSet d1 = new HashSet();
    public int e1 = 1;
    public final kg f1 = new kg();
    public final int g1 = 8;
    public final List h1 = jc0.v(new qw2(28, Integer.valueOf(R.string.genre_action)), new qw2(35, Integer.valueOf(R.string.genre_comedy)), new qw2(27, Integer.valueOf(R.string.genre_horror)), new qw2(878, Integer.valueOf(R.string.genre_scifi)), new qw2(18, Integer.valueOf(R.string.genre_drama)), new qw2(16, Integer.valueOf(R.string.genre_animation)), new qw2(10749, Integer.valueOf(R.string.genre_romance)), new qw2(53, Integer.valueOf(R.string.genre_thriller)));

    public BrowseActivity() {
        int i = 0;
        this.R0 = new kw(this, i);
        this.S0 = new mv(this, i);
        jw0.b.getClass();
        tu4.T.W(16);
        this.k1 = -1;
        this.o1 = new LinkedHashMap();
    }

    public static final void A(BrowseActivity browseActivity, kw kwVar) {
        if (wg0.b(browseActivity, kwVar)) {
            return;
        }
        int i = !wg0.a(browseActivity) ? R.string.error_no_internet_pull_to_refresh : R.string.error_no_content_pull_to_refresh;
        x4 x4Var = browseActivity.q0;
        if (x4Var != null) {
            cx3.g(x4Var.a, browseActivity.getString(i), 0).h();
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public static final void D(ImageView imageView, TextView textView, String str, Bitmap bitmap, boolean z) {
        lx3.a.a(imageView, bitmap);
        imageView.setVisibility(0);
        if (!z) {
            imageView.setAlpha(1.0f);
            textView.setVisibility(8);
        } else {
            imageView.setAlpha(0.0f);
            imageView.animate().alpha(1.0f).setDuration(220L).start();
            textView.animate().alpha(0.0f).setDuration(160L).withEndAction(new q7(imageView, str, textView, 6)).start();
        }
    }

    public static final void E(ImageView imageView, TextView textView) {
        imageView.setVisibility(8);
        imageView.setImageDrawable(null);
        textView.setAlpha(1.0f);
        textView.setVisibility(0);
    }

    public static void L(View view, ArrayList arrayList) {
        if (view.getId() == R.id.rowSeeAll || !view.isShown()) {
            return;
        }
        if (view.isFocusable() && !(view instanceof RecyclerView)) {
            arrayList.add(view);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                xv1.e(childAt, "getChildAt(...)");
                L(childAt, arrayList);
            }
        }
    }

    public static RecyclerView M(View view) {
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            e layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null && linearLayoutManager.p == 0) {
                return recyclerView;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                xv1.e(childAt, "getChildAt(...)");
                RecyclerView recyclerViewM = M(childAt);
                if (recyclerViewM != null) {
                    return recyclerViewM;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View N(View view) {
        dk2 itemData;
        if ((view instanceof rk2) && (itemData = ((rk2) view).getItemData()) != null && itemData.R == R.id.nav_home) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            xv1.e(childAt, "getChildAt(...)");
            View viewN = N(childAt);
            if (viewN != null) {
                return viewN;
            }
        }
        return null;
    }

    public static final boolean P(View view) {
        if (view.isShown() && view.getWidth() != 0 && view.getHeight() != 0) {
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect) && rect.width() * 2 >= view.getWidth() && rect.height() * 2 >= view.getHeight()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object w(BrowseActivity browseActivity, ArrayList arrayList, sj0 sj0Var) {
        mw mwVar;
        Iterator it;
        if (sj0Var instanceof mw) {
            mwVar = (mw) sj0Var;
            int i = mwVar.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                mwVar.U = i - Integer.MIN_VALUE;
            } else {
                mwVar = new mw(browseActivity, sj0Var);
            }
        } else {
            mwVar = new mw(browseActivity, sj0Var);
        }
        Object obj = mwVar.S;
        tk0 tk0Var = tk0.R;
        int i2 = mwVar.U;
        if (i2 == 0) {
            o56.d(obj);
            it = arrayList.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = mwVar.R;
            o56.d(obj);
        }
        while (it.hasNext()) {
            dx1 dx1Var = (dx1) it.next();
            mwVar.R = it;
            mwVar.U = 1;
            if (dx1Var.Q(mwVar) == tk0Var) {
                return tk0Var;
            }
        }
        return pu4.a;
    }

    public static final void x(BrowseActivity browseActivity, TmdbMovie tmdbMovie) {
        View currentFocus;
        View viewE;
        l46.c(pi5.a(browseActivity), jw0.b, new tw(tmdbMovie, null, 0), 2);
        if (c96.c(browseActivity) && (currentFocus = browseActivity.getCurrentFocus()) != null) {
            x4 x4Var = browseActivity.q0;
            if (x4Var == null) {
                xv1.q("binding");
                throw null;
            }
            View viewE2 = x4Var.h.E(currentFocus);
            if (viewE2 != null) {
                if (browseActivity.q0 == null) {
                    xv1.q("binding");
                    throw null;
                }
                browseActivity.M0 = RecyclerView.L(viewE2);
                browseActivity.P0 = browseActivity.W0;
                browseActivity.O0 = viewE2.getTop();
                RecyclerView recyclerViewM = M(viewE2);
                if (recyclerViewM != null && (viewE = recyclerViewM.E(currentFocus)) != null) {
                    browseActivity.N0 = RecyclerView.L(viewE);
                }
            }
        }
        f74 f74Var = pa.a;
        Intent intent = new Intent(browseActivity, (Class<?>) DetailActivity.class);
        intent.putExtra(TranslateLanguage.INDONESIAN, tmdbMovie.getId());
        intent.putExtra("type", tmdbMovie.getMediaType());
        intent.putExtra("title", tmdbMovie.getTitle());
        String backdropUrl = tmdbMovie.getBackdropUrl();
        if (backdropUrl == null) {
            backdropUrl = tmdbMovie.getPosterUrl();
        }
        intent.putExtra("backdrop", backdropUrl);
        intent.putExtra("poster", tmdbMovie.getPosterUrl());
        pa.f(browseActivity, intent);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object y(BrowseActivity browseActivity, String str, sj0 sj0Var) {
        uw uwVar;
        if (sj0Var instanceof uw) {
            uwVar = (uw) sj0Var;
            int i = uwVar.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                uwVar.T = i - Integer.MIN_VALUE;
            } else {
                uwVar = new uw(browseActivity, sj0Var);
            }
        } else {
            uwVar = new uw(browseActivity, sj0Var);
        }
        Object objG = uwVar.R;
        tk0 tk0Var = tk0.R;
        int i2 = uwVar.T;
        if (i2 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            j3 j3Var = new j3(3, (qj0) null, browseActivity, str);
            uwVar.T = 1;
            objG = l46.g(zq0Var, j3Var, uwVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    public static final void z(BrowseActivity browseActivity) {
        if (o86.a) {
            return;
        }
        ArrayList arrayListC = kc0.C(browseActivity.C0.values());
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size = arrayListC.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListC.get(i2);
            i2++;
            TmdbMovie tmdbMovie = (TmdbMovie) obj;
            if (hashSet.add(tmdbMovie.getMediaType() + ":" + tmdbMovie.getId())) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            TmdbMovie tmdbMovie2 = (TmdbMovie) obj2;
            gp4 gp4Var = gp4.a;
            if (gp4.a(tmdbMovie2) == null) {
                l46.c(pi5.a(browseActivity), jw0.b, new iw(browseActivity, tmdbMovie2, null, 1), 2);
            }
        }
    }

    public final void B(int i, String str, String str2, Set set) {
        this.s0.add(R(i, str, str2, set));
    }

    public final void C(pn3 pn3Var, List list, String str) {
        if (c96.c(this)) {
            pn3Var.l = new gw(this, list, str);
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        int i = (int) (124 * f);
        int i2 = (int) (12 * f);
        xv1.e(Pattern.compile("[^a-z0-9]+"), "compile(...)");
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        horizontalScrollView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        if (c96.c(this)) {
            horizontalScrollView.setFocusable(false);
            horizontalScrollView.setFocusableInTouchMode(false);
            horizontalScrollView.setDescendantFocusability(262144);
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(i2, 0, i2, 0);
        if (c96.c(this)) {
            linearLayout.setClipToPadding(false);
            int i3 = (int) (32.0f * f);
            linearLayout.setPadding(i3, 0, i3, (int) (f * 8));
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vk4 vk4Var = (vk4) it.next();
            r74 r74VarS = S();
            FrameLayout frameLayout = (FrameLayout) r74VarS.S;
            frameLayout.setLayoutParams(new LinearLayout.LayoutParams(i, -2));
            F(r74VarS, vk4Var, str);
            linearLayout.addView(frameLayout);
        }
        horizontalScrollView.addView(linearLayout);
        pn3Var.j = horizontalScrollView;
    }

    public final void F(r74 r74Var, vk4 vk4Var, String str) {
        int iIntValue = ((Number) vk4Var.R).intValue();
        String str2 = (String) vk4Var.S;
        String str3 = (String) vk4Var.T;
        int i = (int) (getResources().getDisplayMetrics().density * 124);
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        Pattern patternCompile = Pattern.compile("[^a-z0-9]+");
        xv1.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(lowerCase).replaceAll("_");
        xv1.e(strReplaceAll, "replaceAll(...)");
        int identifier = getResources().getIdentifier(t00.z("logo_", c24.s0(strReplaceAll, '_')), "drawable", getPackageName());
        if (identifier != 0) {
            CardView cardView = (CardView) r74Var.T;
            ImageView imageView = (ImageView) r74Var.U;
            cardView.setCardBackgroundColor(hj0.a(this, R.color.tile_logo_bg));
            Integer numValueOf = Integer.valueOf(identifier);
            LinkedHashMap linkedHashMap = this.o1;
            Bitmap bitmap = (Bitmap) linkedHashMap.get(numValueOf);
            if (bitmap == null) {
                bitmap = null;
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeResource(getResources(), identifier, options);
                    if (options.outWidth > 0) {
                        if (i < 1) {
                            i = 1;
                        }
                        int i2 = 1;
                        while (true) {
                            int i3 = i2 * 2;
                            if (options.outWidth / i3 < i) {
                                break;
                            } else {
                                i2 = i3;
                            }
                        }
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i2;
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), identifier, options2);
                        if (bitmapDecodeResource != null) {
                            if (bitmapDecodeResource.getWidth() > i) {
                                int height = (int) ((bitmapDecodeResource.getHeight() * i) / bitmapDecodeResource.getWidth());
                                if (height < 1) {
                                    height = 1;
                                }
                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, i, height, true);
                                if (bitmapCreateScaledBitmap != bitmapDecodeResource) {
                                    bitmapDecodeResource.recycle();
                                }
                                bitmapDecodeResource = bitmapCreateScaledBitmap;
                            }
                            xv1.c(bitmapDecodeResource);
                            linkedHashMap.put(Integer.valueOf(identifier), bitmapDecodeResource);
                            bitmap = bitmapDecodeResource;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            imageView.setImageBitmap(bitmap);
            imageView.setVisibility(0);
            ((TextView) r74Var.V).setVisibility(8);
        } else {
            CardView cardView2 = (CardView) r74Var.T;
            TextView textView = (TextView) r74Var.V;
            cardView2.setCardBackgroundColor(Color.parseColor(str3));
            textView.setText(str2);
            textView.setVisibility(0);
            ((ImageView) r74Var.U).setVisibility(8);
        }
        ((FrameLayout) r74Var.S).setOnClickListener(new tv(this, str, str2, iIntValue));
    }

    public final void G(boolean z) {
        ArrayList arrayList = new ArrayList();
        String string = getString(R.string.row_popular_movies);
        xv1.e(string, "getString(...)");
        ConcurrentHashMap.KeySetView keySetView = this.y0;
        arrayList.add(R(0, string, "movies", keySetView));
        String string2 = getString(R.string.row_latest_releases);
        xv1.e(string2, "getString(...)");
        arrayList.add(R(0, string2, "now_playing", keySetView));
        String string3 = getString(R.string.row_box_office);
        xv1.e(string3, "getString(...)");
        arrayList.add(R(0, string3, "box_office", keySetView));
        String string4 = getString(R.string.search_filter_top_rated);
        xv1.e(string4, "getString(...)");
        arrayList.add(R(0, string4, "top_rated", keySetView));
        String string5 = getString(R.string.genre_anime);
        xv1.e(string5, "getString(...)");
        arrayList.add(R(0, string5, "anime", keySetView));
        for (a60 a60Var : b60.a) {
            arrayList.add(R(a60Var.a, a60Var.a(this), "genre", keySetView));
        }
        for (qw2 qw2Var : jc0.v(new qw2(420, "Marvel Studios"), new qw2(3, "Pixar"), new qw2(174, "Warner Bros. Pictures"), new qw2(2, "Walt Disney Pictures"), new qw2(1, "Lucasfilm Ltd."), new qw2(429, "DC Entertainment"), new qw2(4, "Paramount"), new qw2(5, "Columbia Pictures"), new qw2(7, "DreamWorks Pictures"), new qw2(33, "Universal Pictures"), new qw2(25, "20th Century Studios"), new qw2(34, "Sony Pictures"), new qw2(1632, "Lionsgate"), new qw2(41077, "A24"), new qw2(10342, "Studio Ghibli"), new qw2(6704, "Illumination"), new qw2(3172, "Blumhouse"), new qw2(53015, "Hallmark"))) {
            arrayList.add(R(((Number) qw2Var.R).intValue(), (String) qw2Var.S, "company", keySetView));
        }
        this.s0.addAll(arrayList);
        if (z) {
            rn3 rn3Var = this.r0;
            if (rn3Var == null) {
                xv1.q("rowAdapter");
                throw null;
            }
            rn3Var.notifyDataSetChanged();
        }
        rn3 rn3Var2 = this.r0;
        if (rn3Var2 == null) {
            xv1.q("rowAdapter");
            throw null;
        }
        rn3Var2.e(pi5.a(this));
    }

    public final LinearLayout H(int i, bf1 bf1Var, String str) {
        float f = getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setAlpha(0.75f);
        linearLayout.setClickable(true);
        linearLayout.setOnClickListener(new yv(bf1Var, 0));
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(i);
        imageView.setImageTintList(ColorStateList.valueOf(-1));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImportantForAccessibility(2);
        int i2 = (int) (22 * f);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(i2, i2));
        linearLayout.addView(imageView);
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(10.0f);
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        linearLayout.addView(textView);
        linearLayout.setContentDescription(str);
        return linearLayout;
    }

    public final void I(boolean z) {
        W();
        String string = getString(R.string.row_recommended);
        xv1.e(string, "getString(...)");
        String str = "recommended";
        int i = 0;
        pn3 pn3Var = new pn3(string, str, i, new pw(this, null, 0), 28);
        ArrayList arrayList = this.s0;
        arrayList.add(pn3Var);
        List listV = jc0.v(new vk4(213, "Netflix", "#E50914"), new vk4(2552, "Apple TV+", "#000000"), new vk4(1024, "Prime Video", "#00A8E1"), new vk4(453, "Hulu", "#1CE783"), new vk4(2739, "Disney+", "#0F2A5C"), new vk4(49, "HBO", "#5A1290"), new vk4(174, "AMC", "#D9272E"), new vk4(4330, "Paramount+", "#0064FF"), new vk4(3186, "HBO Max", "#2F0A8C"), new vk4(3353, "Peacock", "#000000"), new vk4(88, "FX", "#000000"), new vk4(67, "Showtime", "#B10000"), new vk4(318, "STARZ", "#000000"), new vk4(1112, "Crunchyroll", "#F47521"), new vk4(384, "Hallmark Channel", "#4B2C83"), new vk4(4, "BBC One", "#C8102E"));
        String string2 = getString(R.string.row_networks);
        xv1.e(string2, "getString(...)");
        String str2 = null;
        int i2 = 0;
        pn3 pn3Var2 = new pn3(string2, str2, i2, new ki(2, 3, null), 30);
        pn3Var2.h = true;
        C(pn3Var2, listV, "network");
        arrayList.add(pn3Var2);
        List listV2 = jc0.v(new vk4(420, "Marvel Studios", "#C0202F"), new vk4(2, "Disney", "#1A3A8C"), new vk4(3, "Pixar", "#0057A8"), new vk4(1, "Lucasfilm", "#4A3728"), new vk4(9993, "DC", "#1B56A7"), new vk4(174, "Warner Bros.", "#00509E"), new vk4(4, "Paramount", "#1C3F6E"), new vk4(5, "Columbia", "#2E2E2E"), new vk4(521, "DreamWorks", "#1E5EA8"), new vk4(33, "Universal", "#0B4EA2"), new vk4(25, "20th Century", "#1C1C1C"), new vk4(34, "Sony Pictures", "#1C1C1C"), new vk4(1632, "Lionsgate", "#1C1C1C"), new vk4(41077, "A24", "#1C1C1C"), new vk4(10342, "Studio Ghibli", "#2B5A8C"), new vk4(6704, "Illumination", "#F2C300"), new vk4(3172, "Blumhouse", "#1C1C1C"), new vk4(53015, "Hallmark", "#4B2C83"));
        String string3 = getString(R.string.row_companies);
        xv1.e(string3, "getString(...)");
        String str3 = null;
        int i3 = 0;
        pn3 pn3Var3 = new pn3(string3, str3, i3, new ki(2, 2, null), 30);
        pn3Var3.h = true;
        C(pn3Var3, listV2, "company");
        arrayList.add(pn3Var3);
        String string4 = getString(R.string.row_trending_now);
        xv1.e(string4, "getString(...)");
        ConcurrentHashMap.KeySetView keySetView = this.x0;
        B(0, string4, "trending", keySetView);
        String string5 = getString(R.string.row_popular_movies);
        xv1.e(string5, "getString(...)");
        B(0, string5, "movies", keySetView);
        String string6 = getString(R.string.row_popular_tv);
        xv1.e(string6, "getString(...)");
        B(0, string6, "tv", keySetView);
        String string7 = getString(R.string.genre_anime);
        xv1.e(string7, "getString(...)");
        B(0, string7, "tv_anime", keySetView);
        for (a60 a60Var : b60.c) {
            B(a60Var.a, a60Var.a(this), "genre", keySetView);
        }
        if (z) {
            rn3 rn3Var = this.r0;
            if (rn3Var == null) {
                xv1.q("rowAdapter");
                throw null;
            }
            rn3Var.notifyDataSetChanged();
        }
        rn3 rn3Var2 = this.r0;
        if (rn3Var2 == null) {
            xv1.q("rowAdapter");
            throw null;
        }
        rn3Var2.e(pi5.a(this));
    }

    public final void J(boolean z) {
        ArrayList arrayList = new ArrayList();
        String string = getString(R.string.row_popular_tv);
        xv1.e(string, "getString(...)");
        ConcurrentHashMap.KeySetView keySetView = this.z0;
        arrayList.add(R(0, string, "tv", keySetView));
        String string2 = getString(R.string.row_trending_series);
        xv1.e(string2, "getString(...)");
        arrayList.add(R(0, string2, "trending_tv", keySetView));
        String string3 = getString(R.string.row_latest_releases);
        xv1.e(string3, "getString(...)");
        arrayList.add(R(0, string3, "on_the_air", keySetView));
        String string4 = getString(R.string.search_filter_top_rated);
        xv1.e(string4, "getString(...)");
        arrayList.add(R(0, string4, "top_rated_tv", keySetView));
        int i = 0;
        for (Object obj : b60.b) {
            int i2 = i + 1;
            if (i < 0) {
                jc0.A();
                throw null;
            }
            a60 a60Var = (a60) obj;
            arrayList.add(R(a60Var.a, a60Var.a(this), "tv_genre", keySetView));
            if (i == 0) {
                String string5 = getString(R.string.genre_anime);
                xv1.e(string5, "getString(...)");
                arrayList.add(R(0, string5, "tv_anime", keySetView));
            }
            i = i2;
        }
        for (qw2 qw2Var : jc0.v(new qw2(213, "Netflix"), new qw2(2552, "Apple TV+"), new qw2(1024, "Amazon"), new qw2(453, "Hulu"), new qw2(2739, "Disney+"), new qw2(49, "HBO"), new qw2(174, "AMC"), new qw2(4330, "Paramount+"), new qw2(3186, "HBO Max"), new qw2(3353, "Peacock"), new qw2(88, "FX"), new qw2(67, "Showtime"), new qw2(318, "STARZ"), new qw2(1112, "Crunchyroll"), new qw2(384, "Hallmark Channel"), new qw2(4, "BBC One"))) {
            arrayList.add(R(((Number) qw2Var.R).intValue(), (String) qw2Var.S, "network", keySetView));
        }
        this.s0.addAll(arrayList);
        if (z) {
            rn3 rn3Var = this.r0;
            if (rn3Var == null) {
                xv1.q("rowAdapter");
                throw null;
            }
            rn3Var.notifyDataSetChanged();
        }
        rn3 rn3Var2 = this.r0;
        if (rn3Var2 == null) {
            xv1.q("rowAdapter");
            throw null;
        }
        rn3Var2.e(pi5.a(this));
    }

    public final void K() {
        this.M0 = -1;
        this.N0 = -1;
        this.O0 = 0;
        this.P0 = "home";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.List] */
    public final boolean O(int i, View view) {
        ?? arrayList = new ArrayList();
        L(view, arrayList);
        if (arrayList.isEmpty()) {
            View viewFindViewById = view.findViewById(R.id.rowSeeAll);
            if (viewFindViewById != null) {
                if (!viewFindViewById.isShown()) {
                    viewFindViewById = null;
                }
                if (viewFindViewById != null && viewFindViewById.requestFocus()) {
                    return true;
                }
            }
            return false;
        }
        ?? arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (P((View) obj)) {
                arrayList2.add(obj);
            }
        }
        if (i >= 0) {
            arrayList2 = ic0.o0(new jw(i, 0), arrayList2);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((View) it.next()).requestFocus()) {
                return true;
            }
        }
        if (i >= 0) {
            arrayList = ic0.o0(new jw(i, 0), arrayList);
        }
        View view2 = (View) ic0.V(arrayList);
        if (view2 != null) {
            view2.requestRectangleOnScreen(new Rect(0, 0, view2.getWidth(), view2.getHeight()), true);
            view2.post(new qv(this, view2, 0));
            return true;
        }
        return false;
    }

    public final void Q() {
        x4 x4Var = this.q0;
        qj0 qj0Var = null;
        if (x4Var == null) {
            xv1.q("binding");
            throw null;
        }
        x4Var.f.setVisibility(0);
        l46.c(pi5.a(this), null, new q3(this, qj0Var, 2), 3);
    }

    public final pn3 R(int i, String str, String str2, Set set) {
        String str3;
        int i2 = this.e1;
        if (set == this.y0) {
            str3 = "movies";
        } else {
            str3 = set == this.z0 ? "tv" : null;
        }
        return new pn3(str, str2, i, i2, str3, new ow(this, str2, i, set, null));
    }

    public final r74 S() {
        float f = getResources().getDisplayMetrics().density;
        int i = (int) (84 * f);
        int i2 = (int) (4 * f);
        float f2 = f * 10;
        int i3 = (int) f2;
        CardView cardView = new CardView(this, null);
        cardView.setRadius(f2);
        cardView.setCardElevation(0.0f);
        cardView.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
        cardView.setForeground(gj0.b(this, R.drawable.ripple_rounded_10));
        cardView.setDuplicateParentStateEnabled(true);
        ImageView imageView = new ImageView(this);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(i3, i3, i3, i3);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(this);
        textView.setGravity(17);
        textView.setTextSize(13.0f);
        textView.setTextColor(-1);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        cardView.addView(imageView);
        cardView.addView(textView);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setPadding(i2, i2, i2, i2);
        frameLayout.addView(cardView);
        frameLayout.setClickable(true);
        w56.a(frameLayout);
        xn4.b(frameLayout, 14.0f, false, 12);
        return new r74(frameLayout, cardView, imageView, textView, 8);
    }

    public final void T(View view) {
        bv1 bv1VarF;
        TextView textView = (TextView) view.findViewById(R.id.drawerBrandWord);
        if (textView != null && !(textView.getText() instanceof Spanned)) {
            SpannableString spannableString = new SpannableString("CLIPBOX");
            spannableString.setSpan(new ForegroundColorSpan(hj0.a(this, R.color.clipbox_red)), 4, 7, 33);
            textView.setText(spannableString);
        }
        if (this.a1) {
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        View decorView = getWindow().getDecorView();
        WeakHashMap weakHashMap = zz4.a;
        r55 r55VarA = oz4.a(decorView);
        if (r55VarA == null) {
            view.post(new qv(this, view, 1));
        }
        int i = ((r55VarA == null || (bv1VarF = r55VarA.a.f(1)) == null) ? (int) (24 * f) : bv1VarF.b) + ((int) (20 * f));
        if (view.getPaddingTop() != i) {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final LinearLayout U() {
        String str = this.W0;
        int iHashCode = str.hashCode();
        if (iHashCode != -1068259517) {
            if (iHashCode != -1059321782) {
                if (iHashCode != 3714) {
                    if (iHashCode == 1434631203 && str.equals("settings")) {
                        x4 x4Var = this.q0;
                        if (x4Var != null) {
                            return x4Var.q;
                        }
                        xv1.q("binding");
                        throw null;
                    }
                } else if (str.equals("tv")) {
                    x4 x4Var2 = this.q0;
                    if (x4Var2 != null) {
                        return x4Var2.r;
                    }
                    xv1.q("binding");
                    throw null;
                }
            } else if (str.equals("mylist")) {
                x4 x4Var3 = this.q0;
                if (x4Var3 != null) {
                    return x4Var3.p;
                }
                xv1.q("binding");
                throw null;
            }
        } else if (str.equals("movies")) {
            x4 x4Var4 = this.q0;
            if (x4Var4 != null) {
                return x4Var4.o;
            }
            xv1.q("binding");
            throw null;
        }
        x4 x4Var5 = this.q0;
        if (x4Var5 != null) {
            return x4Var5.n;
        }
        xv1.q("binding");
        throw null;
    }

    public final View V(View view) {
        LinearLayout linearLayoutU = U();
        if (view != null) {
            x4 x4Var = this.q0;
            View view2 = null;
            if (x4Var == null) {
                xv1.q("binding");
                throw null;
            }
            LinearLayout linearLayout = x4Var.c;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int height = (view.getHeight() / 2) + iArr[1];
            int childCount = linearLayout.getChildCount();
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = linearLayout.getChildAt(i2);
                if (childAt.isShown() && childAt.isFocusable()) {
                    childAt.getLocationOnScreen(iArr);
                    int iAbs = Math.abs(((childAt.getHeight() / 2) + iArr[1]) - height);
                    if (iAbs < i) {
                        view2 = childAt;
                        i = iAbs;
                    }
                }
            }
            if (view2 != null) {
                return view2;
            }
        }
        return linearLayoutU;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0265  */
    /* JADX WARN: Code duplicated, block: B:187:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x01c4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [int] */
    /* JADX WARN: Type inference failed for: r5v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v14, types: [int] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [int] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v6, types: [qj0] */
    public final void W() {
        boolean z;
        Throwable th;
        rn3 rn3Var;
        if (xv1.a(this.W0, "home")) {
            boolean z2 = true;
            boolean z3 = true;
            Throwable th2 = null;
            boolean z4 = false;
            boolean z5 = false;
            if (!this.i1) {
                List list = ix2.a;
                if (ix2.h(this)) {
                    this.i1 = true;
                    d35 d35Var = d35.a;
                    List listB = d35.b(this);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listB) {
                        if (hashSet.add(Integer.valueOf(((b35) obj).a))) {
                            arrayList.add(obj);
                        }
                    }
                    List<b35> listP0 = ic0.p0(arrayList, 40);
                    ArrayList arrayList2 = new ArrayList(kc0.B(listP0, 10));
                    for (b35 b35Var : listP0) {
                        arrayList2.add(new qw2(Integer.valueOf(b35Var.a), b35Var.b));
                    }
                    if (!arrayList2.isEmpty()) {
                        l46.c(pi5.a(this), null, new j3((Object) this, (Object) arrayList2, (qj0) (z5 ? 1 : 0), 4), 3);
                    }
                }
            }
            ArrayList arrayListC = d24.c(this);
            ArrayList arrayList3 = this.s0;
            int size = arrayList3.size();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i = -1;
                    break;
                }
                Object obj2 = arrayList3.get(i2);
                i2++;
                if (xv1.a(((pn3) obj2).b, "continue")) {
                    break;
                } else {
                    i++;
                }
            }
            if (arrayListC.isEmpty()) {
                if (i >= 0) {
                    arrayList3.remove(i);
                    rn3 rn3Var2 = this.r0;
                    if (rn3Var2 != null) {
                        rn3Var2.notifyItemRemoved(i);
                        return;
                    } else {
                        xv1.q("rowAdapter");
                        throw null;
                    }
                }
                return;
            }
            pn3 pn3Var = this.L0;
            if (i >= 0) {
                pn3 pn3Var2 = (pn3) arrayList3.get(i);
                pn3Var2.g.clear();
                pn3Var2.g.addAll(arrayListC);
                pn3Var2.h = true;
                sn3 sn3Var = pn3Var2.k;
                if (sn3Var != null) {
                    sn3Var.notifyDataSetChanged();
                }
                rn3 rn3Var3 = this.r0;
                if (rn3Var3 == null) {
                    xv1.q("rowAdapter");
                    throw null;
                }
                rn3Var3.notifyItemChanged(i);
            } else {
                String string = getString(R.string.row_continue_watching);
                xv1.e(string, "getString(...)");
                pn3 pn3Var3 = new pn3(string, "continue", 0, new xq(arrayListC, z4 ? 1 : 0, z3 ? 1 : 0), 28);
                ArrayList arrayList4 = pn3Var3.g;
                arrayList4.clear();
                arrayList4.addAll(arrayListC);
                pn3Var3.h = true;
                int i3 = (arrayList3.isEmpty() || arrayList3.get(0) != pn3Var) ? 0 : 1;
                arrayList3.add(i3, pn3Var3);
                rn3 rn3Var4 = this.r0;
                if (rn3Var4 == null) {
                    xv1.q("rowAdapter");
                    throw null;
                }
                rn3Var4.notifyItemInserted(i3);
            }
            if (xv1.a(this.W0, "home")) {
                List listA = cw4.a(this);
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : listA) {
                    bw4 bw4Var = (bw4) obj3;
                    if (bw4Var.c && !bw4Var.d.isEmpty()) {
                        arrayList5.add(obj3);
                    }
                }
                int size2 = arrayList3.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i4 = size2 - 1;
                        pn3 pn3Var4 = (pn3) arrayList3.get(size2);
                        if (!xv1.a(pn3Var4.b, "userlist")) {
                            z = z2;
                            th = th2;
                        } else if (arrayList5.isEmpty()) {
                            z = z2;
                            th = th2;
                            arrayList3.remove(size2);
                            rn3Var = this.r0;
                            if (rn3Var != null) {
                                xv1.q("rowAdapter");
                                throw th;
                            }
                            rn3Var.notifyItemRemoved(size2);
                        } else {
                            int size3 = arrayList5.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 < size3) {
                                    Object obj4 = arrayList5.get(i5);
                                    i5++;
                                    z = z2;
                                    int i6 = ((bw4) obj4).a;
                                    th = th2;
                                    if (i6 != pn3Var4.c) {
                                        th2 = th;
                                        z2 = z;
                                    }
                                } else {
                                    z = z2;
                                    th = th2;
                                    arrayList3.remove(size2);
                                    rn3Var = this.r0;
                                    if (rn3Var != null) {
                                        xv1.q("rowAdapter");
                                        throw th;
                                    }
                                    rn3Var.notifyItemRemoved(size2);
                                }
                            }
                        }
                        if (i4 < 0) {
                            break;
                        }
                        size2 = i4;
                        th2 = th;
                        z2 = z;
                    }
                } else {
                    z = true;
                    th = null;
                }
                List list2 = ix2.a;
                boolean zH = ix2.h(this);
                int size4 = arrayList3.size();
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    if (i8 >= size4) {
                        i7 = -1;
                        break;
                    }
                    Object obj5 = arrayList3.get(i8);
                    i8++;
                    if (xv1.a(((pn3) obj5).b, "continue")) {
                        break;
                    } else {
                        i7++;
                    }
                }
                ?? r5 = i7 >= 0 ? i7 + 1 : (arrayList3.isEmpty() || arrayList3.get(0) != pn3Var) ? 0 : z;
                int size5 = arrayList5.size();
                int i9 = 0;
                while (i9 < size5) {
                    Object obj6 = arrayList5.get(i9);
                    i9++;
                    bw4 bw4Var2 = (bw4) obj6;
                    List list3 = bw4Var2.d;
                    String str = bw4Var2.b;
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj7 : list3) {
                        mo2 mo2Var = (mo2) obj7;
                        me4 me4Var = me4.a;
                        int i10 = mo2Var.a;
                        boolean z6 = zH;
                        String str2 = mo2Var.b;
                        if (c24.J(str2)) {
                            str2 = "movie";
                        }
                        if (!me4.P(i10, str2)) {
                            if (z6) {
                                List list4 = ix2.a;
                                if (!ix2.b(this, me4.m(mo2Var.a))) {
                                    arrayList6.add(obj7);
                                }
                            } else {
                                arrayList6.add(obj7);
                            }
                        }
                        zH = z6;
                    }
                    zH = zH;
                    ArrayList arrayList7 = new ArrayList(kc0.B(arrayList6, 10));
                    int size6 = arrayList6.size();
                    int i11 = 0;
                    while (i11 < size6) {
                        Object obj8 = arrayList6.get(i11);
                        i11++;
                        mo2 mo2Var2 = (mo2) obj8;
                        arrayList7.add(new TmdbMovie(mo2Var2.a, mo2Var2.c, mo2Var2.d, mo2Var2.e, "", mo2Var2.f, mo2Var2.g, mo2Var2.b, null, 0, false, null, null, 7936, null));
                        size6 = size6;
                        arrayList5 = arrayList5;
                    }
                    arrayList5 = arrayList5;
                    int size7 = arrayList3.size();
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size7) {
                            i12 = -1;
                            break;
                        }
                        Object obj9 = arrayList3.get(i13);
                        i13++;
                        pn3 pn3Var5 = (pn3) obj9;
                        if (xv1.a(pn3Var5.b, "userlist") && pn3Var5.c == bw4Var2.a) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    if (i12 < 0 || !xv1.a(((pn3) arrayList3.get(i12)).a, str)) {
                        int i14 = size5;
                        ?? Min = r5;
                        if (i12 >= 0) {
                            arrayList3.remove(i12);
                            rn3 rn3Var5 = this.r0;
                            if (rn3Var5 == null) {
                                xv1.q("rowAdapter");
                                throw th;
                            }
                            rn3Var5.notifyItemRemoved(i12);
                            Min = Math.min((int) r5, i12);
                        }
                        int i15 = bw4Var2.a;
                        pn3 pn3Var6 = new pn3(str, "userlist", i15, new vw(this, i15, th, 0), 24);
                        ArrayList arrayList8 = pn3Var6.g;
                        arrayList8.clear();
                        arrayList8.addAll(arrayList7);
                        boolean z7 = z;
                        pn3Var6.h = z7;
                        int iD = q46.d(Min, 0, arrayList3.size());
                        arrayList3.add(iD, pn3Var6);
                        rn3 rn3Var6 = this.r0;
                        if (rn3Var6 == null) {
                            xv1.q("rowAdapter");
                            throw null;
                        }
                        rn3Var6.notifyItemInserted(iD);
                        r5 = iD + 1;
                        z = z7;
                        size5 = i14;
                        th = null;
                    } else {
                        pn3 pn3Var7 = (pn3) arrayList3.get(i12);
                        ArrayList arrayList9 = pn3Var7.g;
                        ArrayList arrayList10 = new ArrayList(kc0.B(arrayList9, 10));
                        int size8 = arrayList9.size();
                        int i16 = 0;
                        while (i16 < size8) {
                            Object obj10 = arrayList9.get(i16);
                            i16++;
                            TmdbMovie tmdbMovie = (TmdbMovie) obj10;
                            arrayList10.add(new qw2(Integer.valueOf(tmdbMovie.getId()), tmdbMovie.getMediaType()));
                        }
                        ArrayList arrayList11 = new ArrayList(kc0.B(arrayList7, 10));
                        int size9 = arrayList7.size();
                        int i17 = 0;
                        while (i17 < size9) {
                            Object obj11 = arrayList7.get(i17);
                            i17++;
                            TmdbMovie tmdbMovie2 = (TmdbMovie) obj11;
                            arrayList11.add(new qw2(Integer.valueOf(tmdbMovie2.getId()), tmdbMovie2.getMediaType()));
                            size5 = size5;
                        }
                        int i18 = size5;
                        if (!arrayList10.equals(arrayList11)) {
                            arrayList9.clear();
                            arrayList9.addAll(arrayList7);
                            sn3 sn3Var2 = pn3Var7.k;
                            if (sn3Var2 != null) {
                                sn3Var2.notifyDataSetChanged();
                            }
                            rn3 rn3Var7 = this.r0;
                            if (rn3Var7 == null) {
                                xv1.q("rowAdapter");
                                throw th;
                            }
                            rn3Var7.notifyItemChanged(i12);
                        }
                        r5 = i12 + 1;
                        size5 = i18;
                    }
                }
            }
        }
    }

    public final void X() {
        x4 x4Var = this.q0;
        if (x4Var == null) {
            xv1.q("binding");
            throw null;
        }
        e layoutManager = x4Var.h.getLayoutManager();
        View viewS = layoutManager != null ? layoutManager.s(1) : null;
        if (viewS == null) {
            return;
        }
        RecyclerView recyclerViewM = M(viewS);
        if (recyclerViewM != null) {
            int childCount = recyclerViewM.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (recyclerViewM.getChildAt(i).requestFocus()) {
                    K();
                    return;
                }
            }
        }
        K();
    }

    public final void Y(final int i) {
        View viewS;
        if (isFinishing() || isDestroyed() || this.M0 < 0) {
            return;
        }
        x4 x4Var = this.q0;
        if (x4Var == null) {
            xv1.q("binding");
            throw null;
        }
        e layoutManager = x4Var.h.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        x4 x4Var2 = this.q0;
        if (x4Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        g gVarI = x4Var2.h.I(this.M0);
        tn3 tn3Var = gVarI instanceof tn3 ? (tn3) gVarI : null;
        if (tn3Var == null) {
            if (i >= 4) {
                X();
                return;
            }
            if (linearLayoutManager != null) {
                linearLayoutManager.s1(this.M0, this.O0);
            }
            x4 x4Var3 = this.q0;
            if (x4Var3 == null) {
                xv1.q("binding");
                throw null;
            }
            final int i2 = 0;
            x4Var3.h.post(new Runnable(this) { // from class: uv
                public final /* synthetic */ BrowseActivity S;

                {
                    this.S = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = i2;
                    int i4 = i;
                    BrowseActivity browseActivity = this.S;
                    switch (i3) {
                        case 0:
                            int i5 = BrowseActivity.p1;
                            xv1.f(browseActivity, "this$0");
                            browseActivity.Y(i4 + 1);
                            break;
                        default:
                            int i6 = BrowseActivity.p1;
                            xv1.f(browseActivity, "this$0");
                            browseActivity.Y(i4 + 1);
                            break;
                    }
                }
            });
            return;
        }
        if (i == 0) {
            int top = tn3Var.itemView.getTop();
            int i3 = this.O0;
            if (top != i3 && linearLayoutManager != null) {
                linearLayoutManager.s1(this.M0, i3);
            }
        }
        RecyclerView recyclerView = tn3Var.d;
        c adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        if (itemCount == 0) {
            X();
            return;
        }
        int iD = q46.d(this.N0, 0, itemCount - 1);
        e layoutManager2 = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
        if (linearLayoutManager2 != null && (viewS = linearLayoutManager2.s(iD)) != null && viewS.requestFocus()) {
            int i4 = this.M0;
            int i5 = this.O0;
            x4 x4Var4 = this.q0;
            if (x4Var4 == null) {
                xv1.q("binding");
                throw null;
            }
            x4Var4.h.post(new vv(this, i4, i5, 0));
            K();
            return;
        }
        if (i < 4) {
            if (linearLayoutManager2 != null) {
                linearLayoutManager2.s1(iD, 0);
            }
            final int i6 = 1;
            recyclerView.post(new Runnable(this) { // from class: uv
                public final /* synthetic */ BrowseActivity S;

                {
                    this.S = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i7 = i6;
                    int i8 = i;
                    BrowseActivity browseActivity = this.S;
                    switch (i7) {
                        case 0:
                            int i9 = BrowseActivity.p1;
                            xv1.f(browseActivity, "this$0");
                            browseActivity.Y(i8 + 1);
                            break;
                        default:
                            int i10 = BrowseActivity.p1;
                            xv1.f(browseActivity, "this$0");
                            browseActivity.Y(i8 + 1);
                            break;
                    }
                }
            });
            return;
        }
        int childCount = recyclerView.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            if (recyclerView.getChildAt(i7).requestFocus()) {
                K();
                return;
            }
        }
        X();
    }

    public final void Z(String str) {
        boolean zC = c96.c(this);
        x4 x4Var = this.q0;
        if (x4Var == null) {
            xv1.q("binding");
            throw null;
        }
        for (qw2 qw2Var : jc0.v(new qw2(x4Var.n, "home"), new qw2(x4Var.o, "movies"), new qw2(x4Var.r, "tv"), new qw2(x4Var.p, "mylist"), new qw2(x4Var.q, "settings"))) {
            LinearLayout linearLayout = (LinearLayout) qw2Var.R;
            boolean zA = xv1.a((String) qw2Var.S, str);
            linearLayout.setAlpha(zA ? 1.0f : zC ? 0.75f : 0.45f);
            if (zC) {
                int iA = hj0.a(this, zA ? R.color.clipbox_red : android.R.color.white);
                View childAt = linearLayout.getChildAt(0);
                ImageView imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
                if (imageView != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(iA));
                }
                View childAt2 = linearLayout.getChildAt(1);
                TextView textView = childAt2 instanceof TextView ? (TextView) childAt2 : null;
                if (textView != null) {
                    textView.setTextColor(iA);
                }
            }
        }
    }

    public final void a0(int i, boolean z) {
        String str = this.W0;
        List list = (List) this.C0.get(str);
        if (list == null) {
            list = j21.R;
        }
        if (list.size() < 2) {
            return;
        }
        LinkedHashMap linkedHashMap = this.D0;
        Integer num = (Integer) linkedHashMap.get(str);
        int iIntValue = (num != null ? num.intValue() : 0) + i;
        int size = list.size();
        int i2 = iIntValue % size;
        int i3 = i2 + (size & (((i2 ^ size) & ((-i2) | i2)) >> 31));
        linkedHashMap.put(str, Integer.valueOf(i3));
        TmdbMovie tmdbMovie = (TmdbMovie) list.get(i3);
        this.A0 = tmdbMovie;
        fw fwVar = this.K0;
        if (fwVar != null) {
            fwVar.j(tmdbMovie, true);
        }
        if (z) {
            Handler handler = this.F0;
            s4 s4Var = this.H0;
            handler.removeCallbacks(s4Var);
            handler.postDelayed(s4Var, this.E0);
        }
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, BrowseActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 3));
        super.attachBaseContext(g62.h(context));
    }

    public final boolean b0(int i) {
        View currentFocus;
        int iL;
        if (c96.c(this) && (currentFocus = getCurrentFocus()) != null) {
            x4 x4Var = this.q0;
            if (x4Var == null) {
                xv1.q("binding");
                throw null;
            }
            RecyclerView recyclerView = x4Var.h;
            View viewE = recyclerView.E(currentFocus);
            if (viewE != null && (iL = RecyclerView.L(viewE)) != -1) {
                c adapter = recyclerView.getAdapter();
                int itemCount = (adapter != null ? adapter.getItemCount() : 0) - 1;
                int i2 = this.k1;
                Integer numValueOf = Integer.valueOf(i2);
                if (i2 < 0 || i2 > itemCount) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iL = numValueOf.intValue();
                }
                int i3 = iL + i;
                if (i3 >= 0 && i3 <= itemCount) {
                    e layoutManager = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager != null) {
                        int[] iArr = new int[2];
                        currentFocus.getLocationOnScreen(iArr);
                        int width = (currentFocus.getWidth() / 2) + iArr[0];
                        View viewS = linearLayoutManager.s(i3);
                        if (viewS != null && O(width, viewS)) {
                            this.k1 = -1;
                            return true;
                        }
                        this.k1 = i3;
                        linearLayoutManager.F0(i3);
                        recyclerView.post(new sv(linearLayoutManager, i3, this, width, 0));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void c0(String str) {
        ArrayList arrayList;
        if (str.equals(this.W0) || this.X0) {
            return;
        }
        this.X0 = true;
        boolean z = this.Y0;
        ArrayList arrayList2 = this.u0;
        ArrayList arrayList3 = this.w0;
        ArrayList arrayList4 = this.v0;
        if (!z) {
            String str2 = this.W0;
            if (xv1.a(str2, "movies")) {
                arrayList = arrayList4;
            } else {
                arrayList = xv1.a(str2, "tv") ? arrayList3 : arrayList2;
            }
            arrayList.clear();
            arrayList.addAll(this.s0);
        }
        this.W0 = str;
        if (xv1.a(str, "movies")) {
            arrayList2 = arrayList4;
        } else if (xv1.a(str, "tv")) {
            arrayList2 = arrayList3;
        }
        x4 x4Var = this.q0;
        if (x4Var == null) {
            xv1.q("binding");
            throw null;
        }
        x4Var.h.animate().cancel();
        x4 x4Var2 = this.q0;
        if (x4Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAlpha = x4Var2.h.animate().alpha(0.0f);
        xv1.e(viewPropertyAnimatorAlpha, "alpha(...)");
        x4 x4Var3 = this.q0;
        if (x4Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        e26.b(viewPropertyAnimatorAlpha, x4Var3.h, 80L).setInterpolator(new AccelerateInterpolator()).start();
        x4 x4Var4 = this.q0;
        if (x4Var4 != null) {
            x4Var4.h.postDelayed(new q7(this, str, arrayList2, 5), 80L);
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public final void d0(View view, String str) {
        if (c96.c(this)) {
            return;
        }
        if (str == null || !(str.equals(this.W0) || this.X0)) {
            view.performHapticFeedback(Build.VERSION.SDK_INT >= 34 ? 26 : 6);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0152  */
    /* JADX WARN: Code duplicated, block: B:111:0x0175  */
    /* JADX WARN: Code duplicated, block: B:113:0x017b  */
    /* JADX WARN: Code duplicated, block: B:132:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:162:0x0214  */
    /* JADX WARN: Code duplicated, block: B:164:0x021a  */
    /* JADX WARN: Code duplicated, block: B:195:0x0270  */
    /* JADX WARN: Code duplicated, block: B:197:0x0276  */
    /* JADX WARN: Code duplicated, block: B:220:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:222:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:252:0x032f  */
    /* JADX WARN: Code duplicated, block: B:274:0x0367  */
    /* JADX WARN: Code duplicated, block: B:284:0x038c  */
    /* JADX WARN: Code duplicated, block: B:286:0x0392  */
    /* JADX WARN: Code duplicated, block: B:304:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:306:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:337:0x0421  */
    /* JADX WARN: Code duplicated, block: B:339:0x0427  */
    /* JADX WARN: Code duplicated, block: B:365:0x0495  */
    /* JADX WARN: Code duplicated, block: B:367:0x049b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:87:0x0124  */
    /* JADX WARN: Code duplicated, block: B:89:0x012a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0148  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r20v0, types: [android.app.Activity, android.content.Context, org.clipbox.player.ui.BrowseActivity, zc] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:304:0x03c7
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(android.view.KeyEvent r21) {
        /*
            Method dump skipped, instruction units count: 1222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.BrowseActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ce  */
    public final void e0() {
        String string;
        String strI;
        String string2;
        int i;
        boolean z;
        x4 x4Var = this.q0;
        if (x4Var == null) {
            xv1.q("binding");
            throw null;
        }
        View childAt = x4Var.g.c0.S.getChildAt(0);
        xv1.c(childAt);
        T(childAt);
        View viewFindViewById = childAt.findViewById(R.id.drawerAccountSection);
        ImageView imageView = (ImageView) childAt.findViewById(R.id.drawerAvatarIcon);
        ImageView imageView2 = (ImageView) childAt.findViewById(R.id.drawerAvatarImage);
        TextView textView = (TextView) childAt.findViewById(R.id.drawerAvatarInitial);
        TextView textView2 = (TextView) childAt.findViewById(R.id.drawerAccountPrimary);
        TextView textView3 = (TextView) childAt.findViewById(R.id.drawerAccountSecondary);
        ImageView imageView3 = (ImageView) findViewById(R.id.accountIconImage);
        ImageView imageView4 = (ImageView) findViewById(R.id.accountAvatarImage);
        TextView textView4 = (TextView) findViewById(R.id.accountInitial);
        viewFindViewById.setOnClickListener(new nv(this, 3));
        ViewParent parent = imageView2.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        String str = "";
        if (viewGroup != null) {
            a36.a(viewGroup, "", 17.0f);
        }
        View viewFindViewById2 = childAt.findViewById(R.id.drawerGetVip);
        if (viewFindViewById2 != null) {
            boolean z2 = mj3.d(this).W && !j93.a.A(this);
            if (!z2) {
                nj3 nj3VarD = mj3.d(this);
                if (nj3VarD.W && nj3VarD.Y) {
                    j93 j93Var = j93.a;
                    z = j93Var.z(this) && j93Var.A(this) && !j93Var.c(this).equals("founders");
                }
            }
            viewFindViewById2.setVisibility((z2 || z) ? 0 : 8);
            TextView textView5 = (TextView) viewFindViewById2.findViewById(R.id.actionSub);
            if (textView5 != null) {
                textView5.setText(z ? R.string.premium_upgrade_title : R.string.premium_join_now);
            }
            ImageView imageView5 = (ImageView) viewFindViewById2.findViewById(R.id.actionIcon);
            if (imageView5 != null) {
                imageView5.setImageResource(z ? R.drawable.ic_badge_founders : R.drawable.ic_crown);
            }
            if (z2 || z) {
                viewFindViewById2.setOnClickListener(new nv(this, 4));
            }
        }
        j93 j93Var2 = j93.a;
        if (!j93Var2.z(this)) {
            imageView.setVisibility(0);
            imageView2.setVisibility(8);
            textView.setVisibility(8);
            textView2.setText(getString(R.string.account_guest));
            textView3.setText(getString(R.string.account_sign_in));
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            if (textView4 == null) {
                return;
            }
            textView4.setVisibility(8);
            return;
        }
        String strI0 = j93Var2.i0(this);
        if (strI0 == null) {
            strI0 = "";
        }
        Character chC = c24.C(strI0);
        if (chC == null || (string = Character.valueOf(Character.toUpperCase(chC.charValue())).toString()) == null) {
            string = "?";
        }
        textView2.setText(strI0);
        if (j93Var2.A(this)) {
            String strC = j93Var2.c(this);
            if (!c24.J(strC)) {
                str = strC;
            } else if (j93Var2.A(this)) {
                str = "vip";
            }
        }
        textView3.setText(a36.d(this, str));
        ViewParent parent2 = imageView2.getParent();
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup2 != null) {
            a36.a(viewGroup2, str, 17.0f);
        }
        String strA = j93Var2.a(this);
        if (strA == null || strA.length() == 0) {
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
            textView.setVisibility(0);
            textView.setText(string);
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView4 != null) {
                textView4.setText(string);
            }
        } else {
            try {
                byte[] bArrDecode = Base64.decode(strA, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                if (bitmapDecodeByteArray == null) {
                    throw new Exception("Null bitmap");
                }
                ln3 ln3Var = new ln3(getResources(), bitmapDecodeByteArray);
                ln3Var.b();
                imageView2.setImageDrawable(ln3Var);
                ln3 ln3Var2 = new ln3(getResources(), bitmapDecodeByteArray);
                ln3Var2.b();
                if (imageView4 != null) {
                    imageView4.setImageDrawable(ln3Var2);
                }
                i = 8;
                try {
                    imageView.setVisibility(8);
                    imageView2.setVisibility(0);
                    textView.setVisibility(8);
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                    if (imageView4 != null) {
                        imageView4.setVisibility(0);
                    }
                    if (textView4 != null) {
                        textView4.setVisibility(8);
                    }
                } catch (Exception unused) {
                    imageView.setVisibility(i);
                    imageView2.setVisibility(i);
                    textView.setVisibility(0);
                    textView.setText(string);
                    if (imageView3 != null) {
                        imageView3.setVisibility(i);
                    }
                    if (imageView4 != null) {
                        imageView4.setVisibility(i);
                    }
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                    }
                    if (textView4 != null) {
                        textView4.setText(string);
                    }
                }
            } catch (Exception unused2) {
                i = 8;
            }
        }
        List list = tb3.a;
        xb3 xb3VarL = tb3.l(this);
        if (xb3VarL != null) {
            String str2 = xb3VarL.b;
            sw swVar = new sw(this, 3);
            Drawable drawable = (Drawable) swVar.invoke(Integer.valueOf((int) (getResources().getDisplayMetrics().density * 44)));
            if (drawable != null) {
                imageView2.setImageDrawable(drawable);
                imageView2.setVisibility(0);
                imageView.setVisibility(8);
                textView.setVisibility(8);
            }
            Drawable drawable2 = (Drawable) swVar.invoke(Integer.valueOf((int) (34 * getResources().getDisplayMetrics().density)));
            if (drawable2 != null) {
                if (imageView4 != null) {
                    imageView4.setImageDrawable(drawable2);
                }
                if (imageView4 != null) {
                    imageView4.setVisibility(0);
                }
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            }
            textView2.setText(str2);
            if (xb3VarL.a()) {
                List list2 = ix2.a;
                strI = ix2.i(this, xb3VarL.d);
            } else {
                strI = null;
            }
            if (c24.J(strI0) || strI0.equals(str2)) {
                strI0 = null;
            }
            if (str.equals("founders")) {
                string2 = getString(R.string.account_founder_member);
                xv1.e(string2, "getString(...)");
            } else if (str.equals("vip")) {
                string2 = getString(R.string.account_vip_member);
                xv1.e(string2, "getString(...)");
            } else {
                string2 = getString(R.string.account_member);
                xv1.e(string2, "getString(...)");
            }
            if (c24.J(string2)) {
                string2 = null;
            }
            textView3.setText(ic0.a0(yg.v(new String[]{strI, strI0, string2}), " · ", null, null, null, 62));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        s55 t55Var;
        int i;
        int i2;
        int i3;
        kw kwVar = this.Q0;
        super.onCreate(bundle);
        int i4 = 2;
        int i5 = 1;
        qj0 qj0Var = null;
        l46.c(pi5.a(this), jw0.b, new hi(i4, i5, qj0Var), 2);
        int i6 = 0;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        } else if (c96.c(this)) {
            getWindow().setFlags(512, 512);
        } else {
            c41.n(getWindow(), false);
        }
        getWindow().setStatusBarColor(0);
        Window window = getWindow();
        b11 b11Var = new b11(getWindow().getDecorView());
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30) {
            t55Var = new s55(window.getInsetsController(), b11Var);
            t55Var.b = window;
        } else {
            t55Var = i7 >= 26 ? new t55(window, b11Var) : new s55(window, b11Var);
        }
        t55Var.h(false);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_browse, (ViewGroup) null, false);
        int i8 = R.id.accountAvatarImage;
        if (((ImageView) bc6.a(R.id.accountAvatarImage, viewInflate)) != null) {
            i8 = R.id.accountIcon;
            FrameLayout frameLayout = (FrameLayout) bc6.a(R.id.accountIcon, viewInflate);
            if (frameLayout != null) {
                i8 = R.id.accountIconImage;
                if (((ImageView) bc6.a(R.id.accountIconImage, viewInflate)) != null) {
                    i8 = R.id.accountInitial;
                    if (((TextView) bc6.a(R.id.accountInitial, viewInflate)) != null) {
                        i8 = R.id.bottomNav;
                        LinearLayout linearLayout = (LinearLayout) bc6.a(R.id.bottomNav, viewInflate);
                        if (linearLayout != null) {
                            i8 = R.id.bottomNavDivider;
                            View viewA = bc6.a(R.id.bottomNavDivider, viewInflate);
                            if (viewA != null) {
                                DrawerLayout drawerLayout = (DrawerLayout) viewInflate;
                                i8 = R.id.loadingBar;
                                ProgressBar progressBar = (ProgressBar) bc6.a(R.id.loadingBar, viewInflate);
                                if (progressBar != null) {
                                    i8 = R.id.navView;
                                    NavigationView navigationView = (NavigationView) bc6.a(R.id.navView, viewInflate);
                                    if (navigationView != null) {
                                        i8 = R.id.rowsRecycler;
                                        RecyclerView recyclerView = (RecyclerView) bc6.a(R.id.rowsRecycler, viewInflate);
                                        if (recyclerView != null) {
                                            i8 = R.id.searchBack;
                                            ImageView imageView = (ImageView) bc6.a(R.id.searchBack, viewInflate);
                                            if (imageView != null) {
                                                i8 = R.id.searchBar;
                                                LinearLayout linearLayout2 = (LinearLayout) bc6.a(R.id.searchBar, viewInflate);
                                                if (linearLayout2 != null) {
                                                    i8 = R.id.searchIcon;
                                                    ImageView imageView2 = (ImageView) bc6.a(R.id.searchIcon, viewInflate);
                                                    if (imageView2 != null) {
                                                        i8 = R.id.searchInput;
                                                        EditText editText = (EditText) bc6.a(R.id.searchInput, viewInflate);
                                                        if (editText != null) {
                                                            i8 = R.id.swipeRefresh;
                                                            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) bc6.a(R.id.swipeRefresh, viewInflate);
                                                            if (swipeRefreshLayout != null) {
                                                                i8 = R.id.tabHome;
                                                                LinearLayout linearLayout3 = (LinearLayout) bc6.a(R.id.tabHome, viewInflate);
                                                                if (linearLayout3 != null) {
                                                                    i8 = R.id.tabMovies;
                                                                    LinearLayout linearLayout4 = (LinearLayout) bc6.a(R.id.tabMovies, viewInflate);
                                                                    if (linearLayout4 != null) {
                                                                        i8 = R.id.tabMyList;
                                                                        LinearLayout linearLayout5 = (LinearLayout) bc6.a(R.id.tabMyList, viewInflate);
                                                                        if (linearLayout5 != null) {
                                                                            i8 = R.id.tabSettings;
                                                                            LinearLayout linearLayout6 = (LinearLayout) bc6.a(R.id.tabSettings, viewInflate);
                                                                            if (linearLayout6 != null) {
                                                                                i8 = R.id.tabTv;
                                                                                LinearLayout linearLayout7 = (LinearLayout) bc6.a(R.id.tabTv, viewInflate);
                                                                                if (linearLayout7 != null) {
                                                                                    i8 = R.id.toolbar;
                                                                                    MaterialToolbar materialToolbar = (MaterialToolbar) bc6.a(R.id.toolbar, viewInflate);
                                                                                    if (materialToolbar != null) {
                                                                                        this.q0 = new x4(drawerLayout, frameLayout, linearLayout, viewA, drawerLayout, progressBar, navigationView, recyclerView, imageView, linearLayout2, imageView2, editText, swipeRefreshLayout, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, materialToolbar);
                                                                                        setContentView(drawerLayout);
                                                                                        x4 x4Var = this.q0;
                                                                                        if (x4Var == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var.a.post(new mv(this, 6));
                                                                                        int i9 = 8;
                                                                                        if (c96.c(this)) {
                                                                                            float f = getResources().getDisplayMetrics().density;
                                                                                            int i10 = (int) (112.0f * f);
                                                                                            x4 x4Var2 = this.q0;
                                                                                            if (x4Var2 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            x4Var2.d.setVisibility(8);
                                                                                            x4 x4Var3 = this.q0;
                                                                                            if (x4Var3 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            LinearLayout linearLayout8 = x4Var3.c;
                                                                                            linearLayout8.setOrientation(1);
                                                                                            linearLayout8.setGravity(16);
                                                                                            ek0 ek0Var = new ek0(i10, -1);
                                                                                            ek0Var.c = 8388611;
                                                                                            linearLayout8.setLayoutParams(ek0Var);
                                                                                            int i11 = (int) (f * 24.0f);
                                                                                            linearLayout8.setPadding(i11, 0, i11, 0);
                                                                                            String string = getString(R.string.tab_search);
                                                                                            xv1.e(string, "getString(...)");
                                                                                            i3 = 2;
                                                                                            LinearLayout linearLayoutH = H(R.drawable.ic_tab_search, new kw(this, i4), string);
                                                                                            x4 x4Var4 = this.q0;
                                                                                            if (x4Var4 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            x4Var4.c.addView(linearLayoutH, 0);
                                                                                            String string2 = getString(R.string.nav_more);
                                                                                            xv1.e(string2, "getString(...)");
                                                                                            LinearLayout linearLayoutH2 = H(R.drawable.ic_menu, new kw(this, i5), string2);
                                                                                            float f2 = getResources().getDisplayMetrics().density;
                                                                                            x4 x4Var5 = this.q0;
                                                                                            if (x4Var5 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            View childAt = x4Var5.g.c0.S.getChildAt(0);
                                                                                            if (childAt != null) {
                                                                                                this.a1 = true;
                                                                                                childAt.setPadding(childAt.getPaddingLeft(), 0, childAt.getPaddingRight(), childAt.getPaddingBottom());
                                                                                                View viewFindViewById = childAt.findViewById(R.id.drawerBrand);
                                                                                                if (viewFindViewById != null) {
                                                                                                    viewFindViewById.setPadding(0, (int) (4 * f2), 0, (int) (8 * f2));
                                                                                                }
                                                                                                View viewFindViewById2 = childAt.findViewById(R.id.drawerBrandIcon);
                                                                                                if (viewFindViewById2 != null) {
                                                                                                    ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
                                                                                                    int i12 = (int) (36 * f2);
                                                                                                    layoutParams.width = i12;
                                                                                                    layoutParams.height = i12;
                                                                                                    viewFindViewById2.setLayoutParams(layoutParams);
                                                                                                }
                                                                                                View viewFindViewById3 = childAt.findViewById(R.id.drawerBrandWord);
                                                                                                if (viewFindViewById3 != null) {
                                                                                                    viewFindViewById3.setVisibility(8);
                                                                                                }
                                                                                                x4 x4Var6 = this.q0;
                                                                                                if (x4Var6 == null) {
                                                                                                    xv1.q("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                NavigationView navigationView2 = x4Var6.g;
                                                                                                int i13 = (int) (f2 * 24.0f);
                                                                                                int paddingTop = navigationView2.getPaddingTop();
                                                                                                x4 x4Var7 = this.q0;
                                                                                                if (x4Var7 == null) {
                                                                                                    xv1.q("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                int paddingRight = x4Var7.g.getPaddingRight();
                                                                                                x4 x4Var8 = this.q0;
                                                                                                if (x4Var8 == null) {
                                                                                                    xv1.q("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                navigationView2.setPadding(i13, paddingTop, paddingRight, x4Var8.g.getPaddingBottom());
                                                                                                x4 x4Var9 = this.q0;
                                                                                                if (x4Var9 == null) {
                                                                                                    xv1.q("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                x4Var9.g.setItemBackground(gj0.b(this, R.drawable.tv_nav_item_background));
                                                                                                View viewFindViewById4 = childAt.findViewById(R.id.drawerAccountSection);
                                                                                                if (viewFindViewById4 != null) {
                                                                                                    viewFindViewById4.setBackground(gj0.b(this, R.drawable.tv_nav_item_background));
                                                                                                }
                                                                                            }
                                                                                            x4 x4Var10 = this.q0;
                                                                                            if (x4Var10 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            x4Var10.e.a(new lw(this, linearLayoutH2));
                                                                                            x4 x4Var11 = this.q0;
                                                                                            if (x4Var11 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            x4Var11.c.addView(linearLayoutH2);
                                                                                            x4 x4Var12 = this.q0;
                                                                                            if (x4Var12 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            x4Var12.s.setNavigationIcon((Drawable) null);
                                                                                            x4 x4Var13 = this.q0;
                                                                                            if (x4Var13 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            x4Var13.k.setVisibility(8);
                                                                                            x4 x4Var14 = this.q0;
                                                                                            if (x4Var14 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            FrameLayout frameLayout2 = x4Var14.b;
                                                                                            this.V0 = frameLayout2;
                                                                                            xn4.b(frameLayout2, 20.0f, true, 8);
                                                                                            FrameLayout frameLayout3 = this.V0;
                                                                                            if (frameLayout3 != null) {
                                                                                                frameLayout3.setFocusable(false);
                                                                                                frameLayout3.setFocusableInTouchMode(false);
                                                                                            }
                                                                                            x4 x4Var15 = this.q0;
                                                                                            if (x4Var15 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            x4Var15.a.getViewTreeObserver().addOnGlobalFocusChangeListener(new rv(this, i6));
                                                                                            x4 x4Var16 = this.q0;
                                                                                            if (x4Var16 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            LinearLayout linearLayout9 = x4Var16.n;
                                                                                            if (x4Var16 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            LinearLayout linearLayout10 = x4Var16.o;
                                                                                            if (x4Var16 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            LinearLayout linearLayout11 = x4Var16.r;
                                                                                            if (x4Var16 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            LinearLayout linearLayout12 = x4Var16.p;
                                                                                            if (x4Var16 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            List<LinearLayout> listV = jc0.v(linearLayoutH, linearLayout9, linearLayout10, linearLayout11, linearLayout12, x4Var16.q, linearLayoutH2);
                                                                                            for (LinearLayout linearLayout13 : listV) {
                                                                                                if (linearLayout13.getId() == -1) {
                                                                                                    linearLayout13.setId(View.generateViewId());
                                                                                                }
                                                                                            }
                                                                                            int i14 = 0;
                                                                                            for (Object obj : listV) {
                                                                                                int i15 = i14 + 1;
                                                                                                if (i14 < 0) {
                                                                                                    jc0.A();
                                                                                                    throw null;
                                                                                                }
                                                                                                LinearLayout linearLayout14 = (LinearLayout) obj;
                                                                                                int i16 = i14 - 1;
                                                                                                if (i16 < 0) {
                                                                                                    i16 = 0;
                                                                                                }
                                                                                                linearLayout14.setNextFocusUpId(((LinearLayout) listV.get(i16)).getId());
                                                                                                int iU = jc0.u(listV);
                                                                                                if (i15 <= iU) {
                                                                                                    iU = i15;
                                                                                                }
                                                                                                linearLayout14.setNextFocusDownId(((LinearLayout) listV.get(iU)).getId());
                                                                                                i14 = i15;
                                                                                            }
                                                                                            for (LinearLayout linearLayout15 : listV) {
                                                                                                linearLayout15.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (68.0f * f)));
                                                                                                int i17 = (int) (i9 * f);
                                                                                                linearLayout15.setPadding(0, i17, 0, i17);
                                                                                                linearLayout15.setBackground(null);
                                                                                                View childAt2 = linearLayout15.getChildAt(0);
                                                                                                ImageView imageView3 = childAt2 instanceof ImageView ? (ImageView) childAt2 : null;
                                                                                                if (imageView3 != null) {
                                                                                                    ViewGroup.LayoutParams layoutParams2 = imageView3.getLayoutParams();
                                                                                                    int i18 = (int) (28 * f);
                                                                                                    layoutParams2.width = i18;
                                                                                                    layoutParams2.height = i18;
                                                                                                    imageView3.setLayoutParams(layoutParams2);
                                                                                                }
                                                                                                View childAt3 = linearLayout15.getChildAt(1);
                                                                                                TextView textView = childAt3 instanceof TextView ? (TextView) childAt3 : null;
                                                                                                if (textView != null) {
                                                                                                    textView.setTextSize(12.0f);
                                                                                                    textView.setPadding(0, (int) (6 * f), 0, 0);
                                                                                                    textView.setIncludeFontPadding(false);
                                                                                                }
                                                                                                boolean z = xn4.a;
                                                                                                xn4.a(linearLayout15, 12.0f, false, new tp(linearLayout15, this, linearLayoutH, linearLayoutH2, 1));
                                                                                                i10 = i10;
                                                                                                f = f;
                                                                                                i9 = 8;
                                                                                            }
                                                                                            float f3 = f;
                                                                                            int i19 = i10;
                                                                                            i2 = -1;
                                                                                            i = 16;
                                                                                            Z(this.W0);
                                                                                            x4 x4Var17 = this.q0;
                                                                                            if (x4Var17 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            SwipeRefreshLayout swipeRefreshLayout2 = x4Var17.m;
                                                                                            if (x4Var17 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            MaterialToolbar materialToolbar2 = x4Var17.s;
                                                                                            if (x4Var17 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            for (View view : jc0.v(swipeRefreshLayout2, materialToolbar2, x4Var17.j)) {
                                                                                                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                                                                                                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                                                                                                if (marginLayoutParams != null) {
                                                                                                    marginLayoutParams.setMarginStart(i19);
                                                                                                    view.setLayoutParams(marginLayoutParams);
                                                                                                }
                                                                                            }
                                                                                            x4 x4Var18 = this.q0;
                                                                                            if (x4Var18 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            RecyclerView recyclerView2 = x4Var18.h;
                                                                                            recyclerView2.setPadding(0, recyclerView2.getPaddingTop(), 0, (int) (32.0f * f3));
                                                                                        } else {
                                                                                            i = 16;
                                                                                            i2 = -1;
                                                                                            i3 = 2;
                                                                                        }
                                                                                        l46.c(pi5.a(this), null, new rq(this, qj0Var, 1), 3);
                                                                                        x4 x4Var19 = this.q0;
                                                                                        if (x4Var19 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        MaterialToolbar materialToolbar3 = x4Var19.s;
                                                                                        SpannableString spannableString = new SpannableString("CLIPBOX");
                                                                                        int i20 = 7;
                                                                                        spannableString.setSpan(new ForegroundColorSpan(hj0.a(this, R.color.clipbox_red)), 4, 7, 33);
                                                                                        materialToolbar3.setTitle(spannableString);
                                                                                        x4 x4Var20 = this.q0;
                                                                                        if (x4Var20 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        DrawerLayout drawerLayout2 = x4Var20.a;
                                                                                        pv pvVar = new pv(this);
                                                                                        WeakHashMap weakHashMap = zz4.a;
                                                                                        nz4.u(drawerLayout2, pvVar);
                                                                                        rn3 rn3Var = new rn3(this.s0, new sw(this, 1));
                                                                                        this.r0 = rn3Var;
                                                                                        this.K0 = new fw(this, rn3Var);
                                                                                        x4 x4Var21 = this.q0;
                                                                                        if (x4Var21 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var21.h.setLayoutManager(c96.c(this) ? new LinearLayoutManager() { // from class: org.clipbox.player.ui.BrowseActivity$toolbarAwareLayoutManager$1
                                                                                            {
                                                                                                super(1);
                                                                                            }

                                                                                            @Override // androidx.recyclerview.widget.e
                                                                                            public final boolean B0(RecyclerView recyclerView3, View view2, Rect rect, boolean z2, boolean z3) {
                                                                                                xv1.f(view2, "child");
                                                                                                xv1.f(rect, "rect");
                                                                                                BrowseActivity browseActivity = this.E;
                                                                                                x4 x4Var22 = browseActivity.q0;
                                                                                                if (x4Var22 == null) {
                                                                                                    xv1.q("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                int height = x4Var22.s.getHeight();
                                                                                                Integer numValueOf = height > 0 ? Integer.valueOf(height) : null;
                                                                                                rect.top -= (numValueOf != null ? numValueOf.intValue() : (int) (56 * browseActivity.getResources().getDisplayMetrics().density)) + ((int) (8 * browseActivity.getResources().getDisplayMetrics().density));
                                                                                                return super.B0(recyclerView3, view2, rect, z2, z3);
                                                                                            }
                                                                                        } : new LinearLayoutManager(1));
                                                                                        x4 x4Var22 = this.q0;
                                                                                        if (x4Var22 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var22.h.setFocusable(false);
                                                                                        x4 x4Var23 = this.q0;
                                                                                        if (x4Var23 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var23.h.setFocusableInTouchMode(false);
                                                                                        x4 x4Var24 = this.q0;
                                                                                        if (x4Var24 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var24.h.setDescendantFocusability(262144);
                                                                                        if (c96.c(this)) {
                                                                                            x4 x4Var25 = this.q0;
                                                                                            if (x4Var25 == null) {
                                                                                                xv1.q("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            x4Var25.h.post(new ps(this));
                                                                                        }
                                                                                        x4 x4Var26 = this.q0;
                                                                                        if (x4Var26 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var26.h.setHasFixedSize(true);
                                                                                        x4 x4Var27 = this.q0;
                                                                                        if (x4Var27 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var27.h.setItemAnimator(null);
                                                                                        x4 x4Var28 = this.q0;
                                                                                        if (x4Var28 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var28.h.setItemViewCacheSize(6);
                                                                                        x4 x4Var29 = this.q0;
                                                                                        if (x4Var29 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var29.h.setAdapter(this.K0);
                                                                                        fw fwVar = this.K0;
                                                                                        xv1.c(fwVar);
                                                                                        x4 x4Var30 = this.q0;
                                                                                        if (x4Var30 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        fwVar.h = x4Var30.h;
                                                                                        int i21 = 1;
                                                                                        x4Var30.s.post(new mv(this, i21));
                                                                                        x4 x4Var31 = this.q0;
                                                                                        if (x4Var31 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        View childAt4 = x4Var31.e.getChildAt(0);
                                                                                        x4 x4Var32 = this.q0;
                                                                                        if (x4Var32 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var32.s.setNavigationOnClickListener(new v5(this, childAt4, i21));
                                                                                        x4 x4Var33 = this.q0;
                                                                                        if (x4Var33 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var33.e.a(new qw(childAt4, this));
                                                                                        ColorDrawable colorDrawable = new ColorDrawable(Color.argb(96, 14, 14, i));
                                                                                        x4 x4Var34 = this.q0;
                                                                                        if (x4Var34 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var34.s.setBackground(colorDrawable);
                                                                                        x4 x4Var35 = this.q0;
                                                                                        if (x4Var35 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var35.h.j(new rw(this, colorDrawable));
                                                                                        x4 x4Var36 = this.q0;
                                                                                        if (x4Var36 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var36.k.setOnClickListener(new nv(this, i6));
                                                                                        x4 x4Var37 = this.q0;
                                                                                        if (x4Var37 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var37.b.setOnClickListener(new nv(this, 1));
                                                                                        x4 x4Var38 = this.q0;
                                                                                        if (x4Var38 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var38.i.setOnClickListener(new nv(this, i3));
                                                                                        x4 x4Var39 = this.q0;
                                                                                        if (x4Var39 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var39.l.setOnEditorActionListener(new ov());
                                                                                        x4 x4Var40 = this.q0;
                                                                                        if (x4Var40 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var40.g.setNavigationItemSelectedListener(new pv(this));
                                                                                        float f4 = getResources().getDisplayMetrics().density;
                                                                                        LinearLayout linearLayout16 = new LinearLayout(this);
                                                                                        linearLayout16.setOrientation(1);
                                                                                        linearLayout16.setPadding(0, (int) (10 * f4), 0, (int) (22 * f4));
                                                                                        View view2 = new View(this);
                                                                                        view2.setBackgroundColor(hj0.a(this, R.color.divider));
                                                                                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i2, (int) (1 * f4));
                                                                                        int i22 = (int) (20 * f4);
                                                                                        layoutParams4.setMarginStart(i22);
                                                                                        layoutParams4.setMarginEnd(i22);
                                                                                        layoutParams4.bottomMargin = (int) (14 * f4);
                                                                                        view2.setLayoutParams(layoutParams4);
                                                                                        LinearLayout linearLayout17 = new LinearLayout(this);
                                                                                        ix3.a(linearLayout17);
                                                                                        linearLayout16.addView(view2);
                                                                                        linearLayout16.addView(linearLayout17, new LinearLayout.LayoutParams(i2, -2));
                                                                                        x4 x4Var41 = this.q0;
                                                                                        if (x4Var41 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var41.g.addView(linearLayout16, new FrameLayout.LayoutParams(i2, -2, 80));
                                                                                        yw ywVar = new yw(this, linearLayout16, f4);
                                                                                        x4 x4Var42 = this.q0;
                                                                                        if (x4Var42 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var42.g.addOnLayoutChangeListener(new wv(ywVar, i6));
                                                                                        x4 x4Var43 = this.q0;
                                                                                        if (x4Var43 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        int i23 = 1;
                                                                                        x4Var43.g.addOnAttachStateChangeListener(new i6(ywVar, i23));
                                                                                        linearLayout16.addOnLayoutChangeListener(new wv(this, i23));
                                                                                        Q();
                                                                                        I(true);
                                                                                        v01.j(this);
                                                                                        if (bundle == null) {
                                                                                            ub6.a(this, false);
                                                                                            l46.c(pi5.a(this), null, new pw(this, qj0Var, i23), 3);
                                                                                            mj3.b(this, new sw(this, i6));
                                                                                            g65 g65VarE = g65.e(this);
                                                                                            xu2 xu2Var = new xu2(0, PushSyncWorker.class);
                                                                                            ((q65) xu2Var.c).j = new li0(2, false, false, false, false, -1L, -1L, ic0.B0(new LinkedHashSet()));
                                                                                            g65VarE.b(xu2Var.a());
                                                                                            if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                                                                                                requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 0);
                                                                                            }
                                                                                        }
                                                                                        x4 x4Var44 = this.q0;
                                                                                        if (x4Var44 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var44.m.setColorSchemeColors(hj0.a(this, R.color.clipbox_red));
                                                                                        float f5 = getResources().getDisplayMetrics().density;
                                                                                        x4 x4Var45 = this.q0;
                                                                                        if (x4Var45 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        SwipeRefreshLayout swipeRefreshLayout3 = x4Var45.m;
                                                                                        swipeRefreshLayout3.q0 = (int) (72 * f5);
                                                                                        swipeRefreshLayout3.r0 = (int) (128 * f5);
                                                                                        swipeRefreshLayout3.A0 = true;
                                                                                        swipeRefreshLayout3.l();
                                                                                        swipeRefreshLayout3.T = false;
                                                                                        x4 x4Var46 = this.q0;
                                                                                        if (x4Var46 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var46.m.setOnRefreshListener(new pv(this));
                                                                                        oo2 oo2Var = oo2.a;
                                                                                        xv1.f(kwVar, "l");
                                                                                        oo2.b.add(kwVar);
                                                                                        CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                                                                                        cw4.a.add(kwVar);
                                                                                        d35 d35Var = d35.a;
                                                                                        kw kwVar2 = this.R0;
                                                                                        xv1.f(kwVar2, "l");
                                                                                        d35.b.add(kwVar2);
                                                                                        i().a(this, new p(this, 3));
                                                                                        Z("home");
                                                                                        x4 x4Var47 = this.q0;
                                                                                        if (x4Var47 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var47.n.setOnClickListener(new nv(this, 5));
                                                                                        x4 x4Var48 = this.q0;
                                                                                        if (x4Var48 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var48.o.setOnClickListener(new nv(this, 6));
                                                                                        x4 x4Var49 = this.q0;
                                                                                        if (x4Var49 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var49.r.setOnClickListener(new nv(this, i20));
                                                                                        x4 x4Var50 = this.q0;
                                                                                        if (x4Var50 == null) {
                                                                                            xv1.q("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        x4Var50.p.setOnClickListener(new nv(this, 8));
                                                                                        x4 x4Var51 = this.q0;
                                                                                        if (x4Var51 != null) {
                                                                                            x4Var51.q.setOnClickListener(new nv(this, 9));
                                                                                            return;
                                                                                        } else {
                                                                                            xv1.q("binding");
                                                                                            throw null;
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
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i8)));
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        q6 q6Var = this.b1;
        if (q6Var != null) {
            q6Var.d();
        }
        this.b1 = null;
        q6 q6Var2 = this.c1;
        if (q6Var2 != null) {
            q6Var2.d();
        }
        this.c1 = null;
        oo2 oo2Var = oo2.a;
        kw kwVar = this.Q0;
        xv1.f(kwVar, "l");
        oo2.b.remove(kwVar);
        CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
        cw4.a.remove(kwVar);
        d35 d35Var = d35.a;
        kw kwVar2 = this.R0;
        xv1.f(kwVar2, "l");
        d35.b.remove(kwVar2);
        x4 x4Var = this.q0;
        if (x4Var == null) {
            xv1.q("binding");
            throw null;
        }
        x4Var.a.removeCallbacks(this.S0);
        super.onDestroy();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.F0.removeCallbacks(this.H0);
        q6 q6Var = this.b1;
        if (q6Var != null) {
            q6Var.m = true;
            q6Var.g(false);
        }
        q6 q6Var2 = this.c1;
        if (q6Var2 != null) {
            q6Var2.m = true;
            q6Var2.g(false);
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        x4 x4Var = this.q0;
        qj0 qj0Var = null;
        if (x4Var == null) {
            xv1.q("binding");
            throw null;
        }
        MenuItem menuItemFindItem = x4Var.g.getMenu().findItem(R.id.nav_support);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(mj3.d(this).O);
        }
        getWindow().getDecorView().postDelayed(new mv(this, 2), 350L);
        Handler handler = this.F0;
        s4 s4Var = this.H0;
        handler.removeCallbacks(s4Var);
        handler.postDelayed(s4Var, this.E0);
        fw fwVar = this.K0;
        int i = 1;
        int i2 = 0;
        if (fwVar != null) {
            q6 q6Var = this.b1;
            if (q6Var != null && !q6Var.i()) {
                fwVar.h(null);
                q6Var.d();
                this.b1 = null;
            }
            if (this.b1 == null) {
                q6 q6VarB = b26.b(this, false);
                if (q6VarB != null) {
                    q6VarB.h = new zw(this, q6VarB, i2);
                    fwVar.h(q6VarB);
                } else {
                    q6VarB = null;
                }
                this.b1 = q6VarB;
            }
            q6 q6Var2 = this.c1;
            if (q6Var2 != null && !q6Var2.i()) {
                fwVar.i(null);
                q6Var2.d();
                this.c1 = null;
            }
            if (this.c1 == null) {
                q6 q6VarB2 = b26.b(this, true);
                if (q6VarB2 != null) {
                    q6VarB2.h = new zw(this, q6VarB2, i);
                    fwVar.i(q6VarB2);
                } else {
                    q6VarB2 = null;
                }
                this.c1 = q6VarB2;
            }
        }
        q6 q6Var3 = this.b1;
        if (q6Var3 != null) {
            q6Var3.m = false;
            q6Var3.h();
        }
        q6 q6Var4 = this.c1;
        if (q6Var4 != null) {
            q6Var4.m = false;
            q6Var4.h();
        }
        j93 j93Var = j93.a;
        if (j93.L(this, ((Number) this.Z0.getValue()).intValue())) {
            return;
        }
        rn3 rn3Var = this.r0;
        if (rn3Var == null) {
            xv1.q("rowAdapter");
            throw null;
        }
        rn3Var.e(pi5.a(this));
        int i3 = 5;
        if (!this.j1) {
            this.j1 = true;
            l46.c(pi5.a(this), null, new pw(this, qj0Var, i3), 3);
        }
        this.X0 = false;
        mi3 mi3Var = PlayerActivity.b9;
        z16.g(this);
        try {
            x4 x4Var2 = this.q0;
            if (x4Var2 == null) {
                xv1.q("binding");
                throw null;
            }
            x4Var2.e.d(false);
            try {
                x4 x4Var3 = this.q0;
                if (x4Var3 == null) {
                    xv1.q("binding");
                    throw null;
                }
                x4Var3.g.setCheckedItem(R.id.nav_home);
                e0();
                x64 x64Var = x64.a;
                x64.w(this, new kw(this, i3));
                W();
                rn3 rn3Var2 = this.r0;
                if (rn3Var2 == null) {
                    xv1.q("rowAdapter");
                    throw null;
                }
                if (rn3Var2.a.size() > 0) {
                    rn3 rn3Var3 = this.r0;
                    if (rn3Var3 == null) {
                        xv1.q("rowAdapter");
                        throw null;
                    }
                    rn3Var3.notifyItemRangeChanged(0, rn3Var3.a.size());
                }
                j93 j93Var2 = j93.a;
                boolean z = j93.v(this).getBoolean("show_poster_meta", true);
                Boolean bool = this.t0;
                if (bool != null && !bool.equals(Boolean.valueOf(z))) {
                    Iterator it = ic0.O(ic0.i0(this.s0, ic0.i0(this.w0, ic0.i0(this.v0, this.u0)))).iterator();
                    while (it.hasNext()) {
                        sn3 sn3Var = ((pn3) it.next()).k;
                        if (sn3Var != null) {
                            sn3Var.notifyDataSetChanged();
                        }
                    }
                    rn3 rn3Var4 = this.r0;
                    if (rn3Var4 == null) {
                        xv1.q("rowAdapter");
                        throw null;
                    }
                    rn3Var4.notifyItemRangeChanged(0, rn3Var4.a.size());
                }
                this.t0 = Boolean.valueOf(z);
                Z(this.W0);
                if (c96.c(this) && this.M0 >= 0) {
                    if (!xv1.a(this.P0, this.W0)) {
                        this.M0 = -1;
                        this.N0 = -1;
                        this.P0 = "home";
                    } else {
                        x4 x4Var4 = this.q0;
                        if (x4Var4 != null) {
                            x4Var4.h.getViewTreeObserver().addOnPreDrawListener(new xw(this, 0));
                        } else {
                            xv1.q("binding");
                            throw null;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onStop() {
        super.onStop();
        rn3 rn3Var = this.r0;
        if (rn3Var == null) {
            xv1.q("rowAdapter");
            throw null;
        }
        tz3 tz3Var = rn3Var.d;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        rn3Var.d = null;
    }
}

package org.clipbox.player.tv;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.leanback.widget.VerticalGridView;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.a42;
import defpackage.a60;
import defpackage.ao4;
import defpackage.b26;
import defpackage.b35;
import defpackage.b60;
import defpackage.bw4;
import defpackage.c24;
import defpackage.c70;
import defpackage.ca6;
import defpackage.cw4;
import defpackage.d24;
import defpackage.d35;
import defpackage.di5;
import defpackage.dm3;
import defpackage.dz2;
import defpackage.ea6;
import defpackage.f74;
import defpackage.fm4;
import defpackage.g62;
import defpackage.g65;
import defpackage.ga6;
import defpackage.gm4;
import defpackage.go4;
import defpackage.gp4;
import defpackage.gr4;
import defpackage.h3;
import defpackage.hj0;
import defpackage.ic0;
import defpackage.ii4;
import defpackage.ix2;
import defpackage.j21;
import defpackage.j73;
import defpackage.j93;
import defpackage.jc0;
import defpackage.jm4;
import defpackage.jw0;
import defpackage.kc0;
import defpackage.l46;
import defpackage.le4;
import defpackage.li0;
import defpackage.lr4;
import defpackage.lv1;
import defpackage.mi3;
import defpackage.mj3;
import defpackage.mo4;
import defpackage.mv1;
import defpackage.o56;
import defpackage.oo2;
import defpackage.p;
import defpackage.pi5;
import defpackage.q46;
import defpackage.q6;
import defpackage.q65;
import defpackage.qj0;
import defpackage.qo4;
import defpackage.qw2;
import defpackage.ro4;
import defpackage.rq4;
import defpackage.rw1;
import defpackage.s60;
import defpackage.so4;
import defpackage.to4;
import defpackage.tw1;
import defpackage.tz3;
import defpackage.ub6;
import defpackage.uc4;
import defpackage.uo4;
import defpackage.v01;
import defpackage.v66;
import defpackage.vo4;
import defpackage.w5;
import defpackage.wb;
import defpackage.wo4;
import defpackage.x60;
import defpackage.x64;
import defpackage.xn4;
import defpackage.xu2;
import defpackage.xv1;
import defpackage.z16;
import defpackage.zc;
import defpackage.zn4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbImages;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.push.PushSyncWorker;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.tv.widget.TvNavBar;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvHomeActivity extends zc {
    public static final /* synthetic */ int V0 = 0;
    public View A0;
    public lr4 C0;
    public View H0;
    public boolean I0;
    public String J0;
    public String K0;
    public boolean N0;
    public boolean O0;
    public q6 P0;
    public q6 Q0;
    public boolean S0;
    public tz3 T0;
    public boolean U0;
    public ViewGroup q0;
    public VerticalGridView r0;
    public TvNavBar s0;
    public ImageView t0;
    public ImageView u0;
    public View v0;
    public View y0;
    public View z0;
    public final f74 w0 = di5.e(new qo4(this, 5));
    public final f74 x0 = di5.e(new qo4(this, 4));
    public final ArrayList B0 = new ArrayList();
    public String D0 = "home";
    public final LinkedHashMap E0 = new LinkedHashMap();
    public final LinkedHashMap F0 = new LinkedHashMap();
    public final LinkedHashMap G0 = new LinkedHashMap();
    public final Handler L0 = new Handler(Looper.getMainLooper());
    public final f74 M0 = di5.e(new qo4(this, 6));
    public final ii4 R0 = new ii4(this, 1);

    public static final void w(TvHomeActivity tvHomeActivity, gr4 gr4Var) {
        if (gr4Var.d != null) {
            gr4Var.g = true;
            return;
        }
        if (gr4Var.g) {
            return;
        }
        tz3 tz3Var = gr4Var.h;
        if (tz3Var == null || !tz3Var.a()) {
            gr4Var.h = l46.c(pi5.a(tvHomeActivity), null, new le4(tvHomeActivity, gr4Var, null, 7), 3);
        }
    }

    public final TmdbMovie A() {
        List list = (List) this.E0.get(this.D0);
        if (list == null) {
            list = j21.R;
        }
        Integer num = (Integer) this.G0.get(this.D0);
        return (TmdbMovie) ic0.W(num != null ? num.intValue() : 0, list);
    }

    public final boolean B() {
        VerticalGridView verticalGridView = this.r0;
        if (verticalGridView == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView.setSelectedPosition(1);
        VerticalGridView verticalGridView2 = this.r0;
        if (verticalGridView2 != null) {
            return verticalGridView2.post(new mo4(this, 0));
        }
        xv1.q("rowsView");
        throw null;
    }

    public final boolean C() {
        View view = this.H0;
        View viewFindViewById = view != null ? view.findViewById(R.id.tvHeroPlay) : null;
        if (viewFindViewById == null) {
            return false;
        }
        viewFindViewById.setFocusableInTouchMode(true);
        return viewFindViewById.post(new w5(13, viewFindViewById));
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0199  */
    /* JADX WARN: Code duplicated, block: B:64:0x019c  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bd A[LOOP:0: B:69:0x01b7->B:71:0x01bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x01da  */
    /* JADX WARN: Code duplicated, block: B:75:0x01de  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [kk0, qj0] */
    public final void D(String str) {
        j21 j21Var;
        Object objA;
        Object obj;
        List list;
        Object obj2;
        int i;
        Iterator it;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap = this.E0;
        List list2 = (List) linkedHashMap.get(str);
        if (list2 != null && !list2.isEmpty()) {
            G(str);
            return;
        }
        j21 j21Var2 = j21.R;
        xv1.f(str, "tab");
        j21 j21Var3 = j21Var2;
        String str2 = null;
        try {
            String string = getSharedPreferences("clipbox_hero_cache", 0).getString("list_".concat(str), null);
            if (string != null) {
                tw1 tw1Var = new tw1(string);
                if (xv1.a(tw1Var.w("stamp", ""), ca6.c(this)) && System.currentTimeMillis() - tw1Var.u(0L, "at") <= 86400000) {
                    rw1 rw1VarH = tw1Var.h("items");
                    mv1 mv1VarH = q46.h(0, rw1VarH.R.size());
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = mv1VarH.iterator();
                    while (((lv1) it2).T) {
                        tw1 tw1VarF = rw1VarH.f(((lv1) it2).nextInt());
                        int iG = tw1VarF.g(TranslateLanguage.INDONESIAN);
                        String strK = tw1VarF.k("title");
                        String strW = tw1VarF.w("poster", "");
                        String str3 = c24.J(strW) ? str2 : strW;
                        String strW2 = tw1VarF.w("backdrop", "");
                        String str4 = c24.J(strW2) ? str2 : strW2;
                        String strW3 = tw1VarF.w("overview", "");
                        xv1.e(strW3, "optString(...)");
                        String strW4 = tw1VarF.w("date", "");
                        xv1.e(strW4, "optString(...)");
                        j21Var = j21Var3;
                        try {
                            double dQ = tw1VarF.q("vote", 0.0d);
                            String strK2 = tw1VarF.k("type");
                            rw1 rw1VarS = tw1VarF.s("genres");
                            if (rw1VarS != null) {
                                mv1 mv1VarH2 = q46.h(0, rw1VarS.R.size());
                                arrayList = new ArrayList(kc0.B(mv1VarH2, 10));
                                Iterator it3 = mv1VarH2.iterator();
                                while (((lv1) it3).T) {
                                    arrayList.add(Integer.valueOf(rw1VarS.getInt(((lv1) it3).nextInt())));
                                }
                            } else {
                                arrayList = null;
                            }
                            List list3 = arrayList == null ? j21Var : arrayList;
                            int iR = tw1VarF.r(0, "votes");
                            String strW5 = tw1VarF.w("lang", "");
                            xv1.e(strW5, "optString(...)");
                            String strW6 = tw1VarF.w("otitle", "");
                            xv1.e(strW6, "optString(...)");
                            TmdbMovie tmdbMovie = new TmdbMovie(iG, strK, str3, str4, strW3, strW4, dQ, strK2, list3, iR, false, strW5, strW6, 1024, null);
                            String strW7 = tw1VarF.w("logo", "");
                            xv1.c(strW7);
                            if (c24.J(strW7)) {
                                strW7 = null;
                            }
                            if (strW7 != null) {
                                gp4 gp4Var = gp4.a;
                                gp4.f(tmdbMovie, strW7);
                            }
                            String backdropPath = tmdbMovie.getBackdropPath();
                            if (backdropPath == null || c24.J(backdropPath)) {
                                tmdbMovie = null;
                            }
                            if (tmdbMovie != null) {
                                arrayList2.add(tmdbMovie);
                            }
                            j21Var3 = j21Var;
                            rw1VarH = rw1VarH;
                            str2 = null;
                        } catch (Throwable th) {
                            th = th;
                        }
                    }
                    j21Var = j21Var3;
                    objA = arrayList2;
                    if (objA instanceof dm3) {
                        obj = j21Var;
                    } else {
                        obj = objA;
                    }
                    list = (List) obj;
                    if (list.isEmpty()) {
                        obj2 = null;
                    } else {
                        linkedHashMap.put(str, list);
                        i = 0;
                        this.G0.put(str, 0);
                        it = list.iterator();
                        while (it.hasNext()) {
                            l46.c(pi5.a(this), null, new ro4(this, (TmdbMovie) it.next(), null, i), 3);
                        }
                        obj2 = null;
                        if (xv1.a(this.D0, str)) {
                            G(str);
                        }
                    }
                    List list4 = list;
                    ?? r4 = obj2;
                    l46.c(pi5.a(this), r4, new h3(this, list4, str, (qj0) r4, 8), 3);
                }
                objA = o56.a(th);
                if (objA instanceof dm3) {
                    obj = j21Var;
                } else {
                    obj = objA;
                }
                list = (List) obj;
                if (list.isEmpty()) {
                    linkedHashMap.put(str, list);
                    i = 0;
                    this.G0.put(str, 0);
                    it = list.iterator();
                    while (it.hasNext()) {
                        l46.c(pi5.a(this), null, new ro4(this, (TmdbMovie) it.next(), null, i), 3);
                    }
                    obj2 = null;
                    if (xv1.a(this.D0, str)) {
                        G(str);
                    }
                } else {
                    obj2 = null;
                }
                List list5 = list;
                ?? r5 = obj2;
                l46.c(pi5.a(this), r5, new h3(this, list5, str, (qj0) r5, 8), 3);
            }
            list = j21Var3;
        } catch (Throwable th2) {
            th = th2;
            j21Var = j21Var3;
        }
        if (list.isEmpty()) {
            linkedHashMap.put(str, list);
            i = 0;
            this.G0.put(str, 0);
            it = list.iterator();
            while (it.hasNext()) {
                l46.c(pi5.a(this), null, new ro4(this, (TmdbMovie) it.next(), null, i), 3);
            }
            obj2 = null;
            if (xv1.a(this.D0, str)) {
                G(str);
            }
        } else {
            obj2 = null;
        }
        List list6 = list;
        ?? r6 = obj2;
        l46.c(pi5.a(this), r6, new h3(this, list6, str, (qj0) r6, 8), 3);
    }

    public final void E(TmdbMovie tmdbMovie) {
        Intent intent = new Intent(this, (Class<?>) TvDetailActivity.class);
        intent.putExtra("tv_detail_id", tmdbMovie.getId());
        intent.putExtra("tv_detail_type", tmdbMovie.getMediaType());
        intent.putExtra("tv_detail_title", tmdbMovie.getTitle());
        intent.putExtra("tv_detail_backdrop", tmdbMovie.getBackdropPath());
        startActivity(intent);
    }

    public final void F() {
        j93 j93Var = j93.a;
        if (j93.v(this).getBoolean("tv_hero_rotate", false) && this.S0) {
            return;
        }
        Handler handler = this.L0;
        ii4 ii4Var = this.R0;
        handler.removeCallbacks(ii4Var);
        this.S0 = true;
        handler.postDelayed(ii4Var, 15000L);
    }

    public final void G(String str) {
        TmdbMovie tmdbMovieA;
        if (xv1.a(str, this.D0) && (tmdbMovieA = A()) != null) {
            View view = this.H0;
            if (view != null) {
                x(view, tmdbMovieA);
            }
            l46.c(pi5.a(this), null, new wb(TmdbImages.INSTANCE.url(tmdbMovieA.getBackdropPath(), "w1280"), this, tmdbMovieA.getId(), (qj0) null), 3);
        }
    }

    public final void H(int i) {
        List list = (List) this.E0.get(this.D0);
        if (list == null) {
            list = j21.R;
        }
        if (list.size() < 2) {
            return;
        }
        String str = this.D0;
        LinkedHashMap linkedHashMap = this.G0;
        Integer num = (Integer) linkedHashMap.get(str);
        int iIntValue = (num != null ? num.intValue() : 0) + i;
        int size = list.size();
        int i2 = iIntValue % size;
        linkedHashMap.put(str, Integer.valueOf(i2 + (size & (((i2 ^ size) & ((-i2) | i2)) >> 31))));
        G(this.D0);
    }

    public final void I(String str) {
        if (xv1.a(str, this.D0)) {
            VerticalGridView verticalGridView = this.r0;
            if (verticalGridView == null) {
                xv1.q("rowsView");
                throw null;
            }
            verticalGridView.setSelectedPosition(0);
            C();
            return;
        }
        this.D0 = str;
        TvNavBar tvNavBar = this.s0;
        if (tvNavBar == null) {
            xv1.q("nav");
            throw null;
        }
        tvNavBar.setActive(str);
        z(str);
        VerticalGridView verticalGridView2 = this.r0;
        if (verticalGridView2 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView2.setSelectedPosition(0);
        D(str);
        C();
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new go4(1, this, TvHomeActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 1));
        super.attachBaseContext(g62.h(context));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        xv1.f(keyEvent, "event");
        if (keyEvent.getAction() == 0) {
            F();
        }
        if (keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        View currentFocus = getCurrentFocus();
        boolean z = xn4.a;
        TvNavBar tvNavBar = this.s0;
        if (tvNavBar == null) {
            xv1.q("nav");
            throw null;
        }
        boolean zO = xn4.o(currentFocus, tvNavBar);
        View view = this.H0;
        int i = 0;
        boolean z2 = currentFocus != null && currentFocus.getId() == R.id.tvHeroPlay;
        boolean z3 = currentFocus != null && currentFocus.getId() == R.id.tvHeroInfo;
        boolean z4 = view != null && xn4.o(currentFocus, view);
        TvNavBar tvNavBar2 = this.s0;
        if (tvNavBar2 == null) {
            xv1.q("nav");
            throw null;
        }
        if (tvNavBar2.h(keyEvent, currentFocus, uc4.Y, new qo4(this, i)).ordinal() != 1) {
            switch (keyEvent.getKeyCode()) {
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    if (z4) {
                        TvNavBar tvNavBar3 = this.s0;
                        if (tvNavBar3 == null) {
                            xv1.q("nav");
                            throw null;
                        }
                        if (!tvNavBar3.s0 && !tvNavBar3.f()) {
                            tvNavBar3.post(new j73(tvNavBar3, 19));
                            return true;
                        }
                    }
                    return super.dispatchKeyEvent(keyEvent);
                case 20:
                    if (zO) {
                        if (!C()) {
                            return B();
                        }
                    }
                    return super.dispatchKeyEvent(keyEvent);
                case 21:
                case 22:
                    ViewGroup viewGroup = this.q0;
                    if (viewGroup == null) {
                        xv1.q("root");
                        throw null;
                    }
                    i = viewGroup.getLayoutDirection() == 1 ? 1 : 0;
                    int i2 = i != 0 ? 22 : 21;
                    int i3 = i == 0 ? 22 : 21;
                    if (z2 && keyEvent.getKeyCode() == i2) {
                        H(-1);
                        return true;
                    }
                    if (z3 && keyEvent.getKeyCode() == i3) {
                        H(1);
                        return true;
                    }
                    return super.dispatchKeyEvent(keyEvent);
                default:
                    return super.dispatchKeyEvent(keyEvent);
            }
        }
        return true;
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        float f;
        String stringExtra;
        super.onCreate(bundle);
        int i = 0;
        int i2 = 2;
        l46.c(pi5.a(this), jw0.b, new so4(this, null, i), 2);
        int i3 = 1;
        xn4.a = true;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        } else {
            getWindow().setFlags(512, 512);
        }
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("tv_home_tab")) != null) {
            if (!stringExtra.equals("home") && !stringExtra.equals("movies") && !stringExtra.equals("shows")) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                this.D0 = stringExtra;
            }
        }
        setContentView(R.layout.tv_activity_home);
        View viewFindViewById = findViewById(R.id.tvHomeRoot);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvRows);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.r0 = (VerticalGridView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tvNav);
        xv1.e(viewFindViewById3, "findViewById(...)");
        TvNavBar tvNavBar = (TvNavBar) viewFindViewById3;
        this.s0 = tvNavBar;
        View viewFindViewById4 = findViewById(R.id.tvBrand);
        xv1.e(viewFindViewById4, "findViewById(...)");
        tvNavBar.j((TextView) viewFindViewById4);
        TvNavBar tvNavBar2 = this.s0;
        if (tvNavBar2 == null) {
            xv1.q("nav");
            throw null;
        }
        VerticalGridView verticalGridView = this.r0;
        if (verticalGridView == null) {
            xv1.q("rowsView");
            throw null;
        }
        tvNavBar2.g(verticalGridView);
        TvNavBar tvNavBar3 = this.s0;
        if (tvNavBar3 == null) {
            xv1.q("nav");
            throw null;
        }
        if (tvNavBar3.s0) {
            int i5 = TvNavBar.C0;
            int iC = ga6.c(this);
            int i6 = (int) (28 * getResources().getDisplayMetrics().density);
            int iA = hj0.a(this, R.color.tv_page);
            ViewGroup viewGroup = this.q0;
            if (viewGroup == null) {
                xv1.q("root");
                throw null;
            }
            boolean z = viewGroup.getLayoutDirection() == 1;
            View view = new View(this);
            view.setBackground(new GradientDrawable(z ? GradientDrawable.Orientation.RIGHT_LEFT : GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iA, iA & 16777215}));
            view.setAlpha(0.0f);
            view.setFocusable(false);
            view.setImportantForAccessibility(2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i6, -1);
            layoutParams.gravity = 8388611;
            layoutParams.setMarginStart(iC);
            ViewGroup viewGroup2 = this.q0;
            if (viewGroup2 == null) {
                xv1.q("root");
                throw null;
            }
            TvNavBar tvNavBar4 = this.s0;
            if (tvNavBar4 == null) {
                xv1.q("nav");
                throw null;
            }
            int iIndexOfChild = viewGroup2.indexOfChild(tvNavBar4);
            if (iIndexOfChild < 0) {
                iIndexOfChild = 0;
            }
            viewGroup2.addView(view, iIndexOfChild, layoutParams);
            this.A0 = view;
        }
        TvNavBar tvNavBar5 = this.s0;
        if (tvNavBar5 == null) {
            xv1.q("nav");
            throw null;
        }
        if (tvNavBar5.s0) {
            final int i7 = (int) (8 * getResources().getDisplayMetrics().density);
            final int[] iArr = new int[2];
            final int[] iArr2 = new int[2];
            final int[] iArr3 = new int[2];
            int i8 = TvNavBar.C0;
            final float fC = ga6.c(this);
            final boolean z2 = getResources().getConfiguration().getLayoutDirection() == 1;
            VerticalGridView verticalGridView2 = this.r0;
            if (verticalGridView2 == null) {
                xv1.q("rowsView");
                throw null;
            }
            f = 0.0f;
            verticalGridView2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: po4
                /* JADX WARN: Code duplicated, block: B:22:0x005e  */
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int i9;
                    float f2;
                    int i10 = TvHomeActivity.V0;
                    TvHomeActivity tvHomeActivity = this.R;
                    xv1.f(tvHomeActivity, "this$0");
                    int[] iArr4 = iArr3;
                    xv1.f(iArr4, "$r");
                    int[] iArr5 = iArr2;
                    xv1.f(iArr5, "$b");
                    int[] iArr6 = iArr;
                    xv1.f(iArr6, "$a");
                    View view2 = tvHomeActivity.H0;
                    View viewFindViewById5 = view2 != null ? view2.findViewById(R.id.tvHeroContent) : null;
                    int i11 = i7;
                    if (viewFindViewById5 == null || !viewFindViewById5.isLaidOut()) {
                        i9 = 0;
                    } else {
                        viewFindViewById5.getLocationInWindow(iArr6);
                        View view3 = tvHomeActivity.z0;
                        if (view3 == null) {
                            xv1.q("brand");
                            throw null;
                        }
                        view3.getLocationInWindow(iArr5);
                        int i12 = iArr6[1];
                        int i13 = iArr5[1];
                        View view4 = tvHomeActivity.z0;
                        if (view4 == null) {
                            xv1.q("brand");
                            throw null;
                        }
                        if (i12 >= view4.getHeight() + i13 + i11) {
                            i9 = 0;
                        } else {
                            i9 = 4;
                        }
                    }
                    View view5 = tvHomeActivity.z0;
                    if (view5 == null) {
                        xv1.q("brand");
                        throw null;
                    }
                    if (view5.getVisibility() != i9) {
                        View view6 = tvHomeActivity.z0;
                        if (view6 == null) {
                            xv1.q("brand");
                            throw null;
                        }
                        view6.setVisibility(i9);
                    }
                    TvNavBar tvNavBar6 = tvHomeActivity.s0;
                    if (tvNavBar6 == null) {
                        xv1.q("nav");
                        throw null;
                    }
                    if (tvNavBar6.isLaidOut()) {
                        View view7 = tvHomeActivity.z0;
                        if (view7 == null) {
                            xv1.q("brand");
                            throw null;
                        }
                        if (view7.isLaidOut()) {
                            TvNavBar tvNavBar7 = tvHomeActivity.s0;
                            if (tvNavBar7 == null) {
                                xv1.q("nav");
                                throw null;
                            }
                            tvNavBar7.getLocationInWindow(iArr4);
                            View view8 = tvHomeActivity.z0;
                            if (view8 == null) {
                                xv1.q("brand");
                                throw null;
                            }
                            view8.getLocationInWindow(iArr5);
                            int i14 = iArr4[1];
                            int i15 = iArr5[1];
                            View view9 = tvHomeActivity.z0;
                            if (view9 == null) {
                                xv1.q("brand");
                                throw null;
                            }
                            if (i14 < view9.getHeight() + i15 + i11) {
                                boolean z3 = z2;
                                f2 = fC;
                                if (z3) {
                                    f2 = -f2;
                                }
                            } else {
                                f2 = 0.0f;
                            }
                            View view10 = tvHomeActivity.z0;
                            if (view10 == null) {
                                xv1.q("brand");
                                throw null;
                            }
                            if (view10.getTranslationX() == f2) {
                                return;
                            }
                            View view11 = tvHomeActivity.z0;
                            if (view11 != null) {
                                view11.setTranslationX(f2);
                            } else {
                                xv1.q("brand");
                                throw null;
                            }
                        }
                    }
                }
            });
        } else {
            f = 0.0f;
        }
        View viewFindViewById5 = findViewById(R.id.tvBackdrop);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.t0 = (ImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.tvBackdropNext);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.u0 = (ImageView) viewFindViewById6;
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        View viewFindViewById7 = findViewById(R.id.tvPageFade);
        xv1.e(viewFindViewById7, "findViewById(...)");
        this.v0 = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.tvTopScrim);
        xv1.e(viewFindViewById8, "findViewById(...)");
        this.y0 = viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.tvBrand);
        xv1.e(viewFindViewById9, "findViewById(...)");
        this.z0 = viewFindViewById9;
        String string = getString(R.string.app_name_wordmark);
        xv1.e(string, "getString(...)");
        View view2 = this.z0;
        if (view2 == null) {
            xv1.q("brand");
            throw null;
        }
        TextView textView = view2 instanceof TextView ? (TextView) view2 : null;
        int i9 = 3;
        if (textView != null) {
            SpannableString spannableString = new SpannableString(string);
            int length = string.length() - 3;
            if (length < 0) {
                length = 0;
            }
            spannableString.setSpan(new ForegroundColorSpan(hj0.a(this, R.color.clipbox_red)), length, string.length(), 33);
            textView.setText(spannableString);
        }
        HashMap map = zn4.a;
        qo4 qo4Var = new qo4(this, i3);
        if (zn4.b != null) {
            qo4Var.invoke();
        } else {
            zn4.d.add(qo4Var);
            zn4.a();
        }
        TvNavBar tvNavBar6 = this.s0;
        if (tvNavBar6 == null) {
            xv1.q("nav");
            throw null;
        }
        tvNavBar6.l(ea6.a(), this.D0, new uo4(this, i), new uo4(this, i3));
        lr4 lr4Var = new lr4(this.B0, new uo4(this, i2), new uo4(this, i9), new uo4(this, 4), new vo4(this, i), new vo4(this, i3));
        this.C0 = lr4Var;
        VerticalGridView verticalGridView3 = this.r0;
        if (verticalGridView3 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView3.setAdapter(lr4Var);
        VerticalGridView verticalGridView4 = this.r0;
        if (verticalGridView4 == null) {
            xv1.q("rowsView");
            throw null;
        }
        int i10 = 6;
        verticalGridView4.postDelayed(new mo4(this, i10), 2500L);
        VerticalGridView verticalGridView5 = this.r0;
        if (verticalGridView5 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView5.setFocusable(false);
        VerticalGridView verticalGridView6 = this.r0;
        if (verticalGridView6 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView6.setFocusableInTouchMode(false);
        VerticalGridView verticalGridView7 = this.r0;
        if (verticalGridView7 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView7.setDescendantFocusability(262144);
        VerticalGridView verticalGridView8 = this.r0;
        if (verticalGridView8 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView8.setWindowAlignment(3);
        VerticalGridView verticalGridView9 = this.r0;
        if (verticalGridView9 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView9.setWindowAlignmentOffsetPercent(20.0f);
        VerticalGridView verticalGridView10 = this.r0;
        if (verticalGridView10 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView10.setItemAlignmentOffsetPercent(f);
        VerticalGridView verticalGridView11 = this.r0;
        if (verticalGridView11 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView11.setItemSpacing(getResources().getDimensionPixelSize(R.dimen.tv_rail_spacing));
        VerticalGridView verticalGridView12 = this.r0;
        if (verticalGridView12 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView12.setExtraLayoutSpace(getResources().getDimensionPixelSize(R.dimen.tv_rail_spacing) + getResources().getDimensionPixelSize(R.dimen.tv_rail_height_poster));
        VerticalGridView verticalGridView13 = this.r0;
        if (verticalGridView13 == null) {
            xv1.q("rowsView");
            throw null;
        }
        verticalGridView13.j(new x60(this, i10));
        z(this.D0);
        D(this.D0);
        boolean z3 = bundle == null;
        qj0 qj0Var = null;
        l46.c(pi5.a(this), null, new so4(this, qj0Var, i2), 3);
        if (z3) {
            l46.c(pi5.a(this), null, new to4(this, qj0Var, i3), 3);
            mj3.b(this, new uo4(this, i10));
            g65 g65VarE = g65.e(this);
            xu2 xu2Var = new xu2(i, PushSyncWorker.class);
            ((q65) xu2Var.c).j = new li0(2, false, false, false, false, -1L, -1L, ic0.B0(new LinkedHashSet()));
            g65VarE.b(xu2Var.a());
            ub6.a(this, false);
            if (i4 >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 0);
            }
            v01.j(this);
        }
        i().a(this, new p(this, 21));
        if (bundle == null) {
            VerticalGridView verticalGridView14 = this.r0;
            if (verticalGridView14 == null) {
                xv1.q("rowsView");
                throw null;
            }
            verticalGridView14.post(new mo4(this, i3));
        }
        VerticalGridView verticalGridView15 = this.r0;
        if (verticalGridView15 != null) {
            verticalGridView15.post(new mo4(this, i2));
        } else {
            xv1.q("rowsView");
            throw null;
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        q6 q6Var = this.P0;
        if (q6Var != null) {
            q6Var.d();
        }
        this.P0 = null;
        q6 q6Var2 = this.Q0;
        if (q6Var2 != null) {
            q6Var2.d();
        }
        this.Q0 = null;
        tz3 tz3Var = this.T0;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        super.onDestroy();
    }

    @Override // defpackage.ye0, android.app.Activity
    public final void onNewIntent(Intent intent) {
        xv1.f(intent, "newIntent");
        super.onNewIntent(intent);
        setIntent(intent);
        String stringExtra = intent.getStringExtra("tv_home_tab");
        if (stringExtra != null) {
            if (!stringExtra.equals("home") && !stringExtra.equals("movies") && !stringExtra.equals("shows")) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                I(stringExtra);
            }
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onPause() {
        q6 q6Var = this.P0;
        if (q6Var != null) {
            q6Var.m = true;
            q6Var.g(false);
        }
        q6 q6Var2 = this.Q0;
        if (q6Var2 != null) {
            q6Var2.m = true;
            q6Var2.g(false);
        }
        super.onPause();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        Bitmap bitmap;
        super.onResume();
        getWindow().getDecorView().postDelayed(new mo4(this, 5), 350L);
        y();
        int i = 0;
        int i2 = 1;
        qj0 qj0Var = null;
        if (this.C0 != null) {
            q6 q6Var = this.P0;
            if (q6Var != null && !q6Var.i()) {
                lr4 lr4Var = this.C0;
                if (lr4Var == null) {
                    xv1.q("rowsAdapter");
                    throw null;
                }
                lr4Var.d(null);
                q6Var.d();
                this.P0 = null;
            }
            if (this.P0 == null) {
                q6 q6VarB = b26.b(this, true);
                if (q6VarB != null) {
                    q6VarB.h = new wo4(this, q6VarB, i);
                    lr4 lr4Var2 = this.C0;
                    if (lr4Var2 == null) {
                        xv1.q("rowsAdapter");
                        throw null;
                    }
                    lr4Var2.d(q6VarB);
                } else {
                    q6VarB = null;
                }
                this.P0 = q6VarB;
            }
            q6 q6Var2 = this.Q0;
            if (q6Var2 != null && !q6Var2.i()) {
                lr4 lr4Var3 = this.C0;
                if (lr4Var3 == null) {
                    xv1.q("rowsAdapter");
                    throw null;
                }
                lr4Var3.e(null);
                q6Var2.d();
                this.Q0 = null;
            }
            if (this.Q0 == null) {
                q6 q6VarB2 = b26.b(this, false);
                if (q6VarB2 != null) {
                    q6VarB2.h = new wo4(this, q6VarB2, i2);
                    lr4 lr4Var4 = this.C0;
                    if (lr4Var4 == null) {
                        xv1.q("rowsAdapter");
                        throw null;
                    }
                    lr4Var4.e(q6VarB2);
                } else {
                    q6VarB2 = null;
                }
                this.Q0 = q6VarB2;
            }
        }
        q6 q6Var3 = this.P0;
        if (q6Var3 != null) {
            q6Var3.m = false;
            q6Var3.h();
        }
        q6 q6Var4 = this.Q0;
        if (q6Var4 != null) {
            q6Var4.m = false;
            q6Var4.h();
        }
        j93 j93Var = j93.a;
        if (j93.L(this, ((Number) this.M0.getValue()).intValue())) {
            return;
        }
        x64 x64Var = x64.a;
        x64.w(this, new qo4(this, 2));
        if (!this.N0) {
            this.N0 = true;
            l46.c(pi5.a(this), null, new to4(this, qj0Var, i), 3);
        }
        if (!this.O0) {
            List list = ix2.a;
            if (ix2.h(this)) {
                this.O0 = true;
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
                    l46.c(pi5.a(this), null, new le4(this, arrayList2, qj0Var, 9), 3);
                }
            }
        }
        mi3 mi3Var = PlayerActivity.b9;
        z16.g(this);
        TvNavBar tvNavBar = this.s0;
        if (tvNavBar != null) {
            tvNavBar.i();
        }
        F();
        ImageView imageView = this.t0;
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
        if (xv1.a(this.D0, "home") && this.I0) {
            List listA = cw4.a(this);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listA) {
                bw4 bw4Var = (bw4) obj2;
                if (bw4Var.c && !bw4Var.d.isEmpty()) {
                    arrayList3.add(obj2);
                }
            }
            String strA0 = ic0.a0(arrayList3, "|", null, null, uc4.c0, 30);
            String str = this.K0;
            if (str != null && !strA0.equals(str)) {
                this.K0 = strA0;
                z("home");
                return;
            }
            this.K0 = strA0;
            String strA1 = ic0.a0(d24.c(this), ",", null, null, uc4.X, 30);
            if (!strA1.equals(this.J0)) {
                this.J0 = strA1;
                if (xv1.a(this.D0, "home")) {
                    l46.c(pi5.a(this), null, new so4(this, qj0Var, i2), 3);
                }
            }
            ArrayList arrayList4 = this.B0;
            int size = arrayList4.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList4.get(i3);
                i3++;
                rq4 rq4Var = ((gr4) obj3).i;
                if (rq4Var != null) {
                    rq4Var.notifyItemRangeChanged(0, rq4Var.getItemCount());
                }
            }
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onStart() {
        super.onStart();
        F();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onStop() {
        this.L0.removeCallbacks(this.R0);
        this.S0 = false;
        super.onStop();
    }

    public final void x(View view, TmdbMovie tmdbMovie) {
        String str;
        ImageView imageView = (ImageView) view.findViewById(R.id.tvHeroLogo);
        TextView textView = (TextView) view.findViewById(R.id.tvHeroTitle);
        TextView textView2 = (TextView) view.findViewById(R.id.tvHeroYear);
        TextView textView3 = (TextView) view.findViewById(R.id.tvHeroGenre);
        TextView textView4 = (TextView) view.findViewById(R.id.tvHeroMetaDot);
        TextView textView5 = (TextView) view.findViewById(R.id.tvHeroOverview);
        imageView.setVisibility(8);
        imageView.setImageDrawable(null);
        textView.setText(tmdbMovie.getTitle());
        textView.setVisibility(4);
        textView2.setText(tmdbMovie.getYear());
        textView2.setVisibility(c24.J(tmdbMovie.getYear()) ? 8 : 0);
        zn4.a();
        Iterator<T> it = tmdbMovie.getGenreIds().iterator();
        do {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            str = (String) zn4.a.get(Integer.valueOf(((Number) it.next()).intValue()));
        } while (str == null);
        textView3.setText(str == null ? "" : str);
        textView3.setVisibility(str == null ? 8 : 0);
        textView4.setVisibility((textView2.getVisibility() == 0 && textView3.getVisibility() == 0) ? 0 : 8);
        textView5.setText(tmdbMovie.getOverview());
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.tvHeroDots);
        if (linearLayout != null) {
            List list = (List) this.E0.get(this.D0);
            if (list == null) {
                list = j21.R;
            }
            linearLayout.removeAllViews();
            if (list.size() >= 2) {
                float f = getResources().getDisplayMetrics().density;
                Integer num = (Integer) this.G0.get(this.D0);
                int iIntValue = num != null ? num.intValue() : 0;
                Iterator it2 = jc0.t(list).iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it2;
                    if (!lv1Var.T) {
                        break;
                    }
                    boolean z = lv1Var.nextInt() == iIntValue;
                    View view2 = new View(this);
                    view2.setBackgroundResource(z ? R.drawable.tv_dot_active : R.drawable.tv_dot);
                    int i = (int) (7.0f * f);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) ((z ? 26.0f : 7.0f) * f), i);
                    layoutParams.setMarginStart(i);
                    view2.setLayoutParams(layoutParams);
                    linearLayout.addView(view2);
                }
            }
        }
        gp4 gp4Var = gp4.a;
        Bitmap bitmapA = gp4.a(tmdbMovie);
        if (bitmapA == null) {
            l46.c(pi5.a(this), null, new c70(this, tmdbMovie.getId(), textView, imageView, tmdbMovie, (qj0) null), 3);
            return;
        }
        imageView.setImageBitmap(bitmapA);
        imageView.setVisibility(0);
        textView.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public final void y() {
        boolean z;
        View view = this.H0;
        ImageView imageView = view != null ? (ImageView) view.findViewById(R.id.tvHeroAdd) : null;
        if (imageView == null) {
            return;
        }
        TmdbMovie tmdbMovieA = A();
        if (tmdbMovieA != null) {
            oo2 oo2Var = oo2.a;
            if (oo2.d(this, tmdbMovieA.getId(), tmdbMovieA.getMediaType())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        imageView.setImageResource(z ? R.drawable.ic_check : R.drawable.ic_plus);
        imageView.setBackgroundResource(z ? R.drawable.tv_circle_on : R.drawable.tv_circle_translucent);
        imageView.setContentDescription(getString(z ? R.string.remove_from_my_list : R.string.save_to_my_list));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v19, types: [qj0] */
    public final void z(String str) {
        gm4 gm4Var;
        int i;
        Iterable<fm4> iterableA;
        tz3 tz3Var = this.T0;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        ArrayList arrayList = this.B0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            tz3 tz3Var2 = ((gr4) obj).h;
            if (tz3Var2 != null) {
                tz3Var2.d(null);
            }
        }
        arrayList.clear();
        LinkedHashMap linkedHashMap = this.F0;
        Object objNewKeySet = linkedHashMap.get(str);
        if (objNewKeySet == null) {
            objNewKeySet = ConcurrentHashMap.newKeySet();
            xv1.e(objNewKeySet, "newKeySet(...)");
            linkedHashMap.put(str, objNewKeySet);
        }
        ((Set) objNewKeySet).clear();
        jm4 jm4Var = jm4.a;
        xv1.f(str, "tab");
        int i3 = 12;
        if (str.equals("movies")) {
            String string = getString(R.string.row_latest_releases);
            xv1.e(string, "getString(...)");
            gm4Var = null;
            fm4 fm4Var = new fm4(string, new gm4("now_playing"), i3);
            String string2 = getString(R.string.row_popular_movies);
            xv1.e(string2, "getString(...)");
            fm4 fm4Var2 = new fm4(string2, new gm4("movies"), i3);
            String string3 = getString(R.string.row_box_office);
            xv1.e(string3, "getString(...)");
            fm4 fm4Var3 = new fm4(string3, new gm4("box_office"), i3);
            String string4 = getString(R.string.search_filter_top_rated);
            xv1.e(string4, "getString(...)");
            fm4 fm4Var4 = new fm4(string4, new gm4("top_rated"), i3);
            String string5 = getString(R.string.genre_anime);
            xv1.e(string5, "getString(...)");
            List listV = jc0.v(fm4Var, fm4Var2, fm4Var3, fm4Var4, new fm4(string5, new gm4("anime"), i3));
            List<a60> list = b60.a;
            ArrayList arrayList2 = new ArrayList(kc0.B(list, 10));
            for (a60 a60Var : list) {
                arrayList2.add(new fm4(a60Var.a(this), new gm4("genre", a60Var.a), i3));
            }
            ArrayList arrayListI0 = ic0.i0(arrayList2, listV);
            List<qw2> list2 = jm4.b;
            ArrayList arrayList3 = new ArrayList(kc0.B(list2, 10));
            for (qw2 qw2Var : list2) {
                arrayList3.add(new fm4((String) qw2Var.S, new gm4("company", ((Number) qw2Var.R).intValue()), i3));
            }
            iterableA = ic0.i0(arrayList3, arrayListI0);
        } else {
            gm4Var = null;
            if (str.equals("shows")) {
                String string6 = getString(R.string.row_on_the_air);
                xv1.e(string6, "getString(...)");
                fm4 fm4Var5 = new fm4(string6, new gm4("on_the_air"), i3);
                String string7 = getString(R.string.row_popular_tv);
                xv1.e(string7, "getString(...)");
                fm4 fm4Var6 = new fm4(string7, new gm4("tv"), i3);
                String string8 = getString(R.string.row_trending_now);
                xv1.e(string8, "getString(...)");
                fm4 fm4Var7 = new fm4(string8, new gm4("trending_tv"), i3);
                String string9 = getString(R.string.search_filter_top_rated);
                xv1.e(string9, "getString(...)");
                List listV2 = jc0.v(fm4Var5, fm4Var6, fm4Var7, new fm4(string9, new gm4("top_rated_tv"), i3));
                a42 a42VarD = v66.d();
                int i4 = 0;
                for (Object obj2 : b60.b) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        jc0.A();
                        throw null;
                    }
                    a60 a60Var2 = (a60) obj2;
                    a42VarD.add(new fm4(a60Var2.a(this), new gm4("tv_genre", a60Var2.a), i3));
                    if (i4 == 0) {
                        String string10 = getString(R.string.genre_anime);
                        xv1.e(string10, "getString(...)");
                        a42VarD.add(new fm4(string10, new gm4("tv_anime"), i3));
                    }
                    i4 = i5;
                }
                ArrayList arrayListI1 = ic0.i0(v66.a(a42VarD), listV2);
                List<qw2> list3 = jm4.e;
                ArrayList arrayList4 = new ArrayList(kc0.B(list3, 10));
                for (qw2 qw2Var2 : list3) {
                    arrayList4.add(new fm4((String) qw2Var2.S, new gm4("network", ((Number) qw2Var2.R).intValue()), i3));
                }
                iterableA = ic0.i0(arrayList4, arrayListI1);
            } else {
                a42 a42VarD2 = v66.d();
                if (d24.c(this).isEmpty()) {
                    i = 8;
                } else {
                    String string11 = getString(R.string.row_continue_watching);
                    xv1.e(string11, "getString(...)");
                    i = 8;
                    a42VarD2.add(new fm4(string11, new gm4("continue"), i));
                }
                String string12 = getString(R.string.row_recommended);
                xv1.e(string12, "getString(...)");
                a42VarD2.add(new fm4(string12, new gm4("recommended"), i));
                List listA = cw4.a(this);
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : listA) {
                    bw4 bw4Var = (bw4) obj3;
                    if (bw4Var.c && !bw4Var.d.isEmpty()) {
                        arrayList5.add(obj3);
                    }
                }
                int size2 = arrayList5.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    bw4 bw4Var2 = (bw4) arrayList5.get(i6);
                    a42VarD2.add(new fm4(bw4Var2.b, new gm4("userlist", bw4Var2.a), 12));
                    size2 = size2;
                    arrayList5 = arrayList5;
                }
                String string13 = getString(R.string.row_networks);
                xv1.e(string13, "getString(...)");
                a42VarD2.add(new fm4(string13, new gm4("network"), false, jm4.c));
                String string14 = getString(R.string.row_companies);
                xv1.e(string14, "getString(...)");
                a42VarD2.add(new fm4(string14, new gm4("company"), false, jm4.d));
                String string15 = getString(R.string.row_trending_now);
                xv1.e(string15, "getString(...)");
                int i7 = 12;
                fm4 fm4Var8 = new fm4(string15, new gm4("trending"), i7);
                String string16 = getString(R.string.row_popular_movies);
                xv1.e(string16, "getString(...)");
                fm4 fm4Var9 = new fm4(string16, new gm4("movies"), i7);
                String string17 = getString(R.string.row_popular_tv);
                xv1.e(string17, "getString(...)");
                fm4 fm4Var10 = new fm4(string17, new gm4("tv"), i7);
                String string18 = getString(R.string.genre_anime);
                xv1.e(string18, "getString(...)");
                a42VarD2.addAll(jc0.v(fm4Var8, fm4Var9, fm4Var10, new fm4(string18, new gm4("tv_anime"), i7)));
                List<a60> list4 = b60.c;
                ArrayList arrayList6 = new ArrayList(kc0.B(list4, 10));
                for (a60 a60Var3 : list4) {
                    arrayList6.add(new fm4(a60Var3.a(this), new gm4("genre", a60Var3.a), 12));
                }
                a42VarD2.addAll(arrayList6);
                iterableA = v66.a(a42VarD2);
            }
        }
        ArrayList arrayList7 = new ArrayList(kc0.B(iterableA, 10));
        for (fm4 fm4Var11 : iterableA) {
            String str2 = fm4Var11.a;
            gm4 gm4Var2 = fm4Var11.b;
            arrayList7.add(new gr4(str2, fm4Var11.c ? gm4Var2 : gm4Var, gm4Var2.a, fm4Var11.d, new s60(this, fm4Var11, str, (qj0) gm4Var), 2));
            gm4Var = null;
        }
        arrayList.addAll(arrayList7);
        this.I0 = true;
        lr4 lr4Var = this.C0;
        if (lr4Var == null) {
            xv1.q("rowsAdapter");
            throw null;
        }
        lr4Var.i = lr4Var.a.size() / 2;
        lr4 lr4Var2 = this.C0;
        if (lr4Var2 == null) {
            xv1.q("rowsAdapter");
            throw null;
        }
        lr4Var2.notifyDataSetChanged();
        this.T0 = l46.c(pi5.a(this), null, new c70(ic0.w0(arrayList), this, dz2.a(this) ? 5 : 8, (qj0) null), 3);
    }
}

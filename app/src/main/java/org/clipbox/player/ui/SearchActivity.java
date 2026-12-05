package org.clipbox.player.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import defpackage.b71;
import defpackage.bk;
import defpackage.c24;
import defpackage.c96;
import defpackage.cx;
import defpackage.db0;
import defpackage.dx;
import defpackage.ex;
import defpackage.g62;
import defpackage.gv0;
import defpackage.gw;
import defpackage.h66;
import defpackage.ic0;
import defpackage.iq3;
import defpackage.j24;
import defpackage.j93;
import defpackage.jc0;
import defpackage.k7;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.kk2;
import defpackage.kq3;
import defpackage.l46;
import defpackage.lq3;
import defpackage.lv1;
import defpackage.mz0;
import defpackage.n;
import defpackage.oq3;
import defpackage.p;
import defpackage.p42;
import defpackage.pa;
import defpackage.pi5;
import defpackage.pq3;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.t83;
import defpackage.tz3;
import defpackage.v5;
import defpackage.x33;
import defpackage.xn4;
import defpackage.xv1;
import defpackage.y2;
import defpackage.y60;
import defpackage.zc;
import defpackage.zj2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.SearchActivity;
import org.clipbox.player.util.AutoFitGridLayoutManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SearchActivity extends zc {
    public static final /* synthetic */ int S0 = 0;
    public RecyclerView A0;
    public RecyclerView B0;
    public TextView C0;
    public TextView D0;
    public View E0;
    public TextView F0;
    public View G0;
    public View H0;
    public long I0;
    public boolean J0;
    public View K0;
    public boolean L0;
    public ChipGroup M0;
    public cx N0;
    public Chip O0;
    public ColorStateList P0;
    public ColorStateList Q0;
    public kq3 u0;
    public gw v0;
    public tz3 w0;
    public tz3 x0;
    public EditText y0;
    public View z0;
    public final ArrayList q0 = new ArrayList();
    public final ArrayList r0 = new ArrayList();
    public iq3 s0 = iq3.R;
    public final ArrayList t0 = new ArrayList();
    public final int R0 = 8;

    public static final void D(SearchActivity searchActivity, ImageButton imageButton, boolean z) {
        kq3 kq3Var = searchActivity.u0;
        if (kq3Var == null) {
            xv1.q("resultsAdapter");
            throw null;
        }
        kq3Var.c = z;
        RecyclerView recyclerView = searchActivity.A0;
        if (recyclerView == null) {
            xv1.q("rvResults");
            throw null;
        }
        recyclerView.setLayoutManager(z ? new AutoFitGridLayoutManager(searchActivity) : new LinearLayoutManager(1));
        int i = z ? (int) (6 * searchActivity.getResources().getDisplayMetrics().density) : 0;
        RecyclerView recyclerView2 = searchActivity.A0;
        if (recyclerView2 == null) {
            xv1.q("rvResults");
            throw null;
        }
        int paddingTop = recyclerView2.getPaddingTop();
        RecyclerView recyclerView3 = searchActivity.A0;
        if (recyclerView3 == null) {
            xv1.q("rvResults");
            throw null;
        }
        recyclerView2.setPadding(i, paddingTop, i, recyclerView3.getPaddingBottom());
        imageButton.setImageResource(z ? R.drawable.ic_view_list : R.drawable.ic_view_grid);
        imageButton.setContentDescription(searchActivity.getString(z ? R.string.search_view_list : R.string.search_view_grid));
    }

    public static final void w(SearchActivity searchActivity, String str, List list) {
        int i;
        ArrayList arrayList = searchActivity.t0;
        List listC = h66.c(searchActivity);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listC) {
            String str2 = (String) obj;
            if (c24.w(str2, str, true) && !str2.equalsIgnoreCase(str)) {
                arrayList2.add(obj);
            }
        }
        List listP0 = ic0.p0(arrayList2, 3);
        ArrayList arrayList3 = new ArrayList(kc0.B(listP0, 10));
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            arrayList3.add(new lq3((String) it.next(), true));
        }
        ArrayList arrayList4 = new ArrayList(kc0.B(list, 10));
        Iterator it2 = list.iterator();
        while (true) {
            i = 0;
            if (!it2.hasNext()) {
                break;
            } else {
                arrayList4.add(new lq3((String) it2.next(), false));
            }
        }
        ArrayList arrayListI0 = ic0.i0(arrayList4, arrayList3);
        HashSet hashSet = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        int size = arrayListI0.size();
        while (i < size) {
            Object obj2 = arrayListI0.get(i);
            i++;
            String lowerCase = ((lq3) obj2).a.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList5.add(obj2);
            }
        }
        List listP1 = ic0.p0(arrayList5, 10);
        arrayList.clear();
        arrayList.addAll(listP1);
        gw gwVar = searchActivity.v0;
        if (gwVar == null) {
            xv1.q("suggestionsAdapter");
            throw null;
        }
        gwVar.notifyDataSetChanged();
    }

    public static final void y(int i, View view, SearchActivity searchActivity) {
        int height = view.getHeight() + i;
        RecyclerView recyclerView = searchActivity.A0;
        if (recyclerView == null) {
            xv1.q("rvResults");
            throw null;
        }
        RecyclerView recyclerView2 = searchActivity.B0;
        if (recyclerView2 == null) {
            xv1.q("rvSuggestions");
            throw null;
        }
        for (RecyclerView recyclerView3 : jc0.v(recyclerView, recyclerView2)) {
            if (recyclerView3.getPaddingTop() != height) {
                recyclerView3.setPadding(recyclerView3.getPaddingLeft(), height, recyclerView3.getPaddingRight(), recyclerView3.getPaddingBottom());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    public final void A(View view) {
        ?? arrayList;
        int iOrdinal = this.s0.ordinal();
        ArrayList arrayList2 = this.r0;
        if (iOrdinal == 1) {
            arrayList = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                if (xv1.a(((TmdbMovie) obj).getMediaType(), "movie")) {
                    arrayList.add(obj);
                }
            }
        } else if (iOrdinal != 2) {
            arrayList = ic0.w0(arrayList2);
        } else {
            arrayList = new ArrayList();
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                if (xv1.a(((TmdbMovie) obj2).getMediaType(), "tv")) {
                    arrayList.add(obj2);
                }
            }
        }
        ArrayList arrayListF = ex.f(this);
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayListF.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayListF.get(i3);
            i3++;
            cx cxVar = (cx) ((qw2) obj3).S;
            if (cxVar != null) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Integer numK = j24.k(((TmdbMovie) it.next()).getYear());
                        if (numK != null) {
                            int iIntValue = numK.intValue();
                            int i4 = cxVar.a;
                            if (iIntValue > cxVar.b || i4 > iIntValue) {
                            }
                        }
                    }
                }
            }
            arrayList3.add(obj3);
        }
        if (arrayList3.size() < 2 && this.N0 == null) {
            return;
        }
        int size4 = arrayList3.size();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i6 >= size4) {
                i5 = -1;
                break;
            }
            Object obj4 = arrayList3.get(i6);
            i6++;
            if (xv1.a(((qw2) obj4).S, this.N0)) {
                break;
            } else {
                i5++;
            }
        }
        t83 t83Var = new t83(this, view);
        int size5 = arrayList3.size();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            zj2 zj2Var = t83Var.a;
            if (i8 >= size5) {
                zj2Var.setGroupCheckable(0, true, true);
                if (i5 >= 0) {
                    zj2Var.getItem(i5).setChecked(true);
                }
                t83Var.d = new b71(i5, this, arrayList3);
                kk2 kk2Var = t83Var.c;
                if (!kk2Var.b()) {
                    if (kk2Var.e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    kk2Var.d(0, 0, false, false);
                }
                int i9 = gv0.a;
                gv0.c(t83Var);
                return;
            }
            Object obj5 = arrayList3.get(i8);
            i8++;
            int i10 = i7 + 1;
            if (i7 < 0) {
                jc0.A();
                throw null;
            }
            zj2Var.a(0, i7, i7, (String) ((qw2) obj5).R).setCheckable(true);
            i7 = i10;
        }
    }

    public final void B(String str) {
        this.q0.clear();
        this.r0.clear();
        kq3 kq3Var = this.u0;
        if (kq3Var == null) {
            xv1.q("resultsAdapter");
            throw null;
        }
        kq3Var.notifyDataSetChanged();
        RecyclerView recyclerView = this.A0;
        if (recyclerView == null) {
            xv1.q("rvResults");
            throw null;
        }
        recyclerView.setVisibility(8);
        this.L0 = false;
        this.N0 = null;
        z();
        F();
        TextView textView = this.D0;
        if (textView == null) {
            xv1.q("correctedNote");
            throw null;
        }
        textView.setVisibility(8);
        List listC = h66.c(this);
        if (listC.isEmpty()) {
            RecyclerView recyclerView2 = this.B0;
            if (recyclerView2 == null) {
                xv1.q("rvSuggestions");
                throw null;
            }
            recyclerView2.setVisibility(8);
            View view = this.E0;
            if (view == null) {
                xv1.q("headerRow");
                throw null;
            }
            view.setVisibility(8);
            TextView textView2 = this.C0;
            if (textView2 == null) {
                xv1.q("emptyText");
                throw null;
            }
            textView2.setVisibility(str.length() == 0 ? 0 : 8);
            TextView textView3 = this.C0;
            if (textView3 != null) {
                textView3.setText(getString(R.string.search_empty_hint));
                return;
            } else {
                xv1.q("emptyText");
                throw null;
            }
        }
        ArrayList arrayList = this.t0;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList(kc0.B(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList2.add(new lq3((String) it.next(), true));
        }
        arrayList.addAll(arrayList2);
        gw gwVar = this.v0;
        if (gwVar == null) {
            xv1.q("suggestionsAdapter");
            throw null;
        }
        gwVar.notifyDataSetChanged();
        RecyclerView recyclerView3 = this.B0;
        if (recyclerView3 == null) {
            xv1.q("rvSuggestions");
            throw null;
        }
        recyclerView3.setVisibility(0);
        View view2 = this.E0;
        if (view2 == null) {
            xv1.q("headerRow");
            throw null;
        }
        view2.setVisibility(0);
        TextView textView4 = this.F0;
        if (textView4 == null) {
            xv1.q("headerText");
            throw null;
        }
        textView4.setText(getString(R.string.search_recent));
        View view3 = this.G0;
        if (view3 == null) {
            xv1.q("clearHistoryBtn");
            throw null;
        }
        view3.setVisibility(0);
        TextView textView5 = this.C0;
        if (textView5 != null) {
            textView5.setVisibility(8);
        } else {
            xv1.q("emptyText");
            throw null;
        }
    }

    public final void C(String str) {
        tz3 tz3Var = this.x0;
        qj0 qj0Var = null;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        tz3 tz3Var2 = this.w0;
        if (tz3Var2 != null) {
            tz3Var2.d(null);
        }
        F();
        RecyclerView recyclerView = this.B0;
        if (recyclerView == null) {
            xv1.q("rvSuggestions");
            throw null;
        }
        recyclerView.setVisibility(8);
        View view = this.E0;
        if (view == null) {
            xv1.q("headerRow");
            throw null;
        }
        view.setVisibility(8);
        RecyclerView recyclerView2 = this.A0;
        if (recyclerView2 == null) {
            xv1.q("rvResults");
            throw null;
        }
        recyclerView2.setVisibility(0);
        TextView textView = this.C0;
        if (textView == null) {
            xv1.q("emptyText");
            throw null;
        }
        textView.setVisibility(8);
        TextView textView2 = this.D0;
        if (textView2 == null) {
            xv1.q("correctedNote");
            throw null;
        }
        textView2.setVisibility(8);
        this.q0.clear();
        this.r0.clear();
        kq3 kq3Var = this.u0;
        if (kq3Var == null) {
            xv1.q("resultsAdapter");
            throw null;
        }
        kq3Var.notifyDataSetChanged();
        F();
        View view2 = this.H0;
        if (view2 == null) {
            xv1.q("blockingOverlay");
            throw null;
        }
        view2.setVisibility(0);
        this.w0 = l46.c(pi5.a(this), null, new pq3(this, str, qj0Var, 1), 3);
    }

    public final void E() {
        Object systemService = getSystemService("input_method");
        xv1.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        EditText editText = this.y0;
        if (editText != null) {
            editText.post(new mz0(this, inputMethodManager, 29));
        } else {
            xv1.q("input");
            throw null;
        }
    }

    public final void F() {
        ChipGroup chipGroup;
        View childAt;
        View view = this.K0;
        if (view != null) {
            view.setVisibility(0);
        }
        if (!c96.c(this) || (chipGroup = this.M0) == null || (childAt = chipGroup.getChildAt(0)) == null) {
            return;
        }
        RecyclerView recyclerView = this.A0;
        if (recyclerView == null) {
            xv1.q("rvResults");
            throw null;
        }
        int i = recyclerView.getVisibility() == 0 ? R.id.results : R.id.suggestions;
        EditText editText = this.y0;
        if (editText == null) {
            xv1.q("input");
            throw null;
        }
        editText.setNextFocusDownId(childAt.getId());
        int childCount = chipGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = chipGroup.getChildAt(i2);
            childAt2.setNextFocusUpId(R.id.searchInput);
            childAt2.setNextFocusDownId(i);
        }
        View view2 = this.G0;
        if (view2 == null) {
            xv1.q("clearHistoryBtn");
            throw null;
        }
        view2.setNextFocusUpId(childAt.getId());
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, SearchActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 19));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View currentFocus;
        xv1.f(keyEvent, "event");
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 19 && c96.c(this)) {
            View view = this.G0;
            if (view == null) {
                xv1.q("clearHistoryBtn");
                throw null;
            }
            if (view.isShown() && (currentFocus = getCurrentFocus()) != null) {
                boolean z = xn4.a;
                RecyclerView recyclerView = this.B0;
                if (recyclerView == null) {
                    xv1.q("rvSuggestions");
                    throw null;
                }
                if (xn4.o(currentFocus, recyclerView)) {
                    RecyclerView recyclerView2 = this.B0;
                    if (recyclerView2 == null) {
                        xv1.q("rvSuggestions");
                        throw null;
                    }
                    View viewE = recyclerView2.E(currentFocus);
                    g gVarM = viewE == null ? null : recyclerView2.M(viewE);
                    if (gVarM != null && gVarM.getBindingAdapterPosition() == 0) {
                        View view2 = this.G0;
                        if (view2 == null) {
                            xv1.q("clearHistoryBtn");
                            throw null;
                        }
                        view2.setFocusableInTouchMode(true);
                        View view3 = this.G0;
                        if (view3 == null) {
                            xv1.q("clearHistoryBtn");
                            throw null;
                        }
                        if (view3.requestFocus()) {
                            return true;
                        }
                    }
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0150  */
    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        final View viewFindViewById;
        final int i = 0;
        if (c96.c(this)) {
            setRequestedOrientation(0);
        }
        boolean zC = c96.c(this);
        super.onCreate(bundle);
        setContentView(R.layout.activity_search);
        findViewById(android.R.id.content).post(new bk(7, this, zC));
        pa.a(this);
        i().a(this, new p(this, 14));
        View viewFindViewById2 = findViewById(R.id.searchInput);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.y0 = (EditText) viewFindViewById2;
        String stringExtra = getIntent().getStringExtra("hint");
        qj0 qj0Var = null;
        if (stringExtra != null) {
            EditText editText = this.y0;
            if (editText == null) {
                xv1.q("input");
                throw null;
            }
            editText.setHint(stringExtra);
        }
        View viewFindViewById3 = findViewById(R.id.searchClear);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.z0 = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.results);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.A0 = (RecyclerView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.suggestions);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.B0 = (RecyclerView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.emptyText);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.C0 = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.correctedNote);
        xv1.e(viewFindViewById7, "findViewById(...)");
        this.D0 = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.suggestionsHeader);
        xv1.e(viewFindViewById8, "findViewById(...)");
        this.E0 = viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.suggestionsHeaderText);
        xv1.e(viewFindViewById9, "findViewById(...)");
        this.F0 = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.clearHistory);
        xv1.e(viewFindViewById10, "findViewById(...)");
        this.G0 = viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.blockingOverlay);
        xv1.e(viewFindViewById11, "findViewById(...)");
        this.H0 = viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.searchBack);
        if (c96.c(this) && (viewFindViewById = findViewById(R.id.searchHeaderGroup)) != null) {
            final int i2 = (int) (72 * getResources().getDisplayMetrics().density);
            viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: hq3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int i3 = SearchActivity.S0;
                    View view = viewFindViewById;
                    xv1.f(view, "$group");
                    SearchActivity searchActivity = this;
                    xv1.f(searchActivity, "this$0");
                    SearchActivity.y(i2, view, searchActivity);
                }
            });
            viewFindViewById.post(new k7(i2, viewFindViewById, this, 14));
        }
        kq3 kq3Var = new kq3(this.q0, new oq3(this, i));
        this.u0 = kq3Var;
        RecyclerView recyclerView = this.A0;
        if (recyclerView == null) {
            xv1.q("rvResults");
            throw null;
        }
        recyclerView.setAdapter(kq3Var);
        ImageButton imageButton = (ImageButton) findViewById(R.id.viewToggle);
        boolean zC2 = c96.c(this);
        if (zC2) {
            imageButton.setVisibility(8);
        }
        final int i3 = 1;
        if (zC2) {
            z = false;
        } else {
            j93 j93Var = j93.a;
            if (j93.v(this).getBoolean("search_grid", false)) {
                z = true;
            } else {
                z = false;
            }
        }
        D(this, imageButton, z);
        imageButton.setOnClickListener(new v5(this, imageButton, 17));
        this.K0 = findViewById(R.id.filterBar);
        ChipGroup chipGroup = (ChipGroup) findViewById(R.id.filterChips);
        final int i4 = 2;
        if (chipGroup != null) {
            this.M0 = chipGroup;
            chipGroup.removeAllViews();
            for (qw2 qw2Var : jc0.v(new qw2(iq3.R, Integer.valueOf(R.string.search_filter_all)), new qw2(iq3.S, Integer.valueOf(R.string.search_filter_movies)), new qw2(iq3.T, Integer.valueOf(R.string.search_filter_series)), new qw2(iq3.U, Integer.valueOf(R.string.search_filter_top_rated)), new qw2(iq3.V, Integer.valueOf(R.string.search_filter_newest)))) {
                iq3 iq3Var = (iq3) qw2Var.R;
                int iIntValue = ((Number) qw2Var.S).intValue();
                Chip chip = new Chip(this, null);
                chip.setId(View.generateViewId());
                chip.setText(iIntValue);
                chip.setCheckable(true);
                chip.setCheckedIconVisible(true);
                chip.setChecked(iq3Var == this.s0);
                chip.setOnClickListener(new v5(this, iq3Var, 18));
                xn4.b(chip, 16.0f, false, 8);
                chipGroup.addView(chip);
            }
            View childAt = chipGroup.getChildAt(0);
            Chip chip2 = childAt instanceof Chip ? (Chip) childAt : null;
            this.P0 = chip2 != null ? chip2.getChipBackgroundColor() : null;
            this.Q0 = chip2 != null ? chip2.getTextColors() : null;
            Chip chip3 = new Chip(this, null);
            chip3.setId(View.generateViewId());
            chip3.setCheckable(false);
            chip3.setCloseIconVisible(true);
            chip3.setOnClickListener(new View.OnClickListener(this) { // from class: gq3
                public final /* synthetic */ SearchActivity S;

                {
                    this.S = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i3;
                    SearchActivity searchActivity = this.S;
                    switch (i5) {
                        case 0:
                            int i6 = SearchActivity.S0;
                            xv1.f(searchActivity, "this$0");
                            searchActivity.E();
                            return;
                        case 1:
                            int i7 = SearchActivity.S0;
                            xv1.f(searchActivity, "this$0");
                            xv1.c(view);
                            searchActivity.A(view);
                            return;
                        case 2:
                            int i8 = SearchActivity.S0;
                            if (searchActivity.N0 == null) {
                                xv1.c(view);
                                searchActivity.A(view);
                                return;
                            }
                            searchActivity.N0 = null;
                            searchActivity.z();
                            View view2 = searchActivity.K0;
                            HorizontalScrollView horizontalScrollView = view2 instanceof HorizontalScrollView ? (HorizontalScrollView) view2 : null;
                            if (horizontalScrollView != null) {
                                horizontalScrollView.post(new j73(horizontalScrollView, 7));
                            }
                            searchActivity.x(true);
                            return;
                        case 3:
                            int i9 = SearchActivity.S0;
                            pa.d(searchActivity);
                            return;
                        case 4:
                            int i10 = SearchActivity.S0;
                            xv1.f(searchActivity, "this$0");
                            EditText editText2 = searchActivity.y0;
                            if (editText2 != null) {
                                editText2.setText("");
                                return;
                            } else {
                                xv1.q("input");
                                throw null;
                            }
                        default:
                            int i11 = SearchActivity.S0;
                            j9 j9Var = new j9(searchActivity);
                            j9Var.c(R.string.search_clear_history_confirm);
                            k9 k9VarCreate = j9Var.setPositiveButton(android.R.string.ok, new i60(searchActivity, 5)).setNegativeButton(android.R.string.cancel, null).create();
                            xv1.c(k9VarCreate);
                            Context context = k9VarCreate.getContext();
                            xv1.e(context, "getContext(...)");
                            if (c96.c(context)) {
                                k9VarCreate.setOnShowListener(new vg0(k9VarCreate, 1));
                            }
                            k9VarCreate.show();
                            return;
                    }
                }
            });
            chip3.setOnCloseIconClickListener(new View.OnClickListener(this) { // from class: gq3
                public final /* synthetic */ SearchActivity S;

                {
                    this.S = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i4;
                    SearchActivity searchActivity = this.S;
                    switch (i5) {
                        case 0:
                            int i6 = SearchActivity.S0;
                            xv1.f(searchActivity, "this$0");
                            searchActivity.E();
                            return;
                        case 1:
                            int i7 = SearchActivity.S0;
                            xv1.f(searchActivity, "this$0");
                            xv1.c(view);
                            searchActivity.A(view);
                            return;
                        case 2:
                            int i8 = SearchActivity.S0;
                            if (searchActivity.N0 == null) {
                                xv1.c(view);
                                searchActivity.A(view);
                                return;
                            }
                            searchActivity.N0 = null;
                            searchActivity.z();
                            View view2 = searchActivity.K0;
                            HorizontalScrollView horizontalScrollView = view2 instanceof HorizontalScrollView ? (HorizontalScrollView) view2 : null;
                            if (horizontalScrollView != null) {
                                horizontalScrollView.post(new j73(horizontalScrollView, 7));
                            }
                            searchActivity.x(true);
                            return;
                        case 3:
                            int i9 = SearchActivity.S0;
                            pa.d(searchActivity);
                            return;
                        case 4:
                            int i10 = SearchActivity.S0;
                            xv1.f(searchActivity, "this$0");
                            EditText editText2 = searchActivity.y0;
                            if (editText2 != null) {
                                editText2.setText("");
                                return;
                            } else {
                                xv1.q("input");
                                throw null;
                            }
                        default:
                            int i11 = SearchActivity.S0;
                            j9 j9Var = new j9(searchActivity);
                            j9Var.c(R.string.search_clear_history_confirm);
                            k9 k9VarCreate = j9Var.setPositiveButton(android.R.string.ok, new i60(searchActivity, 5)).setNegativeButton(android.R.string.cancel, null).create();
                            xv1.c(k9VarCreate);
                            Context context = k9VarCreate.getContext();
                            xv1.e(context, "getContext(...)");
                            if (c96.c(context)) {
                                k9VarCreate.setOnShowListener(new vg0(k9VarCreate, 1));
                            }
                            k9VarCreate.show();
                            return;
                    }
                }
            });
            xn4.b(chip3, 16.0f, false, 8);
            chipGroup.addView(chip3);
            this.O0 = chip3;
            z();
        }
        F();
        this.v0 = new gw(this.t0, new oq3(this, i3), new oq3(this, i4));
        RecyclerView recyclerView2 = this.B0;
        if (recyclerView2 == null) {
            xv1.q("rvSuggestions");
            throw null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(1));
        RecyclerView recyclerView3 = this.B0;
        if (recyclerView3 == null) {
            xv1.q("rvSuggestions");
            throw null;
        }
        gw gwVar = this.v0;
        if (gwVar == null) {
            xv1.q("suggestionsAdapter");
            throw null;
        }
        recyclerView3.setAdapter(gwVar);
        final int i5 = 3;
        viewFindViewById12.setOnClickListener(new View.OnClickListener(this) { // from class: gq3
            public final /* synthetic */ SearchActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                SearchActivity searchActivity = this.S;
                switch (i6) {
                    case 0:
                        int i7 = SearchActivity.S0;
                        xv1.f(searchActivity, "this$0");
                        searchActivity.E();
                        return;
                    case 1:
                        int i8 = SearchActivity.S0;
                        xv1.f(searchActivity, "this$0");
                        xv1.c(view);
                        searchActivity.A(view);
                        return;
                    case 2:
                        int i9 = SearchActivity.S0;
                        if (searchActivity.N0 == null) {
                            xv1.c(view);
                            searchActivity.A(view);
                            return;
                        }
                        searchActivity.N0 = null;
                        searchActivity.z();
                        View view2 = searchActivity.K0;
                        HorizontalScrollView horizontalScrollView = view2 instanceof HorizontalScrollView ? (HorizontalScrollView) view2 : null;
                        if (horizontalScrollView != null) {
                            horizontalScrollView.post(new j73(horizontalScrollView, 7));
                        }
                        searchActivity.x(true);
                        return;
                    case 3:
                        int i10 = SearchActivity.S0;
                        pa.d(searchActivity);
                        return;
                    case 4:
                        int i11 = SearchActivity.S0;
                        xv1.f(searchActivity, "this$0");
                        EditText editText2 = searchActivity.y0;
                        if (editText2 != null) {
                            editText2.setText("");
                            return;
                        } else {
                            xv1.q("input");
                            throw null;
                        }
                    default:
                        int i12 = SearchActivity.S0;
                        j9 j9Var = new j9(searchActivity);
                        j9Var.c(R.string.search_clear_history_confirm);
                        k9 k9VarCreate = j9Var.setPositiveButton(android.R.string.ok, new i60(searchActivity, 5)).setNegativeButton(android.R.string.cancel, null).create();
                        xv1.c(k9VarCreate);
                        Context context = k9VarCreate.getContext();
                        xv1.e(context, "getContext(...)");
                        if (c96.c(context)) {
                            k9VarCreate.setOnShowListener(new vg0(k9VarCreate, 1));
                        }
                        k9VarCreate.show();
                        return;
                }
            }
        });
        View view = this.z0;
        if (view == null) {
            xv1.q("clearBtn");
            throw null;
        }
        final int i6 = 4;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: gq3
            public final /* synthetic */ SearchActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i6;
                SearchActivity searchActivity = this.S;
                switch (i7) {
                    case 0:
                        int i8 = SearchActivity.S0;
                        xv1.f(searchActivity, "this$0");
                        searchActivity.E();
                        return;
                    case 1:
                        int i9 = SearchActivity.S0;
                        xv1.f(searchActivity, "this$0");
                        xv1.c(view2);
                        searchActivity.A(view2);
                        return;
                    case 2:
                        int i10 = SearchActivity.S0;
                        if (searchActivity.N0 == null) {
                            xv1.c(view2);
                            searchActivity.A(view2);
                            return;
                        }
                        searchActivity.N0 = null;
                        searchActivity.z();
                        View view3 = searchActivity.K0;
                        HorizontalScrollView horizontalScrollView = view3 instanceof HorizontalScrollView ? (HorizontalScrollView) view3 : null;
                        if (horizontalScrollView != null) {
                            horizontalScrollView.post(new j73(horizontalScrollView, 7));
                        }
                        searchActivity.x(true);
                        return;
                    case 3:
                        int i11 = SearchActivity.S0;
                        pa.d(searchActivity);
                        return;
                    case 4:
                        int i12 = SearchActivity.S0;
                        xv1.f(searchActivity, "this$0");
                        EditText editText2 = searchActivity.y0;
                        if (editText2 != null) {
                            editText2.setText("");
                            return;
                        } else {
                            xv1.q("input");
                            throw null;
                        }
                    default:
                        int i13 = SearchActivity.S0;
                        j9 j9Var = new j9(searchActivity);
                        j9Var.c(R.string.search_clear_history_confirm);
                        k9 k9VarCreate = j9Var.setPositiveButton(android.R.string.ok, new i60(searchActivity, 5)).setNegativeButton(android.R.string.cancel, null).create();
                        xv1.c(k9VarCreate);
                        Context context = k9VarCreate.getContext();
                        xv1.e(context, "getContext(...)");
                        if (c96.c(context)) {
                            k9VarCreate.setOnShowListener(new vg0(k9VarCreate, 1));
                        }
                        k9VarCreate.show();
                        return;
                }
            }
        });
        View view2 = this.G0;
        if (view2 == null) {
            xv1.q("clearHistoryBtn");
            throw null;
        }
        final int i7 = 5;
        view2.setOnClickListener(new View.OnClickListener(this) { // from class: gq3
            public final /* synthetic */ SearchActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i8 = i7;
                SearchActivity searchActivity = this.S;
                switch (i8) {
                    case 0:
                        int i9 = SearchActivity.S0;
                        xv1.f(searchActivity, "this$0");
                        searchActivity.E();
                        return;
                    case 1:
                        int i10 = SearchActivity.S0;
                        xv1.f(searchActivity, "this$0");
                        xv1.c(view3);
                        searchActivity.A(view3);
                        return;
                    case 2:
                        int i11 = SearchActivity.S0;
                        if (searchActivity.N0 == null) {
                            xv1.c(view3);
                            searchActivity.A(view3);
                            return;
                        }
                        searchActivity.N0 = null;
                        searchActivity.z();
                        View view4 = searchActivity.K0;
                        HorizontalScrollView horizontalScrollView = view4 instanceof HorizontalScrollView ? (HorizontalScrollView) view4 : null;
                        if (horizontalScrollView != null) {
                            horizontalScrollView.post(new j73(horizontalScrollView, 7));
                        }
                        searchActivity.x(true);
                        return;
                    case 3:
                        int i12 = SearchActivity.S0;
                        pa.d(searchActivity);
                        return;
                    case 4:
                        int i13 = SearchActivity.S0;
                        xv1.f(searchActivity, "this$0");
                        EditText editText2 = searchActivity.y0;
                        if (editText2 != null) {
                            editText2.setText("");
                            return;
                        } else {
                            xv1.q("input");
                            throw null;
                        }
                    default:
                        int i14 = SearchActivity.S0;
                        j9 j9Var = new j9(searchActivity);
                        j9Var.c(R.string.search_clear_history_confirm);
                        k9 k9VarCreate = j9Var.setPositiveButton(android.R.string.ok, new i60(searchActivity, 5)).setNegativeButton(android.R.string.cancel, null).create();
                        xv1.c(k9VarCreate);
                        Context context = k9VarCreate.getContext();
                        xv1.e(context, "getContext(...)");
                        if (c96.c(context)) {
                            k9VarCreate.setOnShowListener(new vg0(k9VarCreate, 1));
                        }
                        k9VarCreate.show();
                        return;
                }
            }
        });
        if (c96.c(this)) {
            View view3 = this.G0;
            if (view3 == null) {
                xv1.q("clearHistoryBtn");
                throw null;
            }
            view3.setNextFocusDownId(R.id.suggestions);
        }
        EditText editText2 = this.y0;
        if (editText2 == null) {
            xv1.q("input");
            throw null;
        }
        editText2.requestFocus();
        if (c96.c(this)) {
            EditText editText3 = this.y0;
            if (editText3 == null) {
                xv1.q("input");
                throw null;
            }
            editText3.setFocusable(true);
            EditText editText4 = this.y0;
            if (editText4 == null) {
                xv1.q("input");
                throw null;
            }
            editText4.setFocusableInTouchMode(true);
            EditText editText5 = this.y0;
            if (editText5 == null) {
                xv1.q("input");
                throw null;
            }
            editText5.setOnClickListener(new View.OnClickListener(this) { // from class: gq3
                public final /* synthetic */ SearchActivity S;

                {
                    this.S = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    int i8 = i;
                    SearchActivity searchActivity = this.S;
                    switch (i8) {
                        case 0:
                            int i9 = SearchActivity.S0;
                            xv1.f(searchActivity, "this$0");
                            searchActivity.E();
                            return;
                        case 1:
                            int i10 = SearchActivity.S0;
                            xv1.f(searchActivity, "this$0");
                            xv1.c(view4);
                            searchActivity.A(view4);
                            return;
                        case 2:
                            int i11 = SearchActivity.S0;
                            if (searchActivity.N0 == null) {
                                xv1.c(view4);
                                searchActivity.A(view4);
                                return;
                            }
                            searchActivity.N0 = null;
                            searchActivity.z();
                            View view5 = searchActivity.K0;
                            HorizontalScrollView horizontalScrollView = view5 instanceof HorizontalScrollView ? (HorizontalScrollView) view5 : null;
                            if (horizontalScrollView != null) {
                                horizontalScrollView.post(new j73(horizontalScrollView, 7));
                            }
                            searchActivity.x(true);
                            return;
                        case 3:
                            int i12 = SearchActivity.S0;
                            pa.d(searchActivity);
                            return;
                        case 4:
                            int i13 = SearchActivity.S0;
                            xv1.f(searchActivity, "this$0");
                            EditText editText6 = searchActivity.y0;
                            if (editText6 != null) {
                                editText6.setText("");
                                return;
                            } else {
                                xv1.q("input");
                                throw null;
                            }
                        default:
                            int i14 = SearchActivity.S0;
                            j9 j9Var = new j9(searchActivity);
                            j9Var.c(R.string.search_clear_history_confirm);
                            k9 k9VarCreate = j9Var.setPositiveButton(android.R.string.ok, new i60(searchActivity, 5)).setNegativeButton(android.R.string.cancel, null).create();
                            xv1.c(k9VarCreate);
                            Context context = k9VarCreate.getContext();
                            xv1.e(context, "getContext(...)");
                            if (c96.c(context)) {
                                k9VarCreate.setOnShowListener(new vg0(k9VarCreate, 1));
                            }
                            k9VarCreate.show();
                            return;
                    }
                }
            });
            EditText editText6 = this.y0;
            if (editText6 == null) {
                xv1.q("input");
                throw null;
            }
            editText6.setOnFocusChangeListener(new db0(this, 3));
            boolean z2 = xn4.a;
            EditText editText7 = this.y0;
            if (editText7 == null) {
                xv1.q("input");
                throw null;
            }
            xn4.f(editText7, 10.0f);
        }
        EditText editText8 = this.y0;
        if (editText8 == null) {
            xv1.q("input");
            throw null;
        }
        editText8.setOnEditorActionListener(new y2(this, 6));
        EditText editText9 = this.y0;
        if (editText9 == null) {
            xv1.q("input");
            throw null;
        }
        editText9.addTextChangedListener(new y60(this, i5));
        B("");
        l46.c(pi5.a(this), null, new x33(i4, i5, qj0Var), 3);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z || this.J0) {
            return;
        }
        this.J0 = true;
        EditText editText = this.y0;
        if (editText == null) {
            xv1.q("input");
            throw null;
        }
        editText.requestFocus();
        E();
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0128  */
    /* JADX WARN: Code duplicated, block: B:99:0x0186  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    public final void x(boolean z) {
        ArrayList arrayList;
        ?? W0;
        kq3 kq3Var;
        cx cxVar = this.N0;
        ArrayList arrayList2 = this.r0;
        if (cxVar != null) {
            arrayList = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                Integer numK = j24.k(((TmdbMovie) obj).getYear());
                if (numK != null) {
                    int iIntValue = numK.intValue();
                    int i2 = cxVar.a;
                    if (iIntValue <= cxVar.b && i2 <= iIntValue) {
                        arrayList.add(obj);
                    }
                }
            }
        } else {
            arrayList = arrayList2;
        }
        int iOrdinal = this.s0.ordinal();
        if (iOrdinal == 0) {
            W0 = ic0.w0(arrayList);
        } else if (iOrdinal == 1) {
            W0 = new ArrayList();
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                if (xv1.a(((TmdbMovie) obj2).getMediaType(), "movie")) {
                    W0.add(obj2);
                }
            }
        } else if (iOrdinal == 2) {
            W0 = new ArrayList();
            int size3 = arrayList.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList.get(i4);
                i4++;
                if (xv1.a(((TmdbMovie) obj3).getMediaType(), "tv")) {
                    W0.add(obj3);
                }
            }
        } else if (iOrdinal == 3) {
            W0 = ic0.o0(new dx(new p42(17), 14), arrayList);
        } else {
            if (iOrdinal != 4) {
                throw new ke0();
            }
            W0 = ic0.o0(new p42(18), arrayList);
        }
        ArrayList arrayList3 = this.q0;
        List listW0 = ic0.w0(arrayList3);
        arrayList3.clear();
        arrayList3.addAll(W0);
        if (z || listW0.isEmpty() || W0.size() <= listW0.size()) {
            kq3Var = this.u0;
            if (kq3Var != null) {
                xv1.q("resultsAdapter");
                throw null;
            }
            kq3Var.notifyDataSetChanged();
        } else {
            Iterable iterableT = jc0.t(listW0);
            if (!(iterableT instanceof Collection) || !((Collection) iterableT).isEmpty()) {
                Iterator it = iterableT.iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it;
                    if (lv1Var.T) {
                        int iNextInt = lv1Var.nextInt();
                        if (W0.get(iNextInt) != listW0.get(iNextInt)) {
                            kq3Var = this.u0;
                            if (kq3Var != null) {
                                xv1.q("resultsAdapter");
                                throw null;
                            }
                            kq3Var.notifyDataSetChanged();
                        }
                    }
                }
            }
            kq3 kq3Var2 = this.u0;
            if (kq3Var2 == null) {
                xv1.q("resultsAdapter");
                throw null;
            }
            kq3Var2.notifyItemRangeInserted(listW0.size(), W0.size() - listW0.size());
        }
        F();
        if (z) {
            RecyclerView recyclerView = this.A0;
            if (recyclerView == null) {
                xv1.q("rvResults");
                throw null;
            }
            recyclerView.i0(0);
        }
        boolean z2 = W0.isEmpty() && !arrayList2.isEmpty();
        TextView textView = this.C0;
        if (textView == null) {
            xv1.q("emptyText");
            throw null;
        }
        textView.setVisibility(z2 ? 0 : textView.getVisibility());
        if (z2) {
            TextView textView2 = this.C0;
            if (textView2 != null) {
                textView2.setText(R.string.search_filter_no_matches);
                return;
            } else {
                xv1.q("emptyText");
                throw null;
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        TextView textView3 = this.C0;
        if (textView3 != null) {
            textView3.setVisibility(8);
        } else {
            xv1.q("emptyText");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    public final void z() {
        String string;
        Object obj;
        Chip chip = this.O0;
        if (chip == null) {
            return;
        }
        cx cxVar = this.N0;
        if (cxVar != null) {
            ArrayList arrayListF = ex.f(this);
            int size = arrayListF.size();
            int i = 0;
            do {
                if (i >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayListF.get(i);
                    i++;
                }
            } while (!xv1.a(((qw2) obj).S, cxVar));
            qw2 qw2Var = (qw2) obj;
            string = qw2Var != null ? (String) qw2Var.R : null;
            if (string == null) {
                string = getString(R.string.browse_year);
            }
        } else {
            string = getString(R.string.browse_year);
        }
        chip.setText(string);
        chip.setCloseIconResource(cxVar == null ? R.drawable.ic_chevron_down : R.drawable.ic_close);
        int[] iArr = {android.R.attr.state_checked, android.R.attr.state_enabled};
        ColorStateList colorStateListValueOf = this.P0;
        if (colorStateListValueOf != null) {
            if (cxVar != null) {
                colorStateListValueOf = ColorStateList.valueOf(colorStateListValueOf.getColorForState(iArr, colorStateListValueOf.getDefaultColor()));
                xv1.e(colorStateListValueOf, "valueOf(...)");
            }
            chip.setChipBackgroundColor(colorStateListValueOf);
        }
        ColorStateList colorStateListValueOf2 = this.Q0;
        if (colorStateListValueOf2 != null) {
            if (cxVar != null) {
                colorStateListValueOf2 = ColorStateList.valueOf(colorStateListValueOf2.getColorForState(iArr, colorStateListValueOf2.getDefaultColor()));
                xv1.e(colorStateListValueOf2, "valueOf(...)");
            }
            chip.setTextColor(colorStateListValueOf2);
            chip.setCloseIconTint(colorStateListValueOf2);
        }
    }
}
